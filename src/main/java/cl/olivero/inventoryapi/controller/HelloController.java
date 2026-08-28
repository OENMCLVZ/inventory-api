package cl.olivero.inventoryapi.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
public class HelloController {

    @GetMapping("/iloveyou")
    public String love() {
        return "I Love You Too!";
    }

    @GetMapping("/maduro")
    public String ctm() {
        return "Coño e tu madre!!!";
    }

    @GetMapping("bye")
    public String bye() {
        return "Good Bye World";
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello World";
    }

    @GetMapping("/numero")
    public int numero() {
        return 58008;
    }

    @GetMapping("edad+")
    public int edad2() {
        int miEdad = 43;
        return miEdad + 1;
    }

    @GetMapping("/edad")
    public int edad() {
        int miEdad = 43;
        return miEdad;
    }

    @GetMapping("/doble")
    public int doble(@RequestParam int numero) {
        return numero * 2;
    }

    @GetMapping("/sumatoria")
    public int sumatoria(
            @RequestParam int numero1,
            @RequestParam int numero2,
            @RequestParam int numero3) {
        return numero1 + numero2 + numero3;
    }

    @GetMapping("/EdadEnDosAnos/{edad}")
    public int edadEnDosAnos(@PathVariable int edad) {
        return edad + 2;
    }

    @GetMapping("/esMayor/{edad}")
    public boolean esMayor(@PathVariable int edad) {
        return edad >= 18;
    }

    @GetMapping("/stock")
    public String revisarStock(
            @RequestParam int disponible,
            @RequestParam int solicitado) {
        if (disponible >= solicitado) {
            return "Stock Suficiente";
        }
        return "No hay Suficiente Stock";
    }

}