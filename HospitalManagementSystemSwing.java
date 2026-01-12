/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author johns
 */

    

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.Vector;

public class HospitalManagementSystemSwing extends JFrame {
    // Patients
    private DefaultTableModel patientModel;
    private JTable patientTable;
    private JTextField pIdField, pNameField, pAgeField, pDiseaseField;

    // Doctors
    private DefaultTableModel doctorModel;
    private JTable doctorTable;
    private JTextField dIdField, dNameField, dSpecField;

    public HospitalManagementSystemSwing() {
        setTitle("Hospital Management System");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create Tabbed Pane
        JTabbedPane tabbedPane = new JTabbedPane();

        // --- Patient Tab ---
        JPanel patientPanel = new JPanel(new BorderLayout());
        patientModel = new DefaultTableModel(new String[]{"ID", "Name", "Age", "Disease"}, 0);
        patientTable = new JTable(patientModel);
        patientPanel.add(new JScrollPane(patientTable), BorderLayout.CENTER);

        JPanel patientForm = new JPanel(new GridLayout(5, 2, 10, 10));
        patientForm.add(new JLabel("Patient ID:"));
        pIdField = new JTextField(); patientForm.add(pIdField);
        patientForm.add(new JLabel("Name:"));
        pNameField = new JTextField(); patientForm.add(pNameField);
        patientForm.add(new JLabel("Age:"));
        pAgeField = new JTextField(); patientForm.add(pAgeField);
        patientForm.add(new JLabel("Disease:"));
        pDiseaseField = new JTextField(); patientForm.add(pDiseaseField);
        patientPanel.add(patientForm, BorderLayout.NORTH);

        JPanel patientButtons = new JPanel();
        JButton addP = new JButton("Add");
        JButton updateP = new JButton("Update");
        JButton deleteP = new JButton("Delete");
        JButton clearP = new JButton("Clear");
        patientButtons.add(addP); patientButtons.add(updateP);
        patientButtons.add(deleteP); patientButtons.add(clearP);
        patientPanel.add(patientButtons, BorderLayout.SOUTH);

        // --- Doctor Tab ---
        JPanel doctorPanel = new JPanel(new BorderLayout());
        doctorModel = new DefaultTableModel(new String[]{"ID", "Name", "Specialization"}, 0);
        doctorTable = new JTable(doctorModel);
        doctorPanel.add(new JScrollPane(doctorTable), BorderLayout.CENTER);

        JPanel doctorForm = new JPanel(new GridLayout(4, 2, 10, 10));
        doctorForm.add(new JLabel("Doctor ID:"));
        dIdField = new JTextField(); doctorForm.add(dIdField);
        doctorForm.add(new JLabel("Name:"));
        dNameField = new JTextField(); doctorForm.add(dNameField);
        doctorForm.add(new JLabel("Specialization:"));
        dSpecField = new JTextField(); doctorForm.add(dSpecField);
        doctorPanel.add(doctorForm, BorderLayout.NORTH);

        JPanel doctorButtons = new JPanel();
        JButton addD = new JButton("Add");
        JButton updateD = new JButton("Update");
        JButton deleteD = new JButton("Delete");
        JButton clearD = new JButton("Clear");
        doctorButtons.add(addD); doctorButtons.add(updateD);
        doctorButtons.add(deleteD); doctorButtons.add(clearD);
        doctorPanel.add(doctorButtons, BorderLayout.SOUTH);

        // Add tabs
        tabbedPane.addTab("Patients", patientPanel);
        tabbedPane.addTab("Doctors", doctorPanel);
        add(tabbedPane);

        // --- Patient Button Actions ---
        addP.addActionListener(e -> addPatient());
        updateP.addActionListener(e -> updatePatient());
        deleteP.addActionListener(e -> deletePatient());
        clearP.addActionListener(e -> clearPatientFields());

        patientTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evt) {
                int row = patientTable.getSelectedRow();
                pIdField.setText(patientModel.getValueAt(row, 0).toString());
                pNameField.setText(patientModel.getValueAt(row, 1).toString());
                pAgeField.setText(patientModel.getValueAt(row, 2).toString());
                pDiseaseField.setText(patientModel.getValueAt(row, 3).toString());
            }
        });

        // --- Doctor Button Actions ---
        addD.addActionListener(e -> addDoctor());
        updateD.addActionListener(e -> updateDoctor());
        deleteD.addActionListener(e -> deleteDoctor());
        clearD.addActionListener(e -> clearDoctorFields());

        doctorTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evt) {
                int row = doctorTable.getSelectedRow();
                dIdField.setText(doctorModel.getValueAt(row, 0).toString());
                dNameField.setText(doctorModel.getValueAt(row, 1).toString());
                dSpecField.setText(doctorModel.getValueAt(row, 2).toString());
            }
        });

        setVisible(true);
    }

    // --- Patients CRUD ---
    private void addPatient() {
        Vector<String> row = new Vector<>();
        row.add(pIdField.getText());
        row.add(pNameField.getText());
        row.add(pAgeField.getText());
        row.add(pDiseaseField.getText());
        patientModel.addRow(row);
        clearPatientFields();
    }

    private void updatePatient() {
        int row = patientTable.getSelectedRow();
        if (row >= 0) {
            patientModel.setValueAt(pIdField.getText(), row, 0);
            patientModel.setValueAt(pNameField.getText(), row, 1);
            patientModel.setValueAt(pAgeField.getText(), row, 2);
            patientModel.setValueAt(pDiseaseField.getText(), row, 3);
            clearPatientFields();
        } else {
            JOptionPane.showMessageDialog(this, "Select a patient to update!");
        }
    }

    private void deletePatient() {
        int row = patientTable.getSelectedRow();
        if (row >= 0) {
            patientModel.removeRow(row);
            clearPatientFields();
        } else {
            JOptionPane.showMessageDialog(this, "Select a patient to delete!");
        }
    }

    private void clearPatientFields() {
        pIdField.setText(""); pNameField.setText("");
        pAgeField.setText(""); pDiseaseField.setText("");
    }

    // --- Doctors CRUD ---
    private void addDoctor() {
        var row = new Vector<String>();
/**
         *
         * @author johns
         */
        row.add(dIdField.getText());
        row.add(dNameField.getText());
        row.add(dSpecField.getText());
        doctorModel.addRow(row);
        clearDoctorFields();
    }

    private void updateDoctor() {
        int row = doctorTable.getSelectedRow();
        if (row >= 0) {
            doctorModel.setValueAt(dIdField.getText(), row, 0);
            doctorModel.setValueAt(dNameField.getText(), row, 1);
            doctorModel.setValueAt(dSpecField.getText(), row, 2);
            clearDoctorFields();
        } else {
            JOptionPane.showMessageDialog(this, "Select a doctor to update!");
        }
    }

    private void deleteDoctor() {
        int row = doctorTable.getSelectedRow();
        if (row >= 0) {
            doctorModel.removeRow(row);
            clearDoctorFields();
        } else {
            JOptionPane.showMessageDialog(this, "Select a doctor to delete!");
        }
    }

    private void clearDoctorFields() {
        dIdField.setText(""); dNameField.setText("");
        dSpecField.setText("");
    }

    // --- Main Method ---
    public static void main(String[] args) {
        SwingUtilities.invokeLater(HospitalManagementSystemSwing::new);
    }
}
