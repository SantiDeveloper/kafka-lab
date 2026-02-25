package com.demo.springbootcamel;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class IntegracionRouter extends RouteBuilder {

    @Override
    public void configure() throws Exception {

        // RUTA 1: EL PRODUCTOR (Simula el sistema antiguo)
        // Cada 5 segundos ("timer"), genera un mensaje y mándalo a Kafka.
        from("timer:generador?period=5000")
                .setBody(simple("Mensaje de prueba desde Camel a las ${date:now:HH:mm:ss}"))
                .log("ENVIANDO A KAFKA: ${body}")
                // Aquí está la magia: Enviar al topic 'topic-sanidad' en localhost:9092
                .to("kafka:topic-sanidad?brokers=localhost:9092");

        // RUTA 2: EL CONSUMIDOR (Simula el sistema nuevo)
        // Escucha siempre el topic y procesa lo que llegue.
        from("kafka:topic-sanidad?brokers=localhost:9092")
                .log("RECIBIDO DESDE KAFKA: ${body}")
                .process(exchange -> {
                    // Simulación de procesamiento Java
                    String mensaje = exchange.getIn().getBody(String.class);
                    System.out.println("--- Procesando lógica de negocio para: " + mensaje + " ---");
                });
    }
}