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
-- Table structure for table `collaborateur`
--

DROP TABLE IF EXISTS `collaborateur`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `collaborateur` (
  `id` int NOT NULL AUTO_INCREMENT,
  `nom` varchar(100) NOT NULL,
  `prenom` varchar(100) NOT NULL,
  `date_naissance` date NOT NULL,
  `email` varchar(255) NOT NULL,
  `password` varchar(255) NOT NULL,
  `telephone` varchar(20) DEFAULT NULL,
  `departement_id` int DEFAULT NULL,
  `site_id` int DEFAULT NULL,
  `role` enum('COLLABORATEUR','RH','MEDECIN','ADMIN') DEFAULT 'COLLABORATEUR',
  `date_embauche` date NOT NULL,
  `est_actif` tinyint(1) DEFAULT '1',
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `email` (`email`),
  KEY `departement_id` (`departement_id`),
  KEY `site_id` (`site_id`),
  CONSTRAINT `collaborateur_ibfk_1` FOREIGN KEY (`departement_id`) REFERENCES `departement` (`id`) ON DELETE SET NULL,
  CONSTRAINT `collaborateur_ibfk_2` FOREIGN KEY (`site_id`) REFERENCES `site` (`id`) ON DELETE SET NULL
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `collaborateur`
--

LOCK TABLES `collaborateur` WRITE;
/*!40000 ALTER TABLE `collaborateur` DISABLE KEYS */;
INSERT INTO `collaborateur` VALUES (1,'Dupont','Jean','1990-05-15','jean.dupont@sqli.com','$2a$10$eB5YVl8R.bLxJkzNX8XZ4O1UijKz3LxWvHnQ9MkSxL2P2mZ8R6gqC','0612345678',1,1,'COLLABORATEUR','2020-03-15',1,'2026-07-06 10:49:20','2026-07-06 10:49:20'),(2,'Martin','Sophie','1985-10-20','sophie.martin@sqli.com','$2a$10$eB5YVl8R.bLxJkzNX8XZ4O1UijKz3LxWvHnQ9MkSxL2P2mZ8R6gqC','0623456789',2,1,'RH','2018-06-01',1,'2026-07-06 10:49:20','2026-07-06 10:49:20'),(3,'Durand','Pierre','1992-07-08','pierre.durand@sqli.com','$2a$10$eB5YVl8R.bLxJkzNX8XZ4O1UijKz3LxWvHnQ9MkSxL2P2mZ8R6gqC','0634567890',3,2,'COLLABORATEUR','2021-09-10',1,'2026-07-06 10:49:20','2026-07-06 10:49:20'),(4,'Lefevre','Marie','1988-12-03','marie.lefevre@sqli.com','$2a$10$eB5YVl8R.bLxJkzNX8XZ4O1UijKz3LxWvHnQ9MkSxL2P2mZ8R6gqC','0645678901',1,3,'COLLABORATEUR','2019-11-20',1,'2026-07-06 10:49:20','2026-07-06 10:49:20'),(5,'Roux','Thomas','1995-04-25','thomas.roux@sqli.com','$2a$10$eB5YVl8R.bLxJkzNX8XZ4O1UijKz3LxWvHnQ9MkSxL2P2mZ8R6gqC','0656789012',4,1,'COLLABORATEUR','2022-01-05',1,'2026-07-06 10:49:20','2026-07-06 10:49:20'),(6,'Bernard','Pierre','1980-06-15','pierre.bernard@sqli.com','$2a$10$eB5YVl8R.bLxJkzNX8XZ4O1UijKz3LxWvHnQ9MkSxL2P2mZ8R6gqC','0667890123',1,1,'MEDECIN','2015-03-01',1,'2026-07-06 10:49:20','2026-07-06 10:49:20'),(7,'Petit','Marie','1975-09-20','marie.petit@sqli.com','$2a$10$eB5YVl8R.bLxJkzNX8XZ4O1UijKz3LxWvHnQ9MkSxL2P2mZ8R6gqC','0678901234',2,2,'MEDECIN','2012-07-01',1,'2026-07-06 10:49:20','2026-07-06 10:49:20');
/*!40000 ALTER TABLE `collaborateur` ENABLE KEYS */;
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
