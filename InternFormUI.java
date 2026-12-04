
//(Composition): Builds the Swing GUi and creates an "Intern" object on submit.

import javax.swing.*;
import java. awt.*;
import java.util..ArrayList;
import java.util.List;

public classInternFormUI extends JFrame {
private JTextField nameFeld, emailField;
private JRadioButton MaleRadio, FemaleRadio, TransRadio, OtherRadio;
private JComboBox<String> domainBox;
private JCheckBox javaCheck, gitCheck, SqlCheck;
private JTextArea outputArea;

public InternFormUI() {
setTitle("Intern Registration Form (OOP)");
setSize(450, 520);
setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
setLocationRelativeTo(null);
setLayout(new BorderLayout(10, 10));

JPanel formPanel = new JPanel(new GridLayout(6, 2, 10, 10));
formPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));

formPanel.add(new JLabel("Full Name:"));
nameField = new JTextField();
formPanel.add(nameField);

formPanel.add(new JLabel("Email Address:"));
emailField =new JTextField();
formPanel.add(emailField);

formPanel.add(new JLabel("Gender:"));
JPanel genderPanel = new JPanel(newLayout(FlowLayout.LEFT, 5, 0));
MaleRadio = new JRadioButton("Male");
FemaleRadio = new JRadioButton("Female");
TransRadio = new JRadioButton("Trans");
OtherRadio = new JRadioButton("Other");
ButtonGroup genderGroup = new ButtonGroup();
genderGroup.add(MaleRadio);
genderGroup.add(FemaleRadio);
genderGroup.add(TransRadio);
genderGroup.add(OtherRadio);
genderPanel.add(MaleRadio);
genderPanel.add(FemaleRadio);
genderPanel.add(TransRadio);
genderPanel.add(OtherRadio);
formPanel.add(genderPanel);

formPanel.add(new JLabel("Domain:"));
String[] domains = {"Java Backend", "Web development", "Data Science", "Mobile Application"};
domainBox = new JComboBox<>(domains);
formPanel.add(domainBox);

formPanel.add(new JLabel("Skills:"));
JPanel skillPanel = new JPanel(new FlowLAYOUT(fLOWlAYOUT.left, 5, 0));
javaCheck = new JCheckBox("Java");
javaCheck = new JCheckBox("Git");
javaCheck = new JCheckBox("SQL");
skillPanel.add(java.Check);
skillPanel.add(gitCheck);
skillPanel.add(sqlCheck);
skillPanek.add(skillPanel);

JButton submitBtn = new JButton("Submit");
JButton clearBtn = new JBtn("Clear");
FormPanel.add(submitBtn);
formPanel.add(clearBtn);

add(formPanel, BorderLayout.NORTH);

outputArea = new JTextArea();
outputArea.setEditable(false);
output.Area.setBorder(BorderFactory.createTitleBorder("Submitted  Details"));
add(new JScrollPane(outputArea), BorderLayout.CENTER);

submitBtn.addActionListener(e -> handleSubmit());
clearBtn.addActionListener(e -> {
nameField.setText("");
emailField.setText("");
genderGroup.clearSelection();
domainBox.setSelectedIndex(0);
javaCheck.setSelected(false);
gitCheck.setSelected(false);
sqlCheck.setSelected(false);
outputArea.setText("");
});

private void handleSubmit() {
String name = nameField.getText().trim();
String email = emailField.getText().trim();

//Delegate validation to InternValidator
String error = InternValidator.validate(name, email);
if(error != null) {
JOptionPane.showMessageDialog(this, error, "Validation Error", JOptionPane.ERROR_Me        add(new JScrollPane(outputArea), BorderLayout.CENTER);
        add(new JScrollPane(outputArea), BorderLayout.CENTER);

submitBtn.addActionListener(e -> handleSubmit());
  { clearBTn.addActionListener(e-> {
nameField.setText("");
emailField.setText("");
genderGroup.clear Selection();
domainBox.setSelecteedIndex(0);
javaCheck setSelected(false);
gitCheck.setSeleceted(false);
sqlCheck.setSelected(false);
outputArea.setText("");
});
}

r
