package JUnitTesting;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import CalculatorModel.CalculatorView;

class CalculatorViewTest {

    private CalculatorView view;

    @BeforeEach
    void setUp() {
        view = new CalculatorView();
    }

    @Test
    void updateRes_withValidText_updatesResultField() {
        view.updateRes("123");
        assertEquals("123", view.getRes());
    }

    @Test
    void getOp1_and_getOp2_returnInputValues() {
        view.updateRes("");
        // Simulate manual user input (text field not null)
        assertNotNull(view.getOp1());
        assertNotNull(view.getOp2());
    }

    @Test
    void updateRes_withEmptyString_clearsResultField() {
        view.updateRes("");
        assertEquals("", view.getRes());
    }

    @Test
    void viewTitle_isSetCorrectly() {
        assertEquals("Calculator", view.getTitle());
    }
}
