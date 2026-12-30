package gui.panel;

import javax.swing.*;
import javax.swing.event.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

import model.*;
import manager.*;
import java.util.*;
import gui.dialog.*;

public class ManageStaffPanel extends JPanel {

    private final AdopterManager adopterManager = new AdopterManager();
    
    public ManageStaffPanel() {
        setBackground(Color.WHITE);
        setLayout(new BorderLayout());

        createComponents();
        setupLayout();
        addEventListeners();
    }

    private void createComponents() {
        // create header panel
        headerPanel = new JPanel();
        headerPanel.setLayout(new BorderLayout());
        headerPanel.setOpaque(false);

        // create manage adopter label
        manageStaffLabel = new JLabel("Manage Staff");
        manageStaffLabel.setFont(new Font("Arial", Font.BOLD, 26));
        manageStaffLabel.setForeground(new Color(15, 82, 186));
        manageStaffLabel.setHorizontalAlignment(SwingConstants.CENTER);

        Font fieldLabelFont = new Font("Arial", Font.PLAIN, 18);

        // create name label
        nameLabel = new JLabel("Name:");
        nameLabel.setFont(fieldLabelFont);

        // create name textfield
        nameField = new JTextField();
        nameField.setEditable(false);

        // create contact label
        contactLabel = new JLabel("Contact:");
        contactLabel.setFont(fieldLabelFont);

        // create contact textfield
        contactField = new JTextField();
        contactField.setEditable(false);


        // (buttons)
        // create staff request button
        Font buttonFont = new Font("Arial", Font.PLAIN, 18);
        staffRequestButton = new JButton("Staff Request");
        staffRequestButton.setBackground(new Color(15, 82, 186));
        staffRequestButton.setForeground(Color.WHITE);
        staffRequestButton.setFont(buttonFont);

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
        staffListLabel = new JLabel("Adopter List:");
        
        // create adopter list table
        String[] columnNames = {
            "Name:", "Contact:"
        };

        // display arraylist to table
        ArrayList<Adopter> adopters = adopterManager.getAdopterData();
        Object[][] tableData = new Object[adopters.size()][2];

        for (int i = 0; i < adopters.size(); i++) {
            tableData[i][0] = adopters.get(i).getName();
            tableData[i][1] = adopters.get(i).getContact();
        }

        tableModel = new DefaultTableModel(tableData, columnNames) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        staffListTable = new JTable(tableModel);
        staffListTable.getTableHeader().setReorderingAllowed(false);
        staffListTable.getTableHeader().setResizingAllowed(false);
        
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
        
    
    }

    private void setupLayout() {
        // setup the header
        // add manageAdopterLabel to headerPanel
        headerPanel.add(manageStaffLabel, BorderLayout.CENTER);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        // setting up form using gridbaglayouts
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // (setup left form panel)
        // add nameLabel to leftFormPanel
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.0;
        gbc.anchor = GridBagConstraints.LINE_END;
        gbc.fill = GridBagConstraints.NONE;
        formPanel.add(nameLabel, gbc);

        // add nameField to leftFormPanel
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        formPanel.add(nameField, gbc);

        // add contactLabel to leftFormPanel
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.0;
        gbc.anchor = GridBagConstraints.LINE_END;
        gbc.fill = GridBagConstraints.NONE;
        formPanel.add(contactLabel, gbc);

        // add contactField to leftFormPanel
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        formPanel.add(contactField, gbc);

        // (setup buttons)
        // add buttons to buttonPanel
        buttonPanel.add(staffRequestButton);
        buttonPanel.add(editButton);
        buttonPanel.add(removeButton);

        // (setup adopter list table)
        // add adopterListLabel to top of tablePanel
        tablePanel.add(staffListLabel, BorderLayout.NORTH);
        // add adopterListTable to center of tablePanel
        tablePanel.add(new JScrollPane(staffListTable), BorderLayout.CENTER);

        // assemble smaller panels to contentPanel
        contentPanel.add(formPanel, BorderLayout.NORTH);
        contentPanel.add(buttonPanel, BorderLayout.CENTER);
        contentPanel.add(tablePanel, BorderLayout.SOUTH);

        // add header and content panels to main panel (ManagePetsPanel)
        add(headerPanel, BorderLayout.NORTH);
        add(contentPanel, BorderLayout.CENTER);
    }

    private void addEventListeners() {
        staffRequestButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                StaffRequestDialog staffRequestDialog = new StaffRequestDialog();
                staffRequestDialog.setVisible(true);
            }
        });

        editButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                EditAdopterDialog editAdopterDialog = new EditAdopterDialog();
                editAdopterDialog.setVisible(true);
                refreshTable(); // refresh table after editing adopter
            }
        });

        staffListTable.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting() && staffListTable.getSelectedRow() != -1) {
                    int selectedRow = staffListTable.getSelectedRow();

                    // get values from each column of selected row and store in string array
                    int columnCount = staffListTable.getColumnCount();
                    String[] rowData = new String[columnCount];
                    for (int i = 0; i < columnCount; i++) {
                        rowData[i] = staffListTable.getValueAt(selectedRow, i).toString();
                    }
                    //populate text fields with table's selected row
                    populateTextFields(rowData);
                }
            }
        });

        staffListTable.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting() && staffListTable.getSelectedRow() != -1) {
                    int selectedRow = staffListTable.getSelectedRow();

                    // get values from each column of selected row and store in string array
                    int columnCount = staffListTable.getColumnCount();
                    String[] rowData = new String[columnCount];
                    for (int i = 0; i < columnCount; i++) {
                        rowData[i] = staffListTable.getValueAt(selectedRow, i).toString();
                    }
                    //populate text fields with table's selected row
                    populateTextFields(rowData);
                }
            }
        });
    }
    
    // 
    // gui helper methods
    //
    private void populateTextFields(String[] rowData) {
        nameField.setText(rowData[0]);
        contactField.setText(rowData[1]);
    }

    private void refreshTable() {
        DefaultTableModel model = tableModel;
        model.setRowCount(0); // clear table

        // load updated arraylist
        ArrayList<Adopter> adopters = adopterManager.getAdopterData();

        for (Adopter adopter : adopters) {
            Object[] row = new Object[6];
            row[0] = adopter.getAdopterId();
            row[1] = adopter.getName();
            row[2] = adopter.getAge();
            row[3] = adopter.getContact();
            row[4] = adopter.getAddress();
            row[5] = adopter.getEmail();

            model.addRow(row);
        }
    }

    private JPanel headerPanel;
    private JLabel manageStaffLabel;
    private JLabel nameLabel;
    private JTextField nameField;
    private JLabel contactLabel;
    private JTextField contactField;
    private JButton staffRequestButton;
    private JButton editButton;
    private JButton removeButton;
    private JLabel staffListLabel;
    private JTable staffListTable;
    private JPanel contentPanel;
    private JPanel formPanel;
    private JPanel buttonPanel;
    private JPanel tablePanel;
    private DefaultTableModel tableModel;

}

