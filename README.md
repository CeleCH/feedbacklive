# 📣 FeedbackLive

Sistema de encuestas en tiempo real con dashboard, gráficos automáticos y acceso por QR.

FeedbackLive es una aplicación web tipo SaaS que permite a empresas, universidades y organizaciones recolectar feedback de forma rápida, anónima y visual.

---

## 🚀 Funcionalidades

- 📋 Encuestas online
- 🧑‍🤝‍🧑 Respuestas anónimas
- 📊 Dashboard administrativo
- 📈 Gráficos automáticos
- 📱 Acceso móvil vía QR
- ⚡ Actualización en tiempo real
- 🌙 Modo oscuro
- 📄 Reportes imprimibles

---

## 🖥️ Tecnologías utilizadas

- Java 25
- Spring Boot
- Spring Data JPA
- Thymeleaf
- MySQL
- TailwindCSS
- Chart.js

---

## 🧭 Arquitectura

- Frontend web (usuarios) → `/survey`
- Panel administrativo → `/admin`
- Reportes ejecutivos → `/admin/report`
- API de resultados → `/api/results`
- Acceso móvil → QR

---

## ▶️ Cómo ejecutar el proyecto

1. Clonar el repositorio:
   git clone https://github.com/CeleCH/feedbacklive.git

2. Crear la base de datos MySQL:
   CREATE DATABASE feedback_db;

3. Configurar `application.properties`:
   spring.datasource.url=jdbc:mysql://localhost:3306/feedback_db
   spring.datasource.username=root
   spring.datasource.password=

4. Ejecutar el proyecto desde IntelliJ o con:
   mvn spring-boot:run

5. Abrir en el navegador:
   http://localhost:8080/survey


Panel admin:
http://localhost:8080/admin

Reporte ejecutivo:
http://localhost:8080/admin/report


---

## 📱 Demo móvil

Desde el panel admin puedes generar un QR que permite responder encuestas directamente desde el celular.

---

## 🏆 Estado del proyecto

✔ Funcional  
✔ Estable  
✔ Listo para demostraciones  


---

Desarrollado por **Cele** 💙
