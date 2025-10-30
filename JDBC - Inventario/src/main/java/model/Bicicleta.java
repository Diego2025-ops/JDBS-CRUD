package model;

public class Bicicleta {
    private Long id;
    private String nombre;
    private String marca;
    private Double precio;
    private Long cantidad;

    public Bicicleta(String nombre, String marca, Double precio, Long cantidad) {
        this.nombre = nombre;
        this.marca = marca;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    public Bicicleta(Long id, String nombre, String marca, Double precio, Long cantidad) {
        this.id = id;
        this.nombre = nombre;
        this.marca = marca;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    public Long getId() { 
        return id; 
    }

    public String getNombre() { 
        return nombre; 
    }
    
    public String getMarca() { 
        return marca; 
    }

    public Double getPrecio() { 
        return precio; 
    }

    public Long getCantidad() { 
        return cantidad; 
    }

    public void setCantidad(Long cantidad) { 
        this.cantidad = cantidad; 
    }
}
