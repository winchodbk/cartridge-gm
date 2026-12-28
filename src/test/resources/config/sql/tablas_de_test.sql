-- Sólo para HibernateTimeZoneIT
CREATE TABLE `jhi_date_time_wrapper` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `instant` timestamp NULL,
  `local_date_time` timestamp NULL,
  `offset_date_time` timestamp NULL,
  `zoned_date_time` timestamp NULL,
  `local_time` time DEFAULT NULL,
  `offset_time` time DEFAULT NULL,
  `local_date` date DEFAULT NULL,
  PRIMARY KEY (`id`)
);
