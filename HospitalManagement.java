import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class HospitalManagement extends JFrame {
    private final JTextField idField = new JTextField();
    private final JTextField nameField = new JTextField();
    private final JTextField ageField = new JTextField();
    private final JTextField diseaseField = new JTextField();
    private final JTextField doctorField = new JTextField();

    // Table data (program close pannina data poidum)
    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"ID", "Name", "Age", "Disease", "Doctor"}, 0) {
        public boolean isCellEditable(int row, int col) {
            return false;
        }
    };
    private final JTable table = new JTable(model);

    public HospitalManagement() {
        setTitle("Hospital Management System");
        setSize(700, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Top: input form
        JPanel form = new JPanel(new GridLayout(5, 2, 5, 5));
        form.setBorder(BorderFactory.createTitledBorder("Patient Details"));
        form.add(new JLabel("Patient ID:"));
        form.add(idField);
        form.add(new JLabel("Name:"));
        form.add(nameField);
        form.add(new JLabel("Age:"));
        form.add(ageField);
        form.add(new JLabel("Disease:"));
        form.add(diseaseField);
        form.add(new JLabel("Doctor:"));
        form.add(doctorField);

        // Bottom: buttons
        JPanel buttons = new JPanel();
        JButton add = new JButton("Add");
        JButton search = new JButton("Search by ID");
        JButton delete = new JButton("Delete");
        JButton clear = new JButton("Clear");
        buttons.add(add);
        buttons.add(search);
        buttons.add(delete);
        buttons.add(clear);

        add(form, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);

        add.addActionListener(e -> addPatient());
        search.addActionListener(e -> searchPatient());
        delete.addActionListener(e -> deletePatient());
        clear.addActionListener(e -> clearFields());
    }

    // ID irundha row number, illana -1
    private int findRow(String id) {
        for (int i = 0; i < model.getRowCount(); i++) {
            if (model.getValueAt(i, 0).equals(id)) {
                return i;
            }
        }
        return -1;
    }

    private void addPatient() {
        String id = idField.getText().trim();
        String name = nameField.getText().trim();
        String age = ageField.getText().trim();
        String disease = diseaseField.getText().trim();
        String doctor = doctorField.getText().trim();

        if (id.isEmpty() || name.isEmpty() || age.isEmpty()
                || disease.isEmpty() || doctor.isEmpty()) {
            show("Ella field-um fill pannunga!");
            return;
        }
        if (!age.matches("\\d{1,3}")) {
            show("Age number-aa irukanum!");
            return;
        }
        if (findRow(id) != -1) {
            show("Indha ID already irukku!");
            return;
        }
        model.addRow(new Object[]{id, name, age, disease, doctor});
        clearFields();
    }

    private void searchPatient() {
        int row = findRow(idField.getText().trim());
        if (row == -1) {
            show("Patient not found");
            return;
        }
        table.setRowSelectionInterval(row, row);
        table.scrollRectToVisible(table.getCellRect(row, 0, true));
    }

    private void deletePatient() {
        int row = table.getSelectedRow();
        if (row == -1) {
            show("Table-la oru row select pannunga");
            return;
        }
        model.removeRow(row);
    }

    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        ageField.setText("");
        diseaseField.setText("");
        doctorField.setText("");
    }

    private void show(String message) {
        JOptionPane.showMessageDialog(this, message);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new HospitalManagement().setVisible(true));
    }
}