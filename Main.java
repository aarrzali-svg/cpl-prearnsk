import java.util.Scanner;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {

        ModeSelector selector = new ModeSelector();
        selector.setVisible(true);

        // Wait until user selects a mode
        while (selector.getSelectedMode() == null) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        GameMode mode = selector.getSelectedMode();

        if (mode == GameMode.HUMAN_VS_HUMAN) {
            TicTacToe human = new TicTacToe();
        } else {
            vsComputer AI = new vsComputer();
        }
    }
}