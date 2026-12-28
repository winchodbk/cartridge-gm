-- Datos nuevos. Ejecutar después de db/updates/20261223_reglas_lesiones_estilos_arquetipos.sql.
-- Se puede repetir: no duplica registros ni pisa valores que ya hayas cambiado.
SET NAMES utf8mb4;

-- Reglas con las que se jugaba hasta ahora
UPDATE `preset_liga` SET
  `rookies_extra` = COALESCE(`rookies_extra`, 10),
  `min_jugadores_plantilla` = COALESCE(`min_jugadores_plantilla`, 8),
  `max_anos_contrato` = COALESCE(`max_anos_contrato`, 5),
  `dias_mercado` = COALESCE(`dias_mercado`, 7),
  `nombre_copa_es` = COALESCE(`nombre_copa_es`, 'Copa Cartucho'),
  `nombre_copa_en` = COALESCE(`nombre_copa_en`, 'Cartridge Cup'),
  `plazas_copa` = COALESCE(`plazas_copa`, 4),
  `plazas_playoffs` = COALESCE(`plazas_playoffs`, 8),
  `mejor_de_playoffs` = COALESCE(`mejor_de_playoffs`, 5),
  `ajuste_nivel_jugadores` = COALESCE(`ajuste_nivel_jugadores`, 0),
  `ajuste_nivel_rookies` = COALESCE(`ajuste_nivel_rookies`, 0),
  `media_primera_estrella` = COALESCE(`media_primera_estrella`, 71),
  `media_por_estrella` = COALESCE(`media_por_estrella`, 5),
  `edad_fin_progresion` = COALESCE(`edad_fin_progresion`, 23),
  `edad_inicio_declive` = COALESCE(`edad_inicio_declive`, 31),
  `edad_min_retiro` = COALESCE(`edad_min_retiro`, 30),
  `factor_retiro` = COALESCE(`factor_retiro`, 1),
  `exponente_anotacion` = COALESCE(`exponente_anotacion`, 2.8)
WHERE `id` > 0;

INSERT IGNORE INTO `lesion`
  (`codigo`, `nombre_es`, `nombre_en`, `probabilidad`, `duracion_min_jornadas`, `duracion_max_jornadas`, `penalizacion_rating`, `activo`)
VALUES
  ('TOBILLO_ESGUINCE', 'Esguince de tobillo', 'Ankle sprain', 0.02, 2, 5, 3, 1),
  ('SOBRECARGA_MUSCULAR', 'Sobrecarga muscular', 'Muscle strain', 0.025, 1, 3, 2, 1),
  ('RODILLA_MOLESTIA', 'Molestia en rodilla', 'Knee soreness', 0.015, 3, 7, 4, 1),
  ('DEDO_GOLPEADO', 'Dedos tocados', 'Jammed fingers', 0.018, 1, 4, 2, 1),
  ('ESPALDA_RIGIDEZ', 'Rigidez lumbar', 'Lower back stiffness', 0.012, 2, 6, 3, 1);

INSERT IGNORE INTO `estilo_juego`
  (`codigo`, `nombre_es`, `nombre_en`, `descripcion_es`, `descripcion_en`, `ritmo`, `multiplicador_defensa`, `peso_ataque_tiro_ext`, `peso_ataque_tiro_int`, `peso_ataque_pase`, `peso_ataque_rebote`, `peso_puntos_tiro_ext`, `peso_puntos_tiro_int`, `activo`)
VALUES
  ('EQUILIBRADO', 'Equilibrado', 'Balanced', 'Ritmo normal. El ataque reparte por igual entre tiro exterior, tiro interior y pase. Va bien si no destacas en nada concreto.', 'Normal pace. Offense relies equally on outside shooting, inside scoring and passing. Good when no skill stands out.', 1.0, 1.0, 1, 1, 1, 0, 50, 50, 1),
  ('RITMO_ALTO', 'Ritmo alto', 'Fast pace', 'Más posesiones: se anotan más puntos en los dos lados y se hinchan las estadísticas. No mejora el ataque ni la defensa.', 'More possessions: both teams score more and stats go up. It improves neither offense nor defense.', 1.25, 1.0, 1, 1, 1, 0, 50, 50, 1),
  ('JUEGO_INTERIOR', 'Juego interior', 'Inside game', 'El ataque depende del tiro interior (INS) y del rebote (REB), a ritmo lento. Tus pívots anotan más.', 'Offense depends on inside scoring (INS) and rebounding (REB), at a slow pace. Your big men score more.', 0.9, 1.0, 25, 50, 0, 25, 35, 65, 1),
  ('PERIMETRO_TRIPLE', 'Perímetro y triple', 'Perimeter & threes', 'El ataque depende del triple (3PT) y del pase (PAS), con algo más de ritmo. Tus tiradores anotan más.', 'Offense depends on three-point shooting (3PT) and passing (PAS), slightly faster. Your shooters score more.', 1.08, 1.0, 50, 20, 30, 0, 65, 35, 1),
  ('DEFENSA_FERREA', 'Defensa férrea', 'Lockdown defense', 'La defensa (DEF) cuenta un 12 % más y el ritmo es el más lento: partidos de pocos puntos.', 'Defense (DEF) counts 12% more and the pace is the slowest: low-scoring games.', 0.85, 1.12, 1, 1, 1, 0, 50, 50, 1);

-- Inactivos hasta que el juego deje de usar el código del arquetipo como posición
INSERT IGNORE INTO `arquetipo_jugador`
  (`codigo`, `posicion`, `nombre_es`, `nombre_en`, `peso_aparicion`, `altura_min_cm`, `altura_max_cm`, `peso_min_kg`, `peso_max_kg`, `peso_tiro_ext`, `peso_tiro_int`, `peso_pase`, `peso_defensa`, `peso_rebote`, `peso_fisico`, `activo`)
VALUES
  ('PG_DIRECTOR', 'PG', 'Base director', 'Floor General', 10, 180, 198, 78, 98, 7, 5, 10, 7, 4, 6, 0),
  ('PG_ANOTADOR', 'PG', 'Base anotador', 'Scoring Point', 8, 180, 198, 78, 98, 10, 7, 8, 5, 3, 6, 0),
  ('SG_TIRADOR', 'SG', 'Escolta tirador', 'Sharpshooter', 13, 191, 203, 86, 104, 10, 8, 7, 7, 5, 8, 0),
  ('SG_DEFENSOR', 'SG', 'Escolta defensor', 'Perimeter Stopper', 12, 191, 203, 86, 104, 7, 7, 7, 10, 6, 9, 0),
  ('SF_TIRADOR', 'SF', 'Alero tirador', 'Shooting Wing', 10, 198, 208, 86, 104, 10, 8, 7, 7, 8, 9, 0),
  ('SF_DEFENSOR', 'SF', 'Alero defensor', 'Defensive Wing', 9, 198, 208, 86, 104, 7, 7, 7, 10, 8, 10, 0),
  ('PF_ABIERTO', 'PF', 'Ala-pívot abierto', 'Stretch Four', 9, 203, 213, 102, 122, 10, 8, 7, 8, 8, 9, 0),
  ('PF_INTERIOR', 'PF', 'Ala-pívot interior', 'Post Power Forward', 9, 203, 213, 102, 122, 5, 10, 6, 9, 10, 10, 0),
  ('C_REBOTEADOR', 'C', 'Pívot reboteador', 'Rebounding Center', 10, 208, 224, 110, 138, 4, 10, 4, 8, 10, 10, 0),
  ('C_TAPONADOR', 'C', 'Pívot taponador', 'Rim Protector', 9, 208, 224, 110, 138, 4, 7, 6, 10, 9, 10, 0);
