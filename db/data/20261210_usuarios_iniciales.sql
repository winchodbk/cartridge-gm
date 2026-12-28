-- Roles y usuarios de fábrica (admin/admin y user/user). Sólo para una base de datos nueva.
SET NAMES utf8mb4;

INSERT IGNORE INTO `jhi_authority` (`name`) VALUES ('ROLE_ADMIN'), ('ROLE_USER');

INSERT IGNORE INTO `jhi_user`
  (`id`, `login`, `password_hash`, `first_name`, `last_name`, `email`, `image_url`, `activated`, `lang_key`, `created_by`, `last_modified_by`)
VALUES
  (1, 'admin', '$2a$10$gSAhZrxMllrbgj/kkK9UceBPpChGWJA7SYIb1Mqo.n5aNLq1/oRrC', 'Administrator', 'Administrator', 'admin@localhost', '', 1, 'es', 'system', 'system'),
  (2, 'user', '$2a$10$VEjxo0jq2YG9Rbk2HmX9S.k1uZBGYUHdUcid3g/vfiEl7lwWgOH/K', 'User', 'User', 'user@localhost', '', 1, 'es', 'system', 'system');

INSERT IGNORE INTO `jhi_user_authority` (`user_id`, `authority_name`) VALUES
  (1, 'ROLE_ADMIN'), (1, 'ROLE_USER'), (2, 'ROLE_USER');
