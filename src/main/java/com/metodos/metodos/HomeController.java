package com.metodos.metodos;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    @GetMapping("/")
    public String inicio() {
        return "index";
    }

    @PostMapping("/biseccion")
    public String calcularBiseccion(
            @RequestParam double a,
            @RequestParam double b,
            Model model) {

        double resultado = Biseccion.calcular(a, b);
        model.addAttribute("resultadoBiseccion", resultado);
        return "index";
    }

    @PostMapping("/newton")
    public String calcularNewton(
            @RequestParam double x0,
            Model model) {

        double resultado = NewtonRaphson.calcular(x0);
        model.addAttribute("resultadoNewton", resultado);
        return "index";
    }
}