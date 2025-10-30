// ...existing code...
package repository;

import db.Conexion;
import model.Bicicleta;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BicicletaRepository {

    public void agregarBicicleta(Bicicleta bici) {
        String sql = "INSERT INTO bicicletas (nombre, marca, precio, cantidad) VALUES (?, ?, ?, ?)";
        
        try (Connection connection = Conexion.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, bici.getNombre());
            preparedStatement.setString(2, bici.getMarca());
            preparedStatement.setDouble(3, bici.getPrecio());
            preparedStatement.setLong(4, bici.getCantidad());
            preparedStatement.executeUpdate();
            System.out.println("Bicicleta agregada correctamente.");
        } catch (SQLException e) {
            System.out.println("Error al agregar bicicleta: " + e.getMessage());
        }
    }

    public List<Bicicleta> listarBicicletas() {
        List<Bicicleta> bicicleta = new ArrayList<>();
        String sql = "SELECT * FROM bicicletas";

        try (Connection connection = Conexion.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql);
             ResultSet resultSet = preparedStatement.executeQuery()) {
            
                while (resultSet.next()) {
                    bicicleta.add(new Bicicleta(
                            resultSet.getLong("id"),
                            resultSet.getString("nombre"),
                            resultSet.getString("marca"),
                            resultSet.getDouble("precio"),
                            resultSet.getLong("cantidad")
                    ));
                }

        } catch (SQLException e) {
            e.printStackTrace();
        }


        return bicicleta;
    }


    public void actualizarCantidad(int id, int nuevaCantidad) {
        String sql = "UPDATE bicicletas SET cantidad = ? WHERE id = ?";
        
        try (Connection connection = Conexion.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            
            preparedStatement.setInt(1, nuevaCantidad);
            preparedStatement.setInt(2, id);
            
            int filas = preparedStatement.executeUpdate();
            
            if (filas > 0)
                System.out.println("Cantidad actualizada correctamente.");
            else
                System.out.println("No se encontró la bicicleta con ID " + id);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    
    public void eliminarBicicleta(int id) {
        String sql = "DELETE FROM bicicletas WHERE id = ?";

        try (Connection connection = Conexion.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            
            preparedStatement.setInt(1, id);
            
            int filas = preparedStatement.executeUpdate();
            
            if (filas > 0)
                System.out.println("Bicicleta eliminada correctamente.");
            else
                System.out.println("No se encontró la bicicleta con ID " + id);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}