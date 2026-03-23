import java.util.Random;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JOptionPane;


public class Carta {

    private int indice;

    public Carta(Random r) {
        indice = r.nextInt(51) + 1;
    }

    public void mostrar(JPanel pnl, int x, int y){
        String archivoImagen = "Cartas/CARTA"+indice+".jpg";
        ImageIcon imgCarta = new ImageIcon(getClass().getResource(archivoImagen));

        JLabel lblCarta = new JLabel(imgCarta);

        pnl.add(lblCarta);
        lblCarta.setBounds(x, y, imgCarta.getIconWidth(), imgCarta.getIconHeight());

        lblCarta.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent evt) {
                JOptionPane.showMessageDialog(null, getnombre() + " de " + getPinta());
            }
        });
    }

    public Pinta getPinta() {
        if (indice <= 13)
            return Pinta.TREBOL;
        if (indice <= 26)
            return Pinta.PICA;
        if (indice <= 39)
            return Pinta.CORAZON;
        return Pinta.DIAMANTE;
    }

    public NombreCarta getnombre() {
        int residuo = indice % 13;
        if (residuo == 0)
            residuo = 13;
        return  NombreCarta.values()[residuo - 1];

        
    }
}
