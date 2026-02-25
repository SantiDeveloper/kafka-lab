## Prueba de concepto de integración Spring Boot con Apache Kafka y Apache Camel
#### Este proyecto es una prueba de concepto que demuestra cómo integrar una aplicación Spring Boot con Apache Kafka utilizando Apache Camel como intermediario para la comunicación entre ambos sistemas. 
### Tecnologías utilizadas
- Spring Boot
- Apache Kafka
- Apache Camel
- Maven
- Java
- Docker para la contenedorización de Kafka y zookeeper

### Pasos para ejecutar el proyecto
#### Levantar Kafka y Zookeeper con Docker
#### Situarse en la localización del archivo docker-compose.yml y ejecutar el siguiente comando:
```bash
docker-compose up -d
```
#### Esto levantará los contenedores de Kafka y Zookeeper necesarios para la comunicación.
#### Se habilita el puerto 9092 para Kafka y el puerto 2181 para Zookeeper.
#### Configurar la aplicación Spring Boot
#### Ejecutar la aplicación Spring Boot desde la clase principal `Application.java`. Asegúrate de que las dependencias de Maven estén correctamente configuradas en el archivo `pom.xml`.
#### IntegracionRouter.java se encargará de enviar y recibir mensajes de Kafka utilizando Apache Camel.
#### Se puede ver en consola los mensajes enviados y recibidos.

#### Para verlo en el contenedor de Kafka, se puede utilizar el siguiente comando:
```bash
docker exec -it kafka kafka-console-consumer --bootstrap-server localhost:9092 --topic topic-sanidad --from-beginning
```

