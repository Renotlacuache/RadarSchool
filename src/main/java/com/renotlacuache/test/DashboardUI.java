
import com.renotlacuache.test.CardPanel;
import javax.swing.*;
import java.awt.*;

public class DashboardUI extends JFrame {

    public DashboardUI() {
        setTitle("Panel Universitario");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(900, 200);
        setLocationRelativeTo(null);

        JPanel container = new JPanel();
        container.setBackground(new Color(245, 245, 245));
        container.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 15));

        // Agrega las tarjetas
        container.add(new CardPanel("Materias", 6, new Color(33, 150, 243),
               "/com/icons/account-multiple.png"));
        container.add(new CardPanel("Grupos", 3, new Color(76, 175, 80),
                "src/main/resources/com/icons/groups.png"));
        container.add(new CardPanel("Alumnos", 5, new Color(0, 188, 212),
                "src/main/resources/com/icons/students.png"));
        container.add(new CardPanel("Lecciones", 6, new Color(255, 193, 7),
                "src/main/resources/com/icons/layers.png"));
        container.add(new CardPanel("Videos", 8, new Color(244, 67, 54),
                "src/main/resources/com/icons/video.png"));
        container.add(new CardPanel("Tareas", 3, new Color(97, 97, 97),
                "src/main/resources/com/icons/pencil.png"));

        add(container);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(DashboardUI::new);
    }
}