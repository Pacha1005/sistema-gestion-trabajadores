# 🏗️ Sistema de Gestión de Trabajadores - Minera Naylamp S.A.C.

![Java](https://img.shields.io/badge/Java-17-orange?style=flat&logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.6-brightgreen?style=flat&logo=spring-boot)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue?style=flat&logo=mysql)
![JWT](https://img.shields.io/badge/JWT-Enabled-black?style=flat&logo=jsonwebtokens)

Sistema web empresarial para la gestión integral del personal minero, desarrollado con **Spring Boot 3.5.6**, implementando autenticación segura con **JWT** y **Spring Security**, control de acceso basado en roles (RBAC) y operaciones CRUD completas.

---

## 📋 Características Principales

- ✅ Autenticación con JWT (JSON Web Tokens)
- ✅ Autorización basada en roles (ADMIN/USER)
- ✅ CRUD completo de trabajadores
- ✅ Validación multinivel de datos
- ✅ Interfaz responsive con Thymeleaf + Bootstrap 5
- ✅ Persistencia segura en MySQL con Spring Data JPA
- ✅ Contraseñas encriptadas con BCrypt

---

## 🛠️ Stack Tecnológico

### Backend
- **Spring Boot** 3.5.6
- **Spring Security** 6.4.x
- **Spring Data JPA** 3.5.x
- **JWT (jjwt)** 0.12.3
- **Hibernate** 6.6.x
- **MySQL Connector** 8.4.0

### Frontend
- **Thymeleaf** 3.1.x
- **Bootstrap** 5.3
- **JavaScript ES6+**
- **Font Awesome** 6.x

### Herramientas
- **Java** 17 (OpenJDK)
- **Maven** 3.11.0
- **Lombok** 1.18.40

---

## 📦 Requisitos Previos

Asegúrate de tener instalado:

- ☕ **Java JDK 17 o superior** - [Descargar Adoptium JDK](https://adoptium.net/)
- 🗄️ **MySQL 8.0 o superior** - [Descargar MySQL](https://dev.mysql.com/downloads/mysql/)
- 📦 **Maven 3.6+** (opcional, el proyecto incluye Maven Wrapper)
- 💻 **IDE:** IntelliJ IDEA, Eclipse o VS Code (recomendado)

---

## 🚀 Instalación y Despliegue

### **Paso 1: Clonar el Repositorio**

git clone https://github.com/Pacha1005/sistema-gestion-trabajadores.git
cd sistema-gestion-trabajadores

text

### **Paso 2: Configurar MySQL**

#### 2.1 Iniciar MySQL

En Windows
net start MySQL80

-- Conectar a MySQL
mysql -u root -p

-- Crear base de datos
CREATE DATABASE mina_naylamp
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;
Configuración de Base de Datos
spring.datasource.url=jdbc:mysql://localhost:3306/mina_naylamp?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=TU_CONTRASEÑA_MYSQL_AQUI
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
Puerto del servidor
server.port=8080

text

> ⚠️ **IMPORTANTE:** Cambia `TU_CONTRASEÑA_MYSQL_AQUI` por tu contraseña real de MySQL.

### **Paso 4: Compilar el Proyecto**

mvnw.cmd clean install


Deberías ver:

[INFO] BUILD SUCCESS

### **Paso 5: Ejecutar la Aplicación**

#### Opción A: Modo Desarrollo (con Maven)

mvn spring-boot:run

#### Opción B: Desde tu IDE

- **IntelliJ IDEA:** Clic derecho en `TareaApplication.java` → Run
- **Eclipse:** Clic derecho en el proyecto → Run As → Spring Boot App

### **Paso 6: Verificar Despliegue Exitoso**

Deberías ver en la consola:

. ____ _ __ _ _
/\ / ' __ _ () __ __ _ \ \ \
( ( )__ | '_ | '| | ' / ` | \ \ \
\/ __)| |)| | | | | || (| | ) ) ) )
' || .__|| ||| |_, | / / / /
=========||==============|/=////
:: Spring Boot :: (v3.5.6)

...
2025-12-11 15:00:00.123 INFO 12345 --- [main] o.s.b.w.embedded.tomcat.TomcatWebServer : Tomcat started on port(s): 8080 (http)
2025-12-11 15:00:00.456 INFO 12345 --- [main] com.utp.tarea.TareaApplication : Started TareaApplication in 5.678 seconds
✔ Usuario ADMIN creado: admin / admin123

text

### **Paso 7: Acceder a la Aplicación**

Abre tu navegador y ve a:

http://localhost:8080

text

---
---

## 👤 Autor

**GRUPO 1**  
Estudiantes de Ingeniería de Sistemas  
Universidad Tecnológica del Perú  

- GitHub: [@Pacha1005](https://github.com/Pacha1005)
- Proyecto: Sistema de Gestión de Trabajadores - Minera Naylamp S.A.C.

---

## 📄 Licencia

Este proyecto fue desarrollado con fines académicos para la asignatura de **Marcos de Desarrollo Web** de la Universidad Tecnológica del Perú.

---

## 🙏 Agradecimientos

- **Universidad Tecnológica del Perú** - Por la formación académica

## 📞 Soporte

Si encuentras algún problema o tienes preguntas:

1. Revisa la sección [Solución de Problemas](#-solución-de-problemas-comunes)
2. Abre un [Issue](https://github.com/Pacha1005/sistema-gestion-trabajadores/issues)
3. Consulta la documentación oficial de [Spring Boot](https://spring.io/projects/spring-boot)

---

⭐ Si este proyecto te fue útil, considera darle una estrella en GitHub!
