# 📱 Aplicación de Llamadas y Envío de SMS - Android (Java)

**Proyecto académico 2024**

Materia: Proyecto de Desarrollo de Dispositivos
móviles Inteligentes.

Semestre: 9°

## 📌 Descripción


Esta es una aplicación móvil desarrollada en Android Studio utilizando Java, que permite:

📞 Realizar llamadas telefónicas a dos números predefinidos.

💬 Enviar mensajes SMS a dos números predefinidos.

🔐 Solicitar y gestionar permisos en tiempo de ejecución para llamadas y envío de SMS.



## 🚀 Funcionalidades

La aplicación cuenta con cuatro botones principales:

- Hacer llamada a nro. 1

- Hacer llamada a nro. 2

- Enviar SMS a nro. 1

- Enviar SMS a nro. 2

Cada acción:

- Verifica si el permiso correspondiente está concedido.

- Solicita el permiso si no está autorizado.

- Ejecuta la acción solo si el usuario acepta el permiso.


## 🛠️ Tecnologías Utilizadas

Java

Android SDK

Android Studio

Intents (ACTION_CALL, ACTION_SENDTO)

Runtime Permissions

XML (Diseño de interfaz)


## 🔐 Permisos Utilizados

La aplicación solicita los siguientes permisos:

CALL_PHONE

SEND_SMS

Estos permisos se gestionan dinámicamente en tiempo de ejecución.



## 📱 Interfaz

La interfaz está compuesta por un LinearLayout vertical centrado que contiene cuatro botones, cada uno vinculado a un método mediante el atributo android:onClick.



## 🎯 Objetivo Académico

Este proyecto fue desarrollado con fines académicos para practicar:

Uso de Intents en Android.

Manejo de permisos en tiempo de ejecución.

Interacción entre interfaz XML y lógica en Java.

Estructura básica de una aplicación Android.


## 👩🏻‍💻 Autora

Fiorella Mercado
