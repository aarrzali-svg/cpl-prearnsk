import javax.swing.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


    public class ModeSelector extends JFrame {

        private GameMode selectedMode = null;

        public ModeSelector() {
            setLayout(new BorderLayout());
            setTitle("Select Game Mode");
            setBackground(Color.BLACK);
            setSize(500, 500);
            setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            setLocationRelativeTo(null);

            JPanel title_panel = new JPanel();
            JPanel button_panel = new JPanel();
            JPanel subButton1 = new JPanel();
            JPanel subButton2 = new JPanel();
            JLabel textField = new JLabel();

            title_panel.setLayout(new BorderLayout());
            //title_panel.setBounds(0,0,500,100);
            title_panel.setPreferredSize(new Dimension(0,100));

            button_panel.setLayout(new BorderLayout());
            button_panel.setSize(500,400);

            textField.setLayout(new BorderLayout());
            textField.setForeground(Color.MAGENTA);
            textField.setBackground(Color.BLACK);
            textField.setFont(new Font("Ink Free",Font.BOLD,30));
            textField.setHorizontalAlignment(JLabel.CENTER);
            textField.setVerticalAlignment(JLabel.CENTER);
            textField.setText("Select Game Mode");
            textField.setOpaque(true);

            subButton1.setLayout(new BorderLayout());
            //subButton1.setBounds(0,100,500,200);
            subButton1.setPreferredSize(new Dimension(0,200));
            subButton1.setFont(new Font("Arial",Font.ITALIC,30));

            subButton2.setLayout(new BorderLayout());
            //subButton2.setBounds(0,300,500,200);
            subButton2.setPreferredSize(new Dimension(0,200));
            subButton2.setFont(new Font("Arial",Font.ITALIC,30));

            JButton humanBtn = new JButton("Human Vs Human");
            humanBtn.setFocusPainted(false);
            humanBtn.setBackground(Color.BLACK);
            humanBtn.setForeground(Color.GREEN);
            humanBtn.setFont(new Font("Arial",Font.ITALIC,30));

            JButton aiBtn = new JButton("Human Vs Computer");
            aiBtn.setBackground(Color.BLACK);
            aiBtn.setForeground(Color.GREEN);
            aiBtn.setBounds(0,100,500,200);
            aiBtn.setFont(new Font("Arial",Font.ITALIC,30));

            humanBtn.addActionListener(e -> {
                selectedMode = GameMode.HUMAN_VS_HUMAN;
                dispose();
            });

            aiBtn.addActionListener(e -> {
                selectedMode = GameMode.HUMAN_VS_AI;
                dispose();
            });

            title_panel.add(textField);
            add(title_panel,BorderLayout.NORTH);
            add(button_panel);
            button_panel.add(subButton1,BorderLayout.NORTH);
            button_panel.add(subButton2,BorderLayout.SOUTH);
            subButton1.add(humanBtn,BorderLayout.CENTER);
            subButton2.add(aiBtn,BorderLayout.CENTER);
        }

        public GameMode getSelectedMode() {
            return selectedMode;
        }
    }

