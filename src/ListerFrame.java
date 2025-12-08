import javax.swing.*;
import javax.swing.border.EtchedBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.*;

/*
/ Comp Programming II - Lab11 - Recursive Lister
/ @author Matt Bennett
/ Algorithm refactored from FileFinder Worked Example by Cay Horstmann
*/

public class ListerFrame extends JFrame
{
    JPanel mainPnl;
    JPanel titlePnl;
    JPanel buttonsPnl;
    JPanel textPnl;

    JLabel title;

    JButton listBtn;
    JButton quitBtn;
    JFrame frameQuit = new JFrame("Confirmation");

    JTextArea resultsArea;
    JScrollPane resultsScroller;

    int marginSize = 15;

    public ListerFrame()
    {
        createMainPnl();

        createTitlePnl();
        mainPnl.add(titlePnl);

        createButtonsPnl();
        mainPnl.add(buttonsPnl);

        createTextPnl();
        mainPnl.add(textPnl);

        add(mainPnl);

        setTitle("Comp Prog II - Lab11 - Recursive File Lister");
        setSize(400, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    private void createMainPnl() {
        mainPnl = new JPanel();
        mainPnl.setLayout(new FlowLayout(FlowLayout.CENTER, 0, marginSize));
        mainPnl.setBackground(Color.LIGHT_GRAY);
    }

    private void createTitlePnl() {
        titlePnl = new JPanel();
        title = new JLabel("Recursive File Lister");
        title.setFont(new Font("Verdana", Font.BOLD, 22));
        titlePnl.add(title);
        titlePnl.setBackground(Color.LIGHT_GRAY);
    }

    private void createButtonsPnl()
    {
        buttonsPnl = new JPanel();
        buttonsPnl.setLayout(new GridLayout(1, 2));
        buttonsPnl.setBackground(Color.LIGHT_GRAY);
        buttonsPnl.setPreferredSize(new Dimension(360, 40));

        listBtn = new JButton("LIST files & dirs");
        listBtn.addActionListener((ActionEvent ae) ->
        {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
            File workingDirectory = new File(System.getProperty("user.dir"));
            fileChooser.setCurrentDirectory(workingDirectory);

            if (fileChooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION)
            {
                File selectedDir = fileChooser.getSelectedFile();

                RecursiveLister lister = new RecursiveLister();
                String resultsText = lister.listFiles(selectedDir);
                resultsArea.append(resultsText);

            } else {
                resultsArea.append("\n\nMust choose a directory to proceed.\n");
            }
        });

        quitBtn = new JButton("QUIT the app");
        quitBtn.addActionListener((ActionEvent ae) ->
        {
            int result = JOptionPane.showConfirmDialog(frameQuit, "Are you sure you want to quit?", "Confirm", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

            if (result == JOptionPane.YES_OPTION)
            {
                System.exit(0);
            }
            else
            {
                frameQuit.dispose();
            }
        });

        buttonsPnl.add(listBtn);
        buttonsPnl.add(quitBtn);
    }

    private void createTextPnl() {
        textPnl = new JPanel();
        textPnl.setLayout(new GridLayout(1, 2));
        textPnl.setBackground(Color.WHITE);

        resultsArea = new JTextArea(25, 25);
        resultsArea.setFont(new Font("Verdana", Font.PLAIN, 14));
        resultsArea.setEditable(false);
        resultsArea.setLineWrap(true);
        resultsArea.setWrapStyleWord(true);
        resultsScroller = new JScrollPane(resultsArea);
        resultsScroller.setBorder(new TitledBorder(new EtchedBorder(), "Results:"));
        textPnl.add(resultsScroller);
    }
}