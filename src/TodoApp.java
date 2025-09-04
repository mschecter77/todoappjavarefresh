import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TodoApp extends JFrame {
    private JTextField taskField;
    private JButton addButton;
    private JButton deleteButton;
    private JButton updateButton;
    private DefaultListModel<String> taskListModel;
    private JList<String> taskList;

    public TodoApp() {
        setTitle("To-Do List");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center window

        // Panel for input
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new BorderLayout());
        JPanel buttonPanel = new JPanel();
        taskField = new JTextField();
        addButton = new JButton("Add Task");
        deleteButton = new JButton("Delete Task");
        updateButton = new JButton("Update Task");


        inputPanel.add(taskField);
        buttonPanel.add(addButton);
        buttonPanel.add(deleteButton );
        buttonPanel.add(updateButton);


        // Task list
        taskListModel = new DefaultListModel<>();
        taskList = new JList<>(taskListModel);
        JScrollPane scrollPane = new JScrollPane(taskList);

        // Add everything to frame
        add(inputPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel,BorderLayout.SOUTH);

        // Event: Add task on button click
        addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String task = taskField.getText().trim();
                if (!task.isEmpty()) {
                    taskListModel.addElement(task);
                    taskField.setText("");
                }
            }
        });
        // Event: remove task on button click
        deleteButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int selTask = taskList.getSelectedIndex();
                if (selTask > -1) {
                    taskListModel.remove(selTask);
                    taskList.setSelectedIndex(selTask -1);
                }
            }
        });

    // Event: update task on button click
        updateButton.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            int selTask = taskList.getSelectedIndex();
            if (selTask > -1) {
                String task = taskField.getText().trim();
                taskListModel.setElementAt(task,selTask);
                taskList.setSelectedIndex(selTask);
            }
        }
    });
        // Event: Add task on Enter key
        taskField.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addButton.doClick();
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new TodoApp().setVisible(true);
        });
    }
}
