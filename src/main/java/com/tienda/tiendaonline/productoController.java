package com.tienda.tiendaonline;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/producto")
public class productoController {
    @Autowired
    private productoService service;
    @PostMapping
    public producto guardar(@RequestBody producto producto){
        return service.guardar(producto);
    }
    @PutMapping("/{id}")
    public producto actualizar(@PathVariable Integer id, @RequestBody producto producto){
        return service.actualizar(producto);
    }

    @GetMapping
    public List<producto> listar(){
        return service.listar();
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id){
        service.eliminar(id);
    }

    @GetMapping("/{id}")
    public Optional<producto> verPorId (@PathVariable Integer id){
        return service.verPorId(id);
    }

    @GetMapping("/minConsonante")
    public producto minConsonante(){
        return service.menosConsonantes();
    }
    @GetMapping("/menorPrecio")
    public int menorPrecio(){
        return service.menorprecio();
    }

    @GetMapping("/primocercano")
    public int primoCercano(){
        return service.primoCercano(service.menorprecio());
    }
}
