# Sabor Gourmet · Panel de Gestión (Eval3_FernandoMas)

Aplicación web (Spring Boot + Thymeleaf) para la gestión de un restaurante: menú de platos, inventario de insumos y mesas, con autenticación y autorización por roles.

## Características

- Autenticación con Spring Security y login personalizado (`/login`).
- Autorización por rol para secciones:
  - `/platos/**`: ADMIN, COCINERO
  - `/inventario/**`: ADMIN
  - `/mesas/**`: MOZO, ADMIN
  - `/pedidos/**`: MOZO, COCINERO, ADMIN
  - `/ventas/**`: CAJERO, ADMIN
- Vistas modernas con Thymeleaf y CSS en `/static/css`.
- CRUD básico:
  - Platos: listar, crear, editar, eliminar.
  - Inventario (Insumos): listar, crear, editar, eliminar.
  - Mesas: listar, crear, editar, eliminar.
- Protección CSRF habilitada en formularios.

## Stack

- Java 17+
- Spring Boot 3.x (Spring Security 6, Spring Data JPA)
- Thymeleaf
- MySQL / MariaDB
- Maven

## Estructura de paquetes (resumen)

- `controller/`: controladores MVC (`AuthController`, `HomeController`, `PlatoController`, `InventarioController`, `MesaController`).
- `entity/`: entidades JPA (`Usuario`, `Plato`, `Insumo`, `Mesa`, ...).
- `repository/`: repositorios Spring Data JPA.
- `service/`: servicios de dominio.
- `security/`: configuración de seguridad y `CustomUserDetailsService`.
- `resources/templates/`: vistas Thymeleaf.
- `resources/static/css/`: estilos (`dashboard.css`, `platos.css`, `inventario.css`, `mesas.css`, `ventas.css`, `login.css`, `forms.css`).

## Configuración

Editar `src/main/resources/application.properties`:

```
spring.datasource.url=jdbc:mysql://localhost:3306/sabor_gourmet?useSSL=false&serverTimezone=America/Lima
spring.datasource.username=root
spring.datasource.password=

spring.jpa.hibernate.ddl-auto=none
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect
spring.jpa.hibernate.naming.physical-strategy=org.hibernate.boot.model.naming.PhysicalNamingStrategyStandardImpl
spring.jpa.properties.hibernate.globally_quoted_identifiers=true

server.port=8080
```

Importar el script SQL de la base de datos en `sabor_gourmet` (tablas: `Usuario`, `Plato`, `Insumo`, `Mesa`, etc.).

### Seguridad

- Login: `/login` (formulario en `templates/login.html`).
- Logout: enlace `/logout` (redirige a `/login`).
- UserDetailsService: consulta a `Usuario` por `nombreUsuario` y mapea `rol` -> `ROLE_*`.
- PasswordEncoder (desarrollo): `NoOpPasswordEncoder` para aceptar contraseñas en texto plano según los datos de la BD.
  - Recomendado en producción: cambiar a `BCryptPasswordEncoder` y guardar contraseñas con hash.

## Ejecutar

Requisitos: Java 17+, Maven, MySQL en ejecución con BD `sabor_gourmet` cargada.

1) Instalar dependencias y correr la app:

```
mvn spring-boot:run
```

2) Abrir en el navegador:

- App: http://localhost:8080/
- Login: http://localhost:8080/login

## Rutas principales

- `GET /` → Dashboard (index).
- `GET /login` → Página de inicio de sesión.
- Platos
  - `GET /platos` → Listado
  - `GET /platos/nuevo` → Form crear
  - `POST /platos/guardar` → Guardar crear/editar
  - `GET /platos/editar/{id}` → Form editar
  - `GET /platos/eliminar/{id}` → Confirmación
  - `POST /platos/eliminar/{id}` → Eliminar
- Inventario (Insumos)
  - `GET /inventario` → Listado
  - `GET /inventario/nuevo` → Form crear
  - `POST /inventario/guardar` → Guardar crear/editar
  - `GET /inventario/editar/{id}` → Form editar
  - `GET /inventario/eliminar/{id}` → Confirmación
  - `POST /inventario/eliminar/{id}` → Eliminar
- Mesas
  - `GET /mesas` → Listado
  - `GET /mesas/nuevo` → Form crear
  - `POST /mesas/guardar` → Guardar crear/editar
  - `GET /mesas/editar/{id}` → Form editar
  - `GET /mesas/eliminar/{id}` → Confirmación
  - `POST /mesas/eliminar/{id}` → Eliminar

## UI y estilos

- Layout y tipografías en `dashboard.css`.
- Estilos específicos por módulo: `platos.css`, `inventario.css`, `mesas.css`, `ventas.css`, `login.css`.
- Estilos de formularios modernos en `forms.css` (inputs, grid, botones, confirmaciones).

## Troubleshooting

- Error de tabla/columna por mayúsculas/minúsculas o `ñ`:
  - Asegúrate de tener:
    - `spring.jpa.hibernate.naming.physical-strategy=...PhysicalNamingStrategyStandardImpl`
    - `spring.jpa.properties.hibernate.globally_quoted_identifiers=true`
  - La tabla se llama `Usuario` (no `usuario`) y la columna `contraseña` requiere comillas.
- `login?error` después de ingresar credenciales:
  - Verifica que las contraseñas en BD estén en texto plano si usas `NoOpPasswordEncoder`.
  - Cambia a BCrypt si migras a hashes.
- 403 en formularios POST:
  - Confirma que los formularios incluyen el token CSRF (añadido en las vistas por defecto).

## Notas de producción

- Cambiar `NoOpPasswordEncoder` por `BCryptPasswordEncoder`.
- Configurar variables de entorno para credenciales de BD.
- Revisar reglas de autorización según requerimientos reales.

## Licencia

Uso académico/educativo para la evaluación y práctica de desarrollo web con Spring Boot.
