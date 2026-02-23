# Examen 2 Codigo - Microservicio de Consulta SUNAT

Este proyecto es una API REST desarrollada con **Spring Boot** que permite consultar información de empresas mediante su RUC, consumiendo la API de **Decolecta**. Implementa persistencia en base de datos PostgreSQL y un historial de auditoría.

## 1. Configuración de decoleta_token

El sistema requiere un token de autorización para comunicarse con el proveedor. Se ha configurado para leerse desde una variable de entorno por seguridad.

### En Properties (Proyecto):

decolet_token="tu_token_aqui"

### URL de decoleta

decoleta.base-url=https://api.decolecta.com

## 2. Como correr el proyecto


Asegurarse de tener Java 17 y Maven instalados y ejecutar el proyecto en IntellijIdea u otro IDE de su preferencia en Examen2Application

## 3. Scripts de ejemplo

En Postman:
Obtener y Guardar:
GET http://localhost:8080/api/sunat/ruc/20601030013
En la presente imagen debe figurarte correctamente si y solo si ingresaste un RUC valido
![img.png](img.png)

Consulta Historial:
GET http://localhost:8080/api/sunat/ruc/20601030013/consultas
![img_1.png](img_1.png)

Si proporcionas un RUC invalido:
![img_2.png](img_2.png)

## 4. Imagenes Adicionales en base de datos PostgreSQL
![img_3.png](img_3.png)
![img_4.png](img_4.png)

## 5. Script Base de Datos PostgreSQL
### Tabla company

CREATE TABLE company (
id BIGSERIAL PRIMARY KEY,
ruc VARCHAR(11) UNIQUE NOT NULL,
razon_social VARCHAR(255),
estado VARCHAR(50) NOT NULL,
condicion VARCHAR(50) NOT NULL,
direccion TEXT NOT NULL,
ubigeo VARCHAR(10) NOT NULL,
departamento VARCHAR(100) NOT NULL,
provincia VARCHAR(100) NOT NULL,
distrito VARCHAR(100) NOT NULL,
es_agente_retencion BOOLEAN NOT NULL,
es_buen_contribuyente BOOLEAN NOT NULL,
created_at TIMESTAMP WITHOUT TIME ZONE NOT NULL
);
### Tabla consulta
CREATE TABLE consulta (
id BIGSERIAL PRIMARY KEY,
numero_ruc VARCHAR(11) NOT NULL,
resultado VARCHAR(20) NOT NULL,
mensaje_error TEXT,
provider_status_code VARCHAR(10),
created_at TIMESTAMP WITHOUT TIME ZONE NOT NULL,
ruc_id BIGINT,
CONSTRAINT fk_company_consulta
FOREIGN KEY (ruc_id)
REFERENCES company(id)
ON DELETE SET NULL
);