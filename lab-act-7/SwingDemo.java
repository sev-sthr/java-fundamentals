import java.awt.*;
import javax.swing.*;

public class SwingDemo {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Swing Components Demo");
        frame.setSize(400, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout());

        JLabel nameLabel = new JLabel("Enter Name:");
        JTextField nameField = new JTextField(15);
        String[] courses = {"Java", "Python", "C++"};
        JComboBox<String> courseBox = new JComboBox<>(courses);
        JButton submitBtn = new JButton("Submit");
        JLabel resultLabel = new JLabel("Result will appear here.");

        submitBtn.addActionListener(e -> {
            String name = nameField.getText();
            String course = (String) courseBox.getSelectedItem();
        resultLabel.setText("Hello " + name + "! You selected: " + course);});

        frame.add(nameLabel);
        frame.add(nameField);
        frame.add(courseBox);
        frame.add(submitBtn);
        frame.add(resultLabel);
        frame.setVisible(true);
    }
}
