# Agenda de eventos culturales — Tipo A
Java 21, JavaFX 21.0.6, Maven, MySQL 8.0.16+.

1. Ejecuta Tipo_A_Cultura.sql una vez en un esquema sin estas tablas.
2. Abre pom.xml en IntelliJ IDEA como Maven. JDK 21. Reload All Maven Projects.
3. Run > Edit Configurations > Launcher: agrega MYSQL_USER y MYSQL_PASSWORD con tus credenciales de MySQL.
   MYSQL_URL opcional: jdbc:mysql://localhost:3306/repaso_cultura
4. Ejecuta Launcher.java. Alternativa con variables de entorno configuradas: mvn clean javafx:run.
5. Login de demostración: cultura / cultura123 o agenda / agenda123.
6. El script carga 5 registros. Sigue la guía Word. No publiques credenciales reales.

La autenticación SHA2 sin sal y la conexión directa son simplificaciones didácticas de laboratorio;
no son apropiadas para producción.

## Base
Contiene FXML, conexión, modelo, excepción y métodos TODO. Sigue la guía; no permite acceso hasta completar el login.
