-- Tablas con las que nació el proyecto. Sólo para una base de datos nueva: es el primer script de db/updates.
SET NAMES utf8mb4;

CREATE TABLE `jhi_authority` (
  `name` varchar(50) NOT NULL,
  PRIMARY KEY (`name`)
);

CREATE TABLE `jhi_user` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `login` varchar(50) NOT NULL,
  `password_hash` varchar(60) NOT NULL,
  `first_name` varchar(50) DEFAULT NULL,
  `last_name` varchar(50) DEFAULT NULL,
  `email` varchar(191) DEFAULT NULL,
  `image_url` varchar(256) DEFAULT NULL,
  `activated` tinyint(1) NOT NULL,
  `lang_key` varchar(10) DEFAULT NULL,
  `activation_key` varchar(20) DEFAULT NULL,
  `reset_key` varchar(20) DEFAULT NULL,
  `created_by` varchar(50) NOT NULL,
  `created_date` timestamp NULL,
  `reset_date` timestamp NULL DEFAULT NULL,
  `last_modified_by` varchar(50) DEFAULT NULL,
  `last_modified_date` timestamp NULL DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `ux_user_login` (`login`),
  UNIQUE KEY `ux_user_email` (`email`)
);

CREATE TABLE `jhi_user_authority` (
  `user_id` bigint NOT NULL,
  `authority_name` varchar(50) NOT NULL,
  PRIMARY KEY (`user_id`,`authority_name`),
  KEY `fk_authority_name` (`authority_name`),
  CONSTRAINT `fk_authority_name` FOREIGN KEY (`authority_name`) REFERENCES `jhi_authority` (`name`),
  CONSTRAINT `fk_user_id` FOREIGN KEY (`user_id`) REFERENCES `jhi_user` (`id`)
);

CREATE TABLE `ciudad` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `nombre` varchar(255) NOT NULL,
  `abreviatura` varchar(5) NOT NULL,
  `conferencia` varchar(255) NOT NULL,
  `activa` tinyint(1) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `ux_ciudad__abreviatura` (`abreviatura`)
);

CREATE TABLE `apodo_equipo` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `nombre` varchar(255) NOT NULL,
  `activo` tinyint(1) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `ux_apodo_equipo__nombre` (`nombre`)
);

CREATE TABLE `nombre` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `valor` varchar(255) NOT NULL,
  `activo` tinyint(1) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `ux_nombre__valor` (`valor`)
);

CREATE TABLE `apellido` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `valor` varchar(255) NOT NULL,
  `activo` tinyint(1) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `ux_apellido__valor` (`valor`)
);

CREATE TABLE `arquetipo_jugador` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `codigo` varchar(255) NOT NULL,
  `nombre_es` varchar(255) NOT NULL,
  `nombre_en` varchar(255) NOT NULL,
  `peso_aparicion` int NOT NULL,
  `altura_min_cm` int NOT NULL,
  `altura_max_cm` int NOT NULL,
  `peso_min_kg` int NOT NULL,
  `peso_max_kg` int NOT NULL,
  `peso_tiro_ext` int NOT NULL,
  `peso_tiro_int` int NOT NULL,
  `peso_pase` int NOT NULL,
  `peso_defensa` int NOT NULL,
  `peso_rebote` int NOT NULL,
  `peso_fisico` int NOT NULL,
  `activo` tinyint(1) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `ux_arquetipo_jugador__codigo` (`codigo`)
);

CREATE TABLE `preset_liga` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `codigo` varchar(255) NOT NULL,
  `nombre_es` varchar(255) NOT NULL,
  `nombre_en` varchar(255) NOT NULL,
  `num_equipos` int NOT NULL,
  `tamano_plantilla` int NOT NULL,
  `limite_estrellas` int NOT NULL,
  `rondas_draft` int NOT NULL,
  `es_defecto` tinyint(1) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `ux_preset_liga__codigo` (`codigo`)
);
