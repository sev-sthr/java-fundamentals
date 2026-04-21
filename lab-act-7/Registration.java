import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Registration extends JFrame implements ActionListener {
    JTextField name, mobile;
    JTextArea address, preview;
    JRadioButton isMale, isFemale;
    JComboBox<String> Day, Month, Year;
    JCheckBox terms;
    JButton submit, reset;
    JLabel status;

    public Registration() {
        setTitle("Registration Form");
        setSize(750, 420);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel Title = new JLabel("Registration Form");
        Title.setFont(new Font("Arial", Font.BOLD, 20));
        Title.setBounds(280, 10, 250, 30);
        add(Title);

        addLabel("Name", 40, 60);
        addLabel("Mobile", 40, 95);
        addLabel("Gender", 40, 130);
        addLabel("DOB", 40, 165);
        addLabel("Address", 40, 200);

        name = new JTextField();
        name.setBounds(130, 60, 180, 22);
        add(name);

        mobile = new JTextField();
        mobile.setBounds(130, 95, 180, 22);
        add(mobile);

        isMale = new JRadioButton("Male");
        isFemale = new JRadioButton("Female");
        isMale.setBounds(130, 130, 70, 20);
        isFemale.setBounds(200, 130, 80, 20);
        ButtonGroup Buttons = new ButtonGroup();
        Buttons.add(isMale);
        Buttons.add(isFemale);
        add(isMale);
        add(isFemale);

        String[] day = new String[31];
        for (int i = 1; i <= 31; i++) day[i - 1] = String.valueOf(i);
        String[] month = { "Jan","Feb","Mar","Apr","May","Jun", "Jul","Aug","Sep","Oct","Nov","Dec" };
        String[] year = new String[50];
        int y = 1980;
        for (int i = 0; i < 50; i++) year[i] = String.valueOf(y++);
        Day = new JComboBox<>(day);
        Month = new JComboBox<>(month);
        Year = new JComboBox<>(year);
        Day.setBounds(130, 165, 50, 22);
        Month.setBounds(185, 165, 60, 22);
        Year.setBounds(250, 165, 70, 22);
        add(Day);
        add(Month);
        add(Year);

        address = new JTextArea();
        address.setBounds(130, 200, 180, 60);
        address.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        add(address);

        terms = new JCheckBox("Accept Terms And Conditions.");
        terms.setBounds(40, 270, 250, 20);
        add(terms);

        submit = new JButton("Submit");
        reset = new JButton("Reset");
        submit.setBounds(80, 305, 80, 25);
        reset.setBounds(170, 305, 80, 25);
        add(submit);
        add(reset);
        submit.addActionListener(this);
        reset.addActionListener(this);

        preview = new JTextArea();
        preview.setBounds(380, 60, 300, 260);
        preview.setEditable(false);
        preview.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        add(preview);

        status = new JLabel("");
        status.setBounds(40, 340, 300, 20);
        add(status);
    }

    void addLabel(String text, int x, int y) {
        JLabel label = new JLabel(text);
        label.setBounds(x, y, 100, 20);
        add(label);
    }

        @Override
        public void actionPerformed(ActionEvent e) {

            if (e.getSource() == submit) {
                if (terms.isSelected()) {
                    String gender = isMale.isSelected() ? "Male" : isFemale.isSelected() ? "Female" : "";

                    preview.setText(
                            "Name : " + name.getText() + "\n" +
                            "Mobile : " + mobile.getText() + "\n" +
                            "Gender : " + gender + "\n" +
                            "DOB : " + Day.getSelectedItem() + "/"
                                    + Month.getSelectedItem() + "/"
                                    + Year.getSelectedItem() + "\n" +
                            "Address : " + address.getText()
                    );

                    status.setText("Registration Successful.");

                } else {
                    preview.setText("");
                    status.setText("Please Accept The Terms And Conditions.");
                }
            }

        if (e.getSource() == reset) {
            name.setText("");
            mobile.setText("");
            address.setText("");
            preview.setText("");
            isMale.setSelected(false);
            isFemale.setSelected(false);
            terms.setSelected(false);
            status.setText("");
        }
    }

    public static void main(String[] args) {
        new Registration().setVisible(true);
    }
}
