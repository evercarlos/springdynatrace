package com.cuantisoft.springdynatrance;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import lombok.extern.slf4j.Slf4j;

@RestController
@Slf4j
public class HelloController {

    @GetMapping("/api/hello")
    public String hello() {
        log.info("Entrando al endpoint /api/hello");
        return "Hola Dynatrace";
    }

    @GetMapping("/api/error")
    public String error() {
        log.error("Error forzado para pruebas");
        throw new RuntimeException("Error intencional");
    }


}