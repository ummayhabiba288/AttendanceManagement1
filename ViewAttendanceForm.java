import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.sql.*;

public class ViewAttendanceForm extends JFrame {
    JTable table;
    JButton backButton, updateButton;

    public ViewAttendanceForm() {
        setTitle("View Attendance");
        setSize(500, 450);
        setLocation(500, 150);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        table = new JTable();
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(20, 20, 450, 300);
        add(scrollPane);

        backButton = new JButton("Back");
        backButton.setBounds(100, 330, 100, 30);
        add(backButton);

        updateButton = new JButton("Update");
        updateButton.setBounds(280, 330, 100, 30);
        add(updateButton);

        loadAttendance();

        backButton.addActionListener(e -> {
            dispose();
            new AttendanceForm().setVisible(true);
        });

        updateButton.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(null, "Please select a row to update.");
                return;
            }

           
            String name = table.getValueAt(selectedRow, 0).toString();
            String dept = table.getValueAt(selectedRow, 1).toString();
            String date = table.getValueAt(selectedRow, 2).toString();
            String status = table.getValueAt(selectedRow, 3).toString();

            new UpdateAttendanceForm(name, dept, date, status).setVisible(true);
            dispose(); // close view form while updating
        });
    }

    private void loadAttendance() {
        try {
            Connection conn = DBConnection.getConnection();
            String sql = "SELECT s.name, s.dept, a.date, a.status FROM attendance a JOIN students s ON a.student_id = s.id ORDER BY a.date DESC";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            DefaultTableModel model = new DefaultTableModel(new String[]{"Name", "Department", "Date", "Status"}, 0);

            while (rs.next()) {
                String name = rs.getString("name");
                String dept = rs.getString("dept");
                String date = rs.getDate("date").toString();
                String status = rs.getString("status");
                model.addRow(new Object[]{name, dept, date, status});
            }

            table.setModel(model);
            conn.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error loading attendance: " + e.getMessage());
        }
    }
}
