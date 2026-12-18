# Результат перевірки збірки

- Java compilation: 23 main source files, release 17 — successful.
- JUnit 5: 4 tests, 0 failures, 0 errors.
- Maven WAR packaging: successful (`target/theatre-tickets.war`).
- Apache Tomcat 10.1 smoke checks: `/login` GET=200, `/register` GET=200; POST without CSRF token=403.
- MySQL Workbench connected to the saved local instance; `theatre_tickets` schema created successfully and refreshed in the schema browser.
- Database verification: 6 tables; `hall`=1, `seat`=96, `play`=3, `showtime`=9, `app_user`=2, `ticket`=0; `show_occupancy` view created.
- The separate least-privilege application account from `app-user.sql` has not been created; configure that account and `APP_DB_*` environment variables before using database-backed web routes.
