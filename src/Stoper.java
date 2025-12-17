import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Stoper extends JFrame {
    private JPanel panel;
    private JButton stop;
    private JButton start;
    private JButton reset;
    private JTextField czas;
    private Timer timer;
    private int licz = 0;

    public Stoper() {
        setTitle("Aneta Fornal");
        GridBagConstraints gbc = new GridBagConstraints();
        czas.setFont(new Font("Serif", Font.BOLD, 30));
        czas.setHorizontalAlignment(JTextField.CENTER);
        czas.setEditable(false);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 3;
        gbc.insets = new Insets(20, 20, 20, 20);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(czas, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 1;

        gbc.gridx = 0;
        gbc.insets = new Insets(10, 20, 20, 10);
        panel.add(start, gbc);

        gbc.gridx = 1;
        gbc.insets = new Insets(10, 10, 20, 10);
        panel.add(stop, gbc);

        gbc.gridx = 2;
        gbc.insets = new Insets(10, 10, 20, 20);
        panel.add(reset, gbc);

        timer = new Timer(1, new ActionListener() {
            int sekundy, minuty, godziny, milisekundy;
            String m, s, h, mili;

            @Override
            public void actionPerformed(ActionEvent e) {
                licz++;
                milisekundy = licz % 1000;
                sekundy = (licz / 1000) % 60;
                minuty = (licz / (1000 * 60)) % 60;
                godziny = (licz / (1000 * 60 * 60));
                if(minuty < 10){ m = "0" + minuty; } else { m = "" + minuty; }
                if(godziny < 10){ h = "0" + godziny; } else { h = "" + godziny; }
                if (sekundy < 10){ s = "0" + sekundy; } else { s = "" + sekundy; }
                if (milisekundy < 100) { mili = String.format("%03d", milisekundy); } else { mili = "" + milisekundy; }
                czas.setText(h + ":" + m + ":" + s + ":" + mili);
            }
        });

        start.addActionListener(e -> {
            timer.start();
        });
        stop.addActionListener(e -> {
            timer.stop();
        });
        reset.addActionListener(e -> {
            timer.stop();
            licz = 0;
            czas.setText("00:00:00:000");
        });

        setContentPane(panel);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
