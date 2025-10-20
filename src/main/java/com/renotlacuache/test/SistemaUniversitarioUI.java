import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class SistemaUniversitarioUI extends JFrame {

    private JDesktopPane desktopPane;

    public SistemaUniversitarioUI() {
        // Configuración de la ventana principal
        setTitle("Sistema de Gestión Universitaria");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLayout(new BorderLayout());

        // Colores base estilo Material Design claro
        Color primaryColor = new Color(33, 150, 243);  // Azul Material
        Color background = new Color(245, 245, 245);   // Fondo claro
        Color textPrimary = new Color(33, 33, 33);
        Color menuColor = new Color(250, 250, 250);
        Color hoverColor = new Color(227, 242, 253);

        // ===== Barra Superior =====
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(primaryColor);
        topBar.setPreferredSize(new Dimension(0, 50));
        JLabel title = new JLabel("Sistema de Gestión Universitaria", SwingConstants.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        topBar.add(title, BorderLayout.CENTER);
        add(topBar, BorderLayout.NORTH);

        // ===== Menú Lateral =====
        JPanel sideMenu = new JPanel();
        sideMenu.setLayout(new GridLayout(0, 1, 0, 2));
        sideMenu.setBackground(menuColor);
        sideMenu.setPreferredSize(new Dimension(220, 0));

        String[] opciones = {
                "🏫 Profesores",
                "👨‍🎓 Grupos",
                "📚 Temarios",
                "🕒 Horarios",
                "🗓️ Asistencia",
                "📊 Reportes"
        };

        for (String opcion : opciones) {
            JLabel item = new JLabel(opcion, SwingConstants.LEFT);
            item.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 10));
            item.setFont(new Font("Segoe UI", Font.PLAIN, 16));
            item.setForeground(textPrimary);
            item.setOpaque(true);
            item.setBackground(menuColor);

            // Efecto hover Material
            item.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    item.setBackground(hoverColor);
                    item.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    item.setBackground(menuColor);
                }

                @Override
                public void mouseClicked(MouseEvent e) {
                    abrirVentanaInterna(opcion);
                }
            });

            sideMenu.add(item);
        }

        add(sideMenu, BorderLayout.WEST);

        // ===== Área de trabajo (múltiples ventanas internas) =====
        desktopPane = new JDesktopPane();
        desktopPane.setBackground(background);
        add(desktopPane, BorderLayout.CENTER);

        setVisible(true);
    }

    // Método para crear ventanas internas simulando diferentes módulos
    private void abrirVentanaInterna(String titulo) {
        JInternalFrame internalFrame = new JInternalFrame(titulo, true, true, true, true);
        internalFrame.setSize(600, 400);
        internalFrame.setVisible(true);

        JPanel panel = new JPanel();
        panel.setBackground(Color.WHITE);
        panel.add(new JLabel("Contenido de " + titulo));

        internalFrame.add(panel);
        desktopPane.add(internalFrame);
        try {
            internalFrame.setSelected(true);
        } catch (Exception ignored) {}
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SistemaUniversitarioUI::new);
    }
}
