package CalculatorModel;

import java.awt.*;
import java.awt.event.*;

public class CalculatorView extends Frame {
    private TextField txtOp1;
    private TextField txtOp2;
    private TextField txtRes;

    private Button btnAdd;
    private Button btnSub;
    private Button btnMul;
    private Button btnDiv;
    private Button btnFact;
    private Button btnPow;
    private Button btnNeg;

    public CalculatorView() {
        super("Calculator");

        // Set up layout
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        // Initialize components
        txtOp1 = new TextField(10);
        txtOp2 = new TextField(10);
        txtRes = new TextField(10);
        txtRes.setEditable(false);

        btnAdd = new Button("+");
        btnAdd.setActionCommand("add");

        btnSub = new Button("-");
        btnSub.setActionCommand("sub");

        btnMul = new Button("*");
        btnMul.setActionCommand("mul");

        btnDiv = new Button("/");
        btnDiv.setActionCommand("div");

        btnFact = new Button("!");
        btnFact.setActionCommand("fact");

        btnPow = new Button("^");
        btnPow.setActionCommand("pow");

        btnNeg = new Button("Neg");
        btnNeg.setActionCommand("neg");

        // Add components with proper layout
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        add(new Label("First Number:"), gbc);

        gbc.gridx = 2;
        gbc.gridwidth = 2;
        add(txtOp1, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        add(new Label("Second Number:"), gbc);

        gbc.gridx = 2;
        gbc.gridwidth = 2;
        add(txtOp2, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        add(new Label("Result:"), gbc);

        gbc.gridx = 2;
        gbc.gridwidth = 2;
        add(txtRes, gbc);

        // Add operation buttons
        gbc.gridy = 3;
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        add(btnAdd, gbc);
        gbc.gridx = 1;
        add(btnSub, gbc);
        gbc.gridx = 2;
        add(btnMul, gbc);
        gbc.gridx = 3;
        add(btnDiv, gbc);

        gbc.gridy = 4;
        gbc.gridx = 0;
        add(btnFact, gbc);
        gbc.gridx = 1;
        add(btnPow, gbc);
        gbc.gridx = 2;
        add(btnNeg, gbc);

        // Add window closing behavior
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                dispose();
                System.exit(0);
            }
        });

        setLocation(200, 200);
        setSize(400, 300);
        pack();
    }

    public String getOp1() {
        return txtOp1.getText();
    }

    public String getOp2() {
        return txtOp2.getText();
    }

    public String getRes() {
        return txtRes.getText();
    }

    public void updateRes(String res) {
        txtRes.setText(res);
    }

    public void setActionListener(ActionListener al) {
        btnAdd.addActionListener(al);
        btnSub.addActionListener(al);
        btnMul.addActionListener(al);
        btnDiv.addActionListener(al);
        btnFact.addActionListener(al);
        btnPow.addActionListener(al);
        btnNeg.addActionListener(al);
    }
}