-- MySQL dump 10.13  Distrib 8.0.46, for Win64 (x86_64)
--
-- Host: localhost    Database: sqli_sante
-- ------------------------------------------------------
-- Server version	9.7.1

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
SET @MYSQLDUMP_TEMP_LOG_BIN = @@SESSION.SQL_LOG_BIN;
SET @@SESSION.SQL_LOG_BIN= 0;

--
-- GTID state at the beginning of the backup 
--

SET @@GLOBAL.GTID_PURGED=/*!80000 '+'*/ 'd10f3182-76f7-11f1-9c69-005056c00001:1-57';

--
-- Table structure for table `demande_spontanee`
--

DROP TABLE IF EXISTS `demande_spontanee`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `demande_spontanee` (
  `id` int NOT NULL AUTO_INCREMENT,
  `collaborateur_id` int NOT NULL,
  `motif` text NOT NULL,
  `fichier_nom` varchar(255) DEFAULT NULL,
  `fichier_url` varchar(500) DEFAULT NULL,
  `statut` enum('EN_ATTENTE_RH','EN_ATTENTE_MEDECIN','VALIDEE','PLANIFIEE','REFUSEE','TERMINEE') NOT NULL DEFAULT 'EN_ATTENTE_RH',
  `date_demande` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `date_traitement` timestamp NULL DEFAULT NULL,
  `commentaire_refus` text,
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `collaborateur_id` (`collaborateur_id`),
  CONSTRAINT `demande_spontanee_ibfk_1` FOREIGN KEY (`collaborateur_id`) REFERENCES `collaborateur` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `demande_spontanee`
--

LOCK TABLES `demande_spontanee` WRITE;
/*!40000 ALTER TABLE `demande_spontanee` DISABLE KEYS */;
INSERT INTO `demande_spontanee` VALUES (1,1,'Je ressens des maux de tête persistants depuis une semaine.',NULL,NULL,'EN_ATTENTE_RH','2026-07-06 10:49:20',NULL,NULL,'2026-07-06 10:49:20','2026-07-06 10:49:20'),(2,3,'J\'ai une douleur au dos qui ne passe pas malgré le repos.',NULL,NULL,'VALIDEE','2026-07-04 10:49:20',NULL,NULL,'2026-07-06 10:49:20','2026-07-06 10:49:20'),(3,5,'Je souhaite faire un bilan de santé complet avant de partir en vacances.',NULL,NULL,'PLANIFIEE','2026-07-01 10:49:20',NULL,NULL,'2026-07-06 10:49:20','2026-07-06 10:49:20'),(4,4,'Je suis enceinte et je souhaite un suivi médical adapté.',NULL,NULL,'REFUSEE','2026-06-29 10:49:20',NULL,NULL,'2026-07-06 10:49:20','2026-07-06 10:49:20');
/*!40000 ALTER TABLE `demande_spontanee` ENABLE KEYS */;
UNLOCK TABLES;
SET @@SESSION.SQL_LOG_BIN = @MYSQLDUMP_TEMP_LOG_BIN;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-07-06 12:08:35
