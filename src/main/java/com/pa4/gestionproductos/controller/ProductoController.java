package com.pa4.gestionproductos.controller;

import com.pa4.gestionproductos.model.Producto;
import com.pa4.gestionproductos.service.ProductoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ProductoController {

    private final ProductoService service;

    public ProductoController(ProductoService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String listar(Model model) {
        model.addAttribute("productos", service.listar());
        model.addAttribute("producto", new Producto());
        return "productos.xhtml";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Producto producto) {
        service.guardar(producto);
        return "redirect:/";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("producto", service.buscarPorId(id));
        model.addAttribute("productos", service.listar());
        return "productos.xhtml";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return "redirect:/";
    }

    @PostMapping("/buscar")
    public String buscar(@RequestParam String nombre, Model model) {
        model.addAttribute("productos", service.buscar(nombre));
        model.addAttribute("producto", new Producto());
        return "productos.xhtml";
    }

}