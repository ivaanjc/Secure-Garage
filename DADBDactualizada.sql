-- --------------------------------------------------------
-- Host:                         127.0.0.1
-- Versión del servidor:         11.3.2-MariaDB - mariadb.org binary distribution
-- SO del servidor:              Win64
-- HeidiSQL Versión:             12.6.0.6765
-- --------------------------------------------------------

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET NAMES utf8 */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;


-- Volcando estructura de base de datos para daddb
CREATE DATABASE IF NOT EXISTS `daddb` /*!40100 DEFAULT CHARACTER SET latin1 COLLATE latin1_swedish_ci */;
USE `daddb`;

-- Volcando estructura para tabla daddb.led
CREATE TABLE IF NOT EXISTS `led` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `status` tinyint(1) NOT NULL,
  `timestamp` bigint(20) NOT NULL,
  `value` int(11) NOT NULL,
  `idPlaca` int(11) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `idPlaca` (`idPlaca`),
  CONSTRAINT `led_ibfk_1` FOREIGN KEY (`idPlaca`) REFERENCES `placas` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- Volcando datos para la tabla daddb.led: ~0 rows (aproximadamente)
DELETE FROM `led`;

-- Volcando estructura para tabla daddb.placas
CREATE TABLE IF NOT EXISTS `placas` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `idSensor1` int(11) DEFAULT NULL,
  `idSensor2` int(11) DEFAULT NULL,
  `idServo` int(11) DEFAULT NULL,
  `idLed` int(11) DEFAULT NULL,
  `idSemaforo` int(11) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `idSensor1` (`idSensor1`),
  KEY `idSensor2` (`idSensor2`),
  KEY `idServo` (`idServo`),
  KEY `idLed` (`idLed`),
  KEY `idSemaforo` (`idSemaforo`),
  CONSTRAINT `placas_ibfk_1` FOREIGN KEY (`idSensor1`) REFERENCES `sensor1` (`id`),
  CONSTRAINT `placas_ibfk_2` FOREIGN KEY (`idSensor2`) REFERENCES `sensor2` (`id`),
  CONSTRAINT `placas_ibfk_3` FOREIGN KEY (`idServo`) REFERENCES `servo` (`id`),
  CONSTRAINT `placas_ibfk_4` FOREIGN KEY (`idLed`) REFERENCES `led` (`id`),
  CONSTRAINT `placas_ibfk_5` FOREIGN KEY (`idSemaforo`) REFERENCES `semaforo` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- Volcando datos para la tabla daddb.placas: ~1 rows (aproximadamente)
DELETE FROM `placas`;
INSERT INTO `placas` (`id`, `idSensor1`, `idSensor2`, `idServo`, `idLed`, `idSemaforo`) VALUES
	(1, 1, NULL, NULL, NULL, NULL);

-- Volcando estructura para tabla daddb.semaforo
CREATE TABLE IF NOT EXISTS `semaforo` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `status` tinyint(2) NOT NULL,
  `timestamp` bigint(20) NOT NULL,
  `value` int(11) NOT NULL,
  `idPlaca` int(11) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `idPlaca` (`idPlaca`),
  CONSTRAINT `semaforo_ibfk_1` FOREIGN KEY (`idPlaca`) REFERENCES `placas` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- Volcando datos para la tabla daddb.semaforo: ~0 rows (aproximadamente)
DELETE FROM `semaforo`;

-- Volcando estructura para tabla daddb.sensor1
CREATE TABLE IF NOT EXISTS `sensor1` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `status` tinyint(1) NOT NULL,
  `timestamp` bigint(20) NOT NULL,
  `value` int(11) NOT NULL,
  `idPlaca` int(11) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `idPlaca` (`idPlaca`),
  CONSTRAINT `sensor1_ibfk_1` FOREIGN KEY (`idPlaca`) REFERENCES `placas` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- Volcando datos para la tabla daddb.sensor1: ~2 rows (aproximadamente)
DELETE FROM `sensor1`;
INSERT INTO `sensor1` (`id`, `status`, `timestamp`, `value`, `idPlaca`) VALUES
	(1, 1, 1121313, 1, 1),
	(2, 1, 9291, 1, 1);

-- Volcando estructura para tabla daddb.sensor2
CREATE TABLE IF NOT EXISTS `sensor2` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `status` tinyint(1) NOT NULL,
  `timestamp` bigint(20) NOT NULL,
  `value` int(11) NOT NULL,
  `idPlaca` int(11) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `idPlaca` (`idPlaca`),
  CONSTRAINT `sensor2_ibfk_1` FOREIGN KEY (`idPlaca`) REFERENCES `placas` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- Volcando datos para la tabla daddb.sensor2: ~0 rows (aproximadamente)
DELETE FROM `sensor2`;

-- Volcando estructura para tabla daddb.servo
CREATE TABLE IF NOT EXISTS `servo` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `status` tinyint(1) NOT NULL,
  `timestamp` bigint(20) NOT NULL,
  `value` int(11) NOT NULL,
  `idPlaca` int(11) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `idPlaca` (`idPlaca`),
  CONSTRAINT `servo_ibfk_1` FOREIGN KEY (`idPlaca`) REFERENCES `placas` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- Volcando datos para la tabla daddb.servo: ~0 rows (aproximadamente)
DELETE FROM `servo`;

/*!40103 SET TIME_ZONE=IFNULL(@OLD_TIME_ZONE, 'system') */;
/*!40101 SET SQL_MODE=IFNULL(@OLD_SQL_MODE, '') */;
/*!40014 SET FOREIGN_KEY_CHECKS=IFNULL(@OLD_FOREIGN_KEY_CHECKS, 1) */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40111 SET SQL_NOTES=IFNULL(@OLD_SQL_NOTES, 1) */;
