JPA-DAO JulioS
===============

Proyecto Maven de ejemplo con JPA (Jakarta) y Hibernate 7 conectado a PostgreSQL.

Requisitos:
- Java 17 (JDK)
- Maven
- PostgreSQL corriendo en localhost:5432 con una BD llamada 'bibliodb'
  Usuario: postgres
  Contraseña: 123456

Pasos para ejecutar en IntelliJ IDEA:
1. Descomprime el zip y abre la carpeta del proyecto en IntelliJ (Open).
2. IntelliJ detectará el proyecto Maven; espera a que descargue dependencias.
3. Asegúrate de tener el plugin Lombok instalado y habilitado en IntelliJ.
4. Ejecuta: Maven -> Lifecycle -> clean, install (o usa mvn clean install).
5. Corre la clase run.Main (Run 'Main.main()').
6. Revisa la consola: verás operaciones de insert/list/edit/delete sobre Autor, Categoria y Libro.

Nota: persistence.xml está configurado para crear/actualizar tablas automáticamente (hibernate.hbm2ddl.auto=update).
