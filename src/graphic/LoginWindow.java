package graphic;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.sql.Connection;
import java.sql.SQLException;

import javax.swing.AbstractAction;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import database.ConnectionFactory;
import database.dao.UsuarioDAO;
import database.model.UsuarioModel;
import util.HashUtils;
public class LoginWindow extends JFrame {

    private JLabel lblTitulo,lblUsuario, lblSenha;
    private JTextField txtUsuario;
    private JPasswordField txtSenha;
    private JButton btnEntrar;

    
    public void componentesCriar(){
        lblTitulo = new JLabel("Sistema Vinhos");
        lblTitulo.setBounds(65,10,280,30);
        lblTitulo.setFont(new Font(Font.MONOSPACED,Font.BOLD,18));
        getContentPane().add(lblTitulo);

        lblUsuario = new JLabel("Usuario: ");
        lblUsuario.setBounds(10,45,100,25);
        getContentPane().add(lblUsuario);

        txtUsuario = new JTextField(null);
        txtUsuario.setBounds(65,45,150,20);
        getContentPane().add(txtUsuario);

        lblSenha = new JLabel("Senha: ");
        lblSenha.setBounds(10,85,100,25);
        getContentPane().add(lblSenha);

        txtSenha = new JPasswordField(null);
        txtSenha.setBounds(65,90,150,20);
        getContentPane().add(txtSenha);

        btnEntrar = new JButton(new AbstractAction("ENTRAR") {
            @Override
            public void actionPerformed(ActionEvent e){
                String usuario = txtUsuario.getText();
                String senha = String.valueOf(txtSenha.getPassword());


                if(usuario.isEmpty()){
                    JOptionPane.showMessageDialog(null, "Campo <Usuario> obrigatorio!");
                    txtUsuario.requestFocus();
                    return;
                } 

                if(senha.isEmpty()){
                    JOptionPane.showMessageDialog(null, "Campo <Senha> obrigatorio!");
                    txtSenha.requestFocus();
                    return;
                }
                try {
                    Connection conexao = ConnectionFactory.getConnection("localhost",5432,"controlevinhos","postgres","macaco");
                    if ( conexao != null){
                        UsuarioModel usuarioModel = new UsuarioModel();
                        usuarioModel.setUsuario(usuario);
                        usuarioModel.setSenha(HashUtils.CriarMD5(senha));

                        UsuarioDAO usuarioDAO = new UsuarioDAO(conexao);
                        if(!usuarioDAO.selectByNomeESenha(usuarioModel)){
                            JOptionPane.showMessageDialog(null, "Usuario ou senha invalidos!");
                            return;
                        }else{
                            new MenuPrincipal().setVisible(true);
                            dispose();
                        }
                         
                    }else{
                        JOptionPane.showMessageDialog(null, "Falha na conexão!");
                    }
                } catch(SQLException ex){
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(null, "Erro ao conectar no banco de dados "+ ex.getMessage());
                }
            }
        });
        btnEntrar.setBounds(95,120,95,35);
        getContentPane().add(btnEntrar);

    }

    public LoginWindow(){
        setTitle("Tela de login");
        setSize(300, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);
        componentesCriar();
        setVisible(true);

    }
    public static void main(String[] args) throws Exception {
         new LoginWindow();
    }
}
