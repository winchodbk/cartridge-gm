-- Campos y tablas nuevos: reglas de liga, posición de los arquetipos, lesiones y estilos de juego.
-- Se ejecuta UNA vez y antes que db/data/20261223_datos_nuevos.sql.
-- Si sale "Duplicate column name", los cambios ya estaban aplicados y no hace falta seguir.
SET NAMES utf8mb4;

ALTER TABLE `preset_liga`
  ADD COLUMN `rookies_extra` int DEFAULT NULL,
  ADD COLUMN `min_jugadores_plantilla` int DEFAULT NULL,
  ADD COLUMN `max_anos_contrato` int DEFAULT NULL,
  ADD COLUMN `dias_mercado` int DEFAULT NULL,
  ADD COLUMN `nombre_copa_es` varchar(50) DEFAULT NULL,
  ADD COLUMN `nombre_copa_en` varchar(50) DEFAULT NULL,
  ADD COLUMN `plazas_copa` int DEFAULT NULL,
  ADD COLUMN `plazas_playoffs` int DEFAULT NULL,
  ADD COLUMN `mejor_de_playoffs` int DEFAULT NULL,
  ADD COLUMN `ajuste_nivel_jugadores` int DEFAULT NULL,
  ADD COLUMN `ajuste_nivel_rookies` int DEFAULT NULL,
  ADD COLUMN `media_primera_estrella` int DEFAULT NULL,
  ADD COLUMN `media_por_estrella` int DEFAULT NULL,
  ADD COLUMN `edad_fin_progresion` int DEFAULT NULL,
  ADD COLUMN `edad_inicio_declive` int DEFAULT NULL,
  ADD COLUMN `edad_min_retiro` int DEFAULT NULL,
  ADD COLUMN `factor_retiro` double DEFAULT NULL,
  ADD COLUMN `exponente_anotacion` double DEFAULT NULL;

-- El código de los arquetipos era hasta ahora su posición (los desconocidos quedan como alero).
ALTER TABLE `arquetipo_jugador` ADD COLUMN `posicion` varchar(255) DEFAULT NULL;
UPDATE `arquetipo_jugador` SET `posicion` = IF(`codigo` IN ('PG', 'SG', 'SF', 'PF', 'C'), `codigo`, 'SF') WHERE `id` > 0;
ALTER TABLE `arquetipo_jugador` MODIFY COLUMN `posicion` varchar(255) NOT NULL;

CREATE TABLE `lesion` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `codigo` varchar(255) NOT NULL,
  `nombre_es` varchar(255) NOT NULL,
  `nombre_en` varchar(255) NOT NULL,
  `probabilidad` double NOT NULL,
  `duracion_min_jornadas` int NOT NULL,
  `duracion_max_jornadas` int NOT NULL,
  `penalizacion_rating` int NOT NULL,
  `activo` tinyint(1) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `ux_lesion__codigo` (`codigo`)
);

CREATE TABLE `estilo_juego` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `codigo` varchar(255) NOT NULL,
  `nombre_es` varchar(255) NOT NULL,
  `nombre_en` varchar(255) NOT NULL,
  `descripcion_es` varchar(500) NOT NULL,
  `descripcion_en` varchar(500) NOT NULL,
  `ritmo` double NOT NULL,
  `multiplicador_defensa` double NOT NULL,
  `peso_ataque_tiro_ext` int NOT NULL,
  `peso_ataque_tiro_int` int NOT NULL,
  `peso_ataque_pase` int NOT NULL,
  `peso_ataque_rebote` int NOT NULL,
  `peso_puntos_tiro_ext` int NOT NULL,
  `peso_puntos_tiro_int` int NOT NULL,
  `activo` tinyint(1) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `ux_estilo_juego__codigo` (`codigo`)
);
