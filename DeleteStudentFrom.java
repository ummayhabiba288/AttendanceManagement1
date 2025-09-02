
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.sql.*;

public class DeleteAttendanceForm extends JFrame {
    JTable table;
    JButton deleteButton, cancelButton;

    public DeleteAttendanceForm() {
        setTitle("Delete Attendance");
        setSize(500, 450);
        setLocation(500, 150);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        table = new JTable();
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(20, 20, 440, 300);
        add(scrollPane);

        deleteButton = new JButton("Delete");
        deleteButton.setBounds(100, 340, 100, 30);
        add(deleteButton);

        cancelButton = new JButton("Cancel");
        cancelButton.setBounds(280, 340, 100, 30);
        add(cancelButton);

        loadAttendance();

        deleteButton.addActionListener(e -> deleteAttendance());
        cancelButton.addActionListener(e -> dispose());
    }

    
    private void loadAttendance() {
        try {
            Connection conn = DBConnection.getConnection();
            String sql = "SELECT a.id, s.name, s.dept, a.date, a.status FROM attendance a JOIN students s ON a.student_id = s.id ORDER BY a.date DESC";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            DefaultTableModel model = new DefaultTableModel(new String[]{"ID","Name", "Department", "Date", "Status"}, 0);
            while(rs.next()){
                model.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("dept"),
                    rs.getDate("date").toString(),
                    rs.getString("status")
                });
            }

            table.setModel(model);
            conn.close();
        } catch(Exception e){
            JOptionPane.showMessageDialog(null, "Error loading attendance: " + e.getMessage());
        }
    }

   
    private void deleteAttendance() {
        int selectedRow = table.getSelectedRow();
        if(selectedRow == -1){
            JOptionPane.showM
