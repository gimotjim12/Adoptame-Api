-- MySQL dump 10.13  Distrib 8.0.45, for Win64 (x86_64)
--
-- Host: localhost    Database: adoptame
-- ------------------------------------------------------
-- Server version	8.0.45

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `adopcion`
--

DROP TABLE IF EXISTS `adopcion`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `adopcion` (
  `idAdopcion` int NOT NULL AUTO_INCREMENT,
  `idSolicitud` int NOT NULL,
  `idMascota` int NOT NULL,
  `idUsuarioAdoptante` int NOT NULL,
  `fechaAdopcion` datetime DEFAULT CURRENT_TIMESTAMP,
  `observaciones` text,
  PRIMARY KEY (`idAdopcion`),
  KEY `fk_adopcion_solicitud` (`idSolicitud`),
  KEY `fk_adopcion_mascota` (`idMascota`),
  KEY `fk_adopcion_usuario` (`idUsuarioAdoptante`),
  CONSTRAINT `fk_adopcion_mascota` FOREIGN KEY (`idMascota`) REFERENCES `mascota` (`idMascota`),
  CONSTRAINT `fk_adopcion_solicitud` FOREIGN KEY (`idSolicitud`) REFERENCES `solicitudadopcion` (`idSolicitud`),
  CONSTRAINT `fk_adopcion_usuario` FOREIGN KEY (`idUsuarioAdoptante`) REFERENCES `usuario` (`idUsuario`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `adopcion`
--

LOCK TABLES `adopcion` WRITE;
/*!40000 ALTER TABLE `adopcion` DISABLE KEYS */;
INSERT INTO `adopcion` VALUES (1,1,1,1,'2026-05-19 11:09:27','Adopción realizada correctamente.');
/*!40000 ALTER TABLE `adopcion` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `cattipomascota`
--

DROP TABLE IF EXISTS `cattipomascota`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `cattipomascota` (
  `idTipoMascota` int NOT NULL AUTO_INCREMENT,
  `descripcion` varchar(50) NOT NULL,
  `activo` tinyint DEFAULT '1',
  PRIMARY KEY (`idTipoMascota`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `cattipomascota`
--

LOCK TABLES `cattipomascota` WRITE;
/*!40000 ALTER TABLE `cattipomascota` DISABLE KEYS */;
INSERT INTO `cattipomascota` VALUES (1,'PERRITO',1),(2,'GATITO',1),(7,'Perro',1),(8,'Gato',1),(9,'Hamster',1),(10,'Loro',1);
/*!40000 ALTER TABLE `cattipomascota` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `imagenmascota`
--

DROP TABLE IF EXISTS `imagenmascota`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `imagenmascota` (
  `idImagen` int NOT NULL AUTO_INCREMENT,
  `idMascota` int NOT NULL,
  `urlImagen` varchar(255) NOT NULL,
  `imagenPrincipal` tinyint DEFAULT '0',
  `fechaSubida` datetime DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`idImagen`),
  KEY `fk_imagen_mascota` (`idMascota`),
  CONSTRAINT `fk_imagen_mascota` FOREIGN KEY (`idMascota`) REFERENCES `mascota` (`idMascota`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `imagenmascota`
--

LOCK TABLES `imagenmascota` WRITE;
/*!40000 ALTER TABLE `imagenmascota` DISABLE KEYS */;
INSERT INTO `imagenmascota` VALUES (5,34,'uploads/Foto-1779988942993.jpg',1,'2026-05-28 11:22:23'),(6,34,'uploads/Foto-1779988943097.jpg',0,'2026-05-28 11:22:23'),(7,34,'uploads/Foto-1779988943192.jpg',0,'2026-05-28 11:22:23'),(8,35,'uploads/Foto-1779989898169.jpg',1,'2026-05-28 11:38:18'),(9,35,'uploads/Foto-1779989898269.jpg',0,'2026-05-28 11:38:18');
/*!40000 ALTER TABLE `imagenmascota` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `mascota`
--

DROP TABLE IF EXISTS `mascota`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `mascota` (
  `idMascota` int NOT NULL AUTO_INCREMENT,
  `idUsuarioDonador` int NOT NULL,
  `idTipoMascota` int NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `raza` varchar(100) DEFAULT NULL,
  `sexo` enum('MACHO','HEMBRA') NOT NULL,
  `edadAproximada` varchar(50) DEFAULT NULL,
  `descripcion` text,
  `estadoAdopcion` enum('DISPONIBLE','ADOPTADA','EN_PROCESO') DEFAULT 'DISPONIBLE',
  `activo` tinyint DEFAULT '1',
  `fechaPublicacion` datetime DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`idMascota`),
  KEY `fk_mascota_usuario` (`idUsuarioDonador`),
  KEY `fk_mascota_tipo` (`idTipoMascota`),
  CONSTRAINT `fk_mascota_tipo` FOREIGN KEY (`idTipoMascota`) REFERENCES `cattipomascota` (`idTipoMascota`),
  CONSTRAINT `fk_mascota_usuario` FOREIGN KEY (`idUsuarioDonador`) REFERENCES `usuario` (`idUsuario`)
) ENGINE=InnoDB AUTO_INCREMENT=36 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `mascota`
--

LOCK TABLES `mascota` WRITE;
/*!40000 ALTER TABLE `mascota` DISABLE KEYS */;
INSERT INTO `mascota` VALUES (1,1,1,'Max','Labrador','MACHO','2 años','Perrito muy amigable y juguetón.','DISPONIBLE',1,'2026-05-19 11:09:27'),(2,1,2,'Michi','Siames','HEMBRA','1 año','Gatita tranquila y cariñosa.','DISPONIBLE',1,'2026-05-19 11:09:27'),(24,19,2,'Mishi','Siamés','HEMBRA','2 años','Gatita tranquila y cariñosa.','DISPONIBLE',1,'2026-05-28 09:30:12'),(25,19,2,'Luna','Persa','HEMBRA','1 año','Le gusta dormir al sol.','DISPONIBLE',1,'2026-05-28 09:30:12'),(26,19,2,'Simba','Maine Coon','MACHO','3 años','Juguetón con niños.','EN_PROCESO',1,'2026-05-28 09:30:12'),(27,19,2,'Milo','Mestizo','MACHO','6 meses','Recién rescatado, muy sociable.','DISPONIBLE',1,'2026-05-28 09:30:12'),(28,20,2,'Nala','Angora','HEMBRA','4 años','Ideal para departamento.','ADOPTADA',1,'2026-05-28 09:30:12'),(29,19,7,'Max','Labrador','MACHO','5 años','Perro activo, necesita patio.','DISPONIBLE',1,'2026-05-28 09:30:12'),(30,20,7,'Rocky','Mestizo','MACHO','2 años','Muy obediente.','DISPONIBLE',1,'2026-05-28 09:30:12'),(31,21,9,'Pelusa','Dorado','HEMBRA','8 meses','Hamster pequeño y curioso.','DISPONIBLE',1,'2026-05-28 09:30:12'),(32,20,10,'Kiwi','Amazonas','MACHO','10 años','Loro que imita sonidos.','DISPONIBLE',1,'2026-05-28 09:30:12'),(33,22,8,'jerry','electrico','MACHO',NULL,NULL,'DISPONIBLE',1,'2026-05-28 11:05:53'),(34,18,8,'Tomy','Normal','HEMBRA',NULL,NULL,'DISPONIBLE',1,'2026-05-28 11:22:22'),(35,18,8,'Solar','fino','MACHO',NULL,NULL,'DISPONIBLE',1,'2026-05-28 11:38:18');
/*!40000 ALTER TABLE `mascota` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `solicitudadopcion`
--

DROP TABLE IF EXISTS `solicitudadopcion`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `solicitudadopcion` (
  `idSolicitud` int NOT NULL AUTO_INCREMENT,
  `idMascota` int NOT NULL,
  `idUsuarioSolicitante` int NOT NULL,
  `mensaje` text,
  `estadoSolicitud` enum('PENDIENTE','APROBADA','RECHAZADA') DEFAULT 'PENDIENTE',
  `fechaSolicitud` datetime DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`idSolicitud`),
  KEY `fk_solicitud_mascota` (`idMascota`),
  KEY `fk_solicitud_usuario` (`idUsuarioSolicitante`),
  CONSTRAINT `fk_solicitud_mascota` FOREIGN KEY (`idMascota`) REFERENCES `mascota` (`idMascota`),
  CONSTRAINT `fk_solicitud_usuario` FOREIGN KEY (`idUsuarioSolicitante`) REFERENCES `usuario` (`idUsuario`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `solicitudadopcion`
--

LOCK TABLES `solicitudadopcion` WRITE;
/*!40000 ALTER TABLE `solicitudadopcion` DISABLE KEYS */;
INSERT INTO `solicitudadopcion` VALUES (1,1,1,'Me interesa adoptar esta mascota.','PENDIENTE','2026-05-19 11:09:27');
/*!40000 ALTER TABLE `solicitudadopcion` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `usuario`
--

DROP TABLE IF EXISTS `usuario`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `usuario` (
  `idUsuario` int NOT NULL AUTO_INCREMENT,
  `nombre` varchar(100) NOT NULL,
  `apellidoPaterno` varchar(100) NOT NULL,
  `apellidoMaterno` varchar(100) DEFAULT NULL,
  `email` varchar(150) NOT NULL,
  `password` varchar(255) NOT NULL,
  `telefono` varchar(20) DEFAULT NULL,
  `activo` tinyint DEFAULT '1',
  `fechaRegistro` datetime DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`idUsuario`),
  UNIQUE KEY `email` (`email`)
) ENGINE=InnoDB AUTO_INCREMENT=23 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `usuario`
--

LOCK TABLES `usuario` WRITE;
/*!40000 ALTER TABLE `usuario` DISABLE KEYS */;
INSERT INTO `usuario` VALUES (1,'Daniela','Gisselle','Jimenez','daniela@gmail.com','123456','2811062265',1,'2026-05-19 11:09:26'),(17,'Daniela','Gisselle','Jimenez','danielaa@gmail.com','123456','2811062265',1,'2026-05-19 12:04:32'),(18,'Daniela Gisselle','Jimenez','Jimenez','dani@gmail.com','dani',NULL,1,'2026-05-28 09:20:06'),(19,'María','García','López','maria@gmail.com','123456','5512345678',1,'2026-05-28 09:24:33'),(20,'Juan','Pérez','Ruiz','juan@gmail.com','123456','5598765432',1,'2026-05-28 09:24:33'),(21,'Ana','Martínez',NULL,'ana@gmail.com','123456',NULL,1,'2026-05-28 09:24:33'),(22,'','',NULL,'isc.josed@gmail.com','abc123',NULL,1,'2026-05-28 11:03:36');
/*!40000 ALTER TABLE `usuario` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-05-28 12:00:51
