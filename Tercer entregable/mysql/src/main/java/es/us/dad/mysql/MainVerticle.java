package es.us.dad.mysql;
import io.vertx.core.AbstractVerticle;
import io.vertx.core.Future;
import io.vertx.core.Promise;
import io.vertx.core.json.JsonArray;
import io.vertx.core.json.JsonObject;
import io.vertx.mysqlclient.MySQLConnectOptions;
import io.vertx.mysqlclient.MySQLPool;
import io.vertx.sqlclient.PoolOptions;
import io.vertx.sqlclient.Row;
import io.vertx.sqlclient.RowSet;
import io.vertx.sqlclient.Tuple;

public class MainVerticle extends AbstractVerticle {

	MySQLPool mySqlClient;

	@Override
	public void start(Promise<Void> startFuture) {
		MySQLConnectOptions connectOptions = new MySQLConnectOptions().setPort(3306).setHost("localhost")
				.setDatabase("daddb").setUser("root").setPassword("1234");

		PoolOptions poolOptions = new PoolOptions().setMaxSize(5);

		mySqlClient = MySQLPool.pool(vertx, connectOptions, poolOptions);
		//Para las placas
		
		//insertPlacas(poner parametros)
		//getAllPlacas();
		//getAllWithConnection();
		
		//Para sensor 1
		
		//getAllSensor1();
		//getSensor1ById(2);
		//insertSensor1(2, 1, (long)9291, 1.0, 1);
		//updateSensor1(2, "timestamp", 78910, 1);
		//Para sensor2
		//insertSensor2(poner los parametros)
		//getAllSensor2();
		//getSensor2ById(id);
		
		//Para led
		
		//updateLed(idled, colunma a modificar, timestamp, value(double), idPlaca);
		//insertLed(parametros aqui);
		//getAllLeds();
		//getLedById(id);
		
		//Para el semaforo
		//updateSemaforo(idsemaforo, colunma a modificar, timestamp, value(double), idPlaca);
		//insertSemaforo(parametros)
		//getAllSemaforos();
		//getSemaforoById(id);
		
		//Para el servo
		
		//updateServo(idservo, colunma a modificar, timestamp, value(double), idPlaca);
		//insertServo(2, 1, (long)9291, 1.0, 1);
		//getAllServo();
		//getServoById(id);

	}
	
	//CODIGO PARA SENSOR1
	
	private void updateSensor1(Integer id, String columnName, Object newValue, Integer idPlaca) {
	    mySqlClient.getConnection(connection -> {
	        if (connection.succeeded()) {
	            String sql = "UPDATE daddb.sensor1 SET " + columnName + " = ? WHERE id = ? AND idPlaca = ?";
	            connection.result().preparedQuery(sql, Tuple.of(newValue, id, idPlaca), updateRes -> {
	                if (updateRes.succeeded()) {
	                    int numRowsUpdated = updateRes.result().rowCount();
	                    if (numRowsUpdated > 0) {
	                        System.out.println("Se ha actualizado el valor correctamente");
	                    } else {
	                        System.out.println("No se encontró ningún registro para actualizar");
	                    }
	                } else {
	                    System.out.println("Error al actualizar el valor: " + updateRes.cause().getLocalizedMessage());
	                }
	                connection.result().close();
	            });
	        } else {
	            System.out.println("Error al conectar la base de datos: " + connection.cause().getLocalizedMessage());
	        }
	    });
	}

	private void insertSensor1(Integer id, Integer status, Long timestamp, Double value, Integer idPlaca) {
	    mySqlClient.getConnection(connection -> {
	        if (connection.succeeded()) {
	            connection.result().preparedQuery("INSERT INTO daddb.sensor1 (id, status, timestamp, value, idPlaca) VALUES (?, ?, ?, ?, ?)",
	                    Tuple.of(id, status, timestamp, value, idPlaca), res -> {
	                        if (res.succeeded()) {
	                            System.out.println("Se ha creado la tabla correctamente");
	                        } else {
	                            System.out.println("Error al crear la tabla: " + res.cause().getLocalizedMessage());
	                        }
	                        connection.result().close();
	                    });
	        } else {
	            System.out.println("Error al conectar la base de datos: " + connection.cause().getLocalizedMessage());
	        }
	    });
	}

	
	private void getAllSensor1() {
	    mySqlClient.query("SELECT * FROM daddb.sensor1;", res -> {
	        if (res.succeeded()) {
	            // Obtener el conjunto de resultados
	            RowSet<Row> resultSet = res.result();
	            System.out.println(resultSet.size());
	            JsonArray result = new JsonArray();
	            for (Row elem : resultSet) {
	                result.add(JsonObject.mapFrom(new Sensor1(elem.getInteger("id"), elem.getInteger("status"),
	                        elem.getLong("timestamp"), elem.getDouble("value"), elem.getInteger("idPlaca"))));
	            }
	            System.out.println(result.toString());
	        } else {
	            System.out.println("Error: " + res.cause().getLocalizedMessage());
	        }
	    });
	}

	private void getSensor1ById(Integer id) {
	    mySqlClient.getConnection(connection -> {
	        if (connection.succeeded()) {
	            connection.result().preparedQuery("SELECT * FROM daddb.sensor1 WHERE id = ?",
	                    Tuple.of(id), res -> {
	                        if (res.succeeded()) {
	                            // Get the result set
	                            RowSet<Row> resultSet = res.result();
	                            System.out.println(resultSet.size());
	                            JsonArray result = new JsonArray();
	                            for (Row elem : resultSet) {
	                                result.add(JsonObject.mapFrom(new Sensor1(elem.getInteger("id"), elem.getInteger("status"),
	                                        elem.getLong("timestamp"), elem.getDouble("value"), elem.getInteger("idPlaca"))));
	                            }
	                            System.out.println(result.toString());
	                        } else {
	                            System.out.println("Error: " + res.cause().getLocalizedMessage());
	                        }
	                        connection.result().close();
	                    });
	        } else {
	            System.out.println(connection.cause().toString());
	        }
	    });
	}
//CODIGO PARA SENSOR2
	
	private void updateSensor2(Integer id, String columnName, Object newValue, Integer idPlaca) {
	    mySqlClient.getConnection(connection -> {
	        if (connection.succeeded()) {
	            String sql = "UPDATE daddb.sensor2 SET " + columnName + " = ? WHERE id = ? AND idPlaca = ?";
	            connection.result().preparedQuery(sql, Tuple.of(newValue, id, idPlaca), updateRes -> {
	                if (updateRes.succeeded()) {
	                    int numRowsUpdated = updateRes.result().rowCount();
	                    if (numRowsUpdated > 0) {
	                        System.out.println("Se ha actualizado el valor correctamente");
	                    } else {
	                        System.out.println("No se encontró ningún registro para actualizar");
	                    }
	                } else {
	                    System.out.println("Error al actualizar el valor: " + updateRes.cause().getLocalizedMessage());
	                }
	                connection.result().close();
	            });
	        } else {
	            System.out.println("Error al conectar la base de datos: " + connection.cause().getLocalizedMessage());
	        }
	    });
	}
	
	private void insertSensor2(Integer id, Integer status, Long timestamp, Double value, Integer idPlaca) {
	    mySqlClient.getConnection(connection -> {
	        if (connection.succeeded()) {
	            connection.result().preparedQuery("INSERT INTO daddb.sensor2 (id, status, timestamp, value, idPlaca) VALUES (?, ?, ?, ?, ?)",
	                    Tuple.of(id, status, timestamp, value, idPlaca), res -> {
	                        if (res.succeeded()) {
	                            System.out.println("Insert successful");
	                        } else {
	                            System.out.println("Error inserting data into sensor2: " + res.cause().getLocalizedMessage());
	                        }
	                        connection.result().close();
	                    });
	        } else {
	            System.out.println("Error connecting to database: " + connection.cause().getLocalizedMessage());
	        }
	    });
	}

	
	private void getAllSensor2() {
	    mySqlClient.query("SELECT * FROM daddb.sensor2;", res -> {
	        if (res.succeeded()) {
	            // Obtener el conjunto de resultados
	            RowSet<Row> resultSet = res.result();
	            System.out.println(resultSet.size());
	            JsonArray result = new JsonArray();
	            for (Row elem : resultSet) {
	                result.add(JsonObject.mapFrom(new Sensor2(elem.getInteger("id"), elem.getInteger("status"),
	                        elem.getLong("timestamp"), elem.getDouble("value"), elem.getInteger("idPlaca"))));
	            }
	            System.out.println(result.toString());
	        } else {
	            System.out.println("Error: " + res.cause().getLocalizedMessage());
	        }
	    });
	}

	private void getSensor2ById(Integer id) {
	    mySqlClient.getConnection(connection -> {
	        if (connection.succeeded()) {
	            connection.result().preparedQuery("SELECT * FROM daddb.sensor2 WHERE id = ?",
	                    Tuple.of(id), res -> {
	                        if (res.succeeded()) {
	                            // Get the result set
	                            RowSet<Row> resultSet = res.result();
	                            System.out.println(resultSet.size());
	                            JsonArray result = new JsonArray();
	                            for (Row elem : resultSet) {
	                                result.add(JsonObject.mapFrom(new Sensor2(elem.getInteger("id"), elem.getInteger("status"),
	                                        elem.getLong("timestamp"), elem.getDouble("value"), elem.getInteger("idPlaca"))));
	                            }
	                            System.out.println(result.toString());
	                        } else {
	                            System.out.println("Error: " + res.cause().getLocalizedMessage());
	                        }
	                        connection.result().close();
	                    });
	        } else {
	            System.out.println(connection.cause().toString());
	        }
	    });
	}
//CODIGO PARA SERVO
	
	private void updateServo(Integer id, String columnName, Object newValue, Integer idPlaca) {
	    mySqlClient.getConnection(connection -> {
	        if (connection.succeeded()) {
	            String sql = "UPDATE daddb.servo SET " + columnName + " = ? WHERE id = ? AND idPlaca = ?";
	            connection.result().preparedQuery(sql, Tuple.of(newValue, id, idPlaca), updateRes -> {
	                if (updateRes.succeeded()) {
	                    int numRowsUpdated = updateRes.result().rowCount();
	                    if (numRowsUpdated > 0) {
	                        System.out.println("Se ha actualizado el valor correctamente");
	                    } else {
	                        System.out.println("No se encontró ningún registro para actualizar");
	                    }
	                } else {
	                    System.out.println("Error al actualizar el valor: " + updateRes.cause().getLocalizedMessage());
	                }
	                connection.result().close();
	            });
	        } else {
	            System.out.println("Error al conectar la base de datos: " + connection.cause().getLocalizedMessage());
	        }
	    });
	}
	
	private void insertServo(Integer id, Integer status, Long timestamp, Double value, Integer idPlaca) {
	    mySqlClient.getConnection(connection -> {
	        if (connection.succeeded()) {
	            connection.result().preparedQuery("INSERT INTO daddb.servo (id, status, timestamp, value, idPlaca) VALUES (?, ?, ?, ?, ?)",
	                    Tuple.of(id, status, timestamp, value, idPlaca), res -> {
	                        if (res.succeeded()) {
	                            System.out.println("Insert successful");
	                        } else {
	                            System.out.println("Error inserting data into servo: " + res.cause().getLocalizedMessage());
	                        }
	                        connection.result().close();
	                    });
	        } else {
	            System.out.println("Error connecting to database: " + connection.cause().getLocalizedMessage());
	        }
	    });
	}

	
	private void getAllServo() {
	    mySqlClient.query("SELECT * FROM daddb.servo;", res -> {
	        if (res.succeeded()) {
	            // Obtener el conjunto de resultados
	            RowSet<Row> resultSet = res.result();
	            System.out.println(resultSet.size());
	            JsonArray result = new JsonArray();
	            for (Row elem : resultSet) {
	                result.add(JsonObject.mapFrom(new ServoEntity(elem.getInteger("id"), elem.getInteger("status"),
	                        elem.getLong("timestamp"), elem.getDouble("value"), elem.getInteger("idPlaca"))));
	            }
	            System.out.println(result.toString());
	        } else {
	            System.out.println("Error: " + res.cause().getLocalizedMessage());
	        }
	    });
	}

	private void getServoById(Integer id) {
	    mySqlClient.getConnection(connection -> {
	        if (connection.succeeded()) {
	            connection.result().preparedQuery("SELECT * FROM daddb.servo WHERE id = ?",
	                    Tuple.of(id), res -> {
	                        if (res.succeeded()) {
	                            // Get the result set
	                            RowSet<Row> resultSet = res.result();
	                            System.out.println(resultSet.size());
	                            JsonArray result = new JsonArray();
	                            for (Row elem : resultSet) {
	                                result.add(JsonObject.mapFrom(new ServoEntity(elem.getInteger("id"), elem.getInteger("status"),
	                                        elem.getLong("timestamp"), elem.getDouble("value"), elem.getInteger("idPlaca"))));
	                            }
	                            System.out.println(result.toString());
	                        } else {
	                            System.out.println("Error: " + res.cause().getLocalizedMessage());
	                        }
	                        connection.result().close();
	                    });
	        } else {
	            System.out.println(connection.cause().toString());
	        }
	    });
	}
//CODIGO PARA LED
	private void updateLed(Integer id, String columnName, Object newValue, Integer idPlaca) {
	    mySqlClient.getConnection(connection -> {
	        if (connection.succeeded()) {
	            String sql = "UPDATE daddb.led SET " + columnName + " = ? WHERE id = ? AND idPlaca = ?";
	            connection.result().preparedQuery(sql, Tuple.of(newValue, id, idPlaca), updateRes -> {
	                if (updateRes.succeeded()) {
	                    int numRowsUpdated = updateRes.result().rowCount();
	                    if (numRowsUpdated > 0) {
	                        System.out.println("Se ha actualizado el valor correctamente");
	                    } else {
	                        System.out.println("No se encontró ningún registro para actualizar");
	                    }
	                } else {
	                    System.out.println("Error al actualizar el valor: " + updateRes.cause().getLocalizedMessage());
	                }
	                connection.result().close();
	            });
	        } else {
	            System.out.println("Error al conectar la base de datos: " + connection.cause().getLocalizedMessage());
	        }
	    });
	}

	
	private void insertLed(Integer id, Integer status, Long timestamp, Double value, Integer idPlaca) {
	    mySqlClient.getConnection(connection -> {
	        if (connection.succeeded()) {
	            connection.result().preparedQuery("INSERT INTO daddb.led (id, status, timestamp, value, idPlaca) VALUES (?, ?, ?, ?, ?)",
	                    Tuple.of(id, status, timestamp, value, idPlaca), res -> {
	                        if (res.succeeded()) {
	                            System.out.println("Insert successful");
	                        } else {
	                            System.out.println("Error inserting data into led: " + res.cause().getLocalizedMessage());
	                        }
	                        connection.result().close();
	                    });
	        } else {
	            System.out.println("Error connecting to database: " + connection.cause().getLocalizedMessage());
	        }
	    });
	}

	private void getAllLeds() {
	    mySqlClient.query("SELECT * FROM daddb.led;", res -> {
	        if (res.succeeded()) {
	            // Obtener el conjunto de resultados
	            RowSet<Row> resultSet = res.result();
	            System.out.println(resultSet.size());
	            JsonArray result = new JsonArray();
	            for (Row elem : resultSet) {
	                result.add(JsonObject.mapFrom(new LedEntity(elem.getInteger("id"), elem.getInteger("status"),
	                        elem.getLong("timestamp"), elem.getDouble("value"), elem.getInteger("idPlaca"))));
	            }
	            System.out.println(result.toString());
	        } else {
	            System.out.println("Error: " + res.cause().getLocalizedMessage());
	        }
	    });
	}

	private void getLedById(Integer id) {
	    mySqlClient.getConnection(connection -> {
	        if (connection.succeeded()) {
	            connection.result().preparedQuery("SELECT * FROM daddb.led WHERE id = ?",
	                    Tuple.of(id), res -> {
	                        if (res.succeeded()) {
	                            // Get the result set
	                            RowSet<Row> resultSet = res.result();
	                            System.out.println(resultSet.size());
	                            JsonArray result = new JsonArray();
	                            for (Row elem : resultSet) {
	                                result.add(JsonObject.mapFrom(new LedEntity(elem.getInteger("id"), elem.getInteger("status"),
	                                        elem.getLong("timestamp"), elem.getDouble("value"), elem.getInteger("idPlaca"))));
	                            }
	                            System.out.println(result.toString());
	                        } else {
	                            System.out.println("Error: " + res.cause().getLocalizedMessage());
	                        }
	                        connection.result().close();
	                    });
	        } else {
	            System.out.println(connection.cause().toString());
	        }
	    });
	}
//CODIGO PARA SEMAFOROS
	
	private void updateSemaforo(Integer id, String columnName, Object newValue, Integer idPlaca) {
	    mySqlClient.getConnection(connection -> {
	        if (connection.succeeded()) {
	            String sql = "UPDATE daddb.semaforo SET " + columnName + " = ? WHERE id = ? AND idPlaca = ?";
	            connection.result().preparedQuery(sql, Tuple.of(newValue, id, idPlaca), updateRes -> {
	                if (updateRes.succeeded()) {
	                    int numRowsUpdated = updateRes.result().rowCount();
	                    if (numRowsUpdated > 0) {
	                        System.out.println("Se ha actualizado el valor correctamente");
	                    } else {
	                        System.out.println("No se encontró ningún registro para actualizar");
	                    }
	                } else {
	                    System.out.println("Error al actualizar el valor: " + updateRes.cause().getLocalizedMessage());
	                }
	                connection.result().close();
	            });
	        } else {
	            System.out.println("Error al conectar la base de datos: " + connection.cause().getLocalizedMessage());
	        }
	    });
	}

	
	private void insertSemaforo(Integer id, Integer status, Long timestamp, Double value, Integer idPlaca) {
	    mySqlClient.getConnection(connection -> {
	        if (connection.succeeded()) {
	            connection.result().preparedQuery("INSERT INTO daddb.semaforo (id, status, timestamp, value, idPlaca) VALUES (?, ?, ?, ?, ?)",
	                    Tuple.of(id, status, timestamp, value, idPlaca), res -> {
	                        if (res.succeeded()) {
	                            System.out.println("Insert successful");
	                        } else {
	                            System.out.println("Error inserting data into semaforo: " + res.cause().getLocalizedMessage());
	                        }
	                        connection.result().close();
	                    });
	        } else {
	            System.out.println("Error connecting to database: " + connection.cause().getLocalizedMessage());
	        }
	    });
	}

	
	private void getAllSemaforos() {
	    mySqlClient.query("SELECT * FROM daddb.semaforo;", res -> {
	        if (res.succeeded()) {
	            // Obtener el conjunto de resultados
	            RowSet<Row> resultSet = res.result();
	            System.out.println(resultSet.size());
	            JsonArray result = new JsonArray();
	            for (Row elem : resultSet) {
	                result.add(JsonObject.mapFrom(new SemaforoEntity(elem.getInteger("id"), elem.getInteger("status"),
	                        elem.getLong("timestamp"), elem.getDouble("value"), elem.getInteger("idPlaca"))));
	            }
	            System.out.println(result.toString());
	        } else {
	            System.out.println("Error: " + res.cause().getLocalizedMessage());
	        }
	    });
	}

	private void getSemaforoById(Integer id) {
	    mySqlClient.getConnection(connection -> {
	        if (connection.succeeded()) {
	            connection.result().preparedQuery("SELECT * FROM daddb.semaforo WHERE id = ?",
	                    Tuple.of(id), res -> {
	                        if (res.succeeded()) {
	                            // Get the result set
	                            RowSet<Row> resultSet = res.result();
	                            System.out.println(resultSet.size());
	                            JsonArray result = new JsonArray();
	                            for (Row elem : resultSet) {
	                                result.add(JsonObject.mapFrom(new SemaforoEntity(elem.getInteger("id"), elem.getInteger("status"),
	                                        elem.getLong("timestamp"), elem.getDouble("value"), elem.getInteger("idPlaca"))));
	                            }
	                            System.out.println(result.toString());
	                        } else {
	                            System.out.println("Error: " + res.cause().getLocalizedMessage());
	                        }
	                        connection.result().close();
	                    });
	        } else {
	            System.out.println(connection.cause().toString());
	        }
	    });
	}
//CODIGO PARA PLACAS
	
	private void insertPlaca(Integer id, Integer idSensor1, Integer idSensor2, Integer idServo, Integer idLed, Integer idSemaforo) {
	    mySqlClient.getConnection(connection -> {
	        if (connection.succeeded()) {
	            connection.result().preparedQuery("INSERT INTO daddb.placas (id, idSensor1, idSensor2, idServo, idLed, idSemaforo) VALUES (?, ?, ?, ?, ?, ?)",
	                    Tuple.of(id, idSensor1, idSensor2, idServo, idLed, idSemaforo), res -> {
	                        if (res.succeeded()) {
	                            System.out.println("Insert successful");
	                        } else {
	                            System.out.println("Error inserting data into placas: " + res.cause().getLocalizedMessage());
	                        }
	                        connection.result().close();
	                    });
	        } else {
	            System.out.println("Error connecting to database: " + connection.cause().getLocalizedMessage());
	        }
	    });
	}


	
	private void getAllPlacas() {
	    mySqlClient.query("SELECT * FROM daddb.placas;", res -> {
	        if (res.succeeded()) {
	            // Get the result set
	            RowSet<Row> resultSet = res.result();
	            System.out.println(resultSet.size());
	            JsonArray result = new JsonArray();
	            for (Row elem : resultSet) {
	                result.add(JsonObject.mapFrom(new PlacaEntity(
	                        elem.getInteger("idPlaca"),
	                        elem.getInteger("idSensor1"),
	                        elem.getInteger("idSensor2"),
	                        elem.getInteger("idServo"),
	                        elem.getInteger("idLed"),
	                        elem.getInteger("idSemaforo")
	                )));
	            }
	            System.out.println(result.toString());
	        } else {
	            System.out.println("Error: " + res.cause().getLocalizedMessage());
	        }
	    });
	}


	private void getPlacaById(Integer id) {
	    mySqlClient.getConnection(connection -> {
	        if (connection.succeeded()) {
	            connection.result().preparedQuery("SELECT * FROM daddb.placas WHERE idPlaca = ?",
	                    Tuple.of(id), res -> {
	                        if (res.succeeded()) {
	                            // Get the result set
	                            RowSet<Row> resultSet = res.result();
	                            System.out.println(resultSet.size());
	                            JsonArray result = new JsonArray();
	                            for (Row elem : resultSet) {
	                                result.add(JsonObject.mapFrom(new PlacaEntity(
	                                        elem.getInteger("idPlaca"),
	                                        elem.getInteger("idSensor1"),
	                                        elem.getInteger("idSensor2"),
	                                        elem.getInteger("idServo"),
	                                        elem.getInteger("idLed"),
	                                        elem.getInteger("idSemaforo")
	                                )));
	                            }
	                            System.out.println(result.toString());
	                        } else {
	                            System.out.println("Error: " + res.cause().getLocalizedMessage());
	                        }
	                        connection.result().close();
	                    });
	        } else {
	            System.out.println(connection.cause().toString());
	        }
	    });
	}

	private void getAllWithConnection() {
	    mySqlClient.getConnection(connection -> {
	        if (connection.succeeded()) {
	            connection.result().query("SELECT * FROM daddb.placas;", res -> {
	                if (res.succeeded()) {
	                    // Get the result set
	                    RowSet<Row> resultSet = res.result();
	                    System.out.println(resultSet.size());
	                    JsonArray result = new JsonArray();
	                    for (Row elem : resultSet) {
	                        result.add(JsonObject.mapFrom(new PlacaEntity(
	                                elem.getInteger("idPlaca"),
	                                elem.getInteger("idSensor1"),
	                                elem.getInteger("idSensor2"),
	                                elem.getInteger("idServo"),
	                                elem.getInteger("idLed"),
	                                elem.getInteger("idSemaforo")
	                        )));
	                    }
	                    System.out.println(result.toString());
	                } else {
	                    System.out.println("Error: " + res.cause().getLocalizedMessage());
	                }
	                connection.result().close();
	            });
	        } else {
	            System.out.println(connection.cause().toString());
	        }
	    });
	}


	@Override
	public void stop(Future<Void> stopFuture) throws Exception {
		super.stop(stopFuture);
	}

}
