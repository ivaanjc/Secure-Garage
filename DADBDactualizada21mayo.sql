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

-- Volcando estructura para tabla daddb.sensor_ultrasonido
CREATE TABLE IF NOT EXISTS `sensor_ultrasonido` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `status` tinyint(1) NOT NULL,
  `timestamp` bigint(20) NOT NULL,
  `value` int(11) NOT NULL,
  `idPlaca` int(11) DEFAULT NULL,
  `groupId` int(11) DEFAULT NULL,
  `nPlaca` int(11) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `idPlaca` (`idPlaca`),
  CONSTRAINT `sensor_ultrasonido_ibfk_1` FOREIGN KEY (`idPlaca`) REFERENCES `placas` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=16 DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- Volcando datos para la tabla daddb.sensor_ultrasonido: ~12 rows (aproximadamente)
DELETE FROM `sensor_ultrasonido`;
INSERT INTO `sensor_ultrasonido` (`id`, `status`, `timestamp`, `value`, `idPlaca`, `groupId`, `nPlaca`) VALUES
	(1, 0, 2549, 19, NULL, 1, 1),
	(2, 0, 2947, 59, NULL, 1, 1),
	(3, 0, 8505, 19, NULL, 1, 1),
	(4, 0, 11070, 5, NULL, 1, 1),
	(5, 1, 13523, 5, NULL, 1, 1),
	(6, 1, 16396, 61, NULL, 1, 1),
	(7, 0, 18958, 19, NULL, 1, 1),
	(8, 0, 21443, 17, NULL, 1, 1),
	(9, 0, 23978, 19, NULL, 1, 1),
	(10, 0, 3598, 5, NULL, 1, 1),
	(11, 1, 6302, 37, NULL, 1, 1),
	(12, 0, 8977, 44, NULL, 1, 1),
	(13, 0, 11823, 57, NULL, 1, 1),
	(14, 0, 14510, 19, NULL, 1, 1),
	(15, 0, 16966, 18, NULL, 1, 1);

-- Volcando estructura para tabla daddb.servo
CREATE TABLE IF NOT EXISTS `servo` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `status` tinyint(1) NOT NULL,
  `timestamp` bigint(20) NOT NULL,
  `value` int(11) NOT NULL,
  `idPlaca` int(11) DEFAULT NULL,
  `groupId` int(11) DEFAULT NULL,
  `nPlaca` int(11) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `idPlaca` (`idPlaca`),
  CONSTRAINT `servo_ibfk_1` FOREIGN KEY (`idPlaca`) REFERENCES `placas` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=18 DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

-- Volcando datos para la tabla daddb.servo: ~14 rows (aproximadamente)
DELETE FROM `servo`;
INSERT INTO `servo` (`id`, `status`, `timestamp`, `value`, `idPlaca`, `groupId`, `nPlaca`) VALUES
	(1, 0, 914, 0, NULL, 1, 1),
	(2, 0, 1835, 0, NULL, 1, 1),
	(3, 0, 1841, 0, NULL, 1, 1),
	(4, 0, 6926, 0, NULL, 1, 1),
	(5, 0, 9911, 0, NULL, 1, 1),
	(6, 1, 12444, 1, NULL, 1, 1),
	(7, 1, 15117, 1, NULL, 1, 1),
	(8, 0, 17778, 0, NULL, 1, 1),
	(9, 0, 20344, 0, NULL, 1, 1),
	(10, 0, 22819, 0, NULL, 1, 1),
	(11, 0, 25564, 0, NULL, 1, 1),
	(12, 0, 2343, 0, NULL, 1, 1),
	(13, 1, 5012, 1, NULL, 1, 1),
	(14, 0, 7889, 0, NULL, 1, 1),
	(15, 0, 10544, 0, NULL, 1, 1),
	(16, 0, 13422, 0, NULL, 1, 1),
	(17, 0, 15866, 0, NULL, 1, 1);

/*!40103 SET TIME_ZONE=IFNULL(@OLD_TIME_ZONE, 'system') */;
/*!40101 SET SQL_MODE=IFNULL(@OLD_SQL_MODE, '') */;
/*!40014 SET FOREIGN_KEY_CHECKS=IFNULL(@OLD_FOREIGN_KEY_CHECKS, 1) */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40111 SET SQL_NOTES=IFNULL(@OLD_SQL_NOTES, 1) */;
