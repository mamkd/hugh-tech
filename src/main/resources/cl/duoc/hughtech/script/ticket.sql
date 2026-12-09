DROP DATABASE IF EXISTS tickets;
CREATE DATABASE tickets CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci;
USE tickets;


CREATE TABLE tipo_persona(
     tipo INT(3) NOT NULL,
     descripcion  VARCHAR(13) NOT NULL,

     CONSTRAINT pk_tipo_persona PRIMARY KEY (tipo),
     CONSTRAINT uq_tipo_persona UNIQUE(descripcion)




);

CREATE TABLE tipo_ticket(
      tipo INT(3) NOT NULL,
      descripcion VARCHAR(100) NOT NULL,

      CONSTRAINT pk_tipo_ticket PRIMARY KEY(tipo),
      CONSTRAINT uq_tipo_ticket UNIQUE(descripcion)


);


CREATE TABLE persona(
     run VARCHAR(13) NOT NULL ,
     primerNombre VARCHAR(30) NOT NULL ,
     segundoNombre VARCHAR(30),
     primerApellido VARCHAR(30) NOT NULL ,
     segundoApellido VARCHAR(30),
     genero VARCHAR(10) NOT NULL,
      tipo INT(3) NOT NULL,

     CONSTRAINT pk_persona PRIMARY KEY(run),

     CONSTRAINT pk_tipo_persona FOREIGN KEY(tipo)
     REFERENCES tipo_persona(tipo)

);


CREATE TABLE TECNICO(
   run VARCHAR(13) PRIMARY KEY NOT NULL,
   id_tecnico VARCHAR(10) NOT NULL UNIQUE,

   CONSTRAINT tecnico_persona_fk FOREIGN KEY(id_tecnico)
   REFERENCES persona(run)


);

CREATE TABLE CLIENTE(
     run VARCHAR(13) PRIMARY KEY,

     FOREIGN KEY (run)
     REFERENCES persona(run)


);


CREATE TABLE tecnico_especialidad(
    id_tecnico VARCHAR(13) NOT NULL,
    especialidad VARCHAR(100) NOT NULL,

   CONSTRAINT pk_persona_especialidad PRIMARY KEY (id_tecnico, especialidad),
   CONSTRAINT fk_persona_especialidad FOREIGN KEY(id_tecnico) REFERENCES tecnico(id_tecnico)
   ON DELETE CASCADE

);





CREATE TABLE ticket(
     numeroTicket VARCHAR(13) NOT NULL PRIMARY KEY,
     tipo INT(3) NOT NULL,
     fechaCreacion DATE NOT NULL,
    horaCreacion TIME NOT NULL ,
    descripcion VARCHAR(100) NOT NULL,
    prioridad VARCHAR(20) NOT NULL,
    estado VARCHAR(10) NOT NULL ,
    versionAntiVirus VARCHAR(20) NOT NULL,
    versionMotor VARCHAR(25) NOT NULL,
    versionVirusDefinition VARCHAR(30) NOT NULL,
    fechaUltimaActualizacion DATE NOT NULL,
    proteccionTiempoRealActivada BOOLEAN NOT NULL,
    porcentajeUsoCPU NUMERIC(5, 3) NOT NULL,
    usoMemoria NUMERIC(5, 3) NOT NULL,
    planCliente VARCHAR(100) NOT NULL,
    categoriaProblema VARCHAR(40) NOT NULL,
    categoiraMalware VARCHAR(40) NOT NULL,
    nombreProducto VARCHAR(40) NOT NULL,
    versionProducto VARCHAR(40) NOT NULL,
    codigoErrorSQL VARCHAR(102) NOT NULL,
    mensajeError VARCHAR(100) NOT NULL,
    sistemaOperativo VARCHAR(122) NOT NULL,
    identificadorLicencia VARCHAR(60) NOT NULL,
    edicionProducto VARCHAR(17) NOT NULL,
    fabricanteGPU VARCHAR(30) NOT NULL,
    clienteOrganizador VARCHAR(30) NOT NULL ,
    tecnicoCreador VARCHAR(30) NOT NULL,
    tecnicoResponsable VARCHAR(30) NOT NULL,





   CONSTRAINT fk_tipo_ticket FOREIGN KEY(tipo)
   REFERENCES tipo_ticket(tipo),
   CONSTRAINT fk_ticket_cliente FOREIGN KEY(clienteOrganizador)
   REFERENCES cliente(run),
   CONSTRAINT fk_ticket_creador FOREIGN KEY(tecnicoCreador)
   REFERENCES tecnico (id_tecnico),
   CONSTRAINT fk_ticket_responsable FOREIGN KEY(tecnicoResponsable)
   REFERENCES tecnico(id_tecnico)






);








INSERT INTO tipo_persona VALUES(1, 'Cliente');
INSERT INTO tipo_persona VALUES(2, 'Tecnico');


INSERT INTO tipo_ticket VALUES (1, 'AntiVirus');
INSERT INTO tipo_ticket VALUES (2, 'BD');
INSERT INTO tipo_ticket VALUES (3, 'Tender');







