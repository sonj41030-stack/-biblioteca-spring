package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HolaMundoController {

    //ya puede responder a peticiones http


    @GetMapping("/hola") //Esta podria ser la respuesta

    //ESTE ES UNA FUNCION
    public String holaMundo(){
        return "Hola Mundo desde Spring!.";
    }
}
