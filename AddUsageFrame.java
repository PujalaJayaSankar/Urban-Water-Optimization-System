import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.time.LocalDate;

public class AddUsageFrame extends JFrame {

    JTextField houseField, usageField;

    public AddUsageFrame() {
        setTitle("Add Water Usage");
        setSize(400, 250);
        setLocationRelativeTo(null);

        JLabel hLabel = new JLabel("House ID:");
        JLabel uLabel = new JLabel("Water Used (Liters):");

        houseField = new JTextField();
        usageField = new JTextField();

        JButton saveBtn = new JButton("Save");
        JButton backBtn = new JButton("Back");

        saveBtn.addActionListener(e -> saveUsage());
        backBtn.addActionListener(e -> dispose());

        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.add(hLabel);
        panel.add(houseField);
        panel.add(uLabel);
        panel.add(usageField);
        panel.add(saveBtn);
        panel.add(backBtn);

        add(panel);
        setVisible(true);
    }

    void saveUsage() {
        try {
            int houseId = Integer.parseInt(houseField.getText());
            double waterUsed = Double.parseDouble(usageField.getText());

            String sql = "INSERT INTO consumption (house_id, usage_date, water_used) VALUES (?, ?, ?)";

            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, houseId);
            ps.setDate(2, java.sql.Date.valueOf(LocalDate.now()));
            ps.setDouble(3, waterUsed);

            ps.executeUpdate();
            con.close();

            JOptionPane.showMessageDialog(this, "✅ Usage Added Successfully!");

            houseField.setText("");
            usageField.setText("");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "❌ Error: " + ex.getMessage());
        }
    }
}