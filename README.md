# Spring security

# Objetivo 

Al terminar debes poder:

* Diseñar seguridad en microservicios (no solo copiar configs)
* Implementar JWT bien hecho (refresh, roles, filtros)
* Integrar OAuth2 (Google / GitHub)
* Proteger APIs con buenas prácticas reales
* Explicar **cómo funciona internamente Spring Security** (esto es clave en entrevistas)

---

# STACK  

* Spring Boot 3+
* Spring Security 6
* JWT (jjwt o nimbus)
* Spring Authorization Server (intro)
* OAuth2 Client
* Postman / Bruno
* Test con JUnit + Mockito

----
# SEMANA 1 — FUNDAMENTOS  
 
##  Día 1 — SecurityFilterChain (la base real)

###  Objetivo

Entender cómo funciona Spring Security por dentro 

### Haz esto:

* Configura seguridad SIN WebSecurityConfigurerAdapter
* Crea:

  * `SecurityFilterChain`
  * `PasswordEncoder`
* Permite:

  * `/public/**`
  * protege `/api/**`

 
 
----
## Día 2 — Custom UserDetails + Auth flow real

### Objetivo

Control total sobre autenticación

### Haz esto:

* Implementa:

  * `UserDetailsService`
  * `UserDetails`
* Usuarios en memoria o fake DB
* Configura AuthenticationManager manual

### Nivel empresa:

* Maneja roles (`ROLE_USER`, `ROLE_ADMIN`)
* Entiende:

  * Authentication
  * Principal
  * GrantedAuthority
 

----
## Día 3 — JWT  

### Objetivo

Implementación profesional de JWT

### Haz esto:

* Genera JWT con:

  * username
  * roles
* Crea filtro:

  * `OncePerRequestFilter`
* Valida token en cada request

### IMPORTANTE:

NO uses librerías mágicas sin entender

### Debes saber explicar:

* Stateless auth
* Por qué no usar sesiones
 

----
##  Día 4 — Refresh Token + manejo real

### Objetivo

Sistema real como empresa

### Haz esto:

* Endpoint:

  * `/auth/login`
  * `/auth/refresh`
* Maneja:

  * Access token (corto)
  * Refresh token (largo)

### Bonus pro:

* Guarda refresh en DB (simulado)

  
----
## Día 5 — Authorization (roles y permisos)

### Objetivo

Control fino de acceso

### Haz esto:

* Usa:

  * `@PreAuthorize`
  * `hasRole`, `hasAuthority`
* Ejemplo:

  * USER → ver datos
  * ADMIN → modificar

### Role vs Authority
* **Authority (Autoridad): ** 
* * Es la unidad de permiso más pequeña y específica (el "qué" puedes hacer)

* **Role (Rol):** 
* * Es un conjunto de autoridades que definen un perfil de usuario (el "quién" eres). 
 
----
## Día 6 — Manejo de errores y seguridad 

### Objetivo

Dejar de hacer configs “bonitas” y hacerlas reales

###  Haz esto:

* Custom:

  * `AuthenticationEntryPoint`
  * `AccessDeniedHandler`
* Maneja:

  * 401
  * 403 correctamente










----
## Día 7 — Mini proyecto (Semana 1)

### 🚀 Proyecto:

API de usuarios con:

* Login con JWT
* Refresh token
* Roles
* Endpoints protegidos

### 💡 Debe incluir:

* Filtro JWT
* Manejo de errores
* Buen diseño










----
# 📅 SEMANA 2 — NIVEL EMPRESA / ENTREVISTA
 
## Día 8 — OAuth2 Login (Google o GitHub)

###  Objetivo

Lo que muchas empresas piden

###  Haz esto:

* Login con Google
* Configura:

  * `spring.security.oauth2.client`

###  Debes entender:

* OAuth2 flow básico
* Access token externo










----
## 🔹 Día 9 — Resource Server (JWT real en microservicios)

### Objetivo

Arquitectura real

### Haz esto:

* Configura:

  * `spring-boot-starter-oauth2-resource-server`
* Valida JWT desde otro servicio

###   Clave:

Esto es lo que usan en microservicios reales










----
##  Día 10 — Spring Authorization Server (intro)

### 🎯 Objetivo

Entender cómo funciona un auth server

### 🔧 Haz esto:

* Levanta un Authorization Server básico
* Genera tokens

###   No te claves demasiado, solo entender flujo










----
##  Día 11 — Seguridad en microservicios

### Objetivo

Pensar como arquitecto

### Aprende implementando:

* Gateway + JWT
* Propagación de token
* Seguridad entre servicios









---- 
##  Día 12 — Buenas prácticas reales

###   Objetivo

Evitar errores comunes

###  Aplica:

* BCrypt SIEMPRE
* No guardar passwords planos
* CORS config correcto
* CSRF (cuándo sí/cuándo no)










----
##  Día 13 — Testing de seguridad

### Objetivo

Nivel senior

###  Haz esto:

* Test:

  * endpoints protegidos
* Usa:

  * `@WithMockUser`
  * Mockito










----
##  Día 14 — Proyecto final  

### 🚀 Proyecto:

Sistema completo:

* Auth Service (JWT + refresh)
* API Service (resource server)
* Roles + permisos
* OAuth2 login (opcional pero pro)










----
# 🎯 PREGUNTAS DE ENTREVISTA QUE DEBES DOMINAR

Prepárate para responder:

* ¿Cómo funciona Spring Security internamente?
* ¿Qué es SecurityFilterChain?
* ¿Cómo implementas JWT?
* ¿Diferencia entre Authentication y Authorization?
* ¿Qué pasa en cada request con JWT?
* ¿Cómo asegurar microservicios?
* ¿Por qué usar refresh tokens?










----
#  BONUS (te hace destacar)

Si haces esto → nivel arriba del promedio:

* Implementar blacklist de tokens
* Rotación de refresh tokens
* Multi-tenant security
* Rate limiting (con filtro)
 