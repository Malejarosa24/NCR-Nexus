package dao;

import conexion.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import modelo.Usuario;

public class UsuarioDAO {

    ConexionBD conexionBD = new ConexionBD();

    public boolean insertarUsuario(Usuario usuario) {

        String sql = "INSERT INTO usuarios(nombre, correo, password) VALUES (?, ?, ?)";

        try {

            Connection conexion = conexionBD.conectar();

            PreparedStatement ps = conexion.prepareStatement(sql);

            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getCorreo());
            ps.setString(3, usuario.getPassword());

            ps.executeUpdate();

            System.out.println("Usuario registrado correctamente.");

            return true;

        } catch (SQLException e) {

            System.out.println("Error al insertar usuario: " + e.getMessage());

            return false;
        }

    }
public void listarUsuarios() {

    String sql = "SELECT * FROM usuarios";

    try {

        Connection conexion = conexionBD.conectar();

        PreparedStatement ps = conexion.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        System.out.println("LISTA DE USUARIOS:");

        while (rs.next()) {

            System.out.println("ID: " + rs.getInt("id"));
            System.out.println("Nombre: " + rs.getString("nombre"));
            System.out.println("Correo: " + rs.getString("correo"));
            System.out.println("-------------------------");

        }

    } catch (SQLException e) {

        System.out.println("Error al listar usuarios: " + e.getMessage());

    }

}

public boolean loginUsuario(String correo, String password) {

    String sql = "SELECT * FROM usuarios WHERE correo = ? AND password = ?";

    try {

        Connection conexion = conexionBD.conectar();

        PreparedStatement ps = conexion.prepareStatement(sql);

        ps.setString(1, correo);
        ps.setString(2, password);

        ResultSet rs = ps.executeQuery();

        return rs.next();

    } catch (SQLException e) {

        System.out.println("Error login: " + e.getMessage());

        return false;
    }
}
}

