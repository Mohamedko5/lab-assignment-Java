import javax.swing.JOptionPane;

public class Exercise1 {
    public static void main(String[] args) {

        String firstInput = JOptionPane.showInputDialog(
                null,
                "Enter first integer:",
                "Input",
                JOptionPane.QUESTION_MESSAGE
        );

        String secondInput = JOptionPane.showInputDialog(
                null,
                "Enter second integer:",
                "Input",
                JOptionPane.QUESTION_MESSAGE
        );

        int firstNumber = Integer.parseInt(firstInput);
        int secondNumber = Integer.parseInt(secondInput);

        int sum = firstNumber + secondNumber;

        JOptionPane.showMessageDialog(
                null,
                "The sum is " + sum,
                "Sum of Two Integers",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}