package com.renotlacuache.views.upviews;

import com.renotlacuache.radarschool.DBConnection;
import java.awt.Color;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class CreateGroup extends javax.swing.JPanel {

    boolean isEdition = false;
    private int groupId = -1;

    public CreateGroup() {
        initComponents();
        InitStyles();
        LoadCareers();
        careerBox.addActionListener(e -> LoadSemestersForSelectedCareer());
    }

    public CreateGroup(int id) {
        initComponents();
        this.groupId = id;
        this.isEdition = true;
        InitStyles();
        LoadGroupData();
    }

    private void InitStyles() {
        title.putClientProperty("FlatLaf.styleClass", "h1");
        title.setForeground(Color.black);
        nameTxt.putClientProperty("JTextField.placeholderText", "Ingrese el nombre del grupo.");;

        if (isEdition) {
            title.setText("Editar Carrera");
            button.setText("Guardar");

            /*if (userEdition != null) {
                nameTxt.setText(userEdition.getName());
                apPTxt.setText(userEdition.getLast_name_p());
                apMTxt.setText(userEdition.getLast_name_m());
                domTxt.setText(userEdition.getDomicilio());
                phoneTxt.setText(userEdition.getTel());
            }*/
        }
    }

    private void LoadCareers() {
        careerBox.removeAllItems();

        String sql = "SELECT id, name, duration_semester FROM careers";

        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                int semesters = rs.getInt("duration_semester");

                // Guarda el id y duración como item
                careerBox.addItem(name + " - " + semesters + " semestres");
                careerBox.putClientProperty(name, semesters);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this,
                    "Error al cargar las carreras desde la base de datos.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void LoadSemestersForSelectedCareer() {
        semesterBox.removeAllItems();

        int selectedIndex = careerBox.getSelectedIndex();
        if (selectedIndex == -1) {
            return;
        }

        // Obtener el número de semestres del ítem seleccionado
        String selectedCareer = (String) careerBox.getSelectedItem();
        if (selectedCareer == null) {
            return;
        }

        // Extraer número de semestres del texto (ej: "Ingeniería - 9 semestres")
        String[] parts = selectedCareer.split(" - ");
        if (parts.length < 2) {
            return;
        }

        String semText = parts[1].split(" ")[0];
        int totalSemesters = Integer.parseInt(semText);

        for (int i = 1; i <= totalSemesters; i++) {
            semesterBox.addItem(String.valueOf(i));
        }
    }

    private void LoadGroupData() {
        try (Connection conn = DBConnection.getConnection()) {
            // Traemos todos los datos del grupo incluyendo la carrera
            String sql = """
            SELECT g.name AS group_name, g.semester, g.shift, g.career_id, c.name AS career_name, c.duration_semester
            FROM groups g
            INNER JOIN careers c ON g.career_id = c.id
            WHERE g.id = ?
        """;

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, groupId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String groupName = rs.getString("group_name");
                String semester = rs.getString("semester");
                String shift = rs.getString("shift");
                String careerName = rs.getString("career_name");
                int duration = rs.getInt("duration_semester");

                // Llenar campos de texto
                nameTxt.setText(groupName);

                // Seleccionar carrera en el combo
                String targetCareerItem = careerName + " - " + duration + " semestres";

                // Si el combo aún no está cargado, lo cargamos primero
                if (careerBox.getItemCount() == 0) {
                    LoadCareers();
                }

                for (int i = 0; i < careerBox.getItemCount(); i++) {
                    String item = careerBox.getItemAt(i);
                    if (item.startsWith(careerName)) {
                        careerBox.setSelectedIndex(i);
                        break;
                    }
                }

                // Cargar semestres disponibles según la carrera seleccionada
                LoadSemestersForSelectedCareer();

                // Seleccionar el semestre correcto
                for (int i = 0; i < semesterBox.getItemCount(); i++) {
                    if (semesterBox.getItemAt(i).equals(semester)) {
                        semesterBox.setSelectedIndex(i);
                        break;
                    }
                }

                // Seleccionar turno
                shiftBox.setSelectedItem(shift);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this,
                    "Error al cargar datos del grupo.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        bg = new javax.swing.JPanel();
        title = new javax.swing.JLabel();
        nameLbl = new javax.swing.JLabel();
        nameTxt = new javax.swing.JTextField();
        lastLbl = new javax.swing.JLabel();
        userLbl = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        button = new javax.swing.JButton();
        careerBox = new javax.swing.JComboBox<>();
        semesterBox = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();
        shiftBox = new javax.swing.JComboBox<>();

        setBackground(new java.awt.Color(255, 255, 255));

        bg.setBackground(new java.awt.Color(255, 255, 255));

        title.setText("Registrar nuevo Grupo");

        nameLbl.setText("Nombre");

        lastLbl.setText("Carrera");

        userLbl.setText("Semestre");

        jSeparator1.setForeground(new java.awt.Color(204, 204, 204));
        jSeparator1.setOrientation(javax.swing.SwingConstants.VERTICAL);
        jSeparator1.setPreferredSize(new java.awt.Dimension(200, 10));

        button.setBackground(new java.awt.Color(18, 90, 173));
        button.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        button.setForeground(new java.awt.Color(255, 255, 255));
        button.setText("Registrar");
        button.setBorderPainted(false);
        button.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        button.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                buttonActionPerformed(evt);
            }
        });

        jLabel1.setText("Turno");

        shiftBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Matutino", "Vespertino", "Nocturno" }));
        shiftBox.setSelectedIndex(-1);

        javax.swing.GroupLayout bgLayout = new javax.swing.GroupLayout(bg);
        bg.setLayout(bgLayout);
        bgLayout.setHorizontalGroup(
            bgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(bgLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(bgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(bgLayout.createSequentialGroup()
                        .addGroup(bgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(bgLayout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, bgLayout.createSequentialGroup()
                                .addGroup(bgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(shiftBox, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, bgLayout.createSequentialGroup()
                                        .addComponent(nameLbl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addGap(223, 223, 223))
                                    .addComponent(nameTxt, javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, bgLayout.createSequentialGroup()
                                        .addComponent(lastLbl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addGap(182, 182, 182))
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, bgLayout.createSequentialGroup()
                                        .addComponent(userLbl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addGap(180, 180, 180))
                                    .addComponent(careerBox, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(semesterBox, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(68, 68, 68)))
                        .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(70, 70, 70)
                        .addComponent(button, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(72, 72, 72))
                    .addGroup(bgLayout.createSequentialGroup()
                        .addComponent(title, javax.swing.GroupLayout.DEFAULT_SIZE, 278, Short.MAX_VALUE)
                        .addGap(553, 553, 553))))
        );
        bgLayout.setVerticalGroup(
            bgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(bgLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(title, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(bgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(bgLayout.createSequentialGroup()
                        .addComponent(nameLbl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(nameTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(lastLbl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(careerBox, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(userLbl, javax.swing.GroupLayout.DEFAULT_SIZE, 17, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(semesterBox, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(shiftBox, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(92, 92, 92))
                    .addGroup(bgLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(button, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(42, 42, 42))
                    .addGroup(bgLayout.createSequentialGroup()
                        .addComponent(jSeparator1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(26, 26, 26))))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(bg, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(bg, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buttonActionPerformed
        String name = nameTxt.getText();
        String careerSelected = (String) careerBox.getSelectedItem();
        String semesterSelected = (String) semesterBox.getSelectedItem();
        String shiftSelected = (String) shiftBox.getSelectedItem();

        // Validación de campos
        if (name.isEmpty() || careerSelected == null || semesterSelected == null || shiftSelected == null) {
            JOptionPane.showMessageDialog(this,
                    "Debe llenar todos los campos.",
                    "AVISO", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int careerId = -1;
        try (Connection conn = DBConnection.getConnection()) {

            PreparedStatement psCareer = conn.prepareStatement("SELECT id FROM careers WHERE name = ?");
            psCareer.setString(1, careerSelected.split(" - ")[0]);
            ResultSet rsCareer = psCareer.executeQuery();
            if (rsCareer.next()) {
                careerId = rsCareer.getInt("id");
            }

            if (careerId == -1) {
                JOptionPane.showMessageDialog(this,
                        "Error al identificar la carrera seleccionada.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!isEdition) {
                String sql = "INSERT INTO groups (name, career_id, semester, shift) VALUES (?, ?, ?, ?)";
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setString(1, name);
                    ps.setInt(2, careerId);
                    ps.setString(3, semesterSelected);
                    ps.setString(4, shiftSelected);
                    ps.executeUpdate();
                }
            } else {
                String sql = "UPDATE groups SET name=?, career_id=?, semester=?, shift=? WHERE id=?";
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setString(1, name);
                    ps.setInt(2, careerId);
                    ps.setString(3, semesterSelected);
                    ps.setString(4, shiftSelected);
                    ps.setInt(5, groupId);
                    ps.executeUpdate();
                }
            }

            String successMsg = isEdition ? "modificado" : "registrado";
            JOptionPane.showMessageDialog(this, "Grupo " + successMsg + " exitosamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);

            if (!isEdition) {
                nameTxt.setText("");
                careerBox.setSelectedIndex(-1);
                semesterBox.removeAllItems();
                shiftBox.setSelectedIndex(-1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            String errorMsg = isEdition ? "modificar" : "registrar";
            JOptionPane.showMessageDialog(this, "Ocurrió un error al " + errorMsg + " el grupo.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_buttonActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel bg;
    private javax.swing.JButton button;
    private javax.swing.JComboBox<String> careerBox;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JLabel lastLbl;
    private javax.swing.JLabel nameLbl;
    private javax.swing.JTextField nameTxt;
    private javax.swing.JComboBox<String> semesterBox;
    private javax.swing.JComboBox<String> shiftBox;
    private javax.swing.JLabel title;
    private javax.swing.JLabel userLbl;
    // End of variables declaration//GEN-END:variables
}
