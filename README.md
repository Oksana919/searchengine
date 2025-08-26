# 🔍 Поисковый движок

## 📌 Описание проекта

Java-приложение, реализующее полнотекстовый поиск по локальным HTML-страницам.  
Поддерживает лемматизацию, релевантность, генерацию сниппетов и индексирование.  
Разработано в рамках дипломной работы для демонстрации технических навыков и архитектурного подхода.

## 🧰 Стэк технологий

- Java 17
- Spring Boot
- Maven
- PostgreSQL
- Jsoup
- Lombok
- Git / GitHub
- IntelliJ IDEA

## 🚀 Инструкция по локальному запуску

```bash
# Клонируем репозиторий
git clone https://github.com/ТВОЙ_НИК/searchengine.git
cd searchengine

# Настраиваем базу данных PostgreSQL
# Создаём базу данных с именем search_engine
# Обновляем application.properties:
spring.datasource.url=jdbc:postgresql://localhost:5432/search_engine
spring.datasource.username=ВАШ_ЛОГИН
spring.datasource.password=ВАШ_ПАРОЛЬ

# Запускаем приложение
mvn spring-boot:run