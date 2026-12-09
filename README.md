# Epicentro Gourmet - TP Grupal Hito 2 y 3 (Spring Boot)

Orientación a Objetos II - UNLa - 2026

## Grupo 11

| Integrante | Usuario de GitHub |
|---|---|
| Santiago Saitz | [@santiimagine](https://github.com/santiimagine) |
| Francisco Robles Acuña | [@Francisco-Robles](https://github.com/Francisco-Robles) |
| Nicolás Campusano | [@NicoPro03](https://github.com/NicoPro03) |
| Emanuel Sotelo | [@EmaNicoSotelo](https://github.com/EmaNicoSotelo) |

## Diagrama de clases

[Diagrama_de_clases_HITO2](docs/diagrama/diagrama-clases.png)

## Cómo correr la aplicación

Requisitos: Java 17, MySQL 8 y un IDE (IntelliJ IDEA). El proyecto usa Maven.

1. **Crear la base de datos.** En MySQL ejecutar:

   ```sql
   CREATE DATABASE IF NOT EXISTS epicentro_gourmet CHARACTER SET utf8mb4;
   ```

2. **Configurar las variables de entorno** en la configuración de ejecución del IDE
   (Run > Edit Configurations > Environment variables), separadas por punto y coma:

   ```
   DB_URL=jdbc:mysql://localhost:3306/epicentro_gourmet;DB_USERNAME=su_usuario;DB_PASSWORD=su_contraseña;MAIL_USERNAME=usuario_mail;MAIL_PASSWORD=contraseña_mail
   ```

   `MAIL_USERNAME` y `MAIL_PASSWORD` son las credenciales de una cuenta de Gmail (la contraseña tiene que ser una *contraseña de aplicación*). Se usan para enviar el mail al dar de alta un empleado.
   Para solo levantar la aplicación se pueden poner valores cualquiera: arranca igual, pero el alta de empleados no podrá enviar el mail.

3. **Levantar la aplicación** ejecutando `EpicentroGourmetApplication`
   (http://localhost:8080). La primera vez, Hibernate crea las tablas automáticamente.

4. **Cargar los datos iniciales.** Con la aplicación ya levantada una vez, ejecutar en MySQL
   el script [`sql/epicentro_gourmet_hito2.sql`](sql/epicentro_gourmet_hito2.sql) completo.
   Se puede ejecutar las veces que haga falta: primero borra todos los datos y los vuelve a cargar (cualquier dato cargado a mano desde la aplicación se pierde).
   
5. **Probar el login** con los usuarios que carga el script:

   | Rol | Mail | Contraseña |
   |---|---|---|
   | Administrador | `admin@epicentrogourmet.com` | `admin1234` |
   | Responsable | `lucia.fernandez@example.com` | `test1234` |
   | Empleado (cajero) | `valeria.sosa@example.com` | `test1234` |
   | Empleado (cocinero) | `gabriela.nunez@example.com` | `test1234` |

Notas:
- Si alguien cambia una entidad, debe avisar al grupo: `ddl-auto: update` no borra columnas
  viejas, así que el resto tiene que borrar y recrear su esquema.
- Cada integrante usa su propia base local. Las contraseñas y variables de entorno no se suben al repositorio.

## Estructura del proyecto

```
src/main/java/com/unla/epicentrogourmet
  configuration/    Configuración de Spring: seguridad (login y rutas por rol), ModelMapper y OpenAPI (Swagger)
  controllers/      Reciben las URLs, piden datos a los services y devuelven la vista
    controllers/api/v1/  Controladores REST de la API
  dtos/             DTOs que viajan a las vistas
  entities/         Entidades JPA
  helpers/          ViewRouteHelper (rutas y vistas), Constantes (valores de negocio)
  repositories/     Acceso a la base de datos (IxxxRepository, Spring Data JPA)
  services/         Lógica de negocio (IxxxService); las clases están en implementation/
src/main/resources/templates   Vistas Thymeleaf
sql/                           Scripts de base de datos
docs/diagrama/                 Diagrama de clases
```

## Registro de actualizaciones

Cada actualización del repositorio debe registrarse en la siguiente tabla, indicando el caso de uso realizado y el responsable.

| Fecha | Caso de uso                                                                                                 | PR                                                                        | Responsable |
|---|-------------------------------------------------------------------------------------------------------------|---------------------------------------------------------------------------|---|
| 13/10/2026 | Base del proyecto (entidades, seguridad, página de inicio y script de datos)                                | [#1](https://github.com/santiimagine/TPGrupalOO2Hito2Grupo11/pull/1)      | Nicolás Campusano |
| 16/10/2026 | Empleado: Ver información & actualidad                                                                      | [#2 y #3](https://github.com/santiimagine/TPGrupalOO2Hito2Grupo11/pull/2) | Santiago Saitz |
| 16/10/2026 | Registro de unidad de venta con responsable                                                                 | [#4](https://github.com/santiimagine/TPGrupalOO2Hito2Grupo11/pull/4)      | Nicolás Campusano |
| 17/10/2026 | Administrador 1 - 2: Ver festivales y unidades de venta de un festival                                      | [#5](https://github.com/santiimagine/TPGrupalOO2Hito2Grupo11/pull/5)      | Nicolás Campusano |
| 19/10/2026 | Administrador 3: Ranking UnidadesVenta - Responsable 5: Reporte Recaudacion                                 | [#6](https://github.com/santiimagine/TPGrupalOO2Hito2Grupo11/pull/6)      | Nicolás Campusano |
| 20/10/2026 | Administrador 4: Unidades con Mayor Canon - Responsable 3: Cálculo de Canon                                 | [#7](https://github.com/santiimagine/TPGrupalOO2Hito2Grupo11/pull/7)      | Nicolás Campusano |
| 20/10/2026 | Empleado: Liquidación de Haberes y Descargar Recibo de Sueldo                                               | [#9](https://github.com/santiimagine/TPGrupalOO2Hito2Grupo11/pull/9)      | Santiago Saitz |
| 20/10/2026 | Responsable (Flujo 4): Alta de platos                                                                       | [#10](https://github.com/santiimagine/TPGrupalOO2Hito2Grupo11/pull/10)    | Emanuel Sotelo |
| 20/10/2026 | Responsable 2 (filtros): Listado y filtrado de platos                                                       | [#11](https://github.com/santiimagine/TPGrupalOO2Hito2Grupo11/pull/11)    | Emanuel Sotelo |
| 20/10/2026 | Responsable 8: Plato Estrella                                                                               | [#12](https://github.com/santiimagine/TPGrupalOO2Hito2Grupo11/pull/12)    | Emanuel Sotelo |
| 20/10/2026 | Responsable 6: Cálculo de Rentabilidad Neta                                                                 | [#13](https://github.com/santiimagine/TPGrupalOO2Hito2Grupo11/pull/13)    | Emanuel Sotelo |
| 20/10/2026 | Responsable 7: Cálculo de Rentabilidad Neta entre dos fechas                                                | [#14](https://github.com/santiimagine/TPGrupalOO2Hito2Grupo11/pull/14)    | Emanuel Sotelo |
| 20/10/2026 | Responsable (CU individual): Rentabilidad por plato (ranking de platos por ganancia)                        | [#15](https://github.com/santiimagine/TPGrupalOO2Hito2Grupo11/pull/15)    | Emanuel Sotelo |
| 21/10/2026 | Responsable (CU individual): Modificar plato y baja lógica con reactivación                                 | [#16](https://github.com/santiimagine/TPGrupalOO2Hito2Grupo11/pull/16)    | Emanuel Sotelo |
| 21/10/2026 | Responsable (CU individual): Ventas por día                                                                 | [#17](https://github.com/santiimagine/TPGrupalOO2Hito2Grupo11/pull/17)    | Emanuel Sotelo |
| 21/10/2026 | Empleado: Cerrar Caja                                                                                       | [#18](https://github.com/santiimagine/TPGrupalOO2Hito2Grupo11/pull/18)    | Santiago Saitz |
| 22/10/2026 | Administrador (CU individual): Resumen economico de un festival                                             | [#20](https://github.com/santiimagine/TPGrupalOO2Hito2Grupo11/pull/20)    | Nicolás Campusano |
| 22/10/2026 | Empleado (CU individual): Recibo de sueldo en PDF (con vista previa)                                        | [#22](https://github.com/santiimagine/TPGrupalOO2Hito2Grupo11/pull/22)    | Santiago Saitz |
| 23/10/2026 | Administrador (CU individual): Personal de una unidad de venta                                              | [#23](https://github.com/santiimagine/TPGrupalOO2Hito2Grupo11/pull/23)    | Nicolás Campusano |
| 24/10/2026 | Empleado (CU individual): Cerrar Caja (con vista previa)                                                    | [#24](https://github.com/santiimagine/TPGrupalOO2Hito2Grupo11/pull/24)    | Santiago Saitz |
| 25/10/2026 | Responsable 1 (ABM): Listado, alta con envío de mail, modificación, baja lógica y reactivación de empleados | [#25](https://github.com/santiimagine/TPGrupalOO2Hito2Grupo11/pull/25)    | Francisco Robles Acuña |
| 26/10/2026 | Responsable 2 (filtros): Listado y filtrado de empleados por texto, fecha, tipo o unidad                    | [#26](https://github.com/santiimagine/TPGrupalOO2Hito2Grupo11/pull/26)    | Francisco Robles Acuña |
| 27/10/2026 | Responsable (corrección): Botón Volver al menú en las pantallas de platos y rentabilidad                    | [#28](https://github.com/santiimagine/TPGrupalOO2Hito2Grupo11/pull/28)    | Emanuel Sotelo         |
| 28/10/2026 | Empleado: Alta de pedido (solo cajeros, suma el total a la caja del día) | [#29](https://github.com/santiimagine/TPGrupalOO2Hito2Grupo11/pull/29)    | Francisco Robles Acuña |
| 28/10/2026 | Empleado (CU individual): Historial de cajas del cajero | [#30](https://github.com/santiimagine/TPGrupalOO2Hito2Grupo11/pull/30)    | Francisco Robles Acuña |
| 28/10/2026 | Empleado (CU individual): Pedidos del día de la unidad del cajero | [#31](https://github.com/santiimagine/TPGrupalOO2Hito2Grupo11/pull/31)    | Francisco Robles Acuña |
| 30/10/2026 | Empleado: Cerrar Caja - Fix (Visualiza el monto total) | [#32](https://github.com/santiimagine/TPGrupalOO2Hito2Grupo11/pull/32)    | Santiago Saitz |


## ApiRest (Hito 3)

La API REST se documenta y se prueba con Swagger. Con la aplicación levantada, abrir:

http://localhost:8080/swagger-ui/index.html

- Los controladores están en `controllers/api/v1` y todas las rutas empiezan con `/api/v1/`.
- Para poder probarla desde Swagger, la API y su documentación quedan abiertas (sin login).
- Los errores se devuelven como JSON con código 400 (ver `ApiExceptionHandler`).

### Nicolás Campusano

Controlador: `UnidadVentaApiController`

| Endpoint | Descripción | PR |
|---|---|---|
| `POST /api/v1/unidades-venta` | Registra una unidad de venta con su responsable | [#36](https://github.com/santiimagine/TPGrupalOO2Hito2Grupo11/pull/36) |
| `GET /api/v1/unidades-venta` | Lista las unidades de un festival y filtra por tipo, superficie mínima y nombre | [#37](https://github.com/santiimagine/TPGrupalOO2Hito2Grupo11/pull/37) |

### Santiago Saitz

Controlador: `CajaApiController`

| Endpoint | Descripción | PR |
|---|---|---|
| `POST /api/v1/cajas/cerrar` | Cierre de caja [4 parámetros:  (idCaja, idCajero, idUnidadVenta, fecha)] | [#40](https://github.com/santiimagine/TPGrupalOO2Hito2Grupo11/pull/40) |
| `GET /api/v1/cajas` | Filtrar cajas [4 parámetros: (idUnidadVenta, EstadoCaja, fechaDesde, fechaHasta)] | [#42](https://github.com/santiimagine/TPGrupalOO2Hito2Grupo11/pull/42) |

### Francisco Robles Acuña

Controlador: `EmpleadoApiController`

| Endpoint | Descripción | PR |
|---|---|---|
| `POST /api/v1/empleados` | Da de alta un empleado (cocinero o cajero) en una unidad de venta | [#43](https://github.com/santiimagine/TPGrupalOO2Hito2Grupo11/pull/43) |
| `GET /api/v1/empleados` | Lista los empleados activos de una unidad y filtra por texto, fechas de ingreso y tipo | [#44](https://github.com/santiimagine/TPGrupalOO2Hito2Grupo11/pull/44) |

### Emanuel Sotelo

Controlador: ApiPlatoController

| Endpoint | Descripción | PR |
|---|---|---|
| POST /api/v1/platos | Agrega un plato al menú de una unidad de venta | [#34](https://github.com/santiimagine/TPGrupalOO2Hito2Grupo11/pull/34) |
| GET /api/v1/platos | Lista los platos de una unidad y filtra por nombre, precio mínimo y máximo | [#35](https://github.com/santiimagine/TPGrupalOO2Hito2Grupo11/pull/35) |
