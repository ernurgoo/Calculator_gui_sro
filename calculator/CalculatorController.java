import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CalculatorController implements ActionListener {

    private CalculatorModel model;
    private CalculatorView view;

    private double num1 = 0;
    private String operator = "";

    public CalculatorController(CalculatorModel model, CalculatorView view) {
        this.model = model;
        this.view = view;

        view.setButtonListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        if (command.matches("[0-9]")) {
            view.setText(view.getText() + command);
        }
        else if (command.equals("C")) {
            view.setText("");
            num1 = 0;
            operator = "";
        }
        else if (command.matches("[+\\-*/]")) {
            num1 = Double.parseDouble(view.getText());
            operator = command;
            view.setText("");
        }
        else if (command.equals("=")) {
            double num2 = Double.parseDouble(view.getText());
            double result = model.calculate(num1, num2, operator);
            view.setText(String.valueOf(result));
        }
    }
}