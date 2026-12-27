package gui;

import javax.swing.*;

import model.User;

import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class RegisterDialog extends JDialog {

    

    public RegisterDialog (JFrame parent, String title, boolean modal) {
        setBackground(Color.WHITE);
        setTitle(title);    
        setSize(600, 800);
        setModal(modal);
        setLocationRelativeTo(parent);
       
        createComponents();
        setupLayout();
        addEventListeners();
    }

    private void createComponents() {
        // create header panel
        Color mainColor = new Color(15, 82, 186);
        headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(mainColor);
        headerPanel.setPreferredSize(new Dimension(0, 80)); 

        // create Register title label
        registerLabel = new JLabel("Register");
        registerLabel.setFont(new Font("Arial", Font.BOLD, 24));
        registerLabel.setForeground(Color.WHITE);
        registerLabel.setHorizontalAlignment(SwingConstants.CENTER);

        //create content panel for Register form
        Font formFont = new Font("Arial", Font.PLAIN, 18);
        contentPanel = new JPanel();
        contentPanel.setLayout(new GridBagLayout());

        // create panel to contain Register form components
        centeredRegisterFormPanel = new JPanel();
        centeredRegisterFormPanel.setLayout(new GridBagLayout());

        // (create and add register form labels and fields)
        // create username label
        createUsernameLabel = new JLabel("Create username:");
        createUsernameLabel.setFont(formFont);

        // create username textfield
        createUsernameField = new JTextField(25);
        createUsernameField.setFont(formFont);

        // create createPassword label
        createPasswordLabel = new JLabel("Create password:");
        createPasswordLabel.setFont(formFont);
        
        // create createPassword JPasswordField
        createPasswordField = new JPasswordField(15);
        createPasswordField.setFont(formFont);

        // create toggle button for createPasswordField
        createPasswordToggleButton = new JToggleButton("Show");

        // create confirmPassword label
        confirmPasswordLabel = new JLabel("Confirm password:");
        confirmPasswordLabel.setFont(formFont);

        // create confirmPassword JPasswordField
        confirmPasswordField = new JPasswordField(15);
        confirmPasswordField.setFont(formFont);

        // create toggle button for confirmPasswordField
        confirmPasswordToggleButton = new JToggleButton("Show");

        // create contact label
        contactLabel = new JLabel("Contact:");
        contactLabel.setFont(formFont);

        // create contact textfield
        contactField = new JTextField();
        contactField.setFont(formFont);

        // create register button
        registerButton = new JButton("Register");
        registerButton.setFont(formFont);

        // create haveAnAccount label
        haveAnAccountLabel = new JLabel("Have an account?");
        haveAnAccountLabel.setFont(formFont);

        // create loginNow button
        loginNowButton = new JButton("Login Now");
        loginNowButton.setFont(formFont);
    }

    private void setupLayout() {
        // add registerLabel to headerPanel
        headerPanel.add(registerLabel, BorderLayout.CENTER);

        // add headerPanel to top of RegisterDialog
        add(headerPanel, BorderLayout.NORTH);

        GridBagConstraints gbc = new GridBagConstraints();

        // add username label to centeredRegisterFormPanel
        gbc.insets = new Insets(50, 10, 10, 10); // add top padding
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.gridheight = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.LINE_START;
        centeredRegisterFormPanel.add(createUsernameLabel, gbc);

        // add username textfield to centeredRegisterFormPanel
        gbc.insets = new Insets(10, 10, 10, 10); // reset padding
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        gbc.gridheight = 1;
        gbc.weightx = 1.0;
        gbc.fill  = GridBagConstraints.HORIZONTAL;
        centeredRegisterFormPanel.add(createUsernameField, gbc);

        // add createPasswordLabel to centeredRegisterFormPanel
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.gridheight = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.LINE_START;
        centeredRegisterFormPanel.add(createPasswordLabel, gbc);

        // add createPassword JPasswordField to centereRegisterFormPanel
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.CENTER;
        centeredRegisterFormPanel.add(createPasswordField, gbc);

        // add createPasswordToggleButton to centeredRegisterFormPanel
        gbc.gridx = 1;
        gbc.gridy = 3;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.weightx = 0.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        centeredRegisterFormPanel.add(createPasswordToggleButton, gbc);

        // add confirmPasswordLabel to centeredRegisterFormPanel
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.gridheight = 1;
        gbc.weightx = 0.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.LINE_START;
        centeredRegisterFormPanel.add(confirmPasswordLabel, gbc);

        // add confirmPasswordField to centeredRegisterFormPanel
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.CENTER;
        centeredRegisterFormPanel.add(confirmPasswordField, gbc);

        // add confirmPasswordToggleButton to centeredRegisterFormPanel
        gbc.gridx = 1;
        gbc.gridy = 5;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.weightx = 0.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        centeredRegisterFormPanel.add(confirmPasswordToggleButton, gbc);

        // add contactLabel to centeredRegisterFormPanel
        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 2;
        gbc.gridheight = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.LINE_START;
        centeredRegisterFormPanel.add(contactLabel, gbc);

        // add contactField to centeredRegisterFormPanel
        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.gridwidth = 2;
        gbc.gridheight = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        centeredRegisterFormPanel.add(contactField, gbc);

        // add registerButton to centeredRegisterFormPanel
        gbc.gridx = 0;
        gbc.gridy = 8;
        gbc.gridwidth = 2;
        gbc.gridheight = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        centeredRegisterFormPanel.add(registerButton, gbc);

        // add haveAnAccountLabel to centeredRegisterFormPanel
        gbc.insets = new Insets(100, 10, 10, 10);
        gbc.gridx = 0;
        gbc.gridy = 9;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.EAST;
        centeredRegisterFormPanel.add(haveAnAccountLabel, gbc);

        // add loginNowButton to centeredRegisterFormPanel
        gbc.insets = new Insets(100, 10, 10, 10);
        gbc.gridx = 1;
        gbc.gridy = 9;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.WEST;
        centeredRegisterFormPanel.add(loginNowButton, gbc);

        // add centeredRegisterFormPanel to registerContentPanel
        gbc.insets = new Insets(5, 5, 5, 5); // reset padding
        gbc.weightx = 0.0;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.NORTH;
        contentPanel.add(centeredRegisterFormPanel, gbc);

        // add registerContentPanel to center of RegisterDialog
        add(contentPanel, BorderLayout.CENTER);
    }

    private void addEventListeners() {
        loginNowButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

        createPasswordToggleButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (createPasswordToggleButton.isSelected()) {
                    showCreatePasswordField();
                } else {
                    hideCreatePasswordField();
                }
            }
        });

        confirmPasswordToggleButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (confirmPasswordToggleButton.isSelected()) {
                    showConfirmPasswordField();
                } else {
                    hideConfirmPasswordField();
                }
            }
        });

        registerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            if (hasEmptyFields()) {
                JOptionPane.showMessageDialog(null, "Do not leave empty fields");
                return;
            }

            String username = createUsernameField.getText();
            if (!validateUsername(username)) {
                JOptionPane.showMessageDialog(null,
                    "Your username should:\n" +
                    " - start with a letter\n" +
                    " - have no special characters\n" +
                    " - have spaces only in the middle\n" +
                    " - be between 3 and 20 characters long");
                return;
            }

            if (isUsernameTaken(username)) {
                JOptionPane.showMessageDialog(null, "This username is already taken");
                return;
            }
            
            String enteredPassword = new String(createPasswordField.getPassword());
            if (!validatePassword(enteredPassword)) {
                JOptionPane.showMessageDialog(null, 
                    "Your password should have:\n" +
                    " - at least one digit\n" +
                    " - at least one lowercase letter\n" +
                    " - at least one uppercase letter\n" +
                    " - at least one special character (@#$%^&+=!)\n" +
                    " - minimum of 8 and maximum of 20 characters");
                return;
            }

            if (!checkMatchingPassword()) {
                JOptionPane.showMessageDialog(null, "Password does not match");
                return;
            }

            String contact = contactField.getText();
            if (!validateContact(contact)) {
                JOptionPane.showMessageDialog(null, "Contact number format should be 09XXXXXXXXX");
                return;
            }

            registerUser();
            }
        });
    }

    //
    // gui helper methods
    //
    private void showCreatePasswordField() {
        createPasswordField.setEchoChar((char) 0);
        createPasswordToggleButton.setText("Hide");
    }

    private void hideCreatePasswordField() {
        createPasswordField.setEchoChar('•');
        createPasswordToggleButton.setText("Show");
    }

    private void showConfirmPasswordField() {
        confirmPasswordField.setEchoChar((char) 0);
        confirmPasswordToggleButton.setText("Hide");
    }

    private void hideConfirmPasswordField() {
        confirmPasswordField.setEchoChar('•');
        confirmPasswordToggleButton.setText("Show");
    }

    //
    // business logic methods
    //
    private boolean hasEmptyFields() {
        boolean emptyUsernameField = createUsernameField.getText().isBlank();

        String createPassword = new String(createPasswordField.getPassword());
        boolean emptyCreatePasswordField = createPassword.isBlank();

        String confirmPassword = new String(confirmPasswordField.getPassword());
        boolean emptyConfirmPasswordField = confirmPassword.isBlank();

        boolean emptyContactField = contactField.getText().isBlank();

        return emptyUsernameField ||
        emptyCreatePasswordField ||
        emptyConfirmPasswordField ||
        emptyContactField;
    }

    private boolean validatePassword(String password) {
        if (password.isBlank()) {
            return false;
        }

        // compare entered password with regex pattern
        return password.matches(PASSWORD_PATTERN);
    }

    private boolean validateUsername(String username) {
        if (username.isBlank()) {
            return false;
        }
        
        // compare entered username with regex pattern
        return username.matches(USERNAME_PATTERN);
    }

    private boolean isUsernameTaken(String username) {
        // check user file if there is a matching username
        try (BufferedReader reader = new BufferedReader(new FileReader("src\\data\\users.txt"))) {
            String line;
            
            while ((line = reader.readLine()) != null) {
                String[] userData = line.split("\\|", -1);
                User user = new User(userData[0], userData[1], userData[2]);

                // compare entered username to each usernames
                if (username.equals(user.getUsername())) {
                    return true;
                }
            }
            
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        
        return false;
    }

    private String encryptPassword(String password) {
        // caesar cipher (AI ni)
        String result = "";
        int shift = 5;

        for (char ch : password.toCharArray()) {
            if (Character.isLetter(ch)) {
                // Determine ASCII starting point ('A' = 65, 'a' = 97)
                char base = Character.isUpperCase(ch) ? 'A' : 'a';
                
                // Shift character and wrap around the 26-letter alphabet
                char shifted = (char) ((ch - base + shift) % 26 + base);
                result += shifted;
            } else {
                // Keep spaces, numbers, and symbols unchanged
                result += ch;
            }
        }
        return result;
    }

    private boolean checkMatchingPassword() {
        String createPassword = new String(createPasswordField.getPassword());
        String confirmPassword = new String(confirmPasswordField.getPassword());

        return createPassword.equals(confirmPassword);
    }

    private boolean validateContact(String contact) {
        return contact.matches(CONTACT_PATTERN);
    }

    private void registerUser() {
        // get user credentials from fields
        String username = createUsernameField.getText();
        String password = new String(createPasswordField.getPassword());
        String encrytedPassword = encryptPassword(password);
        String contact = contactField.getText();

        // write to file
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("src\\data\\users.txt", true))) {
            String registerEntry = 
            username + "|" + encrytedPassword + "|" + contact;

            writer.write(registerEntry);
            writer.newLine();
            // show success message then close the register dialog
            JOptionPane.showMessageDialog(null, "Registration successful");
            dispose();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        } 
    }
    private static final String USERNAME_PATTERN = "^[a-zA-Z][a-zA-Z0-9.-_ ]{1,18}[a-zA-Z0-9]$";
    private static final String PASSWORD_PATTERN = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!]).{8,20}$";
    private static final String CONTACT_PATTERN = "^09[0-9]{9}$";


    //global gui components
    private JTextField createUsernameField;
    private JPasswordField createPasswordField;
    private JPasswordField confirmPasswordField;
    private JToggleButton createPasswordToggleButton;
    private JToggleButton confirmPasswordToggleButton;
    private JButton registerButton;
    private JButton loginNowButton;
    private JPanel headerPanel;
    private JLabel registerLabel;
    private JPanel contentPanel;
    private JPanel centeredRegisterFormPanel;
    private JLabel createUsernameLabel;
    private JLabel createPasswordLabel;
    private JLabel confirmPasswordLabel;
    private JLabel contactLabel;
    private JTextField contactField;
    private JLabel haveAnAccountLabel;
}