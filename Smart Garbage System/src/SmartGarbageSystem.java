import javax.swing.*;
import java.awt.*;
import java.util.List;

public class SmartGarbageSystem extends JFrame {
    private GarbageBin bin1, bin2;
    private JProgressBar bar1, bar2;

    public SmartGarbageSystem() {
        bin1 = new GarbageBin("Bin-1", 100);
        bin2 = new GarbageBin("Bin-2", 100);

        setTitle("Smart Garbage Level Monitoring System");
        setSize(500, 400);
        setLayout(new GridLayout(3, 1));

        JPanel binPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        bar1 = new JProgressBar(0, 100);
        bar2 = new JProgressBar(0, 100);
        bar1.setStringPainted(true);
        bar2.setStringPainted(true);

        JButton add1 = new JButton("Add Garbage to Bin-1");
        JButton add2 = new JButton("Add Garbage to Bin-2");

        add1.addActionListener(e -> addGarbage(bin1, bar1, "Bin-1"));
        add2.addActionListener(e -> addGarbage(bin2, bar2, "Bin-2"));

        binPanel.add(bar1);
        binPanel.add(add1);
        binPanel.add(bar2);
        binPanel.add(add2);

        JPanel adminPanel = new JPanel();
        JButton resetBtn = new JButton("Reset Bins");
        JButton viewLogsBtn = new JButton("View Logs");

        resetBtn.addActionListener(e -> {
            bin1.reset();
            bin2.reset();
            updateBars();
            LogHandler.log("Admin reset bins.");
        });

        viewLogsBtn.addActionListener(e -> {
            List<String> logs = LogHandler.readLogs();
            JTextArea textArea = new JTextArea();
            logs.forEach(line -> textArea.append(line + "\n"));
            JOptionPane.showMessageDialog(this, new JScrollPane(textArea),
                                          "Activity Logs", JOptionPane.INFORMATION_MESSAGE);
        });

        adminPanel.add(resetBtn);
        adminPanel.add(viewLogsBtn);

        add(binPanel);
        add(adminPanel);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    private void addGarbage(GarbageBin bin, JProgressBar bar, String name) {
        bin.addGarbage(20);
        bar.setValue(bin.getFillPercentage());
        LogHandler.log(name + " filled to " + bin.getFillPercentage() + "%");

        if (bin.getFillPercentage() >= 80) {
            JOptionPane.showMessageDialog(this, name + " is almost full! (" + bin.getFillPercentage() + "%)",
                                          "Warning", JOptionPane.WARNING_MESSAGE);
            LogHandler.log("ALERT: " + name + " reached " + bin.getFillPercentage() + "%");
        }
    }

    private void updateBars() {
        bar1.setValue(bin1.getFillPercentage());
        bar2.setValue(bin2.getFillPercentage());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SmartGarbageSystem::new);
    }
}
