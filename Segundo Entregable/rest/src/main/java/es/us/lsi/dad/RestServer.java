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
		router.route("/api/sensors*").handler(BodyHandler.create());
		router.route("/api/actuators*").handler(BodyHandler.create());
//		
//		router.get("/api/sensors").handler(this::getAllWithParamsSensors);
		router.get("/api/sensors/sensor/all").handler(this::getAllSensors);
//		router.get("/api/sensors/:idsensor").handler(this::getOneSensor);
		router.post("/api/sensors").handler(this::addSensor);
//		router.delete("/api/sensors/:idsensor").handler(this::deleteSensor);
//		router.put("/api/sensors/:idsensor").handler(this::putSensor);

//		router.get("/api/actuators").handler(this::getAllWithParamsActuators);
		router.get("/api/actuators/actuator/all").handler(this::getAllActuators);
//		router.get("/api/actuators/:idactuator").handler(this::getOneActuator);
		router.post("/api/actuators").handler(this::addActuator);
//		router.delete("/api/actuators/:idactuator").handler(this::deleteActuator);
//		router.put("/api/actuators/:idactuator").handler(this::putActuator);
	}

	@Override
	public void stop(Promise<Void> stopPromise) throws Exception {
		try {
			stopPromise.complete();
		} catch (Exception e) {
			stopPromise.fail(e);
		}
		super.stop(stopPromise);
	}

	
	//empieza la parte sensores
	
	private void getAllSensors(RoutingContext routingContext) {
	    routingContext.response().putHeader("content-type", "application/json; charset=utf-8").setStatusCode(200)
	            .end(gson.toJson(new SensorEntityListWrapper(sensors.values())));
	}

	private void addSensor(RoutingContext routingContext) {
	    final SensorEntity sensor = gson.fromJson(routingContext.getBodyAsString(), SensorEntity.class);
	    sensors.put(sensor.getIdSensor(), sensor);
	    routingContext.response().setStatusCode(201).putHeader("content-type", "application/json; charset=utf-8")
	            .end(gson.toJson(sensor));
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
	    sensor.setIdGroup(element.getIdGroup());
	    sensor.setNPlaca(element.getIdPlaca());
	    sensors.put(sensor.getIdSensor(), sensor);
	    routingContext.response().setStatusCode(201).putHeader("content-type", "application/json; charset=utf-8")
	            .end(gson.toJson(element));
	}

	
	//termina parte sensores y empieza actuators
	

    private void getAllActuators(RoutingContext routingContext) {
        routingContext.response().putHeader("content-type", "application/json; charset=utf-8").setStatusCode(200)
                .end(gson.toJson(new ActuatorEntityListWrapper(actuators.values())));
    }
    
    private void getOneActuator(RoutingContext routingContext) {
        int id = 0;
        try {
            id = Integer.parseInt(routingContext.request().getParam("id"));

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
    private void getActuatorByidPlaca(RoutingContext routingContext) {
        int id = 0;
        try {
            id = Integer.parseInt(routingContext.request().getParam("nPlaca"));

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
        actuators.put(actuator.getId(), actuator);
        routingContext.response().setStatusCode(201).putHeader("content-type", "application/json; charset=utf-8")
                .end(gson.toJson(actuator));
    }

    private void deleteActuator(RoutingContext routingContext) {
        int id = Integer.parseInt(routingContext.request().getParam("id"));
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
        actuator.setId(element.getId());
        actuator.setStatus(element.getStatus());
        actuator.setTimestamp(element.getTimestamp());
        actuator.setValue(element.getValue());
        actuator.setGroupId(element.getGroupId());
        actuator.setNPlaca(element.getNPlaca());// Actualiza el idGroup
        actuators.put(actuator.getId(), actuator);
        routingContext.response().setStatusCode(201).putHeader("content-type", "application/json; charset=utf-8")
                .end(gson.toJson(element));
    }




	    private void createSomeData(int number) {
	        Random rnd = new Random();

	        // Genera 'number' de sensores sintéticos y los agrega al mapa de sensores
	        IntStream.range(0, number).forEach(elem -> {
	            int idSensor = rnd.nextInt(Integer.MAX_VALUE) + 1;
	            int estado = rnd.nextInt(2);
	            sensors.put(idSensor, new SensorEntity(idSensor, estado, Calendar.getInstance().getTimeInMillis() + idSensor, 1., 1, 1));
	        });
	    }



}
