package com.rafx.register;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class controller {

    @GetMapping("/welcome")
    public String welcome(){
        return "Essa é a primeira mensagem nessa rota";
    }

}
