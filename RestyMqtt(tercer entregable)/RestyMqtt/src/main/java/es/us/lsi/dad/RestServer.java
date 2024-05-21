package es.us.lsi.dad;

import java.util.ArrayList;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import io.vertx.core.AbstractVerticle;
import io.vertx.core.Promise;
import io.vertx.ext.web.Router;
import io.vertx.ext.web.RoutingContext;
import io.vertx.ext.web.handler.BodyHandler;
import java.util.List;

import io.vertx.core.json.Json;
import io.vertx.core.json.JsonObject;
import io.vertx.mysqlclient.MySQLConnectOptions;
import io.vertx.mysqlclient.MySQLPool;
import io.vertx.sqlclient.PoolOptions;
import io.vertx.sqlclient.Row;
import io.vertx.sqlclient.RowSet;
import io.vertx.sqlclient.Tuple;
import io.netty.handler.codec.mqtt.MqttQoS;
import io.vertx.core.buffer.Buffer;
import io.vertx.mqtt.MqttClient;
import io.vertx.mqtt.MqttClientOptions;

public class RestServer extends AbstractVerticle {


	MySQLPool mySqlClient;
	private Gson gson;

    MqttClient mqttClient;

	public void start(Promise<Void> startFuture) {
		// Creating some synthetic data
		MySQLConnectOptions connectOptions = new MySQLConnectOptions().setPort(3306).setHost("localhost")
				.setDatabase("daddb").setUser("root").setPassword("1234");

		PoolOptions poolOptions = new PoolOptions().setMaxSize(5);

		mySqlClient = MySQLPool.pool(vertx, connectOptions, poolOptions);
		
		// Defining the router object
		Router router = Router.router(vertx);
        // Creating some synthetic data
        //createSomeData(25);

        // Instantiating a Gson serialize object using specific date format
        gson = new GsonBuilder().setDateFormat("yyyy-MM-dd").create();
        
        vertx.createHttpServer().requestHandler(router::handle).listen(8084, result -> {
            if (result.succeeded()) {
                startFuture.complete();
            } else {
                startFuture.fail(result.cause());
            }
        });
        
        mqttClient = MqttClient.create(vertx, new MqttClientOptions().setAutoKeepAlive(true));
		mqttClient.connect(1883, "localhost", s -> {});

      router.route("/api/sensor*").handler(BodyHandler.create());
      //GETS SENSORES
   //   router.get("/api/sensor").handler(this::getAllWithConnectionSen);//CHECK
      router.get("/api/sensor/all").handler(this::getAllSensors); //CHECK
      router.get("/api/sensor/:id").handler(this::getByIDSen); 
      router.get("/api/sensor/:id/last").handler(this::getLastIDSen);
      router.get("/api/sensor/:id/group").handler(this::getLastIdGroupSen);
      
      //MODIFICADORES DE SENSORES
      router.post("/api/sensor").handler(this::addSensor);//CHECK
      router.delete("/api/sensor/:id").handler(this::deleteSensor);//CHECK
      router.put("/api/sensor/:id").handler(this::updateSensor);
      
      
      //GET DE ACTUADORES
      router.route("/api/actuador*").handler(BodyHandler.create());
      router.get("/api/actuador").handler(this::getAllWithConnectionAct);//check
      router.get("/api/actuador/all").handler(this::getAllActuadores);//check
      router.get("/api/actuador/:id").handler(this::getByIDAct); 
      router.get("/api/actuador/:id/last").handler(this::getLastIDAct); 
    //  router.get("/api/actuador/:id/group").handler(this::getLastidGroupAct); 
      
      //MODIFICADORES DE ACTUADORES
      router.post("/api/actuador").handler(this::addActuador); 
      router.delete("/api/actuador/:id").handler(this::deleteActuador); 
      router.put("/api/actuador/:id").handler(this::updateActuador);
        
		// Handling any server startup result

	}

    @Override
    public void stop(Promise<Void> stopPromise) throws Exception {
        try {          
//        	sensors.clear();
            stopPromise.complete();
        } catch (Exception e) {
            stopPromise.fail(e);
        }
        super.stop(stopPromise);
    }
 // Sensor Endpoints
    private void getAllSensors(RoutingContext routingContext) {
        mySqlClient.query("SELECT * FROM daddb.sensor_ultrasonido;").execute(res -> {
            if (res.succeeded()) {
                // Get the result set
                RowSet<Row> resultSet = res.result();
                List<SensorEntity> result = new ArrayList<>();
                for (Row elem : resultSet) {
                    result.add(new SensorEntity(
                        elem.getInteger("idSensor"),
                        elem.getInteger("status"),
                        elem.getLong("timestamp"),
                        elem.getDouble("value"),
                        elem.getInteger("idGroup"),
                        elem.getInteger("nPlaca")
                    ));
                }
                routingContext.response()
                    .putHeader("content-type", "application/json; charset=utf-8")
                    .setStatusCode(200)
                    .end(gson.toJson(result));
            } else {
                System.out.println("Error: " + res.cause().getLocalizedMessage());
                routingContext.response()
                    .putHeader("content-type", "application/json; charset=utf-8")
                    .setStatusCode(404)
                    .end("Error al obtener los sensores: " + res.cause().getMessage());
            }
        });
    }

    private void getByIDSen(RoutingContext routingContext) {
        mySqlClient.getConnection(connection -> {
            int idSensor = Integer.parseInt(routingContext.request().getParam("ID"));
            if (connection.succeeded()) {
                connection.result().preparedQuery("SELECT * FROM daddb.sensor_ultrasonido WHERE id = ?").execute(
                    Tuple.of(idSensor), res -> {
                        if (res.succeeded()) {
                            // Get the result set
                            RowSet<Row> resultSet = res.result();
                            List<SensorEntity> result = new ArrayList<>();
                            for (Row elem : resultSet) {
                                result.add(new SensorEntity(
                                    elem.getInteger("idSensor"),
                                    elem.getInteger("status"),
                                    elem.getLong("timestamp"),
                                    elem.getDouble("value"),
                                    elem.getInteger("idGroup"),
                                    elem.getInteger("nPlaca")
                                ));
                            }
                            routingContext.response()
                                .putHeader("content-type", "application/json; charset=utf-8")
                                .setStatusCode(200)
                                .end(gson.toJson(result));
                        } else {
                            System.out.println("Error: " + res.cause().getLocalizedMessage());
                            routingContext.response().setStatusCode(500).end("Error al obtener los sensores: " + res.cause().getMessage());
                        }
                        connection.result().close();
                    });
            } else {
                System.out.println(connection.cause().toString());
                routingContext.response().setStatusCode(500).end("Error con la conexión: " + connection.cause().getMessage());
            }
        });
    }

    private void getLastIDSen(RoutingContext routingContext) {
        Integer idSensor = Integer.parseInt(routingContext.request().getParam("ID"));
        mySqlClient.getConnection(connection -> {
            if (connection.succeeded()) {
                connection.result().preparedQuery("SELECT * FROM daddb.sensor_ultrasonido WHERE id = ? ORDER BY timestamp DESC LIMIT 1")
                    .execute(Tuple.of(idSensor), res -> {
                        if (res.succeeded()) {
                            // Get the result set
                            RowSet<Row> resultSet = res.result();
                            List<SensorEntity> result = new ArrayList<>();
                            for (Row elem : resultSet) {
                                result.add(new SensorEntity(
                                    elem.getInteger("idSensor"),
                                    elem.getInteger("status"),
                                    elem.getLong("timestamp"),
                                    elem.getDouble("value"),
                                    elem.getInteger("idGroup"),
                                    elem.getInteger("nPlaca")
                                ));
                            }
                            routingContext.response()
                                .putHeader("content-type", "application/json; charset=utf-8")
                                .setStatusCode(200)
                                .end(gson.toJson(result));
                        } else {
                            System.out.println("Error: " + res.cause().getLocalizedMessage());
                            routingContext.response()
                                .setStatusCode(404)
                                .end("Error al obtener el sensor con idSensor " + idSensor + ": " + res.cause().getMessage());
                        }
                        connection.result().close();
                    });
            } else {
                System.out.println(connection.cause().toString());
                routingContext.response()
                    .setStatusCode(500)
                    .end("Error al conectar con la base de datos: " + connection.cause().getMessage());
            }
        });
    }

    private void getLastIdGroupSen(RoutingContext routingContext) {
        int idGroup = Integer.parseInt(routingContext.request().getParam("ID"));
        mySqlClient.getConnection(connection -> {
            if (connection.succeeded()) {
                connection.result().preparedQuery("SELECT * FROM daddb.sensor_ultrasonido WHERE groupId = ? ORDER BY timestamp DESC LIMIT 1")
                    .execute(Tuple.of(idGroup), res -> {
                        if (res.succeeded()) {
                            // Get the result set
                            RowSet<Row> resultSet = res.result();
                            List<SensorEntity> result = new ArrayList<>();
                            for (Row elem : resultSet) {
                                result.add(new SensorEntity(
                                    elem.getInteger("idSensor"),
                                    elem.getInteger("status"),
                                    elem.getLong("timestamp"),
                                    elem.getDouble("value"),
                                    elem.getInteger("idGroup"),
                                    elem.getInteger("nPlaca")
                                ));
                            }
                            routingContext.response()
                                .putHeader("content-type", "application/json; charset=utf-8")
                                .setStatusCode(200)
                                .end(gson.toJson(result));
                        } else {
                            System.out.println("Error: " + res.cause().getLocalizedMessage());
                            routingContext.response()
                                .setStatusCode(404)
                                .end("Error al obtener el sensor con idGroup " + idGroup + ": " + res.cause().getMessage());
                        }
                        connection.result().close();
                    });
            } else {
                System.out.println(connection.cause().toString());
                routingContext.response()
                    .setStatusCode(500)
                    .end("Error al conectar con la base de datos: " + connection.cause().getMessage());
            }
        });
    }

		
		
//		
    private void addSensor(RoutingContext routingContext) {
        final SensorEntity sensor = gson.fromJson(routingContext.getBodyAsString(), SensorEntity.class);

        // Ejecutamos la inserción en la base de datos MySQL sin incluir el campo id
        mySqlClient
                .preparedQuery(
                        "INSERT INTO sensor_ultrasonido (status, timestamp, value, groupId, nPlaca) VALUES (?, ?, ?, ?, ?)")
                .execute(Tuple.of(
                    sensor.getStatus(),
                    sensor.getTimestamp(),
                    sensor.getValue(),
                    sensor.getgroupId(),
                    sensor.getIdPlaca()), res -> {
                            if (res.succeeded()) {
                                routingContext.response().setStatusCode(201).putHeader("content-type",
                                        "application/json; charset=utf-8").end("Sensor añadido correctamente");

                                // Publicar en MQTT después de la inserción exitosa
                                if (sensor.getValue() < 10 && sensor.getValue() != 0){
                                    mqttClient.publish("Sensor " + sensor.getgroupId(),
                                            Buffer.buffer("ON"), MqttQoS.AT_LEAST_ONCE, false, false);
                                } else {
                                    mqttClient.publish("Sensor " + sensor.getgroupId(),
                                            Buffer.buffer("OFF"), MqttQoS.AT_LEAST_ONCE, false, false);
                                }
                            } else {
                                System.out.println("Error: " + res.cause().getLocalizedMessage());
                                routingContext.response().setStatusCode(500).end("Error al añadir el sensor: " + res.cause().getMessage());
                            }
                        });
    }

    private void deleteSensor(RoutingContext routingContext) {
        int idSensor = Integer.parseInt(routingContext.request().getParam("ID"));

        mySqlClient.preparedQuery("DELETE FROM sensor_ultrasonido WHERE id = ?").execute(Tuple.of(idSensor), res -> {
            if (res.succeeded()) {
                if (res.result().rowCount() > 0) {
                    routingContext.response()
                        .setStatusCode(200)
                        .putHeader("content-type", "application/json; charset=utf-8")
                        .end(gson.toJson(new JsonObject().put("message", "Sensor eliminado correctamente")));
                } 
            } else {
                System.out.println("Error: " + res.cause().getLocalizedMessage());
                routingContext.response()
                        .setStatusCode(500)
                        .end("Error al conectar con la base de datos: ");
            }
        });
    }

    private void updateSensor(RoutingContext routingContext) {
        int idSensor = Integer.parseInt(routingContext.request().getParam("ID"));

        final SensorEntity updatedSensor = gson.fromJson(routingContext.getBodyAsString(), SensorEntity.class);

        mySqlClient.preparedQuery("UPDATE sensor_ultrasonido SET status = ?, timestamp = ?, value = ?, groupId = ?, nPlaca = ? WHERE id = ?")
                .execute(Tuple.of(
                    updatedSensor.getStatus(),
                    updatedSensor.getTimestamp(),
                    updatedSensor.getValue(),
                    updatedSensor.getgroupId(),
                    updatedSensor.getIdPlaca(),
                    idSensor), res -> {
                        if (res.succeeded()) {
                            if (res.result().rowCount() > 0) {
                                routingContext.response()
                                    .setStatusCode(200)
                                    .putHeader("content-type", "application/json; charset=utf-8")
                                    .end(gson.toJson(updatedSensor));
                            } 
                        } else {
                            System.out.println("Error: " + res.cause().getLocalizedMessage());
                            routingContext.response()
                                .putHeader("content-type", "application/json; charset=utf-8")
                                .setStatusCode(404)
                                .end("Error al actualizar los sensores: " + res.cause().getMessage());
                        }
                    });
    }

	    

		 // Actuador Endpoints
    private void getAllActuadores(RoutingContext routingContext) {
        mySqlClient.query("SELECT * FROM daddb.servo;").execute(res -> {
            if (res.succeeded()) {
                // Get the result set
                RowSet<Row> resultSet = res.result();
                System.out.println(resultSet.size());
                List<ActuatorEntity> result = new ArrayList<>();
                for (Row elem : resultSet) {
                    result.add(new ActuatorEntity(
                            elem.getInteger("id"),
                            elem.getInteger("status"),
                            elem.getLong("timestamp"),
                            elem.getDouble("value"),
                            elem.getInteger("groupId"),
                            elem.getInteger("nPlaca")
                    ));
                }
                routingContext.response()
                        .putHeader("content-type", "application/json; charset=utf-8")
                        .setStatusCode(200)
                        .end(gson.toJson(result));
            } else {
                System.out.println("Error: " + res.cause().getLocalizedMessage());
                routingContext.response()
                        .putHeader("content-type", "application/json; charset=utf-8")
                        .setStatusCode(404)
                        .end("Error al obtener los actuadores: " + res.cause().getMessage());
            }
        });
    }

		    private void getAllWithConnectionAct(RoutingContext routingContext) {
		        mySqlClient.getConnection(connection -> {
		            if (connection.succeeded()) {
		                connection.result().query("SELECT * FROM daddb.servo;").execute(res -> {
		                    if (res.succeeded()) {
		                        // Get the result set
		                        List<ActuatorEntity> result = new ArrayList<>();
		                        res.result().forEach(row -> {
		                            ActuatorEntity entity = new ActuatorEntity(
		                                    row.getInteger("id"),
		                                    row.getInteger("status"),
		                                    row.getLong("timestamp"),
		                                    row.getDouble("value"),
		                                    row.getInteger("groupId"),
		                                    row.getInteger("nPlaca")
		                            );
		                            result.add(entity);
		                        });
		                        routingContext.response()
		                                .putHeader("content-type", "application/json; charset=utf-8")
		                                .setStatusCode(200)
		                                .end(Json.encodePrettily(result));
		                    } else {
		                        System.out.println("Error: " + res.cause().getLocalizedMessage());
		                    }
		                    connection.result().close();
		                });
		            } else {
		                System.out.println(connection.cause().toString());
		                routingContext.response()
		                        .setStatusCode(500)
		                        .end("Error al conectar con la base de datos: " + connection.cause().getMessage());
		            }
		        });
		    }

		    private void getByIDAct(RoutingContext routingContext) {
		        mySqlClient.getConnection(connection -> {
		            int ID = Integer.parseInt(routingContext.request().getParam("ID"));
		            if (connection.succeeded()) {
		                connection.result().preparedQuery("SELECT * FROM daddb.servo WHERE nPlaca = ?").execute(
		                        io.vertx.sqlclient.Tuple.of(ID), res -> {
		                            if (res.succeeded() && res.result().size() != 0) {
		                                // Get the result set
		                                List<ActuatorEntity> result = new ArrayList<>();
		                                res.result().forEach(row -> {
		                                    ActuatorEntity entity = new ActuatorEntity(
		                                            row.getInteger("id"),
		                                            row.getInteger("status"),
		                                            row.getLong("timestamp"),
		                                            row.getDouble("value"),
		                                            row.getInteger("groupId"),
		                                            row.getInteger("nPlaca")
		                                    );
		                                    result.add(entity);
		                                });
		                                routingContext.response()
		                                        .putHeader("content-type", "application/json; charset=utf-8")
		                                        .setStatusCode(200)
		                                        .end(Json.encodePrettily(result));
		                            } else {
		                                if (res.cause() != null) {
		                                    System.out.println("Error: " + res.cause().getLocalizedMessage());
		                                } else {
		                                    System.out.println("Unknown error occurred.");
		                                }
		                            }
		                            if (connection.result() != null) {
		                                connection.result().close();
		                            }
		                        });
		            } else {
		                System.out.println(connection.cause().toString());
		                routingContext.response()
		                        .setStatusCode(500)
		                        .end("Error al conectar con la base de datos: " + connection.cause().getMessage());
		            }
		        });
		    }

		    private void getLastIDAct(RoutingContext routingContext) {
		        int idActuador = Integer.parseInt(routingContext.request().getParam("ID")); //idActuador lo tenemos como nPlaca
		        mySqlClient.getConnection(connection -> {
		            if (connection.succeeded()) {
		                connection.result().preparedQuery("SELECT * FROM daddb.servo WHERE nPlaca = ? ORDER BY timestamp DESC LIMIT 1")
		                        .execute(io.vertx.sqlclient.Tuple.of(idActuador), res -> {
		                            if (res.succeeded() && res.result().size() != 0) {
		                                // Get the result set
		                                List<ActuatorEntity> result = new ArrayList<>();
		                                res.result().forEach(row -> {
		                                    ActuatorEntity entity = new ActuatorEntity(
		                                            row.getInteger("id"),
		                                            row.getInteger("status"),
		                                            row.getLong("timestamp"),
		                                            row.getDouble("value"),
		                                            row.getInteger("groupId"),
		                                            row.getInteger("nPlaca")
		                                    );
		                                    result.add(entity);
		                                });
		                                routingContext.response()
		                                        .putHeader("content-type", "application/json; charset=utf-8")
		                                        .setStatusCode(200)
		                                        .end(Json.encodePrettily(result));
		                            } else {
		                                System.out.println("Error: " + res.cause().getLocalizedMessage());
		                                routingContext.response()
		                                        .setStatusCode(404)
		                                        .end("Error al obtener el actuador con idActuador " + idActuador + ": " + res.cause().getMessage());
		                            }
		                            connection.result().close();
		                        });
		            } else {
		                System.out.println(connection.cause().toString());
		                routingContext.response()
		                        .setStatusCode(500)
		                        .end("Error al conectar con la base de datos: " + connection.cause().getMessage());
		            }
		        });
		    }
		
		    private void addActuador(RoutingContext routingContext) {
		        // Parseamos el cuerpo de la solicitud HTTP a un objeto ActuatorEntity
		        final ActuatorEntity actuador = gson.fromJson(routingContext.getBodyAsString(), ActuatorEntity.class);
		        
		        // Ejecutamos la inserción en la base de datos MySQL
		        mySqlClient.preparedQuery("INSERT INTO daddb.servo (id, status, timestamp, value, groupId, nPlaca) VALUES (?, ?, ?, ?, ?, ?)").execute(
		                Tuple.of(actuador.getId(), actuador.getStatus(), actuador.getTimestamp(), actuador.getValue(), actuador.getgroupId(), actuador.getNPlaca()), res -> {
		                    if (res.succeeded()) {
		                        // Si la inserción es exitosa, respondemos con el actuador creado
		                        routingContext.response()
		                                .setStatusCode(201)
		                                .putHeader("content-type", "application/json; charset=utf-8")
		                                .end(gson.toJson(new JsonObject().put("message", "Actuador añadido correctamente")));
		                    } else {
		                        // Si hay un error en la inserción, respondemos con el mensaje de error
		                        System.out.println("Error: " + res.cause().getLocalizedMessage());
		                        routingContext.response()
		                                .setStatusCode(500)
		                                .end("Error al conectar con la base de datos: ");
		                    }
		                });

		        mqttClient.publish("topic_1", Buffer.buffer(actuador.toString()), MqttQoS.AT_LEAST_ONCE, false, false);
		    }

		    private void deleteActuador(RoutingContext routingContext) {
		        // Obtenemos el ID del actuador de los parámetros de la solicitud HTTP
		        int id = Integer.parseInt(routingContext.request().getParam("ID"));
		        
		        // Ejecutamos la eliminación en la base de datos MySQL
		        mySqlClient.preparedQuery("DELETE FROM daddb.servo WHERE id = ?").execute( (Tuple.of(id)), res -> {
		            if (res.succeeded()) {
		                // Si la eliminación es exitosa, respondemos con el actuador eliminado
		                if (res.result().rowCount() > 0) {
		                    routingContext.response()
		                            .setStatusCode(200)
		                            .putHeader("content-type", "application/json; charset=utf-8")
		                            .end(gson.toJson(new JsonObject().put("message", "Actuador eliminado correctamente")));
		                } 
		            } else {
		                // Si hay un error en la eliminación, respondemos con el código 500 (Error interno del servidor)
		                System.out.println("Error: " + res.cause().getLocalizedMessage());
		                routingContext.response()
		                        .setStatusCode(500)
		                        .end("Error al conectar con la base de datos: ");
		            }
		        });
		    }

		    private void updateActuador(RoutingContext routingContext) {
		        // Obtenemos el ID del actuador de los parámetros de la solicitud HTTP
		        int idActuador = Integer.parseInt(routingContext.request().getParam("ID"));
		        
		        // Obtenemos el actuador actualizado del cuerpo de la solicitud HTTP
		        final ActuatorEntity updatedActuador = gson.fromJson(routingContext.getBodyAsString(), ActuatorEntity.class);
		        
		        // Ejecutamos la actualización en la base de datos MySQL
		        mySqlClient.preparedQuery("UPDATE daddb.servo SET status = ?, timestamp = ?, value = ?, groupId = ?, nPlaca = ? WHERE id = ?").execute(
		                Tuple.of(updatedActuador.getStatus(), updatedActuador.getTimestamp(), updatedActuador.getValue(), updatedActuador.getgroupId(), updatedActuador.getNPlaca(), idActuador), res -> {
		                    if (res.succeeded()) {
		                        // Si la actualización es exitosa, respondemos con el actuador actualizado
		                        if (res.result().rowCount() > 0) {
		                            routingContext.response()
		                                    .setStatusCode(200)
		                                    .putHeader("content-type", "application/json; charset=utf-8")
		                                    .end(gson.toJson(updatedActuador));
		                        } 
		                    } else {
		                        // Si hay un error en la actualización, respondemos con el código 500 (Error interno del servidor)
		                        System.out.println("Error: " + res.cause().getLocalizedMessage());
		                        routingContext.response()
		                                .putHeader("content-type", "application/json; charset=utf-8")
		                                .setStatusCode(404)
		                                .end("Error al actualizar los actudores: " + res.cause().getMessage());
		                    }
		                });
		    }


			   
				    // crear un sensor

			  
			    

			}