CREATE TABLE maladie (
                         id int(11) AUTO_INCREMENT PRIMARY KEY,
                         description varchar(255) DEFAULT NULL,
                         nom varchar(255) NOT NULL
) ENGINE=InnoDB;

CREATE TABLE patient_maladies (
                                  patient_id int(11) NOT NULL,
                                  CONSTRAINT fk_maladies_patient
                                      FOREIGN KEY (patient_id) REFERENCES patient(id),
                                  maladies_id int(11) NOT NULL,
                                  CONSTRAINT fk_maladies_maladie
                                      FOREIGN KEY (maladies_id) REFERENCES maladie(id)
) ENGINE=InnoDB;

ALTER TABLE maladie
    ADD UNIQUE KEY `UKajv0473pxd4n4vuny0544hdf4` (nom);

ALTER TABLE patient_maladies
    ADD KEY `fk_maladies_maladie` (maladies_id),
  ADD KEY `fk_maladies_patient` (patient_id);

INSERT INTO `maladie` (`id`, `description`, `nom`) VALUES
                                                       (1, 'maux de tête, aux articulations et fièvre', 'Grippe'),
                                                       (2, 'taux de glycémie élevé dans le sang', 'Diabète'),
                                                       (3, 'problème de vision', 'Myopie'),
                                                       (4, 'avoir mal aux articulations', 'Arthrose');

INSERT INTO `patient_maladies` (`patient_id`, `maladies_id`) VALUES
                                                                 (1, 2),
                                                                 (1, 4),
                                                                 (2, 3);