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
-- Table structure for table `profil_medical`
--

DROP TABLE IF EXISTS `profil_medical`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `profil_medical` (
  `id` int NOT NULL AUTO_INCREMENT,
  `collaborateur_id` int NOT NULL,
  `allergies` text,
  `pathologies_chroniques` text,
  `medecin_traitant` varchar(255) DEFAULT NULL,
  `groupe_sanguin` varchar(5) DEFAULT NULL,
  `taille` int DEFAULT NULL,
  `poids` int DEFAULT NULL,
  `derniere_mise_a_jour` date NOT NULL,
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `collaborateur_id` (`collaborateur_id`),
  CONSTRAINT `profil_medical_ibfk_1` FOREIGN KEY (`collaborateur_id`) REFERENCES `collaborateur` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `profil_medical`
--

LOCK TABLES `profil_medical` WRITE;
/*!40000 ALTER TABLE `profil_medical` DISABLE KEYS */;
INSERT INTO `profil_medical` VALUES (1,1,'Aucune','Asthme léger','Dr. Bernard','A+',175,72,'2025-01-15','2026-07-06 10:49:20','2026-07-06 10:49:20'),(2,2,'Pollen','Aucune','Dr. Petit','O+',165,58,'2025-01-10','2026-07-06 10:49:20','2026-07-06 10:49:20'),(3,3,'Aucune','Hypertension','Dr. Bernard','B+',180,85,'2025-01-20','2026-07-06 10:49:20','2026-07-06 10:49:20'),(4,4,'Acariens','Aucune','Dr. Petit','A+',170,65,'2025-01-05','2026-07-06 10:49:20','2026-07-06 10:49:20'),(5,5,'Aucune','Aucune','Dr. Bernard','O+',178,70,'2025-01-25','2026-07-06 10:49:20','2026-07-06 10:49:20'),(6,6,'Aucune','Aucune',NULL,'O+',180,75,'2025-01-01','2026-07-06 10:49:20','2026-07-06 10:49:20'),(7,7,'Aucune','Aucune',NULL,'A+',165,60,'2025-01-01','2026-07-06 10:49:20','2026-07-06 10:49:20');
/*!40000 ALTER TABLE `profil_medical` ENABLE KEYS */;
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
