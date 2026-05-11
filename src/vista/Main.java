package vista;

import dao.UsuarioDAO;
import modelo.Usuario;

public class Main {

    public static void main(String[] args) {

        Usuario usuario = new Usuario();

        usuario.setNombre("Maria");
        usuario.setCorreo("maria@gmail.com");
        usuario.setPassword("123456");

        UsuarioDAO dao = new UsuarioDAO();

        dao.insertarUsuario(usuario);
        
        dao.listarUsuarios();
    }

}