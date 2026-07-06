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
-- Table structure for table `notification`
--

DROP TABLE IF EXISTS `notification`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `notification` (
  `id` int NOT NULL AUTO_INCREMENT,
  `collaborateur_id` int NOT NULL,
  `type` enum('RAPPEL','PLANIFICATION','CONFIRMATION','MODIFICATION','INFORMATION') NOT NULL,
  `sujet` varchar(255) NOT NULL,
  `contenu` text NOT NULL,
  `date_envoi` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `est_lue` tinyint(1) DEFAULT '0',
  `est_envoyee` tinyint(1) DEFAULT '0',
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `collaborateur_id` (`collaborateur_id`),
  CONSTRAINT `notification_ibfk_1` FOREIGN KEY (`collaborateur_id`) REFERENCES `collaborateur` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `notification`
--

LOCK TABLES `notification` WRITE;
/*!40000 ALTER TABLE `notification` DISABLE KEYS */;
INSERT INTO `notification` VALUES (1,1,'PLANIFICATION','Nouvelle proposition de rendez-vous','Vous avez reçu une proposition de créneaux pour votre visite annuelle. Veuillez choisir votre horaire.','2026-07-06 08:49:20',0,0,'2026-07-06 10:49:20','2026-07-06 10:49:20'),(2,1,'RAPPEL','Rappel visite médicale','Votre visite médicale est prévue dans 2 jours (10/07/2025 à 09:00).','2026-07-05 10:49:20',0,0,'2026-07-06 10:49:20','2026-07-06 10:49:20'),(3,2,'CONFIRMATION','Demande acceptée','Votre demande de visite spontanée a été acceptée par le Dr. Bernard.','2026-07-03 10:49:20',1,0,'2026-07-06 10:49:20','2026-07-06 10:49:20'),(4,4,'MODIFICATION','Modification de créneau','Votre rendez-vous du 12/02/2025 a été modifié. Nouvelle date : 15/07/2025 à 14:00.','2026-07-01 10:49:20',1,0,'2026-07-06 10:49:20','2026-07-06 10:49:20'),(5,5,'INFORMATION','Document ajouté','Votre certificat médical du 03/01/2025 est disponible dans vos documents.','2026-06-29 10:49:20',0,0,'2026-07-06 10:49:20','2026-07-06 10:49:20');
/*!40000 ALTER TABLE `notification` ENABLE KEYS */;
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

-- Dump completed on 2026-07-06 12:08:36
