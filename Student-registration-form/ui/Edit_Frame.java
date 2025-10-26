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

public class Edit_Frame implements ActionListener {
    JFrame editFrame;
    JLabel head, lstep, lid, lcheck, lstep2, lname, ladd, lupdate;
    JTextField tid, tname, tadd;
    JButton bcheck, bupdate, back;
    Student_detail ob;

    public Edit_Frame() {
        editFrame = new JFrame("Edit-Address");

        // frame styling
        editFrame.getContentPane().setBackground(new Color(245, 250, 250));
        editFrame.setResizable(false);

        head = new JLabel("Edit-Profile(Address)");
        head.setBounds(160, 30, 300, 50);
        head.setFont(new Font("Verdana", Font.BOLD, 18));

    lstep = new JLabel("Step-1");
    lstep.setBounds(50, 90, 100, 30);
    lstep.setFont(new Font("Verdana", Font.PLAIN, 14));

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
        lcheck.setBounds(150, 150, 200, 30);

    lstep2 = new JLabel("Step-2");
    lstep2.setBounds(50, 200, 100, 30);
    lstep2.setFont(new Font("Verdana", Font.PLAIN, 14));

    lname = new JLabel("Student Name : ");
    lname.setBounds(70, 230, 200, 30);
    lname.setFont(new Font("Verdana", Font.PLAIN, 14));

    tname = new JTextField();
    tname.setBounds(250, 240, 140, 20);
    tname.setFont(new Font("Verdana", Font.PLAIN, 13));
        tname.setEditable(false);

    ladd = new JLabel("Change of Address : ");
    ladd.setBounds(70, 270, 200, 30);
    ladd.setFont(new Font("Verdana", Font.PLAIN, 14));

    tadd = new JTextField();
    tadd.setBounds(250, 280, 140, 20);
    tadd.setFont(new Font("Verdana", Font.PLAIN, 13));
        tadd.setEditable(false);

    bupdate = new JButton("Update");
    bupdate.setBounds(170, 320, 120, 30);
    bupdate.setFont(new Font("Verdana", Font.PLAIN, 14));
    bupdate.setBackground(new Color(40, 167, 69));
    bupdate.setForeground(Color.WHITE);
    bupdate.setEnabled(false);
    bupdate.addActionListener(this);

    lupdate = new JLabel("");
    lupdate.setBounds(150, 350, 200, 30);
    lupdate.setFont(new Font("Verdana", Font.PLAIN, 13));

    back = new JButton("Back");
    back.setBounds(10, 410, 100, 40);
    back.setFont(new Font("Verdana", Font.PLAIN, 13));
    back.addActionListener(this);

        editFrame.add(bcheck);
        editFrame.add(head);
        editFrame.add(lstep);
        editFrame.add(lid);
        editFrame.add(tid);
        editFrame.add(lcheck);
        editFrame.add(lstep2);
        editFrame.add(tadd);
        editFrame.add(ladd);
        editFrame.add(tname);
        editFrame.add(lname);
        editFrame.add(bupdate);
        editFrame.add(lupdate);
        editFrame.add(back);

    editFrame.setLayout(null);
    editFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    editFrame.setSize(500, 500);
    editFrame.setLocationRelativeTo(null); // center on screen
    editFrame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String s = e.getActionCommand();
        if (s.equals("Back")) {
            editFrame.setVisible(false);
            new Main_Frame();
        }
        if (s.equals("Check")) {
            ob = new Student_detail();
            if (ob.check(tid.getText()) == 1) {
                lcheck.setText("Profile Present");
                lcheck.setForeground(Color.GREEN);
                tname.setText(ob.name);
                tadd.setEditable(true);
                bupdate.setEnabled(true);
            } else {
                lcheck.setText("No such Profile");
                lcheck.setForeground(Color.RED);
            }
        }
        if (s.equals("Update")) {
            if (tadd.getText().equals("")) {
                lupdate.setText("Empty Creditals");
                lupdate.setForeground(Color.RED);
            } else if (ob.update(tadd.getText()) == 1) {
                lupdate.setText("Updated Successfully!");
                lupdate.setForeground(Color.GREEN);
            } else {
                lupdate.setText("Error!!");
                lupdate.setForeground(Color.RED);
            }
        }
    }
}
