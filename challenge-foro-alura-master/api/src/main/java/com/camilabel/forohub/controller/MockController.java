package com.camilabel.forohub.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class MockController {

    @GetMapping("/demo-topicos")
    public Map<String, Object> demoTopicos() {
        return Map.of(
                "topicos", new String[]{"Tema 1", "Tema 2", "Tema 3"},
                "mensaje", "Demo funcionando sin DB"
        );
    }

    @GetMapping("/demo-usuarios")
    public Map<String, Object> demoUsuarios() {
        return Map.of(
                "usuarios", new String[]{"Alice", "Bob", "Camila"},
                "mensaje", "Demo funcionando sin DB"
        );
    }
}