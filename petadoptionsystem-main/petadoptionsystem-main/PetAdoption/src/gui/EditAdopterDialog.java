package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class EditAdopterDialog extends JDialog {
    private ManageAdoptersPanel parentPanel;
    private int rowIndex;

    public EditAdopterDialog() {
        this(null, -1);
    }

    public EditAdopterDialog(ManageAdoptersPanel parentPanel, int rowIndex) {
        this.parentPanel = parentPanel;
        this.rowIndex = rowIndex;

        setLayout(new BorderLayout());
        setBackground(Color.WHITE);
        setSize(600, 800);
        setTitle("Edit adopter");
        setModal(true);
        setLocationRelativeTo(null);

        createComponents();
        setupLayout();
        populateFields();
        addEventListeners();
    }

    private void createComponents() {
        Color mainColor = new Color(15, 82, 186);
        headerPanel = new JPanel();
        headerPanel.setLayout(new BorderLayout());
        headerPanel.setOpaque(false);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(30, 10, 30, 10));

        editAdopterLabel = new JLabel("Edit Adopter");
        editAdopterLabel.setForeground(mainColor);
        editAdopterLabel.setFont(new Font("Arial", Font.BOLD, 26));
        editAdopterLabel.setHorizontalAlignment(SwingConstants.CENTER);

        contentPanel = new JPanel(new GridBagLayout());
        centeredFormPanel = new JPanel(new GridBagLayout());

        Font formFont = new Font("Arial", Font.PLAIN, 16);
        enterNameLabel = new JLabel("Enter name:");
        enterNameLabel.setFont(formFont);

        nameField = new JTextField();
        nameField.setFont(formFont);

        editAgeLabel = new JLabel("Edit age:");
        editAgeLabel.setFont(formFont);

        ageField = new JTextField();
        ageField.setFont(formFont);

        editContactLabel = new JLabel("Edit contact:");
        editContactLabel.setFont(formFont);

        contactField = new JTextField();
        contactField.setFont(formFont);

        editAddressLabel = new JLabel("Edit address:");
        editAddressLabel.setFont(formFont);

        addressField = new JTextField();
        addressField.setFont(formFont);

        editEmailLabel = new JLabel("Edit email:");
        editEmailLabel.setFont(formFont);

        emailField = new JTextField();
        emailField.setFont(formFont);

        buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 30));

        resetButton = new JButton("RESET");
        resetButton.setFont(formFont);
        resetButton.setBackground(mainColor);
        resetButton.setForeground(Color.WHITE);

        confirmButton = new JButton("CONFIRM");
        confirmButton.setFont(formFont);
        confirmButton.setBackground(mainColor);
        confirmButton.setForeground(Color.WHITE);

        cancelButton = new JButton("CANCEL");
        cancelButton.setFont(formFont);
        cancelButton.setBackground(new Color(209, 66, 27));
        cancelButton.setForeground(Color.WHITE);
    }

    private void setupLayout() {
        headerPanel.add(editAdopterLabel, BorderLayout.CENTER);
        add(headerPanel, BorderLayout.NORTH);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.LINE_END;
        centeredFormPanel.add(enterNameLabel, gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        centeredFormPanel.add(nameField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.LINE_END;
        centeredFormPanel.add(editAgeLabel, gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        centeredFormPanel.add(ageField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.LINE_END;
        centeredFormPanel.add(editContactLabel, gbc);

        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        centeredFormPanel.add(contactField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.weightx = 0.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.LINE_END;
        centeredFormPanel.add(editAddressLabel, gbc);

        gbc.gridx = 1;
        gbc.gridy = 3;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        centeredFormPanel.add(addressField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.weightx = 0.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.LINE_END;
        centeredFormPanel.add(editEmailLabel, gbc);

        gbc.gridx = 1;
        gbc.gridy = 4;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        centeredFormPanel.add(emailField, gbc);

        buttonPanel.add(resetButton);
        buttonPanel.add(confirmButton);
        buttonPanel.add(cancelButton);

        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        centeredFormPanel.add(buttonPanel, gbc);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        gbc.weightx = 0.0;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.NORTH;
        contentPanel.add(centeredFormPanel, gbc);

        add(contentPanel, BorderLayout.CENTER);
    }

    private void populateFields() {
        if (parentPanel == null || rowIndex < 0) {
            return;
        }
        nameField.setText(parentPanel.getRowValue(rowIndex, 1));
        ageField.setText(parentPanel.getRowValue(rowIndex, 2));
        contactField.setText(parentPanel.getRowValue(rowIndex, 3));
        addressField.setText(parentPanel.getRowValue(rowIndex, 4));
        emailField.setText(parentPanel.getRowValue(rowIndex, 5));
    }

    private void addEventListeners() {
        resetButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                populateFields();
            }
        });

        confirmButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText().trim();
                String age = ageField.getText().trim();
                String contact = contactField.getText().trim();
                String address = addressField.getText().trim();
                String email = emailField.getText().trim();

                if (name.isEmpty() || age.isEmpty() || contact.isEmpty() || address.isEmpty() || email.isEmpty()) {
                    JOptionPane.showMessageDialog(EditAdopterDialog.this, "Please fill up all fields.");
                    return;
                }

                if (parentPanel != null && rowIndex >= 0) {
                    parentPanel.editAdopterAt(rowIndex, name, age, contact, address, email);
                }
                dispose();
            }
        });

        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
    }

    private JPanel headerPanel;
    private JLabel editAdopterLabel;
    private JPanel contentPanel;
    private JPanel centeredFormPanel;
    private JLabel enterNameLabel;
    private JTextField nameField;
    private JLabel editAgeLabel;
    private JTextField ageField;
    private JLabel editContactLabel;
    private JTextField contactField;
    private JLabel editAddressLabel;
    private JTextField addressField;
    private JLabel editEmailLabel;
    private JTextField emailField;
    private JPanel buttonPanel;
    private JButton resetButton;
    private JButton confirmButton;
    private JButton cancelButton;
}
