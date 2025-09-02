import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
import java.util.ArrayList;

public class AttendanceForm extends JFrame {
    JComboBox<String> studentCombo;
    JComboBox<String> statusCombo;
    JButton saveButton, viewButton;
    java.util.Date selectedDate;
    JSpinner dateSpinner;

    ArrayList<Integer> studentIds = new ArrayList<>();

    public AttendanceForm() {
        setTitle("Mark Attendance");
        setSize(400, 300);
        setLocation(500,300);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel dateLabel = new JLabel("Select Date:");
        dateLabel.setBounds(30, 20, 100, 25);
        add(dateLabel);

        dateSpinner = new JSpinner(new SpinnerDateModel());
        dateSpinner.setBounds(130, 20, 200, 25);
        JSpinner.DateEditor editor = new JSpinner.DateEditor(dateSpinner, "yyyy-MM-dd");
        dateSpinner.setEditor(editor);
        add(dateSpinner);

        JLabel studentLabel = new JLabel("Student:");
        studentLabel.setBounds(30, 60, 100, 25);
        add(studentLabel);

        studentCombo = new JComboBox<>();
        studentCombo.setBounds(130, 60, 200, 25);
        add(studentCombo);

        JLabel statusLabel = new JLabel("Status:");
        statusLabel.setBounds(30, 100, 100, 25);
        add(statusLabel);

        statusCombo = new JComboBox<>(new String[]{"Present", "Absent"});
        statusCombo.setBounds(130, 100, 200, 25);
        add(statusCombo);

        saveButton = new JButton("Save");
        saveButton.setBounds(130, 140, 100, 30);
        add(saveButton);

        viewButton = new JButton("View Attendance");
        viewButton.setBounds(130, 180, 150, 30);
        add(viewButton);

        loadStudents();

        saveButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                saveAttendance();
            }
        });

        viewButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
                new ViewAttendanceForm().setVisible(true);
            }
        });
    }

    private void loadStudents() {
        try {
            Connection conn = DBConnection.getConnection();
            String sql = "SELECT id, name FROM students";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            studentCombo.removeAllItems();
            studentIds.clear();
            while (rs.next()) {
                studentIds.add(rs.getInt("id"));
                studentCombo.addItem(rs.getString("name"));
            }
            conn.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error loading students: " + e.getMessage());
        }
    }

    private void saveAttendance() {
        try {
            int index = studentCombo.getSelectedIndex();
            if (index == -1) {
                JOptionPane.showMessageDialog(null, "No student selected");
                return;
            }
            int studentId = studentIds.get(index);
            java.util.Date utilDate = (java.util.Date) dateSpinner.getValue();
            java.sql.Date sqlDate = new java.sql.Date(utilDate.getTime());
            String status = (String) statusCombo.getSelectedItem();

            Connection conn = DBConnection.getConnection();
            String sqlCheck = "SELECT * FROM attendance WHERE student_id=? AND date=?";
            PreparedStatement psCheck = conn.prepareStatement(sqlCheck);
            psCheck.setInt(1, studentId);
            psCheck.setDate(2, sqlDate);
            ResultSet rs = psCheck.executeQuery();

            if (rs.next()) {
                String sqlUpdate = "UPDATE attendance SET status=? WHERE student_id=? AND date=?";
                PreparedStatement psUpdate = conn.prepareStatement(sqlUpdate);
                psUpdate.setString(1, status);
                psUpdate.setInt(2, studentId);
                psUpdate.setDate(3, sqlDate);
                psUpdate.executeUpdate();
                JOptionPane.showMessageDialog(null, "Attendance updated");
            } else {
                String sqlInsert = "INSERT INTO attendance (student_id, date, status) VALUES (?, ?, ?)";
                PreparedStatement psInsert = conn.prepareStatement(sqlInsert);
                psInsert.setInt(1, studentId);
                psInsert.setDate(2, sqlDate);
                psInsert.setString(3, status);
                psInsert.executeUpdate();
                JOptionPane.showMessageDialog(null, "Attendance saved");
            }
            conn.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error saving attendance: " + e.getMessage());
        }
    }
}
