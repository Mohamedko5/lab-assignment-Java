import javax.swing.JOptionPane;

public class Exercise2 {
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

        String thirdInput = JOptionPane.showInputDialog(
                null,
                "Enter third integer:",
                "Input",
                JOptionPane.QUESTION_MESSAGE
        );

        int firstNumber = Integer.parseInt(firstInput);
        int secondNumber = Integer.parseInt(secondInput);
        int thirdNumber = Integer.parseInt(thirdInput);

        int product = firstNumber * secondNumber * thirdNumber;

        JOptionPane.showMessageDialog(
                null,
                "The product is " + product,
                "Message",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}