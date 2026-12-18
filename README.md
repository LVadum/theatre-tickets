# Театральна афіша — варіант 5

Навчальна вебсистема продажу квитків до театру. Java 17+, Jakarta Servlet/JSP/JSTL, JDBC, MySQL 8+, Maven WAR. Інтерфейс локалізований українською.

## Що реалізовано

- публічна афіша з пошуком вистави та фільтром за датою (GET);
- вибір місця за схемою зали й атомарне бронювання; база має унікальне обмеження на пару «сеанс–місце», тому подвійне бронювання не проходить;
- реєстрація глядача, вхід і вихід; паролі зберігаються як BCrypt-хеші;
- ролі ADMIN, CASHIER, VIEWER; фільтр сесії та перевірка прав на кожному захищеному URL;
- CRUD вистав і сеансів адміністратора;
- робоче місце касира для зміни статусу квитка та звіт про заповненість;
- PreparedStatement, серверна валідація, CSRF-токен для форм, заголовки безпеки, пул HikariCP;
- адаптивна верстка; схема зали генерується з таблиці місць;
- SQL-скрипт створює п’ять предметних таблиць (без `app_user`), зв’язки та view звіту.

## Вимоги

- JDK 17 або новіший (на цьому комп’ютері доступний JDK 21);
- MySQL Server 8.0 або новіший;
- Apache Tomcat 10.1+ (Jakarta Servlet 6);
- Eclipse IDE for Enterprise Java and Web Developers із Maven integration.

## Налаштування MySQL

1. Відкрийте `src/main/resources/db/schema.sql` у MySQL Workbench і виконайте весь файл. Він створює базу `theatre_tickets`, зал на 96 місць, приклади вистав і сеансів та демо-ролі.
2. Виконайте `src/main/resources/db/app-user.sql`. Для середовища розробки замініть `SET_A_STRONG_PASSWORD_HERE` у SQL-скрипті на власний сильний пароль користувача `theatre_app`. Задайте той самий пароль у `APP_DB_PASSWORD`; не зберігайте його у проєкті.
3. Налаштуйте середовище запуску Tomcat:

```text
APP_DB_URL=jdbc:mysql://localhost:3306/theatre_tickets?useUnicode=true&characterEncoding=UTF-8&serverTimezone=Europe/Kyiv
APP_DB_USER=theatre_app
APP_DB_PASSWORD=<ваш пароль>
```

У Windows можна задати змінні у властивостях конфігурації сервера Eclipse. Не зберігайте продукційний пароль у репозиторії.

## Імпорт і запуск у Eclipse

1. `File → Import → Maven → Existing Maven Projects`, виберіть папку проєкту й підтвердьте імпорт.
2. Встановіть JDK 17+ як Installed JRE: `Window → Preferences → Java → Installed JREs`.
3. Додайте Tomcat 10.1 через `Window → Preferences → Server → Runtime Environments → Add`.
4. У Servers створіть Tomcat 10.1, додайте цей Maven web-проєкт і вкажіть змінні середовища вище в конфігурації запуску.
5. Запустіть сервер. Відкрийте `http://localhost:8080/theatre-tickets/shows`.

Альтернативно з командного рядка: `mvn clean test package`, далі скопіювати `target/theatre-tickets.war` у `TOMCAT_HOME/webapps/` і запустити Tomcat.

## Демо-доступ

Пароль для демонстраційних ролей: `demo123`.

| Роль | Email | Можливості |
|---|---|---|
| Адміністратор | `admin@theatre.local` | CRUD вистав/сеансів, доступ касира й звіту |
| Касир | `cashier@theatre.local` | Статуси квитків і звіт заповненості |
| Глядач | Зареєструйтеся самостійно | Афіша, вибір місця, особисті квитки |

Демо-паролі призначені лише для локальної перевірки. Замініть обидва облікові записи або хеші до публічного розгортання.

## Маршрути

| URL | Призначення | Доступ |
|---|---|---|
| `/shows?q=ліс&date=2026-12-20` | Афіша, пошук і дата | Публічний |
| `/booking?show=1` | План зали | Публічний; бронювання після входу |
| `/account/tickets` | Квитки глядача | Авторизований |
| `/admin/plays` | Керування виставами | ADMIN |
| `/admin/shows` | Керування сеансами | ADMIN |
| `/cashier/tickets` | Каса, квитки | CASHIER, ADMIN |
| `/cashier/report` | Заповненість сеансів | CASHIER, ADMIN |

## Структура

`model` — POJO/records, `dao` — JDBC/SQL, `web` — сервлети та фільтри, `WEB-INF/views` — JSP + JSTL, `src/main/resources/db` — схема й роль БД. JSP не містять Java-скриплетів.

## Перевірки

Автоматизовані перевірки: `mvn test`; пакетування: `mvn clean package`. Тест-кейси та результати описані в пояснювальній записці. Для повної перевірки бронювання потрібен запущений MySQL із виконаними SQL-скриптами й Tomcat 10.1.

