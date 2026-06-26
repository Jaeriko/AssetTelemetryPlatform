package com.example.equipment_telemetry_platform_demo.Services;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

//Kafka stream consumer
//For telemetry calc functions
@SpringBootApplication
public class TelemetryProcessorService {

    public static void main(String[] args) {
        SpringApplication.run(TelemetryProcessorService.class, args);
    }

}
