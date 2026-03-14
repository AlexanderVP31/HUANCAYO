<p align="center">
  <!-- Frontend technologies -->
  <a href="https://angular.dev/" target="_blank"><img src="https://miro.medium.com/v2/resize:fit:1400/1*Klh1l7wkoG6PDPb9A5oCHQ.png" width="120" alt="Angular Logo"/></a>
  <a href="https://tailwindcss.com/" target="_blank"><img src="https://github.com/devicons/devicon/blob/v2.17.0/icons/tailwindcss/tailwindcss-original.svg" width="120" alt="Tailwind Logo"/></a>
  <a href="https://primeng.org/" target="_blank"><img src="https://avatars.githubusercontent.com/u/65972240?v=4" width="120" alt="PrimeNG Logo"/></a>
  <!-- Backend technologies -->
  <a href="https://www.java.com/" target="_blank"><img src="https://skillicons.dev/icons?i=java" width="120" alt="Java Logo"/></a>
  <a href="https://spring.io/" target="_blank"><img src="https://github.com/tandpfun/skill-icons/blob/main/icons/Spring-Dark.svg" width="120" alt="Spring Logo"/></a>
  <a href="https://hibernate.org/" target="_blank"><img src="https://github.com/tandpfun/skill-icons/blob/main/icons/Hibernate-Dark.svg" width="120" alt="Hibernate Logo"/></a>
</p>

<p align="center">
  <strong>Sistema de Gestión de Licencias para la Municipalidad Provincial de Huancayo</strong><br>
  Frontend: Angular 17 + PrimeNG + Tailwind CSS · Backend: Spring Boot + Hexagonal Architecture
</p>

---

## 📌 Descripción

Este proyecto tiene como objetivo digitalizar y gestionar el proceso de emisión, renovación y control de licencias municipales (funcionamiento, edificación, etc.).  
Se compone de un **frontend moderno** desarrollado con **Angular 17**, y **PrimeNG** , y un **backend** construido con **Spring Boot** siguiendo una **arquitectura hexagonal** (puertos y adaptadores) para garantizar mantenibilidad, escalabilidad y separación de responsabilidades.

---

## 🧑‍💻 Autor

- **Alexander Valverde**  
  [![LinkedIn](https://img.shields.io/badge/LinkedIn-alexander--valverde-blue?style=flat&logo=linkedin)](https://www.linkedin.com/in/alexander-miguel-valverde-pireta-8a9421180/)  
  [![Discord](https://img.shields.io/badge/Discord-AMAKUI%233423-7289da?style=flat&logo=discord)](https://discord.com/users/AMAKUI#3423)  
  [![Portfolio](https://img.shields.io/badge/Portfolio-alexandervp31.github.io-24292e?style=flat&logo=github)](https://alexandervp31.github.io/alex-vp/)

---

## 🚀 Tecnologías utilizadas

### Frontend
- **Angular 17** - Framework para aplicaciones web SPA
- **PrimeNG** - Biblioteca de componentes UI
- **TypeScript** - Superset tipado de JavaScript

### Backend
- **Java 17** - Lenguaje de programación
- **Spring Boot 3.1.2** - Framework para microservicios
- **Spring Security + JWT** - Autenticación y autorización
- **Spring Data JPA / Hibernate** - Persistencia y mapeo objeto-relacional
- **MapStruct** - Mapeo entre entidades y DTOs
- **Lombok** - Reducción de código boilerplate
- **PostgreSQL** - Base de datos relacional
- **PayPal SDK** - Integración de pagos

### Arquitectura
- **Hexagonal (Puertos y Adaptadores)** en el backend
- **Modular** en el frontend

---

## 📦 Instalación y ejecución

### Prerrequisitos
- Node.js 18+ y npm
- Angular CLI 17 (`npm install -g @angular/cli`)
- Java 17 JDK
- Maven 3.8+
- PostgreSQL (o Docker para levantar la BD)

---

### 🔧 Backend (Spring Boot)

```bash
# 1. Clonar el repositorio y entrar al directorio del backend
cd HUANCAYO/back/huancayo

# 2. Configurar la base de datos en application.properties o application.yml
#    (crear una BD llamada "licencias_db" en PostgreSQL)

# 3. Compilar y empaquetar
mvn clean install

# 4. Ejecutar la aplicación
mvn spring-boot:run
# o desde el IDE ejecutar la clase principal: BackendApplication.java

# El servidor estará disponible en http://localhost:8082