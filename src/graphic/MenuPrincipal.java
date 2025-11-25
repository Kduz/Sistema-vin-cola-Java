package graphic;

import java.awt.Graphics;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JDesktopPane;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;

public class MenuPrincipal extends JFrame {
    private JDesktopPane desktopPane;
    public MenuPrincipal(){
        setTitle("Sistema para controle de vinhos");
        setSize(1000,700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        desktopPane = new desktopComFundo("C:\\Users\\canal\\Documents\\SistemaVinhosERP\\sistemaDeVinhosERP\\source\\vinho_wallpaper.jpg");
        setContentPane(desktopPane);

        JMenuBar menuBar = new JMenuBar();
        JMenuItem menuSistema = new JMenu("Sistema");
        JMenuItem itemUsuario = new JMenuItem("Usuario");
        menuSistema.add(itemUsuario);

        JMenu menuCadastro = new JMenu("Cadastro");
        JMenuItem itemPaises = new JMenuItem("Países");
        JMenuItem itemRegioes = new JMenuItem("Regiões");
        JMenuItem itemViniculas = new JMenuItem("Veniculas");
        JMenuItem itemUvas = new JMenuItem("Uvas");
        JMenuItem itemVinhos = new JMenuItem("Vinhos");

        menuCadastro.add(itemPaises);
        menuCadastro.add(itemRegioes);
        menuCadastro.add(itemViniculas);
        menuCadastro.add(itemUvas);
        menuCadastro.add(itemVinhos);

        JMenu menuRelatorio = new JMenu("Relatorio");
        JMenuItem itemRelatorio = new JMenuItem("Relatorio");
        JMenuItem itemRelatorioVenda = new JMenuItem("Relatio de venda");
        menuRelatorio.add(itemRelatorio);
        menuRelatorio.add(itemRelatorioVenda);

        menuBar.add(menuSistema);
        menuBar.add(menuCadastro);
        menuBar.add(menuRelatorio);
        
        setJMenuBar(menuBar);
    }
    
    static class  desktopComFundo extends JDesktopPane{
        private Image imagemFundo;

        public desktopComFundo(String caminhoImagem){
            this.imagemFundo = new ImageIcon(caminhoImagem).getImage();
        }

        @Override
        protected void paintComponent(Graphics g){
            super.paintComponent(g);
            g.drawImage(imagemFundo,0,0,getWidth(),getHeight(),this);
        }
        
    }
}
