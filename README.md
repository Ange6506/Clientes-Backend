Proyecto Clientes
    Tecnologías usadas
    - Java
    - Spring Boot
    - Maven
    - MySQL
Antes de ejecutar el proyecto debes tener instalado:
- Java 17 o 21
- XAMPP
- IntelliJ IDEA Community


Configuración Base de Datos
Abrir XAMPP
Iniciar:
- Apache
- MySQL

Abrir en el navegador:
http://localhost/phpmyadmin/

Crear la base de datos ejecutando el siguiente script:
CREATE DATABASE IF NOT EXISTS Clientes;
USE Clientes;

CREATE TABLE customers (
id BIGINT AUTO_INCREMENT PRIMARY KEY,
full_name VARCHAR(255) NOT NULL,
email VARCHAR(255) NOT NULL UNIQUE,
phone VARCHAR(50),
is_active BOOLEAN,
created_at DATETIME
);

CREATE TABLE orders (
id BIGINT AUTO_INCREMENT PRIMARY KEY,
customer_id BIGINT NOT NULL,
order_number VARCHAR(100),
status ENUM('CREATED', 'PAID', 'CANCELLED'),
total_amount DECIMAL(10,2),
notes VARCHAR(255),
created_at DATETIME,
FOREIGN KEY (customer_id) REFERENCES customers(id)
);

continuar para crear las tablas.


Configuración del Backend
Crear proyecto Spring Boot:
- Configuración | Valor 
- Project | Maven
- Language | Java 
- Spring Boot | Última versión estable
- Group | com.example 
- Artifact | Backend
- Packaging | Jar
- Java | 17 o 21

Dependencias necesarias
- Spring Web
- Spring Data JPA
- MySQL Driver
- Lombok
  
  Descargar el proyecto, descomprimir y abrirlo en IntelliJ IDEA Community.

Correr el Backend:
.\mvnw.cmd spring-boot:run



