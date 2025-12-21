# ⚽ UPL Manager (RGR Project)

Веб-додаток на Java Spring Boot для керування спортивними клубами, гравцями та їхніми амплуа. Розроблено в рамках розрахунково-графічної роботи.

## 📋 Функціонал
* **Авторизація:** Вхід у систему з розділенням прав (User/Admin).
* **Керування даними:**
    * Перегляд списку клубів, амплуа та гравців.
    * Додавання нових записів.
    * Редагування існуючих записів.
    * Видалення записів (тільки для Admin).
* **Інтерфейс:** Зручний UI з використанням Thymeleaf та CSS.

## 🛠️ Технології
* **Backend:** Java 17, Spring Boot (Web, Security, JDBC).
* **Database:** PostgreSQL (Docker).
* **Frontend:** Thymeleaf, HTML5, CSS3.
* **Tools:** Maven, VS Code.

## 🚀 Як запустити
1. Запустіть базу даних у Docker:
   ```bash
   docker start postgresql pgadmin
2. Запустіть додаток через Maven:
./mvnw spring-boot:run
3. Відкрийте браузер: http://localhost:8080
