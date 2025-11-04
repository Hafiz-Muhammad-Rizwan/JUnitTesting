package JUnitTesting;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.awt.event.ActionEvent;
import CalculatorModel.*;

class CalculatorPresenterTest {

    private CalculatorPresenter presenter;
    private MockView view;  // custom mock view
    private CalculatorModel model;

    @BeforeEach
    void setUp() {
        model = new CalculatorModel();
        view = new MockView();
        presenter = new CalculatorPresenter(model, view);
    }

    // Mock view to simulate UI behavior
    class MockView extends CalculatorView {
        private String op1 = "";
        private String op2 = "";
        private String result = "";

        @Override
        public String getOp1() { return op1; }
        @Override
        public String getOp2() { return op2; }
        @Override
        public void updateRes(String res) { result = res; }
        public String getResult() { return result; }

        public void setInputs(String a, String b) { op1 = a; op2 = b; }
    }

    @Test
    void addCommand_withValidNumbers_updatesResult() {
        view.setInputs("3", "2");
        presenter.actionPerformed(new ActionEvent(this, 0, "add"));
        assertEquals("5", view.getResult());
    }

    @Test
    void divideCommand_byZero_displaysError() {
        view.setInputs("5", "0");
        presenter.actionPerformed(new ActionEvent(this, 0, "div"));
        assertEquals("Cannot divide by zero", view.getResult());
    }

    @Test
    void factorialCommand_withNegativeNumber_displaysError() {
        view.setInputs("-3", "");
        presenter.actionPerformed(new ActionEvent(this, 0, "fact"));
        assertEquals("Invalid factorial input", view.getResult());
    }

    @Test
    void powerCommand_withNegativeExponent_displaysError() {
        view.setInputs("2", "-3");
        presenter.actionPerformed(new ActionEvent(this, 0, "pow"));
        assertEquals("Exponent must be >= 0", view.getResult());
    }

    @Test
    void addCommand_withEmptyInputs_displaysMessage() {
        view.setInputs("", "");
        presenter.actionPerformed(new ActionEvent(this, 0, "add"));
        assertEquals("Enter both numbers", view.getResult());
    }
}
