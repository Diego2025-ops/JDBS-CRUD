import model.Bicicleta;
import repository.BicicletaRepository;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BicicletaRepository repo = new BicicletaRepository();
        try (Scanner scanner = new Scanner(System.in)) {
            
                    System.out.print("Nombre: ");
                    String nombre = scanner.nextLine();

                    System.out.print("Marca: ");
                    String marca = scanner.nextLine();

                    System.out.print("Precio: ");
                    double precio = scanner.nextDouble();

                    System.out.print("Cantidad: ");
                    Long cantidad = scanner.nextLong();

                    Bicicleta bicicleta = new Bicicleta(nombre, marca, precio, cantidad);
                    repo.agregarBicicleta(bicicleta);



                

                    System.out.println("\n listar bicicletas");
                    for (Bicicleta b : repo.listarBicicletas()) {
                        System.out.println(b.getId() + " | " + b.getNombre() + " | " + b.getMarca() +
                                " | $" + b.getPrecio() + 
                                " | Stock: " + b.getCantidad());
                    }
                    

                    System.out.println("\n ID de la bicicleta a Actualizar cantidad ");
                    int idActualizar = scanner.nextInt();
                    System.out.print("Nueva cantidad: ");
                    int nuevaCantidad = scanner.nextInt();
                    repo.actualizarCantidad(idActualizar, nuevaCantidad);

                    System.out.println("\n ID de la bicicleta a eliminar: ");
                    int idEliminar = scanner.nextInt();
                    repo.eliminarBicicleta(idEliminar);

                    System.out.println("\n lista final de bicicletas:");
                    for (Bicicleta b : repo.listarBicicletas()) {
                        System.out.println(b.getId() + " | " + b.getNombre() + " | " + b.getMarca() +
                                " | $" + b.getPrecio() + 
                                " | Stock: " + b.getCantidad());
                    }

                   

                    System.out.println("Saliendo del sistema");
                
            }catch (Exception e) {
                e.printStackTrace();
        }
    }
}

    
