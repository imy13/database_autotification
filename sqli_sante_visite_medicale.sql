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
-- Table structure for table `visite_medicale`
--

DROP TABLE IF EXISTS `visite_medicale`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `visite_medicale` (
  `id` int NOT NULL AUTO_INCREMENT,
  `collaborateur_id` int NOT NULL,
  `medecin_id` int NOT NULL,
  `type_visite` enum('SPONTANEE','EMBAUCHE','ANNUELLE','REPRISE','MATERNITE','ACCIDENT') NOT NULL,
  `statut` enum('PROPOSEE','PLANIFIEE','EN_COURS','TERMINEE','ABSENT','ANNULEE') NOT NULL DEFAULT 'PROPOSEE',
  `creneau_id` int DEFAULT NULL,
  `date_creation` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `date_visite` datetime DEFAULT NULL,
  `remarques` text,
  `rapport_medical` text,
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `creneau_id` (`creneau_id`),
  KEY `collaborateur_id` (`collaborateur_id`),
  KEY `medecin_id` (`medecin_id`),
  CONSTRAINT `visite_medicale_ibfk_1` FOREIGN KEY (`collaborateur_id`) REFERENCES `collaborateur` (`id`) ON DELETE CASCADE,
  CONSTRAINT `visite_medicale_ibfk_2` FOREIGN KEY (`medecin_id`) REFERENCES `medecin` (`id`) ON DELETE CASCADE,
  CONSTRAINT `visite_medicale_ibfk_3` FOREIGN KEY (`creneau_id`) REFERENCES `creneau` (`id`) ON DELETE SET NULL
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `visite_medicale`
--

LOCK TABLES `visite_medicale` WRITE;
/*!40000 ALTER TABLE `visite_medicale` DISABLE KEYS */;
INSERT INTO `visite_medicale` VALUES (1,1,1,'ANNUELLE','PLANIFIEE',1,'2026-07-06 10:49:20','2025-07-10 09:00:00',NULL,NULL,'2026-07-06 10:49:20','2026-07-06 10:49:20'),(2,2,1,'EMBAUCHE','TERMINEE',NULL,'2026-07-06 10:49:20','2025-01-03 09:30:00',NULL,NULL,'2026-07-06 10:49:20','2026-07-06 10:49:20'),(3,4,1,'REPRISE','EN_COURS',NULL,'2026-07-06 10:49:20','2025-07-05 10:00:00',NULL,NULL,'2026-07-06 10:49:20','2026-07-06 10:49:20'),(4,5,2,'SPONTANEE','PROPOSEE',NULL,'2026-07-06 10:49:20',NULL,NULL,NULL,'2026-07-06 10:49:20','2026-07-06 10:49:20'),(5,3,2,'ACCIDENT','PLANIFIEE',5,'2026-07-06 10:49:20','2025-07-12 09:00:00',NULL,NULL,'2026-07-06 10:49:20','2026-07-06 10:49:20');
/*!40000 ALTER TABLE `visite_medicale` ENABLE KEYS */;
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

-- Dump completed on 2026-07-06 12:08:34
