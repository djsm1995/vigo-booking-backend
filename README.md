Vigo Booking API 🚕
Backend robusto para la gestión de reservas y geolocalización de conductores en tiempo real. 
Este proyecto utiliza Arquitectura Hexagonal (Ports & Adapters) para garantizar un desacoplamiento 
total entre la lógica de negocio y la infraestructura (Base de Datos, API Rest).

🚀 Tecnologías Utilizadas
Java 21 & Spring Boot 3.2.4

MySQL 8.0 (Dockerizado)

MapStruct (Mapeo de entidades)

OpenAPI Generator (Diseño Contract-First con YAML)

Lombok (Reducción de código boilerplate)

Docker & Docker Compose

🛠️ Cómo Levantar el Proyecto
Sigue estos pasos para tener el entorno corriendo en tu máquina local:

Clonar el repositorio:

Bash
git clone https://github.com/tu-usuario/vigo-booking.git
cd vigo-booking
Construir y levantar contenedores:

Bash
docker-compose up -d --build
Acceder a la documentación (Swagger):
Una vez levantado, abre tu navegador en:
http://localhost:8081/swagger-ui/index.html

📥 Configuración de Datos de Prueba (Seed)
Para probar los endpoints de conductores, necesitas insertar datos manualmente en la base de datos de Docker. Ejecuta los siguientes comandos en tu terminal:

1. Entrar al contenedor de MySQL:

2. docker exec -it vigo-mysql mysql -u root -p
(Ingresa la contraseña configurada en tu docker-compose.yml)

2. Insertar conductores iniciales:

USE vigo_db;

INSERT INTO users (dni, password, type) VALUES
('77777777', '123456', 'DRIVER'),
('88888888', '123456', 'DRIVER');

-- Verificar la creación
SELECT id, dni, type FROM users;

📋 Próximos Pasos (Roadmap)
El proyecto se encuentra en una fase activa de desarrollo. Estas son las tareas pendientes:

[ ] CI/CD con Jenkins: Configurar el pipeline para automatizar el build y despliegue.

[ ] Pruebas con Testcontainers: Implementar tests de integración reales levantando un MySQL efímero.

[ ] Cálculo de Cercanía: Implementar lógica geoespacial para encontrar conductores en un radio de 5km.

[ ] Seguridad: Implementar Spring Security con JWT para la autenticación de usuarios.

[ ] GitHub Actions: Configurar validación de Pull Requests.

📐 Estructura del Proyecto
domain: Lógica de negocio e interfaces de repositorios.

infrastructure: Adaptadores de persistencia (JPA), controladores REST y configuraciones.

application: Casos de uso que orquestan el flujo de la app.