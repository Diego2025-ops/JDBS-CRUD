import java.util.Scanner;
import model.Usuario;
import repository.UsuarioRepository;

public class Main {
    public static void main(String[] args) {
        UsuarioRepository usuarioRepository = new UsuarioRepository();
        try (Scanner scanner = new Scanner(System.in)) {

            
            System.out.print("Ingrese nombre: ");
            String nombre = scanner.nextLine();

            System.out.print("Ingrese edad: ");
            Long edad = scanner.nextLong();
            scanner.nextLine(); // consumir salto de línea

            Usuario usuario = new Usuario(nombre, edad);
            usuarioRepository.insertarUsuario(usuario);

            
            System.out.println("\n--- Lista de usuarios registrados ---");
            for (Usuario u : usuarioRepository.listarUsuarios()) {
                System.out.println("Id: " + u.getId() +
                                   " | Nombre: " + u.getNombre() +
                                   " | Edad: " + u.getEdad());
            }

            
            System.out.print("\nIngrese ID de usuario a buscar: ");
            Long id = scanner.nextLong();
            scanner.nextLine();

            Usuario usuarioBuscado = usuarioRepository.buscarUsuarioPorId(id);
            if (usuarioBuscado != null) {
                System.out.println("\nUsuario encontrado: ");
                System.out.println("Id: " + usuarioBuscado.getId() +
                                   " | Nombre: " + usuarioBuscado.getNombre() +
                                   " | Edad: " + usuarioBuscado.getEdad());
            } else {
                System.out.println("\nUsuario con ID " + id + " no encontrado.");
                System.out.print("¿Desea buscar otro usuario? (si/no): ");
                String respuesta = scanner.nextLine();

                if (respuesta.equalsIgnoreCase("si")) {
                    System.out.print("Ingrese ID de usuario a buscar: ");
                    id = scanner.nextLong();
                    scanner.nextLine();
                    usuarioBuscado = usuarioRepository.buscarUsuarioPorId(id);

                    if (usuarioBuscado != null) {
                        System.out.println("\nUsuario encontrado: ");
                        System.out.println("Id: " + usuarioBuscado.getId() +
                                           " | Nombre: " + usuarioBuscado.getNombre() +
                                           " | Edad: " + usuarioBuscado.getEdad());
                    } else {
                        System.out.println("Usuario con ID " + id + " no encontrado.");
                    }
                } else {
                    System.out.println("Saliendo del programa.");
                }
            }

           
            System.out.print("\n¿Desea actualizar el usuario? (si/no): ");
            String respuestaActualizar = scanner.nextLine();

            if (respuestaActualizar.equalsIgnoreCase("si")) {
                System.out.print("Ingrese nuevo nombre: ");
                String nuevoNombre = scanner.nextLine();

                System.out.print("Ingrese nueva edad: ");
                Long nuevaEdad = scanner.nextLong();
                scanner.nextLine();

                Usuario usuarioActualizado = new Usuario(id, nuevoNombre, nuevaEdad);
                usuarioRepository.actualizarUsuario(usuarioActualizado);
                System.out.println("Usuario con ID " + id + " actualizado correctamente.");
            }

           
            System.out.print("\n¿Desea eliminar un usuario? (si/no): ");
            String respuestaEliminar = scanner.nextLine();

            if (respuestaEliminar.equalsIgnoreCase("si")) {
                System.out.print("Ingrese ID del usuario a eliminar: ");
                Long idEliminar = scanner.nextLong();
                scanner.nextLine();

                boolean eliminado = usuarioRepository.eliminarUsuarioPorId(idEliminar);
                if (eliminado) {
                    System.out.println("Usuario con ID " + idEliminar + " eliminado correctamente.");
                } else {
                    System.out.println("No se encontró usuario con ID " + idEliminar + ".");
                }
            }

            System.out.println("\nPrograma finalizado.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


    
