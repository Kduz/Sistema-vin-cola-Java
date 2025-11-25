package database.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import database.model.UsuarioModel;

public class UsuarioDAO {

    Connection conexao;
    private String selectByNomeESenha = "SELECT * FROM usuarios WHERE usuario = ? AND senha = ?";
    private PreparedStatement pstSelectByUsuarioESenha;

    public UsuarioDAO(Connection conexao) throws SQLException{
        this.conexao = conexao;
        pstSelectByUsuarioESenha = this.conexao.prepareStatement(selectByNomeESenha);
    }

    public boolean selectByNomeESenha(UsuarioModel usuarioModel) throws SQLException{
        pstSelectByUsuarioESenha.setString(1, usuarioModel.getUsuario());
        pstSelectByUsuarioESenha.setString(2, usuarioModel.getSenha());
        ResultSet resultado = pstSelectByUsuarioESenha.executeQuery();
        return resultado != null && resultado.next();
    }
}
