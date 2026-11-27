import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class RegistrationGUI extends JFrame {

    private final Color BACKGROUND = new Color(15, 23, 42);
    private final Color PANEL = new Color(30, 41, 59);
    private final Color ACCENT = new Color(37, 99, 235);
    private final Color TEXT = new Color(226, 232, 240);

    private final StudentManager manager = new StudentManager();

    private JTextField idField;
    private JTextField nameField;
    private JTextField emailField;
    private JTextField phoneField;
    private JComboBox<String> courseBox;
    private JComboBox<String> genderBox;
    private JLabel countLabel;
    private DefaultTableModel tableModel;

    public RegistrationGUI() {

        setTitle("Student Registration System");
        setSize(1100, 720);
        setMinimumSize(new Dimension(900, 650));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel main = new JPanel(new BorderLayout(20, 20));
        main.setBackground(BACKGROUND);
        main.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        JLabel title = new JLabel("STUDENT REGISTRATION SYSTEM");
        title.setFont(new Font("SansSerif", Font.BOLD, 25));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel(
            "Student Management Dashboard  |  OOP CIE-2 Activity 6"
        );
        subtitle.setForeground(new Color(148, 163, 184));
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));

        JPanel heading = new JPanel(new GridLayout(2, 1, 0, 8));
        heading.setOpaque(false);
        heading.add(title);
        heading.add(subtitle);

        countLabel = new JLabel("TOTAL STUDENTS: 0");
        countLabel.setForeground(new Color(147, 197, 253));
        countLabel.setFont(new Font("SansSerif", Font.BOLD, 13));

        header.add(heading, BorderLayout.WEST);
        header.add(countLabel, BorderLayout.EAST);

        // REGISTRATION FORM
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(PANEL);
        form.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(51, 65, 85)),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(9, 8, 9, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        JLabel formTitle = new JLabel("REGISTER NEW STUDENT");
        formTitle.setForeground(Color.WHITE);
        formTitle.setFont(new Font("SansSerif", Font.BOLD, 17));

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        form.add(formTitle, gbc);
        gbc.gridwidth = 1;

        idField = new JTextField();
        nameField = new JTextField();
        emailField = new JTextField();
        phoneField = new JTextField();

        courseBox = new JComboBox<>(new String[]{
            "Select Course", "Computer Engineering",
            "Information Technology", "Electronics",
            "Mechanical Engineering", "Civil Engineering"
        });

        genderBox = new JComboBox<>(new String[]{
            "Select Gender", "Male", "Female", "Other"
        });

        addFormField(form, gbc, 1, 0, "Student ID", idField);
        addFormField(form, gbc, 1, 1, "Full Name", nameField);
        addFormField(form, gbc, 2, 0, "Email Address", emailField);
        addFormField(form, gbc, 2, 1, "Phone Number", phoneField);
        addFormField(form, gbc, 3, 0, "Course", courseBox);
        addFormField(form, gbc, 3, 1, "Gender", genderBox);

        JButton addButton = createButton("ADD STUDENT", ACCENT);
        JButton clearButton = createButton(
            "CLEAR FORM", new Color(71, 85, 105)
        );

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        actions.setOpaque(false);
        actions.add(addButton);
        actions.add(clearButton);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        form.add(actions, gbc);

        addButton.addActionListener(e -> addStudent());
        clearButton.addActionListener(e -> clearForm());

        // STUDENT TABLE
        String[] columns = {
            "Student ID", "Name", "Email",
            "Phone", "Course", "Gender"
        };

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(tableModel);
        table.setBackground(PANEL);
        table.setForeground(TEXT);
        table.setGridColor(new Color(51, 65, 85));
        table.setRowHeight(32);
        table.setFont(new Font("SansSerif", Font.PLAIN, 12));
        table.setSelectionBackground(ACCENT);
        table.setSelectionForeground(Color.WHITE);

        table.getTableHeader().setBackground(
            new Color(37, 50, 72)
        );
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setFont(
            new Font("SansSerif", Font.BOLD, 12)
        );

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.getViewport().setBackground(PANEL);
        scrollPane.setBorder(BorderFactory.createLineBorder(
            new Color(51, 65, 85)
        ));

        JPanel recordsPanel = new JPanel(new BorderLayout(0, 12));
        recordsPanel.setBackground(BACKGROUND);

        JLabel recordsTitle = new JLabel("REGISTERED STUDENTS");
        recordsTitle.setForeground(Color.WHITE);
        recordsTitle.setFont(new Font("SansSerif", Font.BOLD, 16));

        recordsPanel.add(recordsTitle, BorderLayout.NORTH);
        recordsPanel.add(scrollPane, BorderLayout.CENTER);

        main.add(header, BorderLayout.NORTH);

        JPanel center = new JPanel(new BorderLayout(0, 20));
        center.setOpaque(false);
        center.add(form, BorderLayout.NORTH);
        center.add(recordsPanel, BorderLayout.CENTER);

        main.add(center, BorderLayout.CENTER);

        getContentPane().add(main);
    }

    private void addFormField(
        JPanel panel, GridBagConstraints gbc,
        int row, int column, String label, JComponent field
    ) {
        JPanel wrapper = new JPanel(new BorderLayout(0, 6));
        wrapper.setOpaque(false);

        JLabel fieldLabel = new JLabel(label);
        fieldLabel.setForeground(TEXT);
        fieldLabel.setFont(new Font("SansSerif", Font.BOLD, 12));

        field.setPreferredSize(new Dimension(200, 35));
        field.setFont(new Font("SansSerif", Font.PLAIN, 13));

        if (field instanceof JTextField) {
            field.setBackground(new Color(15, 23, 42));
            field.setForeground(Color.WHITE);
            ((JTextField) field).setCaretColor(Color.WHITE);
        } else {
            field.setBackground(new Color(15, 23, 42));
            field.setForeground(Color.WHITE);
        }

        wrapper.add(fieldLabel, BorderLayout.NORTH);
        wrapper.add(field, BorderLayout.CENTER);

        gbc.gridx = column;
        gbc.gridy = row;
        gbc.weightx = 1;
        panel.add(wrapper, gbc);
    }

    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("SansSerif", Font.BOLD, 12));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(12, 18, 12, 18));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }

    private void addStudent() {

        String id = idField.getText().trim();
        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String phone = phoneField.getText().trim();
        String course = (String) courseBox.getSelectedItem();
        String gender = (String) genderBox.getSelectedItem();

        if (id.isEmpty() || name.isEmpty() ||
            email.isEmpty() || phone.isEmpty()) {
            showMessage("Please fill in all fields.", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!name.matches("[\\p{L} .'-]+")) {
            showMessage("Please enter a valid name.", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            showMessage("Please enter a valid email address.", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!phone.matches("[0-9]{10}")) {
            showMessage("Phone number must contain exactly 10 digits.", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if ("Select Course".equals(course) ||
            "Select Gender".equals(gender)) {
            showMessage("Please select a course and gender.", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Student student = new Student(
            id, name, email, phone, course, gender
        );

        if (!manager.addStudent(student)) {
            showMessage("This Student ID already exists.", JOptionPane.WARNING_MESSAGE);
            return;
        }

        refreshTable();
        clearForm();

        showMessage("Student registered successfully!", JOptionPane.INFORMATION_MESSAGE);
    }

    private void refreshTable() {
        tableModel.setRowCount(0);

        List<Student> students = manager.getStudents();

        for (Student student : students) {
            tableModel.addRow(new Object[]{
                student.getStudentId(),
                student.getName(),
                student.getEmail(),
                student.getPhone(),
                student.getCourse(),
                student.getGender()
            });
        }

        countLabel.setText("TOTAL STUDENTS: " + manager.getStudentCount());
    }

    private void clearForm() {
        idField.setText("");
        nameField.setText("");
        emailField.setText("");
        phoneField.setText("");
        courseBox.setSelectedIndex(0);
        genderBox.setSelectedIndex(0);
        idField.requestFocusInWindow();
    }

    private void showMessage(String message, int type) {
        JOptionPane.showMessageDialog(this, message,
            "Student Registration System", type);
    }
}
