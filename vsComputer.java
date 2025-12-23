import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;
import javax.swing.Timer;

public class vsComputer implements ActionListener {

    Random random = new Random();
    JFrame frame = new JFrame();
    JPanel title_panel = new JPanel();
    JPanel button_panel = new JPanel();
    JLabel textField = new JLabel();
    JButton[] buttons = new JButton[9];

    JFrame choiceFrame = new JFrame();

    vsComputer() {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());
        frame.setSize(800,800);
        frame.setVisible(true);

        textField.setLayout(new BorderLayout());
        textField.setForeground(Color.MAGENTA);
        textField.setBackground(Color.BLACK);
        textField.setFont(new Font("Ink Free",Font.BOLD,50));
        textField.setHorizontalAlignment(JLabel.CENTER);
        textField.setVerticalAlignment(JLabel.CENTER);
        textField.setText("Tic Tac Toe");
        textField.setOpaque(true);

        title_panel.setLayout(new BorderLayout());
        //title_panel.setBounds(0,0,800,100);
        title_panel.setPreferredSize(new Dimension(0,100));

        button_panel.setLayout(new GridLayout(3,3));
        //button_panel.setBounds(0,100,800,700);
        button_panel.setBackground(new Color(150,150,150));

        for(int i = 0; i < 9; i++)
        {
            buttons[i] = new JButton();
            button_panel.add(buttons[i]);
            buttons[i].setFont(new Font("MV Boli",Font.BOLD,90));
            buttons[i].setFocusable(false);
            buttons[i].setBackground(Color.BLACK);
            buttons[i].addActionListener(this);
        }

        title_panel.add(textField);
        frame.add(title_panel,BorderLayout.NORTH);
        frame.add(button_panel);

        setter();
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        for(int i = 0; i < 9; i++)
        {
            if(e.getSource()==buttons[i])
            {
                if(buttons[i].getText() == "")
                {
                    textField.setText("AI Turn");
                    buttons[i].setForeground(new Color(0,0,255));
                    buttons[i].setText("X");
                    draw();
                    check();

                    startAIMove();
                }
            }
        }
    }

    public void AIturn()
    {
        int move,count = 0;

        for(int i=0;i<9;i++)
        {
            if(!Objects.equals(buttons[i].getText(), ""))
            {
                count++;
            }
        }

        if(count == 9)
        {
            return;
        }

        do
        {
            move = random.nextInt(9);
        }
        while(!Objects.equals(buttons[move].getText(), ""));

        buttons[move].setForeground(Color.RED);
        buttons[move].setText("O");
        textField.setText("Your Turn");
    }

    public void draw()
    {
        int count = 0;

        for(int i=0;i<9;i++)
        {
            if(!Objects.equals(buttons[i].getText(), ""))
            {
                count++;
            }
        }

        if(count == 9)
        {
            textField.setForeground(Color.RED);
            textField.setText("Draw");
            for(int i = 0; i < 9; i++)
            {
                buttons[i].setEnabled(false);
            }
        }
    }

    public void setter()
    {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException ex) {
            throw new RuntimeException(ex);
        }
        textField.setText("Your Turn");
    }

    public void startAIMove() {
        Timer timer = new Timer(1000, e -> {
            AIturn();
            draw();
            check();
        });
        timer.setRepeats(false);
        timer.start();
    }

    public void check() {

        //Check If X is Winning

        if(
                buttons[0].getText() == "X" &&
                buttons[1].getText() == "X" &&
                buttons[2].getText() == "X" )
        {
            xWins(0,1,2);
        }

        if(
                buttons[3].getText() == "X" &&
                buttons[4].getText() == "X" &&
                buttons[5].getText() == "X" )
        {
            xWins(3,4,5);
        }

        if(
                buttons[6].getText() == "X" &&
                buttons[7].getText() == "X" &&
                buttons[8].getText() == "X" )
        {
            xWins(6,7,8);
        }

        if(
                buttons[0].getText() == "X" &&
                buttons[3].getText() == "X" &&
                buttons[6].getText() == "X" )
        {
            xWins(0,3,6);
        }

        if(
                buttons[1].getText() == "X" &&
                buttons[4].getText() == "X" &&
                buttons[7].getText() == "X" )
        {
            xWins(1,4,7);
        }

        if(
                buttons[2].getText() == "X" &&
                buttons[5].getText() == "X" &&
                buttons[8].getText() == "X" )
        {
            xWins(2,5,8);
        }

        if(
                buttons[0].getText() == "X" &&
                buttons[4].getText() == "X" &&
                buttons[8].getText() == "X" )
        {
            xWins(0,4,8);
        }

        if(
                buttons[2].getText() == "X" &&
                buttons[4].getText() == "X" &&
                buttons[6].getText() == "X" )
        {
            xWins(2,4,6);
        }

        //Check if O is winning

        if(
                buttons[0].getText() == "O" &&
                buttons[1].getText() == "O" &&
                buttons[2].getText() == "O" )
        {
            oWins(0,1,2);
        }

        if(
                buttons[3].getText() == "O" &&
                buttons[4].getText() == "O" &&
                buttons[5].getText() == "O" )
        {
            oWins(3,4,5);
        }

        if(
                buttons[6].getText() == "O" &&
                buttons[7].getText() == "O" &&
                buttons[8].getText() == "O" )
        {
            oWins(6,7,8);
        }

        if(
                buttons[0].getText() == "O" &&
                buttons[3].getText() == "O" &&
                buttons[6].getText() == "O" )
        {
            oWins(0,3,6);
        }

        if(
                buttons[1].getText() == "O" &&
                buttons[4].getText() == "O" &&
                buttons[7].getText() == "O" )
        {
            oWins(1,4,7);
        }

        if(
                buttons[2].getText() == "O" &&
                buttons[5].getText() == "O" &&
                buttons[8].getText() == "O" )
        {
            oWins(2,5,8);
        }

        if(
                buttons[0].getText() == "O" &&
                buttons[4].getText() == "O" &&
                buttons[8].getText() == "O" )
        {
            oWins(0,4,8);
        }

        if(
                buttons[2].getText() == "O" &&
                buttons[4].getText() == "O" &&
                buttons[6].getText() == "O" )
        {
            oWins(2,4,6);
        }
    }

    public void xWins(int a, int b, int c) {
        buttons[a].setBackground(Color.GREEN);
        buttons[b].setBackground(Color.GREEN);
        buttons[c].setBackground(Color.GREEN);

        for(int i = 0; i < 9; i++)
        {
            buttons[i].setEnabled(false);
        }
        textField.setForeground(Color.GREEN);
        textField.setText("You Win");
    }

    public void oWins(int a, int b, int c) {
        buttons[a].setBackground(Color.GREEN);
        buttons[b].setBackground(Color.GREEN);
        buttons[c].setBackground(Color.GREEN);

        for(int i = 0; i < 9; i++)
        {
            buttons[i].setEnabled(false);
        }
        textField.setForeground(Color.GREEN);
        textField.setText("AI Wins");
    }
}
