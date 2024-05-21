package es.us.lsi.dad;

import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import io.vertx.core.AbstractVerticle;
import io.vertx.core.Promise;
import io.vertx.ext.web.Router;
import io.vertx.ext.web.RoutingContext;
import io.vertx.ext.web.handler.BodyHandler;

public class RestServer extends AbstractVerticle {

	private Map<Integer, UserEntity> users = new HashMap<Integer, UserEntity>();	
	private Map<Integer, PlacaEntity> placas= new HashMap<Integer, PlacaEntity>();
	private Map<Integer, SensorEntity> sensors= new HashMap<Integer, SensorEntity>();
	private Map<Integer, ActuatorEntity> actuators= new HashMap<Integer, ActuatorEntity>();
	private Gson gson;

	public void start(Promise<Void> startFuture) {
		// Creating some synthetic data
		createSomeData(25);

		// Instantiating a Gson serialize object using specific date format
		gson = new GsonBuilder().setDateFormat("yyyy-MM-dd").create();

		// Defining the router object
		Router router = Router.router(vertx);

		// Handling any server startup result
		vertx.createHttpServer().requestHandler(router::handle).listen(8084, result -> {
			if (result.succeeded()) {
				startFuture.complete();
			} else {
				startFuture.fail(result.cause());
			}
		});

		// Defining URI paths for each method in RESTful interface, including body
		// handling by /api/users* or /api/users/*
		router.route("/api/users*").handler(BodyHandler.create());
		router.route("/api/placas*").handler(BodyHandler.create());
		router.route("/api/sensors*").handler(BodyHandler.create());
		router.route("/api/actuators*").handler(BodyHandler.create());
		
		router.get("/api/users").handler(this::getAllWithParams);
		router.get("/api/users/user/all").handler(this::getAll);
		router.get("/api/users/:userid").handler(this::getOne);
		router.post("/api/users").handler(this::addOne);
		router.delete("/api/users/:userid").handler(this::deleteOne);
		router.put("/api/users/:userid").handler(this::putOne);
		
		router.get("/api/placas").handler(this::getAllWithParamsPlacas);
		router.get("/api/placas/placa/all").handler(this::getAllPlacas);
		router.get("/api/placas/:idplaca").handler(this::getOnePlaca);
		router.post("/api/placas").handler(this::addPlaca);		
		router.delete("/api/placas/:idplaca").handler(this::deletePlaca);
		router.put("/api/placas/:idplaca").handler(this::putPlaca);
		
		router.get("/api/sensors").handler(this::getAllWithParamsSensors);
		router.get("/api/sensors/sensor/all").handler(this::getAllSensors);
		router.get("/api/sensors/:idsensor").handler(this::getOneSensor);
		router.post("/api/sensors").handler(this::addSensor);
		router.delete("/api/sensors/:idsensor").handler(this::deleteSensor);
		router.put("/api/sensors/:idsensor").handler(this::putSensor);

		router.get("/api/actuators").handler(this::getAllWithParamsActuators);
		router.get("/api/actuators/actuator/all").handler(this::getAllActuators);
		router.get("/api/actuators/:idactuator").handler(this::getOneActuator);
		router.post("/api/actuators").handler(this::addActuator);
		router.delete("/api/actuators/:idactuator").handler(this::deleteActuator);
		router.put("/api/actuators/:idactuator").handler(this::putActuator);
	}

	@Override
	public void stop(Promise<Void> stopPromise) throws Exception {
		try {
			users.clear();
			stopPromise.complete();
		} catch (Exception e) {
			stopPromise.fail(e);
		}
		super.stop(stopPromise);
	}

	private void getAll(RoutingContext routingContext) {
		routingContext.response().putHeader("content-type", "application/json; charset=utf-8").setStatusCode(200)
				.end(gson.toJson(new UserEntityListWrapper(users.values())));
	}
	
	//acaba la parte de sensores

	private void getAllWithParams(RoutingContext routingContext) {
		final String name = routingContext.queryParams().contains("name") ? routingContext.queryParam("name").get(0)
				: null;
		final String surname = routingContext.queryParams().contains("surname")
				? routingContext.queryParam("surname").get(0)
				: null;
		final String username = routingContext.queryParams().contains("username")
				? routingContext.queryParam("username").get(0)
				: null;

		routingContext.response().putHeader("content-type", "application/json; charset=utf-8").setStatusCode(200)
				.end(gson.toJson(new UserEntityListWrapper(users.values().stream().filter(elem -> {
					boolean res = true;
					res = res && (name != null ? elem.getName().equals(name) : true);
					res = res && (surname != null ? elem.getSurname().equals(surname) : true);
					res = res && (username != null ? elem.getUsername().equals(username) : true);
					return res;
				}).collect(Collectors.toList()))));
	}
	
	//empieza la parte de placas
	
	private void getAllPlacas(RoutingContext routingContext) {
		routingContext.response().putHeader("content-type", "application/json; charset=utf-8").setStatusCode(200)
				.end(gson.toJson(new PlacaEntityListWrapper(placas.values())));
	}
	
	private void getOnePlaca(RoutingContext routingContext) {
		int id = 0;
		try {
			id = Integer.parseInt(routingContext.request().getParam("idPlaca"));

			if (placas.containsKey(id)) {
				PlacaEntity ds = placas.get(id);
				routingContext.response().putHeader("content-type", "application/json; charset=utf-8")
						.setStatusCode(200).end(ds != null ? gson.toJson(ds) : "");
			} else {
				routingContext.response().putHeader("content-type", "application/json; charset=utf-8")
						.setStatusCode(204).end();
			}
		} catch (Exception e) {
			routingContext.response().putHeader("content-type", "application/json; charset=utf-8").setStatusCode(204)
					.end();
		}
	}
	private void addPlaca(RoutingContext routingContext) {
		final PlacaEntity placa = gson.fromJson(routingContext.getBodyAsString(), PlacaEntity.class);
		placas.put(placa.getIdPlaca(), placa);
		routingContext.response().setStatusCode(201).putHeader("content-type", "application/json; charset=utf-8")
				.end(gson.toJson(placa));
	}
	private void deletePlaca(RoutingContext routingContext) {
		int id = Integer.parseInt(routingContext.request().getParam("idPlaca"));
		if (placas.containsKey(id)) {
			PlacaEntity p = placas.get(id);
			placas.remove(id);
			routingContext.response().setStatusCode(200).putHeader("content-type", "application/json; charset=utf-8")
					.end(gson.toJson(p));
		} else {
			routingContext.response().setStatusCode(204).putHeader("content-type", "application/json; charset=utf-8")
					.end();
		}
	}
	
	private void putPlaca(RoutingContext routingContext) {
		int id = Integer.parseInt(routingContext.request().getParam("idPlaca"));
		PlacaEntity ds = placas.get(id);
		final PlacaEntity element = gson.fromJson(routingContext.getBodyAsString(), PlacaEntity.class);
		ds.setIdPlaca(element.getIdPlaca());
		ds.setIdSensor(element.getIdSensor());
		ds.setIdActuator(element.getIdActuator());
		placas.put(ds.getIdPlaca(), ds);
		routingContext.response().setStatusCode(201).putHeader("content-type", "application/json; charset=utf-8")
				.end(gson.toJson(element));
	}

	
	@SuppressWarnings("unlikely-arg-type")
	private void getAllWithParamsPlacas(RoutingContext routingContext) {
		final String idPlaca = routingContext.queryParams().contains("idPlaca") ? routingContext.queryParam("idPlaca").get(0)
				: null;
		final String idSensor = routingContext.queryParams().contains("idSensor")
				? routingContext.queryParam("idSensor").get(0)
				: null;
		final String idActuator = routingContext.queryParams().contains("idActuator")
				? routingContext.queryParam("idActuator").get(0)
				: null;

		routingContext.response().putHeader("content-type", "application/json; charset=utf-8").setStatusCode(200)
				.end(gson.toJson(new PlacaEntityListWrapper(placas.values().stream().filter(elem -> {
					boolean res = true;
					res = res && (idPlaca != null ? elem.getIdPlaca().equals(idPlaca) : true);
					res = res && (idSensor != null ? elem.getIdSensor().equals(idSensor) : true);
					res = res && (idActuator != null ? elem.getIdActuator().equals(idActuator) : true);
					return res;
				}).collect(Collectors.toList()))));
	}
//termina la parte placas
	
	//empieza la parte sensores
	
	private void getAllSensors(RoutingContext routingContext) {
	    routingContext.response().putHeader("content-type", "application/json; charset=utf-8").setStatusCode(200)
	            .end(gson.toJson(new SensorEntityListWrapper(sensors.values())));
	}

	private void getOneSensor(RoutingContext routingContext) {
	    int id = 0;
	    try {
	        id = Integer.parseInt(routingContext.request().getParam("idSensor"));

	        if (sensors.containsKey(id)) {
	            SensorEntity sensor = sensors.get(id);
	            routingContext.response().putHeader("content-type", "application/json; charset=utf-8")
	                    .setStatusCode(200).end(sensor != null ? gson.toJson(sensor) : "");
	        } else {
	            routingContext.response().putHeader("content-type", "application/json; charset=utf-8")
	                    .setStatusCode(204).end();
	        }
	    } catch (Exception e) {
	        routingContext.response().putHeader("content-type", "application/json; charset=utf-8").setStatusCode(204)
	                .end();
	    }
	}

	private void addSensor(RoutingContext routingContext) {
	    final SensorEntity sensor = gson.fromJson(routingContext.getBodyAsString(), SensorEntity.class);
	    sensors.put(sensor.getIdSensor(), sensor);
	    routingContext.response().setStatusCode(201).putHeader("content-type", "application/json; charset=utf-8")
	            .end(gson.toJson(sensor));
	}

	private void deleteSensor(RoutingContext routingContext) {
	    int id = Integer.parseInt(routingContext.request().getParam("idSensor"));
	    if (sensors.containsKey(id)) {
	        SensorEntity sensor = sensors.get(id);
	        sensors.remove(id);
	        routingContext.response().setStatusCode(200).putHeader("content-type", "application/json; charset=utf-8")
	                .end(gson.toJson(sensor));
	    } else {
	        routingContext.response().setStatusCode(204).putHeader("content-type", "application/json; charset=utf-8")
	                .end();
	    }
	}

	private void putSensor(RoutingContext routingContext) {
	    int id = Integer.parseInt(routingContext.request().getParam("sensorid"));
	    SensorEntity sensor = sensors.get(id);
	    final SensorEntity element = gson.fromJson(routingContext.getBodyAsString(), SensorEntity.class);
	    sensor.setIdSensor(element.getIdSensor());
	    sensor.setStatus(element.getStatus());
	    sensor.setTimestamp(element.getTimestamp());
	    sensor.setValue(element.getValue());
	    sensor.setIdPlaca(element.getIdPlaca());
	    sensors.put(sensor.getIdSensor(), sensor);
	    routingContext.response().setStatusCode(201).putHeader("content-type", "application/json; charset=utf-8")
	            .end(gson.toJson(element));
	}

	private void getAllWithParamsSensors(RoutingContext routingContext) {
	    final Integer idSensor = routingContext.queryParams().contains("idSensor") ? Integer.parseInt(routingContext.queryParam("idSensor").get(0)) : null;
	    final Integer status = routingContext.queryParams().contains("status") ? Integer.parseInt(routingContext.queryParam("status").get(0)) : null;
	    final Long timestamp = routingContext.queryParams().contains("timestamp") ? Long.parseLong(routingContext.queryParam("timestamp").get(0)) : null;
	    final Double value = routingContext.queryParams().contains("value") ? Double.parseDouble(routingContext.queryParam("value").get(0)) : null;
	    final Integer idPlaca = routingContext.queryParams().contains("idPlaca") ? Integer.parseInt(routingContext.queryParam("idPlaca").get(0)) : null;

	    routingContext.response().putHeader("content-type", "application/json; charset=utf-8").setStatusCode(200)
	            .end(gson.toJson(new SensorEntityListWrapper(sensors.values().stream().filter(elem -> {
	                boolean res = true;
	                res = res && (idSensor != null ? elem.getIdSensor().equals(idSensor) : true);
	                res = res && (status != null ? elem.getStatus().equals(status) : true);
	                res = res && (timestamp != null ? elem.getTimestamp().equals(timestamp) : true);
	                res = res && (value != null ? elem.getValue().equals(value) : true);
	                res = res && (idPlaca != null ? elem.getIdPlaca().equals(idPlaca) : true);
	                return res;
	            }).collect(Collectors.toList()))));
	}
	
	//termina parte sensores y empieza actuators
	

    private void getAllActuators(RoutingContext routingContext) {
        routingContext.response().putHeader("content-type", "application/json; charset=utf-8").setStatusCode(200)
                .end(gson.toJson(new ActuatorEntityListWrapper(actuators.values())));
    }

    private void getOneActuator(RoutingContext routingContext) {
        int id = 0;
        try {
            id = Integer.parseInt(routingContext.request().getParam("idActuator"));

            if (actuators.containsKey(id)) {
                ActuatorEntity actuator = actuators.get(id);
                routingContext.response().putHeader("content-type", "application/json; charset=utf-8")
                        .setStatusCode(200).end(actuator != null ? gson.toJson(actuator) : "");
            } else {
                routingContext.response().putHeader("content-type", "application/json; charset=utf-8")
                        .setStatusCode(204).end();
            }
        } catch (Exception e) {
            routingContext.response().putHeader("content-type", "application/json; charset=utf-8").setStatusCode(204)
                    .end();
        }
    }

    private void addActuator(RoutingContext routingContext) {
        final ActuatorEntity actuator = gson.fromJson(routingContext.getBodyAsString(), ActuatorEntity.class);
        actuators.put(actuator.getIdActuator(), actuator);
        routingContext.response().setStatusCode(201).putHeader("content-type", "application/json; charset=utf-8")
                .end(gson.toJson(actuator));
    }

    private void deleteActuator(RoutingContext routingContext) {
        int id = Integer.parseInt(routingContext.request().getParam("idActuator"));
        if (actuators.containsKey(id)) {
            ActuatorEntity actuator = actuators.get(id);
            actuators.remove(id);
            routingContext.response().setStatusCode(200).putHeader("content-type", "application/json; charset=utf-8")
                    .end(gson.toJson(actuator));
        } else {
            routingContext.response().setStatusCode(204).putHeader("content-type", "application/json; charset=utf-8")
                    .end();
        }
    }

    private void putActuator(RoutingContext routingContext) {
        int id = Integer.parseInt(routingContext.request().getParam("actuatorid"));
        ActuatorEntity actuator = actuators.get(id);
        final ActuatorEntity element = gson.fromJson(routingContext.getBodyAsString(), ActuatorEntity.class);
        actuator.setIdActuator(element.getIdActuator());
        actuator.setStatus(element.getStatus());
        actuator.setTimestamp(element.getTimestamp());
        actuator.setValue(element.getValue());
        actuator.setIdPlaca(element.getIdPlaca());
        actuators.put(actuator.getIdActuator(), actuator);
        routingContext.response().setStatusCode(201).putHeader("content-type", "application/json; charset=utf-8")
                .end(gson.toJson(element));
    }

    private void getAllWithParamsActuators(RoutingContext routingContext) {
        final Integer idActuator = routingContext.queryParams().contains("idActuator") ? Integer.parseInt(routingContext.queryParam("idActuator").get(0)) : null;
        final Integer status = routingContext.queryParams().contains("status") ? Integer.parseInt(routingContext.queryParam("status").get(0)) : null;
        final Long timestamp = routingContext.queryParams().contains("timestamp") ? Long.parseLong(routingContext.queryParam("timestamp").get(0)) : null;
        final Double value = routingContext.queryParams().contains("value") ? Double.parseDouble(routingContext.queryParam("value").get(0)) : null;
        final Integer idPlaca = routingContext.queryParams().contains("idPlaca") ? Integer.parseInt(routingContext.queryParam("idPlaca").get(0)) : null;

        routingContext.response().putHeader("content-type", "application/json; charset=utf-8").setStatusCode(200)
                .end(gson.toJson(new ActuatorEntityListWrapper(actuators.values().stream().filter(elem -> {
                    boolean res = true;
                    res = res && (idActuator != null ? elem.getIdActuator().equals(idActuator) : true);
                    res = res && (status != null ? elem.getStatus().equals(status) : true);
                    res = res && (timestamp != null ? elem.getTimestamp().equals(timestamp) : true);
                    res = res && (value != null ? elem.getValue().equals(value) : true);
                    res = res && (idPlaca != null ? elem.getIdPlaca().equals(idPlaca) : true);
                    return res;
                }).collect(Collectors.toList()))));
    }

	
	private void getOne(RoutingContext routingContext) {
		int id = 0;
		try {
			id = Integer.parseInt(routingContext.request().getParam("userid"));

			if (users.containsKey(id)) {
				UserEntity ds = users.get(id);
				routingContext.response().putHeader("content-type", "application/json; charset=utf-8")
						.setStatusCode(200).end(ds != null ? gson.toJson(ds) : "");
			} else {
				routingContext.response().putHeader("content-type", "application/json; charset=utf-8")
						.setStatusCode(204).end();
			}
		} catch (Exception e) {
			routingContext.response().putHeader("content-type", "application/json; charset=utf-8").setStatusCode(204)
					.end();
		}
	}

	private void addOne(RoutingContext routingContext) {
		final UserEntity user = gson.fromJson(routingContext.getBodyAsString(), UserEntity.class);
		users.put(user.getIdusers(), user);
		routingContext.response().setStatusCode(201).putHeader("content-type", "application/json; charset=utf-8")
				.end(gson.toJson(user));
	}

	private void deleteOne(RoutingContext routingContext) {
		int id = Integer.parseInt(routingContext.request().getParam("userid"));
		if (users.containsKey(id)) {
			UserEntity user = users.get(id);
			users.remove(id);
			routingContext.response().setStatusCode(200).putHeader("content-type", "application/json; charset=utf-8")
					.end(gson.toJson(user));
		} else {
			routingContext.response().setStatusCode(204).putHeader("content-type", "application/json; charset=utf-8")
					.end();
		}
	}

	private void putOne(RoutingContext routingContext) {
		int id = Integer.parseInt(routingContext.request().getParam("userid"));
		UserEntity ds = users.get(id);
		final UserEntity element = gson.fromJson(routingContext.getBodyAsString(), UserEntity.class);
		ds.setName(element.getName());
		ds.setSurname(element.getSurname());
		ds.setBirthdate(element.getBirthdate());
		ds.setPassword(element.getPassword());
		ds.setUsername(element.getUsername());
		users.put(ds.getIdusers(), ds);
		routingContext.response().setStatusCode(201).putHeader("content-type", "application/json; charset=utf-8")
				.end(gson.toJson(element));
	}


	    private void createSomeData(int number) {
	        Random rnd = new Random();
	        // Genera 'number' de usuarios sintéticos y los agrega al mapa de usuarios
	        IntStream.range(0, number).forEach(elem -> {
	            int id = rnd.nextInt();
	            users.put(id, new UserEntity(id, "Nombre_" + id, "Apellido_" + id,
	                    new Date(Calendar.getInstance().getTimeInMillis() + id), "Username_" + id, "Password_" + id));
	        });
	        // Genera 'number' de placas sintéticas y las agrega al mapa de placas
	        IntStream.range(0, number).forEach(elem -> {
	            int idPlaca = rnd.nextInt();
	            int idSensor = rnd.nextInt();
	            int idActuator = rnd.nextInt();
	            placas.put(idPlaca, new PlacaEntity(idPlaca, idSensor, idActuator));
	        });
	        // Genera 'number' de sensores sintéticos y los agrega al mapa de sensores
	        IntStream.range(0, number).forEach(elem -> {
	            int idSensor = rnd.nextInt(Integer.MAX_VALUE) + 1;
	            int estado = rnd.nextInt(2);
	            sensors.put(idSensor, new SensorEntity(idSensor, estado, Calendar.getInstance().getTimeInMillis() + idSensor, rnd.nextDouble(), rnd.nextInt()));
	        });
	        // Genera 'number' de actuadores sintéticos y los agrega al mapa de actuadores
	        IntStream.range(0, number).forEach(elem -> {
	            int idActuator = rnd.nextInt();
	            actuators.put(idActuator, new ActuatorEntity(idActuator, rnd.nextInt(), Calendar.getInstance().getTimeInMillis() + idActuator, rnd.nextDouble(), rnd.nextInt()));
	        });
	    }



}
