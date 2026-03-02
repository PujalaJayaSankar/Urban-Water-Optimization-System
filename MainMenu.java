import javax.swing.*;
import java.awt.*;

public class MainMenu extends JFrame {

    public MainMenu() {
        setTitle("Urban Water Optimization - Main Menu");
        setSize(450, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel title = new JLabel("Urban Water Optimization System", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));

        JButton addBtn = new JButton("Add Water Usage");
        JButton forecastBtn = new JButton("Forecast Demand");
        JButton optimizeBtn = new JButton("Optimize Distribution");
        JButton reportBtn = new JButton("Generate Report");
        JButton exitBtn = new JButton("Exit");

        addBtn.addActionListener(e -> new AddUsageFrame());
        forecastBtn.addActionListener(e -> ForecastLogic.showForecast());
        optimizeBtn.addActionListener(e -> ForecastLogic.showOptimization());
        reportBtn.addActionListener(e -> new ReportFrame());
        exitBtn.addActionListener(e -> System.exit(0));

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 1, 10, 10));
        panel.add(addBtn);
        panel.add(forecastBtn);
        panel.add(optimizeBtn);
        panel.add(reportBtn);
        panel.add(exitBtn);

        add(title, BorderLayout.NORTH);
        add(panel, BorderLayout.CENTER);

        setVisible(true);
    }

    public static void main(String[] args) {
        new MainMenu();
    }
}