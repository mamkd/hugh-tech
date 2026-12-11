DROP DATABASE IF EXISTS tickets;
CREATE DATABASE tickets CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci;
USE tickets;


    /*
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

*/

CREATE TABLE persona (
    run_persona       VARCHAR(8) NOT NULL,
    verificador       VARCHAR(1) NOT NULL,
    primer_nombre     VARCHAR(50) NOT NULL,
    segundo_nombre      VARCHAR(50) NOT NULL,
    primer_apellido     VARCHAR(50) NOT NULL,
    segundo_apellido    VARCHAR(50) NOT NULL,
    genero              VARCHAR(1) NOT NULL
);

ALTER TABLE persona
ADD CONSTRAINT pk_persona
PRIMARY KEY (run_persona);

CREATE TABLE cliente (
    run_cliente         VARCHAR(8) NOT NULL
);

ALTER TABLE cliente
ADD CONSTRAINT pk_cliente
PRIMARY KEY (run_cliente);

ALTER TABLE cliente
ADD CONSTRAINT fk_cliente_persona
FOREIGN KEY (run_cliente)
REFERENCES persona (run_persona);

CREATE TABLE tecnico (
    id_tecnico          INT(5) NOT NULL,
    run_tecnico         VARCHAR(8) NOT NULL UNIQUE
);

ALTER TABLE tecnico
ADD CONSTRAINT pk_tecnico
PRIMARY KEY (id_tecnico);

ALTER TABLE tecnico
ADD CONSTRAINT fk_tecnico_persona
FOREIGN KEY (run_tecnico)
REFERENCES persona (run_persona);

CREATE TABLE tecnico_especialidad (
    id_tecnico          INT(5) NOT NULL,
    especialidad            VARCHAR(30) NOT NULL
);

ALTER TABLE tecnico_especialidad
ADD CONSTRAINT pk_tecnico_especialidad
PRIMARY KEY (id_tecnico, especialidad);

ALTER TABLE tecnico_especialidad
ADD CONSTRAINT fk_tecnico_especialidad_tecnico
FOREIGN KEY (id_tecnico)
REFERENCES tecnico (id_tecnico);

CREATE TABLE ticket (
    numero_ticket           VARCHAR(9) NOT NULL,
    fecha_creacion          DATE NOT NULL,
    hora_creacion           TIME NOT NULL,
    descripcion             VARCHAR(5000) NOT NULL,
    prioridad           VARCHAR(15) NOT NULL,
    estado          VARCHAR(15) NOT NULL,
    tipo_ticket         VARCHAR(20) NOT NULL,
    run_cliente         VARCHAR(8) NOT NULL,
    id_tecnico_creador          INT(5) NOT NULL,
    id_tecnico_responsable          INT(5) NOT NULL
);

ALTER TABLE ticket
ADD CONSTRAINT pk_ticket
PRIMARY KEY (numero_ticket);

ALTER TABLE ticket
ADD CONSTRAINT fk_ticket_cliente
FOREIGN KEY (run_cliente)
REFERENCES cliente (run_cliente);

ALTER TABLE ticket
ADD CONSTRAINT fk_ticket_tecnico_creador
FOREIGN KEY (id_tecnico_creador)
REFERENCES tecnico (id_tecnico);

ALTER TABLE ticket
ADD CONSTRAINT fk_ticket_tecnico_responsable
FOREIGN KEY (id_tecnico_responsable)
REFERENCES tecnico (id_tecnico);

CREATE TABLE ticket_antivirus (
    numero_ticket           VARCHAR(9) NOT NULL,
    version_antivirus           VARCHAR(30) NOT NULL,
    version_motor           VARCHAR(30) NOT NULL,
    version_virus_definition            VARCHAR(30) NOT NULL,
    fecha_ultima_actualizacion          DATE NOT NULL,
    proteccion_tiempo_real          BOOL NOT NULL,
    porcentaje_uso_cpu          DOUBLE NOT NULL,
    uso_memoria         DOUBLE NOT NULL,
    plan_cliente            VARCHAR(200) NOT NULL,
    categoria_problema          VARCHAR(30) NOT NULL,
    categoria_malware           VARCHAR(30)
);

ALTER TABLE ticket_antivirus
ADD CONSTRAINT pk_ticket_antivirus
PRIMARY KEY (numero_ticket);

ALTER TABLE ticket_antivirus
ADD CONSTRAINT fk_ticket_antivirus_ticket
FOREIGN KEY (numero_ticket)
REFERENCES ticket (numero_ticket) ON DELETE CASCADE;

CREATE TABLE ticket_bd (
    numero_ticket           VARCHAR(9) NOT NULL,
    nombre_producto         VARCHAR(500) NOT NULL,
    version_producto            VARCHAR(30) NOT NULL,
    codigo_error_sql            VARCHAR(50) NOT NULL,
    mensaje_error           VARCHAR(5000) NOT NULL,
    sistema_operativo           VARCHAR(100) NOT NULL,
    identificador_licencia          VARCHAR(100) NOT NULL
);

ALTER TABLE ticket_bd
ADD CONSTRAINT pk_ticket_bd
PRIMARY KEY (numero_ticket);

ALTER TABLE ticket_bd
ADD CONSTRAINT fk_ticket_bd_ticket
FOREIGN KEY (numero_ticket)
REFERENCES ticket (numero_ticket) ON DELETE CASCADE;

CREATE TABLE ticket_tender (
    numero_ticket           VARCHAR(9) NOT NULL,
    sistema_operativo           VARCHAR(200) NOT NULL,
    edicion_producto            VARCHAR(200) NOT NULL,
    version_producto            VARCHAR(30) NOT NULL,
    fabricante_gpu              VARCHAR(100) NOT NULL
);

ALTER TABLE ticket_tender
ADD CONSTRAINT pk_ticket_tender
PRIMARY KEY (numero_ticket);

ALTER TABLE ticket_tender
ADD CONSTRAINT fk_ticket_tender_ticket
FOREIGN KEY (numero_ticket)
REFERENCES ticket (numero_ticket) ON DELETE CASCADE;