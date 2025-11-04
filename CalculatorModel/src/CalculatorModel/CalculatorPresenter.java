package CalculatorModel;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CalculatorPresenter implements ActionListener {

    private CalculatorModel model;
    private CalculatorView view;

    public CalculatorPresenter(CalculatorModel model, CalculatorView view) {
        this.model = model;
        this.view = view;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();
        try {
            int op1 = 0, op2 = 0;
            
            // Validate first operand
            if (cmd.equals("fact") || cmd.equals("neg")) {
                if (view.getOp1().isEmpty()) {
                    view.updateRes("Enter a number");
                    return;
                }
                op1 = Integer.parseInt(view.getOp1());
            } else {
                if (view.getOp1().isEmpty() || view.getOp2().isEmpty()) {
                    view.updateRes("Enter both numbers");
                    return;
                }
                op1 = Integer.parseInt(view.getOp1());
                op2 = Integer.parseInt(view.getOp2());
            }

            int result;
            switch (cmd) {
                case "add":
                    result = model.add(op1, op2);
                    view.updateRes(String.valueOf(result));
                    break;
                case "sub":
                    result = model.subtract(op1, op2);
                    view.updateRes(String.valueOf(result));
                    break;
                case "mul":
                    result = model.multiply(op1, op2);
                    view.updateRes(String.valueOf(result));
                    break;
                case "div":
                    try {
                        result = model.divide(op1, op2);
                        view.updateRes(String.valueOf(result));
                    } catch (ArithmeticException ex) {
                        view.updateRes("Cannot divide by zero");
                    }
                    break;
                case "fact":
                    try {
                        result = model.factorial(op1);
                        view.updateRes(String.valueOf(result));
                    } catch (ArithmeticException ex) {
                        view.updateRes("Invalid factorial input");
                    }
                    break;
                case "pow":
                    if (op2 < 0) {
                        view.updateRes("Exponent must be >= 0");
                        return;
                    }
                    result = model.power(op1, op2);
                    view.updateRes(String.valueOf(result));
                    break;
                case "neg":
                    result = model.negate(op1);
                    view.updateRes(String.valueOf(result));
                    break;
            }
        } catch (NumberFormatException ex) {
            view.updateRes("Invalid number format");
        } catch (Exception ex) {
            view.updateRes("Error: " + ex.getMessage());
        }
    }
}