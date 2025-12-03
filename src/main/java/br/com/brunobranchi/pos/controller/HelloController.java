package br.com.brunobranchi.pos.controller;

import br.com.brunobranchi.pos.model.Produto;
import br.com.brunobranchi.pos.service.IMessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @Autowired
    @Qualifier(value = "v2")
    private IMessageService messageService;

    @GetMapping("/hello")
    public String hello(){
        return "Hello World!";
    }

    @GetMapping("/customMessage")
    public String customMessage(){
        return messageService.sayCustomMessage("Hello World!");
    }

    @GetMapping("/produtos")
    public Produto produtos(){
        Produto produto = new Produto();
        produto.setId(12345L);
        produto.setNome("produto");
        produto.setPreco(600d);
        return produto;
    }

}

