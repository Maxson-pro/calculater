package org.example.calculater;

import java.net.URL;
import java.text.DecimalFormat;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;

public class HelloController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Label output;

    private boolean canDel = true;
    private boolean lastResult = false;

    private String cur = "";
    private String lastOp = "";
    private boolean lastBut = false;

    @FXML
    void plmn(ActionEvent event) {
        if (lastResult) {
            cur = "";
            output.setText(cur);
            lastResult = false;
        }
        if (cur.isEmpty()) {
            cur = "-";
            output.setText(cur);
            return;
        }
        String[] parts = cur.trim().split(" ");
        String lastNum = parts[parts.length - 1];
        if (lastNum.startsWith("-")) {
            lastNum = lastNum.substring(1);
        } else {
            lastNum = "-" + lastNum;
        }
        lastResult = false;

        parts[parts.length - 1] = lastNum;
        cur = String.join(" ", parts);
        output.setText(cur);
    }

    @FXML
    void AC(ActionEvent event) {
        cur = "";
        output.setText("0");
        lastResult = false;
    }

    @FXML
    void Text(MouseEvent event) {
    }

    @FXML
    void processNum(ActionEvent event) {
        if (lastResult) {
            cur = "";
            output.setText(cur);
            lastResult = false;
        }

        canDel = true;
        Button button = (Button) event.getSource();
        String value = button.getText();

        if (cur.trim().isEmpty() || cur.endsWith(" ")) {
            if (value.length() <= 7) {
                if (cur.equals("0")) {
                    cur = value;
                } else {
                    cur += value;
                }
            }
        } else {
            String[] parts = cur.trim().split(" ");
            String currentNumber = parts[parts.length - 1];
            if (currentNumber.length() < 7) {
                cur += value;
            }
        }
        output.setText(cur);
        lastBut = false;
    }

    @FXML
    void processOperator(ActionEvent event) {
        Button button = (Button) event.getSource();
        String oper = button.getText();
        if (oper.equals("%")) {
            String[] parts = cur.trim().split(" ");
            String lastNumber = parts[parts.length - 1];
            try {
                double num = Double.parseDouble(lastNumber);
                num /= 100;
                parts[parts.length - 1] = String.valueOf(num);
                cur = String.join(" ", parts);
                output.setText(cur);
            } catch (Exception e) {

            }
            return;
        }

        if (!cur.isEmpty() && !cur.endsWith(" ")) {
            cur += " " + oper + " ";
            output.setText(cur);
            lastBut = false;
        }
    }

    @FXML
    void ravno(ActionEvent event) {
        canDel = false;
        try {
            if (!cur.isEmpty()) {
                String[] tok = cur.trim().split(" ");
                double result = Double.parseDouble(tok[0].replace(',', '.'));
                for (int i = 1; i < tok.length; i += 2) {
                    String op = tok[i];
                    double num = Double.parseDouble(tok[i + 1].replace(',', '.'));
                    if (String.valueOf(num).length() > 15) {
                        output.setText("Число превышает 15 цифр");
                        return;
                    }
                    switch (op) {
                        case "+":
                            result += num;
                            break;
                        case "-":
                            result -= num;
                            break;
                        case "*":
                            result *= num;
                            break;
                        case "/":
                            if (num != 0) result /= num;
                            else {
                                output.setText("Деление на 0");
                                return;
                            }
                            break;
                    }
                }
                DecimalFormat df = new DecimalFormat("#.##########");
                String resultStr = df.format(result);
                if (resultStr.length() > 15) {
                    resultStr = resultStr.substring(0, 15);
                }

                output.setText(resultStr);
                cur = resultStr;
                lastResult = true;
                lastBut = true;
            }
        } catch (Exception e) {
            output.setText("Ошибка");
            cur = "";
        }
    }

    @FXML
    void strel(ActionEvent event) {
        if (canDel && !cur.isEmpty()) {
            cur = cur.substring(0, cur.length() - 1);
            output.setText(cur.isEmpty() ? "0" : cur);
        }
    }

    @FXML
    void initialize() {
        output.setText("0");
        output.setStyle("-fx-font-family: 'Arial Black'; -fx-font-size: 18px;");
    }

    public void EX(ActionEvent event) {
        System.exit(0);
    }

    @FXML
    void Tochka(ActionEvent event) {
        if (cur.isEmpty() || cur.endsWith(" ")) {
            cur += "0.";
        } else {
            String[] parts = cur.trim().split(" ");
            String lastNum = parts[parts.length - 1];
            if (!lastNum.contains(".")) {
                cur = cur.substring(0, cur.length() - lastNum.length()) + lastNum + ".";
            }
        }
        output.setText(cur);
    }
}

