import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class ReportFrame extends JFrame {

    JTable table;
    DefaultTableModel model;

    public ReportFrame() {
        setTitle("Water Consumption Report");
        setSize(500, 400);
        setLocationRelativeTo(null);

        model = new DefaultTableModel();
        model.addColumn("House ID");
        model.addColumn("Total Usage (Liters)");

        table = new JTable(model);

        JButton loadBtn = new JButton("Load Report");
        JButton backBtn = new JButton("Back");

        loadBtn.addActionListener(e -> loadReport());
        backBtn.addActionListener(e -> dispose());

        JPanel btnPanel = new JPanel();
        btnPanel.add(loadBtn);
        btnPanel.add(backBtn);

        add(new JScrollPane(table), BorderLayout.CENTER);
        add(btnPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    void loadReport() {
        model.setRowCount(0);

        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(
                    "SELECT house_id, SUM(water_used) AS total_usage FROM consumption GROUP BY house_id"
            );

            while (rs.next()) {
                int houseId = rs.getInt("house_id");
                double total = rs.getDouble("total_usage");

                model.addRow(new Object[]{houseId, total});
            }

            con.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "❌ Report Error: " + e.getMessage());
        }
    }
}