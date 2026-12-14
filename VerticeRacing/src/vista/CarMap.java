package vista;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Image;
import java.net.URL;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import modelo.Tuning.Area;

/**
 * Muestra el monoplaza usando una imagen PNG guardada dentro del proyecto.
 * La zona de reglaje se sigue seleccionando desde el JComboBox del formulario.
 */
@SuppressWarnings("serial")
public final class CarMap extends JLabel {

    public CarMap() {
        setPreferredSize(new Dimension(385, 305));
        setMinimumSize(new Dimension(280, 202));
        setHorizontalAlignment(JLabel.CENTER);
        setVerticalAlignment(JLabel.CENTER);
        setOpaque(true);
        setBackground(new Color(12, 24, 39));

        URL archivo = getClass().getResource("monoplaza.png");

        if (archivo != null) {
            ImageIcon imagenOriginal = new ImageIcon(archivo);
            Image imagen = imagenOriginal.getImage().getScaledInstance(
                    205, 285, Image.SCALE_SMOOTH);
            setIcon(new ImageIcon(imagen));
        } else {
            setText("No se encontró monoplaza.png");
            setForeground(Color.WHITE);
        }

        setToolTipText("Monoplaza visto desde arriba. Selecciona la zona en el menú Zona.");
    }

    /**
     * Actualiza la descripción de la zona seleccionada en el formulario.
     */
    public void setRegion(Area region) {
        if (region != null) {
            setToolTipText("Zona seleccionada: " + region.label());
        }
    }
}
