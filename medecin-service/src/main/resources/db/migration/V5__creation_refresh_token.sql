
CREATE TABLE refresh_token (
                               id BIGINT AUTO_INCREMENT PRIMARY KEY,
                               token VARCHAR(255) NOT NULL UNIQUE,
                               expiry_date TIMESTAMP(6) NOT NULL,
                               revoked BOOLEAN NOT NULL DEFAULT FALSE,
                               app_user_id INT NOT NULL,

                               CONSTRAINT fk_refresh_token_app_user
                                   FOREIGN KEY (app_user_id)
                                       REFERENCES app_user(id)
) ENGINE=InnoDB;
