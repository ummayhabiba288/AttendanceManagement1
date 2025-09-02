import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class UpdateAttendanceForm extends JFrame {
    JComboBox<String> statusBox;
    JButton updateButton, cancelButton;
    String name, dept, date, currentStatus;

    public UpdateAttendanceForm(String name, String dept, String date, String currentStatus) {
        this.name = name;
        this.dept = dept;
        this.date = date;
        this.currentStatus = currentStatus;

        setTitle("Update Attendance");
        setSize(350, 250);
        setLayout(null);
        setLocation(550, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel nameLabel = new JLabel("Name: " + name);
        nameLabel.setBounds(30, 20, 300, 25);
        add(nameLabel);

        JLabel dateLabel = new JLabel("Date: " + date);
        dateLabel.setBounds(30, 50, 300, 25);
        add(dateLabel);

        JLabel statusLabel = new JLabel("Status:");
        statusLabel.setBounds(30, 90, 100, 25);
        add(statusLabel);

        statusBox = new JComboBox<>(new String[]{"Present", "Absent", "Late"});
        statusBox.setSelectedItem(currentStatus);
        statusBox.setBounds(130, 90, 150, 25);
        add(statusBox);

        updateButton = new JButton("Update");
        updateButton.setBounds(50, 140, 100, 30);
        add(updateButton);

        cancelButton = new JButton("Cancel");
        cancelButton.setBounds(180, 140, 100, 30);
        add(cancelButton);

        updateButton.addActionListener(e -> updateAttendance());
        cancelButton.addActionListener(e -> {
            dispose();
            new ViewAttendanceForm().setVisible(true);
        });
    }

    private void updateAttendance() {
        try {
            Connection conn = DBConnection.getConnection();

            String getIdSql = "SELECT id FROM students WHERE name=? AND dept=?";
            PreparedStatement ps1 = conn.prepareStatement(getIdSql);
            ps1.setString(1, name);
            ps1.setString(2, dept);
            ResultSet rs = ps1.executeQuery();

            if (rs.next()) {
                int studentId = rs.getInt("id");

               
                String updateSql = "UPDATE attendance SET status=? WHERE student_id=? AND date=?";
                PreparedStatement ps2 = conn.prepareStatement(updateSql);
                ps2.setString(1, statusBox.getSelectedItem().toString());
                ps2.setInt(2, studentId);
                ps2.setDate(3, java.sql.Date.valueOf(date));
                int rowsAffected = ps2.executeUpdate();

                if (rowsAffected > 0) {
                    JOptionPane.showMessageDialog(null, "Attendance updated.");
                } else {
                    JOptionPane.showMessageDialog(null, "No record found to update.");
                }

                ps1.close();
                ps2.close();
                conn.close();

                dispose();
                new ViewAttendanceForm().setVisible(true);
            } else {
                JOptionPane.showMessageDialog(null, "Student not found.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error updating attendance: " + ex.getMessage());
        }
    }
}
