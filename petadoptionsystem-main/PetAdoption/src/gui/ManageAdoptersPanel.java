package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;

public class ManageAdoptersPanel extends JPanel {

    private String filePath = "src/petadoptionsystem/adopters.txt";

    public ManageAdoptersPanel() {
        setBackground(Color.WHITE);
        setLayout(new BorderLayout());

        createComponents();
        setupLayout();
        addEventListeners();
        loadFromFile();
    }

    private void createComponents() {
        // create header panel
        headerPanel = new JPanel();
        headerPanel.setLayout(new BorderLayout());
        headerPanel.setOpaque(false);

        // create manage adopter label
        manageAdopterLabel = new JLabel("Manage Adopters");
        manageAdopterLabel.setFont(new Font("Arial", Font.BOLD, 26));
        manageAdopterLabel.setForeground(new Color(15, 82, 186));
        manageAdopterLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // create adopter id label
        Font fieldLabelFont = new Font("Arial", Font.PLAIN, 18);
        adopterIdLabel = new JLabel("Adopter ID:");
        adopterIdLabel.setFont(fieldLabelFont);

        // create adopter id textfield
        adopterIdField = new JTextField();
        adopterIdField.setEditable(false);

        // create name label
        nameLabel = new JLabel("Name:");
        nameLabel.setFont(fieldLabelFont);

        // create name textfield
        nameField = new JTextField();
        nameField.setEditable(false);

        // create age label
        ageLabel = new JLabel("Age:");
        ageLabel.setFont(fieldLabelFont);

        // create age textfield
        ageField = new JTextField();
        ageField.setEditable(false);

        // create contact label
        contactLabel = new JLabel("Contact:");
        contactLabel.setFont(fieldLabelFont);

        // create contact textfield
        contactField = new JTextField();
        contactField.setEditable(false);

        // create address label
        addressLabel = new JLabel("Address:");
        addressLabel.setFont(fieldLabelFont);

        // create address textfield
        addressField = new JTextField();
        addressField.setEditable(false);

        // create email label
        emailLabel = new JLabel("Email:");
        emailLabel.setFont(fieldLabelFont);

        // create email textField
        emailField = new JTextField();
        emailField.setEditable(false);

        // (buttons)
        // create add button
        Font buttonFont = new Font("Arial", Font.PLAIN, 18);
        addButton = new JButton("ADD");
        addButton.setBackground(new Color(15, 82, 186));
        addButton.setForeground(Color.WHITE);
        addButton.setFont(buttonFont);

        // create editButton
        editButton = new JButton("EDIT");
        editButton.setBackground(new Color(15, 82, 186));
        editButton.setForeground(Color.WHITE);
        editButton.setFont(buttonFont);

        // create remove button
        removeButton = new JButton("REMOVE");
        removeButton.setBackground(new Color(15, 82, 186));
        removeButton.setForeground(Color.WHITE);
        removeButton.setFont(buttonFont);

        // create adopter list label
        adopterListLabel = new JLabel("Adopter List:");

        // create adopter list table
        String[] columnNames = {
                "Adopter ID:", "Name:", "Age:", "Contact:", "Address:", "Email:"
        };

        Object[][] tableData = {
                {"1", "Tyrone", "20", "09123456789", "Dahican", "tyrone@gmail.com"},
                {"2", "Mark", "21", "09123456789", "Dahican", "mark@gmail.com"},
                {"3", "Deniel", "22", "09123456789", "Dahican", "deniel@gmail.com"}
        };

        tableModel = new DefaultTableModel(tableData, columnNames) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        adopterListTable = new JTable(tableModel);
        adopterListTable.getTableHeader().setReorderingAllowed(false);
        adopterListTable.getTableHeader().setResizingAllowed(false);

        // create content panel
        contentPanel = new JPanel();
        contentPanel.setLayout(new BorderLayout());

        // create form panel
        formPanel = new JPanel();
        formPanel.setLayout(new GridBagLayout());

        // create button panel
        buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 40, 15));

        // create table panel
        tablePanel = new JPanel();
        tablePanel.setLayout(new BorderLayout());

        // create left and right form panels
        leftFormPanel = new JPanel();
        leftFormPanel.setLayout(new GridBagLayout());

        rightFormPanel = new JPanel();
        rightFormPanel.setLayout(new GridBagLayout());
    }

    private void setupLayout() {
        // setup the header
        // add manageAdopterLabel to headerPanel
        headerPanel.add(manageAdopterLabel, BorderLayout.CENTER);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        // setting up form using gridbaglayouts
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        // (setup left form panel)
        // add adopterIdLabel to leftFormPanel
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.0;
        gbc.anchor = GridBagConstraints.LINE_END;
        gbc.fill = GridBagConstraints.NONE;
        leftFormPanel.add(adopterIdLabel, gbc);

        // add adopeterIdField to leftFormPanel
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        leftFormPanel.add(adopterIdField, gbc);

        // add nameLabel to leftFormPanel
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.0;
        gbc.anchor = GridBagConstraints.LINE_END;
        gbc.fill = GridBagConstraints.NONE;
        leftFormPanel.add(nameLabel, gbc);

        // add nameField to leftFormPanel
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        leftFormPanel.add(nameField, gbc);

        // add ageLabel to leftFormPanel
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0.0;
        gbc.anchor = GridBagConstraints.LINE_END;
        gbc.fill = GridBagConstraints.NONE;
        leftFormPanel.add(ageLabel, gbc);

        // add ageField to leftFormPanel
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        leftFormPanel.add(ageField, gbc);

        // (setup right form panel)
        // add contactLabel to rightFormPanel
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.0;
        gbc.anchor = GridBagConstraints.LINE_END;
        gbc.fill = GridBagConstraints.NONE;
        rightFormPanel.add(contactLabel, gbc);

        // add contactField to rightFormPanel
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        rightFormPanel.add(contactField, gbc);

        // add addressLabel to rightFormPanel
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.0;
        gbc.anchor = GridBagConstraints.LINE_END;
        gbc.fill = GridBagConstraints.NONE;
        rightFormPanel.add(addressLabel, gbc);

        // add addressField to rightFormPanel
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        rightFormPanel.add(addressField, gbc);

        // add emailLabel to rightFormPanel
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0.0;
        gbc.anchor = GridBagConstraints.LINE_END;
        gbc.fill = GridBagConstraints.NONE;
        rightFormPanel.add(emailLabel, gbc);

        // add emialField to rightFormPanel
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        rightFormPanel.add(emailField, gbc);

        // add both leftFormPanel and rightFormPanel to formPanel
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        formPanel.add(leftFormPanel, gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        formPanel.add(rightFormPanel, gbc);

        // (setup buttons)
        // add buttons to buttonPanel
        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(removeButton);

        // (setup adopter list table)
        // add adopterListLabel to top of tablePanel
        tablePanel.add(adopterListLabel, BorderLayout.NORTH);
        // add adopterListTable to center of tablePanel
        tablePanel.add(new JScrollPane(adopterListTable), BorderLayout.CENTER);

        // assemble smaller panels to contentPanel
        contentPanel.add(formPanel, BorderLayout.NORTH);
        contentPanel.add(buttonPanel, BorderLayout.CENTER);
        contentPanel.add(tablePanel, BorderLayout.SOUTH);

        // add header and content panels to main panel (ManagePetsPanel)
        add(headerPanel, BorderLayout.NORTH);
        add(contentPanel, BorderLayout.CENTER);
    }

    private void addEventListeners() {
        // show selected row in textfields
        adopterListTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = adopterListTable.getSelectedRow();
                if (row != -1) {
                    adopterIdField.setText(tableModel.getValueAt(row, 0).toString());
                    nameField.setText(tableModel.getValueAt(row, 1).toString());
                    ageField.setText(tableModel.getValueAt(row, 2).toString());
                    contactField.setText(tableModel.getValueAt(row, 3).toString());
                    addressField.setText(tableModel.getValueAt(row, 4).toString());
                    emailField.setText(tableModel.getValueAt(row, 5).toString());
                }
            }
        });

        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                AddAdopterDialog addAdopterDialog = new AddAdopterDialog(ManageAdoptersPanel.this);
                addAdopterDialog.setVisible(true);
                loadFromFile();
            }
        });

        editButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int row = adopterListTable.getSelectedRow();
                if (row == -1) {
                    JOptionPane.showMessageDialog(null, "Select an adopter first.");
                    return;
                }
                EditAdopterDialog editAdopterDialog = new EditAdopterDialog(ManageAdoptersPanel.this, row);
                editAdopterDialog.setVisible(true);
                loadFromFile();
            }
        });

        // remove selected adopter
        removeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int row = adopterListTable.getSelectedRow();
                if (row == -1) {
                    JOptionPane.showMessageDialog(null, "Select an Adopter feom the table.");
                    return;
                }
                int confirm = JOptionPane.showConfirmDialog(null, "R u sure you want ot remove this??", "Confirm", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    tableModel.removeRow(row);
                    saveToFile();
                    clearFields();
                }
            }
        });
    }

    // load adopters from txt file
    public void loadFromFile() {
        File file = new File(filePath);
        if (file.getParentFile() != null && !file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }
        if (!file.exists()) {
            saveToFile();
            return;
        }

        ArrayList<String[]> lines = new ArrayList<>();
        try {
            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split(",");
                if (parts.length == 6) {
                    lines.add(parts);
                }
            }
            br.close();
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, "Error reading adopters.txt");
            return;
        }

        tableModel.setRowCount(0);
        for (int i = 0; i < lines.size(); i++) {
            tableModel.addRow(lines.get(i));
        }
    }

    // save table data to txt file
    public void saveToFile() {
        try {
            File file = new File(filePath);
            if (file.getParentFile() != null && !file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }
            BufferedWriter bw = new BufferedWriter(new FileWriter(file));
            for (int i = 0; i < tableModel.getRowCount(); i++) {
                String rowData = tableModel.getValueAt(i, 0) + ","
                        + tableModel.getValueAt(i, 1) + ","
                        + tableModel.getValueAt(i, 2) + ","
                        + tableModel.getValueAt(i, 3) + ","
                        + tableModel.getValueAt(i, 4) + ","
                        + tableModel.getValueAt(i, 5);
                bw.write(rowData);
                bw.newLine();
            }
            bw.close();
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, "Error saving adopters.txt");
        }
    }

    // helper for add dialog if needed
    public void addAdopter(String name, String age, String contact, String address, String email) {
        int nextId = tableModel.getRowCount() + 1;
        tableModel.addRow(new Object[]{String.valueOf(nextId), name, age, contact, address, email});
        saveToFile();
    }

    // helper for edit dialog if needed
    public void editAdopter(String name, String age, String contact, String address, String email) {
        int row = adopterListTable.getSelectedRow();
        if (row == -1) return;
        tableModel.setValueAt(name, row, 1);
        tableModel.setValueAt(age, row, 2);
        tableModel.setValueAt(contact, row, 3);
        tableModel.setValueAt(address, row, 4);
        tableModel.setValueAt(email, row, 5);
        saveToFile();
    }

    public String getRowValue(int row, int col) {
        return tableModel.getValueAt(row, col).toString();
    }

    public void editAdopterAt(int row, String name, String age, String contact, String address, String email) {
        if (row < 0 || row >= tableModel.getRowCount()) return;
        tableModel.setValueAt(name, row, 1);
        tableModel.setValueAt(age, row, 2);
        tableModel.setValueAt(contact, row, 3);
        tableModel.setValueAt(address, row, 4);
        tableModel.setValueAt(email, row, 5);
        saveToFile();
    }

    private void clearFields() {
        adopterIdField.setText("");
        nameField.setText("");
        ageField.setText("");
        contactField.setText("");
        addressField.setText("");
        emailField.setText("");
    }

    private JPanel headerPanel;
    private JLabel manageAdopterLabel;
    private JLabel adopterIdLabel;
    private JTextField adopterIdField;
    private JLabel nameLabel;
    private JTextField nameField;
    private JLabel contactLabel;
    private JTextField contactField;
    private JLabel addressLabel;
    private JTextField addressField;
    private JLabel emailLabel;
    private JTextField emailField;
    private JLabel ageLabel;
    private JTextField ageField;
    private JButton addButton;
    private JButton editButton;
    private JButton removeButton;
    private JLabel adopterListLabel;
    private JTable adopterListTable;
    private JPanel contentPanel;
    private JPanel formPanel;
    private JPanel buttonPanel;
    private JPanel tablePanel;
    private JPanel leftFormPanel;
    private JPanel rightFormPanel;
    private DefaultTableModel tableModel;

}
