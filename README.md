# GESTO-PORTFOLIO - Gestor de contenido
### 🗂️ GestoPortfolio – Versión inicial

GestoPortfolio es el gestor de contenido de mi portafolio personal, desarrollado con Spring Boot y MySQL. Permite administrar dinámicamente la información mostrada en www.noecer.com

### ✨ Funcionalidades actuales

CRUD completo para las siguientes secciones:
* Características personales
* Información "Sobre mí"
* Habilidades y tecnologías
* Proyectos de mi portafolio

### 🚀 Vista previa en línea

🔗 Acceder a la aplicación (www.noecer.com/gesto-portfolio)
> ⚠️ Acceso restringido.

### 🛠️ Tecnologías utilizadas

* **Frontend**: HTML, CSS3, JavaScript.
* **Backend**: Spring Boot, MySQL.
* **Infraestructura**: VPS propio (Linux).

### 🔗 APIs públicas
Este sistema expone APIs RESTful (desde `DataController`) que son consumidas por mi portafolio en React.

### 📥 Instalación local

1. Clonar el repo:
```
git clone https://github.com/noemi98/gesto_portfolio.git
cd gesto_portfolio
```
2. Configurar la BD:
* Crear la BD en Mysql.
* Copiar el archivo `application-example.properties` a `application.properties`.
* Editar las credenciales de BD:
```
spring.datasource.url=jdbc:mysql://localhost:3306/tu_bd
spring.datasource.username=tu_usuario
spring.datasource.password=tu_password
```
3. Compilar el proyecto:
```
mvn clean install
```
4. Ejecutar el servidor
```
mvn spring-boot:run
```
5. Abrir en navegador: http://localhost:8080

### 📌 Roadmap (Próximas mejoras)

- [ ] Agregar usuario demo con acceso solo lectura.
- [ ] Seguridad con Spring Security + JWT.
- [ ] Tests unitarios.
- [ ] Documentación de API con Swagger/OpenAPI.
- [ ] Despliegue en contenedores (Docker).