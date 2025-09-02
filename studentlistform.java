
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class studentlistform extends JFrame {
    JTable table;
    JButton backButton;

    public studentlistform() {
        setTitle("Student List");
        setSize(500, 400);
        setLocation(500, 150);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        table = new JTable();
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(20, 20, 440, 280);
        add(scrollPane);

        backButton = new JButton("Back");
        backButton.setBounds(180, 320, 100, 30);
        add(backButton);

        backButton.addActionListener(e -> dispose()); 

        loadStudents();
    }

    private void loadStudents() {
        try {
            Connection conn = DBConnection.getConnection();
            String sql = "SELECT id, name FROM students ORDER BY id";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            DefaultTableModel model = new DefaultTableModel(new String[]{"ID", "Name"}, 0);
            while (rs.next()) {
                model.addRow(new Object[]{rs.getString("id"), rs.getString("name")});
            }

            table.setModel(model);
            conn.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error loading students: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        new studentlistform().setVisible(true);
    }
}
