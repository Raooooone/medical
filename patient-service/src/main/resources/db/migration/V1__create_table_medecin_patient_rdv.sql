CREATE TABLE medecin (
                         id int(11) AUTO_INCREMENT PRIMARY KEY,
                         adresse varchar(255) DEFAULT NULL,
                         nom varchar(255) DEFAULT NULL,
                         prenom varchar(255) DEFAULT NULL,
                         specialite varchar(255) DEFAULT NULL
) ENGINE=InnoDB;

CREATE TABLE patient (
                         id int(11) AUTO_INCREMENT PRIMARY KEY,
                         age int(11) DEFAULT NULL,
                         nom varchar(255) DEFAULT NULL,
                         prenom varchar(255) DEFAULT NULL,
                         tel int(11) DEFAULT NULL
) ENGINE=InnoDB;

CREATE TABLE rdv (
                     id int(11) AUTO_INCREMENT PRIMARY KEY,
                     date_rdv datetime(6) DEFAULT NULL,
                     etat varchar(255) DEFAULT NULL,
                     medecin_id int(11) NOT NULL,
                     CONSTRAINT fk_rdv_medecin
                         FOREIGN KEY (medecin_id) REFERENCES medecin(id),
                     patient_id int(11) NOT NULL,
                     CONSTRAINT fk_rdv_patient
                         FOREIGN KEY (patient_id) REFERENCES patient(id)
) ENGINE=InnoDB;

INSERT INTO `patient` (`id`, `age`, `nom`, `prenom`, `tel`) VALUES
                                                                (1, 25, 'Ben Tounsi', 'Ali', 123456),
                                                                (2, 23, 'Slama', 'Anis', 1234567);

INSERT INTO `medecin` (`id`, `adresse`, `nom`, `prenom`, `specialite`) VALUES
    (1, 'Sousse', 'Ben sadok', 'Ahmed', 'Généraliste');

INSERT INTO `rdv` (`id`, `date_rdv`, `etat`, `medecin_id`, `patient_id`) VALUES
                                                                             (1, '2026-10-05 09:00:00.000000', 'en cours', 1, 1),
                                                                             (2, '2026-10-06 09:00:00.000000', 'en cours', 1, 2),
                                                                             (3, '2026-10-06 10:00:00.000000', 'en cours', 1, 1);