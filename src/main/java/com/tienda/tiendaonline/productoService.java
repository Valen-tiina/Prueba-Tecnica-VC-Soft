package com.tienda.tiendaonline;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
public class productoService {
    @Autowired
    private productoRepository repo;

    public producto guardar (producto producto){
        return repo.save(producto);
    }

    public producto actualizar (producto producto){
        return repo.save(producto);
    }

    public List<producto> listar(){
        return repo.findAll();
    }

    public Optional<producto> verPorId(Integer id){
        return repo.findById(id);
    }

    public void eliminar(Integer id){
        repo.deleteById(id);
    }

    //Escriba un método que obtenga el producto con el menor número de consonantes.

    //1
    public int cantConsonantes(producto producto){
        String dato = producto.getNombre();
        List<Character> vocales = List.of('a','e','i','o','u');
        int contador=0;
        for (int i = 0; i<dato.length(); i++){
            char c = dato.charAt(i);
            if (!vocales.contains(c)){
                contador++;
            }
        } return contador;
    }

    public producto menosConsonantes(){
        List<producto> productos = repo.findAll();
        producto menorDato = productos.get(0);
        int cantidad = cantConsonantes(menorDato);

        for (producto producto: productos){
            int cantActual = cantConsonantes(producto);
            if (cantActual<cantidad){
                cantidad = cantActual;
                menorDato = producto;
            }
        }return menorDato;
    }

    public int menorprecio(){
        return repo.findAll()
                .stream()
                .mapToInt(producto::getPrecio)
                .min()
                .orElseThrow();
    }

    public boolean primo(int numero){
        for (int i = 2; i<numero; i++){
            if (numero % i ==0){
                return false;
            }
        } return true;
    }
    public int primoCercano (int numero) {
        if (primo(numero)) {
            return numero;
        }
        int abajo = numero -1;
        int arriba = numero +1;
        while(true){
            if (primo(abajo)){
                return abajo;
            }
            if (primo(arriba)){
                return arriba;
            }
        }

    }
}
