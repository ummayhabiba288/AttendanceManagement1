import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class AddStudentForm extends JFrame {
    JTextField nameField, deptField;
    JButton addButton, attendanceButton;

    public AddStudentForm() {
        setTitle("Add Student");
        setSize(400, 250);
        setLocation(500,300);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(30, 30, 100, 25);
        add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(130, 30, 200, 25);
        add(nameField);

        JLabel deptLabel = new JLabel("Department:");
        deptLabel.setBounds(30, 70, 100, 25);
        add(deptLabel);

        deptField = new JTextField();
        deptField.setBounds(130, 70, 200, 25);
        add(deptField);

        addButton = new JButton("Add Student");
        addButton.setBounds(130, 110, 130, 30);
        add(addButton);

        attendanceButton = new JButton("Mark Attendance");
        attendanceButton.setBounds(130, 150, 130, 30);
        add(attendanceButton);
        
     

        addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText().trim();
                String dept = deptField.getText().trim();

                if (name.isEmpty() || dept.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please fill in all fields.");
                    return;
                }

                try {
                    Connection conn = DBConnection.getConnection();

                    if (conn == null) {
                        JOptionPane.showMessageDialog(null, "Database connection failed.");
                        return;
                    }

                    String sql = "INSERT INTO students (name, dept) VALUES (?, ?)";
                    PreparedStatement ps = conn.prepareStatement(sql);
                    ps.setString(1, name);
                    ps.setString(2, dept);
                    ps.executeUpdate();

                    JOptionPane.showMessageDialog(null, "Student added successfully!");
                    nameField.setText("");
                    deptField.setText("");

                    ps.close(); 
                    conn.close();
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
                }
            }
        });

        attendanceButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
               
                new AttendanceForm().setVisible(true);
            }
        });
    }

    
    public static void main(String[] args) {
        new AddStudentForm().setVisible(true);
    }
}


