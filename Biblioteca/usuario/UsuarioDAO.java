package usuario;
import conexao.ConexaoBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {



    public UsuarioDAO() throws SQLException {
        // Criação da tabela usuários para H2, caso ela não exista
        String sqlCreateTable = "CREATE TABLE IF NOT EXISTS usuarios (" +
                "id INT PRIMARY KEY AUTO_INCREMENT, " +
                "nome VARCHAR(100), " +
                "telefone VARCHAR(255), " +
                "email VARCHAR(255));";
         Connection con = ConexaoBD.getConnection();
             PreparedStatement stmt = con.prepareStatement(sqlCreateTable);
            stmt.execute();
        }

    public void adicionarUsuario(Usuario usuario) throws SQLException {
        // Adiciona um novo usuário
        String sql = "INSERT INTO usuarios(nome, telefone, email) VALUES (?, ?, ?)";
        Connection con = ConexaoBD.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setString(1, usuario.getNome());
            stmt.setString(2, usuario.getTelefone());
            stmt.setString(3, usuario.getEmail());
            stmt.executeUpdate();
        }

    public List<Usuario> listarUsuarios() throws SQLException {
        // Lista todos os usuários cadastrados
        String sql = "SELECT * FROM usuarios";
        List<Usuario> usuarios = new ArrayList<>();
        Connection con = ConexaoBD.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Usuario usuario = new Usuario(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("telefone"),
                        rs.getString("email")
                );
                usuarios.add(usuario);
            }
        return usuarios;
    }

    public void alterarUsuario(Usuario usuario) throws SQLException {
        // Altera os dados de um usuário existente
        String sql = "UPDATE usuarios SET nome = ?, telefone = ?, email = ? WHERE id = ?";
        Connection con = ConexaoBD.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setString(1, usuario.getNome());
            stmt.setString(2, usuario.getTelefone());
            stmt.setString(3, usuario.getEmail());
            stmt.setInt(4, usuario.getId());
            stmt.executeUpdate();
        }

    public void deletarUsuario(int id) throws SQLException {
        // Remove um usuário pelo ID
        String sql = "DELETE FROM usuarios WHERE id = ?";
        Connection con = ConexaoBD.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
}







