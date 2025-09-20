import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class App {

    private static ToDoList myToDoList = new ToDoList();
    public static void main(String[] args) throws Exception {
        JFrame frame = new JFrame("To-Do-List");
        frame.setSize(new Dimension(500, 700));
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(new Color(149, 178, 184));
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.add(Box.createVerticalStrut(15));

        JLabel mainLabel = new JLabel("My To-Do-List");
        mainLabel.setFont(new Font("Courier New", Font.BOLD, 22));
        mainLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel addPanel = new JPanel();
        addPanel.setSize(new Dimension(300, 300));
        addPanel.setBackground(mainPanel.getBackground());
        addPanel.setLayout(new BoxLayout(addPanel, BoxLayout.Y_AXIS));

        JLabel taskLabel = new JLabel("Enter Task Description: ");
        taskLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        taskLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JTextField description = new JTextField(20);
        Dimension fixedSize = new Dimension(description.getPreferredSize().width, 30);
        description.setMaximumSize(fixedSize);
        description.setMinimumSize(fixedSize);
        description.setBorder(BorderFactory.createLineBorder(Color.lightGray));
        description.setAlignmentX(Component.CENTER_ALIGNMENT);

        RoundedButton addBtn = new RoundedButton("Add Task", 20);
        addBtn.setBackground(new Color(154, 152, 181));
        addBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        addBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        addBtn.setOpaque(false);
        addBtn.setFocusPainted(false);
        addBtn.setContentAreaFilled(false);
        addBtn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        addPanel.add(taskLabel);
        addPanel.add(Box.createVerticalStrut(10));
        addPanel.add(description);
        addPanel.add(Box.createVerticalStrut(10));
        addPanel.add(addBtn);

        JPanel tasksPanel = new JPanel();
        tasksPanel.setLayout(new BoxLayout(tasksPanel, BoxLayout.Y_AXIS));
        tasksPanel.setBackground(mainPanel.getBackground());
        tasksPanel.setPreferredSize(new Dimension(300, 100));
        tasksPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        viewTasks(tasksPanel);

        RoundedButton delButton = new RoundedButton("Clear All", 20);
        delButton.setBackground(new Color(154, 152, 181));
        delButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        delButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        delButton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        delButton.setContentAreaFilled(false);
        delButton.setOpaque(false);
        delButton.setFocusPainted(false);

        addBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                myToDoList.addTask(description.getText());
                description.setText("");
                tasksPanel.removeAll();
                viewTasks(tasksPanel);
                tasksPanel.revalidate();
                tasksPanel.repaint();
            }
        });

        description.addActionListener(e -> {
            addBtn.doClick();
        });

        delButton.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                myToDoList.clearAll();
                tasksPanel.removeAll();
                viewTasks(tasksPanel);
                tasksPanel.revalidate();
                tasksPanel.repaint();
            }
        });

        mainPanel.add(mainLabel);
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(addPanel);
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(tasksPanel);
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(delButton);

        frame.getContentPane().add(mainPanel);
        frame.setVisible(true);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
    }

    public static void viewTasks(JPanel tasksPanel){
        if (myToDoList.getTasks().isEmpty()) {
            JLabel tasksLabel = new JLabel("No Tasks for Today!!");
            tasksLabel.setFont(new Font("Bahnschrift Light", Font.PLAIN, 20));
            tasksLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            tasksPanel.add(tasksLabel);
        } else {
            for (Task t : myToDoList.getTasks()) {
                JPanel taskPanel = new JPanel();
                taskPanel.setBackground(tasksPanel.getBackground());
                taskPanel.setLayout(new BoxLayout(taskPanel, BoxLayout.X_AXIS));
                taskPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
                Dimension panelSize = new Dimension(300, 30);
                taskPanel.setMinimumSize(panelSize);
                taskPanel.setMaximumSize(panelSize);

                JCheckBox checkBox = new JCheckBox();
                checkBox.setBackground(taskPanel.getBackground());

                JLabel tLabel = new JLabel(t.getDescripton());
                tLabel.setForeground(Color.WHITE);
                tLabel.setFont(new Font("Comic Sans MS", Font.PLAIN, 18));

                ImageIcon delIcon = new ImageIcon("src\\trash-bin.png");
                Image img = delIcon.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);
                delIcon = new ImageIcon(img);

                JLabel delLabel = new JLabel(delIcon);
                delLabel.setToolTipText("Delete Task!!");
                javax.swing.ToolTipManager.sharedInstance().setInitialDelay(100);
                delLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

                if (t.getStatus()) {
                    checkBox.setSelected(true);
                    tLabel.setText("<html><s>" + tLabel.getText() + "</s></html>");
                }
                
                checkBox.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e){
                        JCheckBox source = (JCheckBox) e.getSource();
                        if (source.isSelected()) {
                            myToDoList.markComplete(t.getId(), tLabel);
                        } else {
                            myToDoList.markUncomplete(t.getId(), tLabel);
                        }
                    }
                });

                delLabel.addMouseListener(new java.awt.event.MouseAdapter() {
                    public void mouseClicked(java.awt.event.MouseEvent evt){
                        myToDoList.deleteTask(t.getId());
                        tasksPanel.remove(taskPanel);
                        tasksPanel.revalidate();
                        tasksPanel.repaint();
                    }
                });

                taskPanel.add(checkBox);
                taskPanel.add(Box.createHorizontalStrut(5));
                taskPanel.add(tLabel);
                taskPanel.add(Box.createHorizontalGlue());
                taskPanel.add(delLabel);

                tasksPanel.add(taskPanel);
                tasksPanel.add(Box.createVerticalStrut(4));
            }
        }
    }
}
