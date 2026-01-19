/*
SQLyog Community v13.3.0 (64 bit)
MySQL - 10.4.32-MariaDB : Database - servis_za_bicikla
*********************************************************************
*/

/*!40101 SET NAMES utf8 */;

/*!40101 SET SQL_MODE=''*/;

/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;
CREATE DATABASE /*!32312 IF NOT EXISTS*/`servis_za_bicikla` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci */;

USE `servis_za_bicikla`;

/*Table structure for table `bicikl` */

DROP TABLE IF EXISTS `bicikl`;

CREATE TABLE `bicikl` (
  `sifra_bicikla` int(11) NOT NULL AUTO_INCREMENT,
  `naziv_modela` varchar(100) NOT NULL,
  `naziv_proizvodjaca` varchar(100) NOT NULL,
  `cena_po_danu` int(11) NOT NULL,
  `je_zauzet` tinyint(1) DEFAULT 0,
  PRIMARY KEY (`sifra_bicikla`)
) ENGINE=InnoDB AUTO_INCREMENT=14 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `bicikl` */

insert  into `bicikl`(`sifra_bicikla`,`naziv_modela`,`naziv_proizvodjaca`,`cena_po_danu`,`je_zauzet`) values 
(1,'Trek X200','Trek',1200,0),
(2,'Cube Reaction','Cube',1500,0),
(3,'Specialized Rockhopper','Specialized',1400,0),
(4,'Scott Aspect','Scott',1300,1),
(6,'Trek Marlin 7','Trek',1200,1),
(7,'Pegasus Premio','Pegasus',900,1),
(8,'Specialized Rockhopper','Specialized',1350,1),
(9,'Scott Aspect 950','Scott',1450,1),
(10,'Cannondale Quick 4','Cannondale',1150,0),
(11,'Merida Crossway','Merida',1300,0),
(12,'Urban Ride 500','CityBike Co.',900,0);

/*Table structure for table `gradski_bicikl` */

DROP TABLE IF EXISTS `gradski_bicikl`;

CREATE TABLE `gradski_bicikl` (
  `sifra_bicikla` int(11) NOT NULL AUTO_INCREMENT,
  `ima_korpu` tinyint(1) NOT NULL,
  PRIMARY KEY (`sifra_bicikla`),
  CONSTRAINT `fk_gradski_bicikl_bicikl` FOREIGN KEY (`sifra_bicikla`) REFERENCES `bicikl` (`sifra_bicikla`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `gradski_bicikl` */

insert  into `gradski_bicikl`(`sifra_bicikla`,`ima_korpu`) values 
(3,1),
(4,0),
(7,1),
(10,1),
(11,0),
(12,1);

/*Table structure for table `iznajmljivanje` */

DROP TABLE IF EXISTS `iznajmljivanje`;

CREATE TABLE `iznajmljivanje` (
  `sifra_iznajmljivanja` int(11) NOT NULL AUTO_INCREMENT,
  `datum_pocetka_iznajmljivanja` date NOT NULL,
  `datum_zavrsetka_iznajmljivanja` date NOT NULL,
  `ukupna_cena` int(11) DEFAULT 0,
  `sifra_korisnika` int(11) NOT NULL,
  PRIMARY KEY (`sifra_iznajmljivanja`),
  KEY `fk_iznajmljivanje_korisnik` (`sifra_korisnika`),
  CONSTRAINT `fk_iznajmljivanje_korisnik` FOREIGN KEY (`sifra_korisnika`) REFERENCES `korisnik` (`sifra_korisnika`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `iznajmljivanje` */

insert  into `iznajmljivanje`(`sifra_iznajmljivanja`,`datum_pocetka_iznajmljivanja`,`datum_zavrsetka_iznajmljivanja`,`ukupna_cena`,`sifra_korisnika`) values 
(2,'2025-03-05','2025-03-28',29900,10),
(3,'2025-03-05','2025-03-28',27600,10),
(4,'2025-08-28','2025-08-31',6750,10),
(5,'2025-08-29','2025-09-01',3450,10),
(6,'2025-08-30','2025-09-02',2700,10);

/*Table structure for table `korisnik` */

DROP TABLE IF EXISTS `korisnik`;

CREATE TABLE `korisnik` (
  `sifra_korisnika` int(11) NOT NULL AUTO_INCREMENT,
  `ime_korisnika` varchar(50) NOT NULL,
  `prezime_korisnika` varchar(50) NOT NULL,
  `adresa_korisnika` varchar(100) NOT NULL,
  `broj_telefona_korisnika` varchar(20) NOT NULL,
  `datum_rodjenja_korisnika` date NOT NULL,
  PRIMARY KEY (`sifra_korisnika`)
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `korisnik` */

insert  into `korisnik`(`sifra_korisnika`,`ime_korisnika`,`prezime_korisnika`,`adresa_korisnika`,`broj_telefona_korisnika`,`datum_rodjenja_korisnika`) values 
(1,'Marko','Petrović','Ulica 1, Beograd','0641234567','1995-06-15'),
(2,'Ana','Jovanović','Ulica 2, Novi Sad','0639876543','1992-03-22'),
(3,'Nikola','Milić','Ulica 3, Niš','0653217890','1988-11-10'),
(6,'Nemanja','Stanković','Gavrila Principa 25, Niš','0649988776','1993-04-10'),
(7,'Katarina','Milovanović','Vuka Karadžića 55, Kragujevac','0602233445','2000-12-05'),
(10,'Mihailo','Cvetković','Medakovićeva 41','0640933468','2001-08-14'),
(11,'Mihailo','Gačić','Studentska 15','0677050901','2001-09-05'),
(12,'aaa','aaaa','aaaa','aaaa','2001-10-10');

/*Table structure for table `korisnik_aplikacije` */

DROP TABLE IF EXISTS `korisnik_aplikacije`;

CREATE TABLE `korisnik_aplikacije` (
  `sifra_korisnika` int(11) NOT NULL AUTO_INCREMENT,
  `korisnicko_ime` varchar(50) NOT NULL,
  `lozinka` varchar(100) NOT NULL,
  `ime` varchar(50) NOT NULL,
  `prezime` varchar(50) NOT NULL,
  PRIMARY KEY (`sifra_korisnika`),
  UNIQUE KEY `korisnicko_ime` (`korisnicko_ime`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `korisnik_aplikacije` */

insert  into `korisnik_aplikacije`(`sifra_korisnika`,`korisnicko_ime`,`lozinka`,`ime`,`prezime`) values 
(1,'admin','admin123','Marko','Jovanović'),
(2,'pera99','lozinka123','Petar','Petrović'),
(3,'ana_star','sigurnasifra','Ana','Stanković'),
(4,'mika123','mikasifra','Milan','Nikolić'),
(5,'sandra','sandra_pass','Sandra','Vasić');

/*Table structure for table `stavka_iznajmljivanja` */

DROP TABLE IF EXISTS `stavka_iznajmljivanja`;

CREATE TABLE `stavka_iznajmljivanja` (
  `sifra_stavke_iznajmljivanja` int(11) NOT NULL AUTO_INCREMENT,
  `sifra_iznajmljivanja` int(11) NOT NULL,
  `stanje` varchar(20) NOT NULL CHECK (`stanje` in ('IZNAJMLJEN','VRACEN')),
  `sifra_bicikla` int(11) NOT NULL,
  PRIMARY KEY (`sifra_stavke_iznajmljivanja`,`sifra_iznajmljivanja`),
  KEY `fk_stavka_iznajmljivanja_iznajmljivanje` (`sifra_iznajmljivanja`),
  KEY `fk_stavka_iznajmljivanja_bicikl` (`sifra_bicikla`),
  CONSTRAINT `fk_stavka_iznajmljivanja_bicikl` FOREIGN KEY (`sifra_bicikla`) REFERENCES `bicikl` (`sifra_bicikla`) ON UPDATE CASCADE,
  CONSTRAINT `fk_stavka_iznajmljivanja_iznajmljivanje` FOREIGN KEY (`sifra_iznajmljivanja`) REFERENCES `iznajmljivanje` (`sifra_iznajmljivanja`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `stavka_iznajmljivanja` */

insert  into `stavka_iznajmljivanja`(`sifra_stavke_iznajmljivanja`,`sifra_iznajmljivanja`,`stanje`,`sifra_bicikla`) values 
(3,2,'VRACEN',3),
(4,2,'IZNAJMLJEN',4),
(5,3,'IZNAJMLJEN',6),
(6,4,'IZNAJMLJEN',7),
(7,4,'IZNAJMLJEN',8),
(8,5,'VRACEN',9),
(9,5,'IZNAJMLJEN',10),
(10,6,'VRACEN',11),
(11,6,'IZNAJMLJEN',12);

/*Table structure for table `terenski_bicikl` */

DROP TABLE IF EXISTS `terenski_bicikl`;

CREATE TABLE `terenski_bicikl` (
  `sifra_bicikla` int(11) NOT NULL,
  `tip_guma` varchar(50) DEFAULT NULL,
  `tip_amortizera` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`sifra_bicikla`),
  CONSTRAINT `fk_terenski_bicikl_bicikl` FOREIGN KEY (`sifra_bicikla`) REFERENCES `bicikl` (`sifra_bicikla`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `terenski_bicikl` */

insert  into `terenski_bicikl`(`sifra_bicikla`,`tip_guma`,`tip_amortizera`) values 
(1,'TERENSKE','PUNI'),
(2,'SIROKE','PREDNJI'),
(6,'SIROKE','PREDNJI'),
(8,'Terenske','Puni'),
(9,'Siroke','Zadnji');

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;
