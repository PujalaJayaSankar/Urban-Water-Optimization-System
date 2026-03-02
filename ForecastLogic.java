import javax.swing.*;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class ForecastLogic {

    static final double DAILY_LIMIT = 500.0;
    static final double TOTAL_SUPPLY = 5000.0;

    // Forecast using AVG * COUNT (Moving Average style)
    public static double forecastDemand() {
        double predicted = 0;

        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT AVG(water_used) AS avg_usage, COUNT(*) AS cnt FROM consumption");

            if (rs.next()) {
                double avg = rs.getDouble("avg_usage");
                int cnt = rs.getInt("cnt");
                predicted = avg * cnt;
            }

            con.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "❌ Forecast Error: " + e.getMessage());
        }

        return predicted;
    }

    public static void showForecast() {
        double predicted = forecastDemand();
        JOptionPane.showMessageDialog(null,
                "📌 Forecast Result\nPredicted Demand = " + predicted + " liters");
    }

    public static void showOptimization() {

        double predicted = forecastDemand();

        String message = "📌 Optimization Result\n\n" +
                "Predicted Demand: " + predicted + " liters\n" +
                "Total Supply: " + TOTAL_SUPPLY + " liters\n\n";

        if (predicted > TOTAL_SUPPLY) {
            message += "⚠ ALERT: Demand exceeds supply!\nControlled distribution required.\n";
        } else {
            message += "✅ Supply is sufficient.\n";
        }

        // check limit
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT house_id, water_used FROM consumption");

            while (rs.next()) {
                int houseId = rs.getInt("house_id");
                double used = rs.getDouble("water_used");

                if (used > DAILY_LIMIT) {
                    message += "\n⚠ House " + houseId + " exceeded daily limit (" + used + " L)";
                }
            }

            con.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "❌ Optimization Error: " + e.getMessage());
        }

        JOptionPane.showMessageDialog(null, message);
    }
}