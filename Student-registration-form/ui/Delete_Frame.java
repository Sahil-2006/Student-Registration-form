package ui;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

import backend.Student_detail;

public class Delete_Frame implements ActionListener {
    JFrame deleteFrame;
    JLabel head, lid, lcheck, lstate, lsuccess;
    JTextField tid;
    JButton bcheck, bdelete, back;
    Student_detail ob;

    public Delete_Frame() {
        deleteFrame = new JFrame("Delete Profile");

        // frame styling
        deleteFrame.getContentPane().setBackground(new Color(250, 245, 250));
        deleteFrame.setResizable(false);

        head = new JLabel("Delete Profile");
        head.setBounds(150, 60, 300, 50);
        head.setFont(new Font("Verdana", Font.BOLD, 18));

    lid = new JLabel("Registration no: ");
    lid.setBounds(70, 120, 120, 30);
    lid.setFont(new Font("Verdana", Font.PLAIN, 14));

    tid = new JTextField();
    tid.setBounds(200, 130, 140, 20);
    tid.setFont(new Font("Verdana", Font.PLAIN, 13));

    bcheck = new JButton("Check");
    bcheck.setBounds(360, 120, 90, 30);
    bcheck.setFont(new Font("Verdana", Font.PLAIN, 13));
    bcheck.setBackground(new Color(70, 130, 180));
    bcheck.setForeground(Color.WHITE);
    bcheck.addActionListener(this);

    lcheck = new JLabel();
    lcheck.setBounds(150, 150, 220, 30);
    lcheck.setFont(new Font("Verdana", Font.PLAIN, 13));

    lstate = new JLabel();
    lstate.setBounds(150, 220, 230, 30);
    lstate.setVisible(false);
    lstate.setFont(new Font("Verdana", Font.PLAIN, 13));

    bdelete = new JButton("Delete");
    bdelete.setBounds(160, 270, 120, 30);
    bdelete.setFont(new Font("Verdana", Font.PLAIN, 14));
    bdelete.setBackground(new Color(220, 53, 69));
    bdelete.setForeground(Color.WHITE);
    bdelete.addActionListener(this);
    bdelete.setVisible(false);

    lsuccess = new JLabel("");
    lsuccess.setBounds(150, 350, 220, 30);
    lsuccess.setFont(new Font("Verdana", Font.PLAIN, 13));

    back = new JButton("Back");
    back.setBounds(10, 410, 100, 40);
    back.setFont(new Font("Verdana", Font.PLAIN, 13));
    back.addActionListener(this);

        deleteFrame.add(head);
        deleteFrame.add(lid);
        deleteFrame.add(tid);
        deleteFrame.add(bcheck);
        deleteFrame.add(lcheck);
        deleteFrame.add(lstate);
        deleteFrame.add(bdelete);
        deleteFrame.add(back);
        deleteFrame.add(lsuccess);

    deleteFrame.setLayout(null);
    deleteFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    deleteFrame.setSize(500, 500);
    deleteFrame.setLocationRelativeTo(null); // center on screen
    deleteFrame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String s = e.getActionCommand();
        if (s.equals("Back")) {
            deleteFrame.setVisible(false);
            new Main_Frame();
        }
        if (s.equals("Check")) {
            ob = new Student_detail();
            if (ob.check(tid.getText()) == 1) {
                lcheck.setText("Profile Present");
                lcheck.setForeground(Color.GREEN);
                lstate.setText("Are you sure to delete?");
                lstate.setForeground(Color.RED);
                lstate.setVisible(true);
                bdelete.setVisible(true);
            } else {
                lcheck.setText("No such Profile");
                lcheck.setForeground(Color.RED);
            }
        }
        if (s.equals("Delete")) {
            if (ob.deleted(tid.getText()) == 1) {
                lsuccess.setText("Deleted successfully!!");
                lsuccess.setForeground(Color.GREEN);
            } else {
                lsuccess.setText("Error!!");
                lsuccess.setForeground(Color.RED);
            }
        }
    }
}
