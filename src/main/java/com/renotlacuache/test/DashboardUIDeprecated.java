
import com.renotlacuache.test.CardPanelDeprecated;
import javax.swing.*;
import java.awt.*;

public class DashboardUIDeprecated extends JFrame {

    public DashboardUIDeprecated() {
        setTitle("Panel Universitario");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(900, 200);
        setLocationRelativeTo(null);

        JPanel container = new JPanel();
        container.setBackground(new Color(245, 245, 245));
        container.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 15));

        // Agrega las tarjetas
        container.add(new CardPanelDeprecated("Materias", 6, new Color(33, 150, 243),
                new ImageIcon("src/main/resources/com/icons/book.png")));
        container.add(new CardPanelDeprecated("Grupos", 3, new Color(76, 175, 80),
                new ImageIcon("src/main/resources/com/icons/groups.png")));
        container.add(new CardPanelDeprecated("Alumnos", 5, new Color(0, 188, 212),
                new ImageIcon("src/main/resources/com/icons/students.png")));
        container.add(new CardPanelDeprecated("Lecciones", 6, new Color(255, 193, 7),
                new ImageIcon("src/main/resources/com/icons/layers.png")));
        container.add(new CardPanelDeprecated("Videos", 8, new Color(244, 67, 54),
                new ImageIcon("src/main/resources/com/icons/video.png")));
        container.add(new CardPanelDeprecated("Tareas", 3, new Color(97, 97, 97),
                new ImageIcon("src/main/resources/com/icons/pencil.png")));

        add(container);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(DashboardUI::new);
    }
}
