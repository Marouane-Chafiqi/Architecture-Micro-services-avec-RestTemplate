# TP 20 - Microservices (Eureka + Gateway + RestTemplate)

Prérequis : Java 17, Maven, MySQL sur le port 3306 (user root, mot de passe vide, ex. XAMPP).
Dans IntelliJ/Eclipse : File > Open (ou Import) > choisir chaque dossier (projet Maven).
Pour Lombok : activer "Annotation Processing" dans l'IDE.

## Ordre de lancement
1. eureka-server  (8761)   -> http://localhost:8761
2. client-service (8081)
3. car-service    (8082)
4. gateway        (8888)

En ligne de commande, dans chaque dossier :  mvn spring-boot:run

## Tests (Postman / curl)
POST http://localhost:8888/SERVICE-CLIENT/api/client
     {"nom":"Ali","age":25}
GET  http://localhost:8888/SERVICE-CLIENT/api/client

POST http://localhost:8888/SERVICE-CAR/api/car
     {"brand":"Dacia","model":"Logan","matricule":"12345-A-1","clientId":1}
GET  http://localhost:8888/SERVICE-CAR/api/car
GET  http://localhost:8888/SERVICE-CAR/api/car/1

<img width="383" height="167" alt="image" src="https://github.com/user-attachments/assets/3d15a46e-cd1e-4708-8576-9aa3e3d01825" />

