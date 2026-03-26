package gpa;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class MainGPAapp extends JFrame {

    private List<Course> courses = new ArrayList<>();
    private DefaultListModel<String> courseListModel = new DefaultListModel<>();
    private JList<String> courseJList = new JList<>(courseListModel);

    private AppTitle titleBar;
    private AppRightPanel detailPanel;
    private JPanel rightPanel;
    private CardLayout rightCardLayout = new CardLayout();

    private AppDialogs dialogs;
    private boolean updatingTable = false;

    public MainGPAapp() {
        setTitle("GPA Logbook !");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(920, 640);
        setMinimumSize(new Dimension(780, 520));
        setLocationRelativeTo(null);
        getContentPane().setBackground(AppTheme.BG);
        setLayout(new BorderLayout());

        dialogs = new AppDialogs(this);
        titleBar = new AppTitle();
        detailPanel = new AppRightPanel(
            this::showEditCourseDialog,
            this::deleteSelectedCourse,
            this::showAddAssignmentDialog,
            this::deleteSelectedAssignment
        );

        add(titleBar, BorderLayout.NORTH);
        add(buildSplitPane(), BorderLayout.CENTER);

        updateSummary();
        setVisible(true);
    }

    private JSplitPane buildSplitPane() {
        AppLeftPanel leftPanel = new AppLeftPanel(
            courseJList, courses,
            this::showAddCourseDialog,
            this::showSelectedCourse
        );

        rightPanel = new JPanel(rightCardLayout);
        rightPanel.setBackground(AppTheme.BG);
        rightPanel.add(buildEmptyState(), "EMPTY");
        rightPanel.add(detailPanel, "DETAIL");
        rightCardLayout.show(rightPanel, "EMPTY");

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, leftPanel, rightPanel);
        split.setDividerLocation(240);
        split.setDividerSize(4);
        split.setBackground(AppTheme.BORDER_COL);
        split.setBorder(null);
        return split;
    }

    private JPanel buildEmptyState() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(AppTheme.BG);

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(AppTheme.PANEL);
        card.setBorder(new CompoundBorder(
            new LineBorder(AppTheme.BORDER_COL, 3),
            new EmptyBorder(32, 40, 32, 40)));

        JLabel icon = new JLabel("(- _ O)");
        icon.setFont(new Font("Monospaced", Font.BOLD, 28));
        icon.setForeground(AppTheme.BROWN);
        icon.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel msg1 = new JLabel("No course selected!");
        msg1.setFont(AppTheme.PIXEL);
        msg1.setForeground(AppTheme.DARK);
        msg1.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel msg2 = new JLabel("Press 'Add Course +' on the left");
        msg2.setFont(AppTheme.PIXEL_SM);
        msg2.setForeground(AppTheme.BROWN);
        msg2.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel msg3 = new JLabel("then click a course to edit!");
        msg3.setFont(AppTheme.PIXEL_SM);
        msg3.setForeground(AppTheme.BROWN);
        msg3.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(icon);
        card.add(Box.createVerticalStrut(16));
        card.add(msg1);
        card.add(Box.createVerticalStrut(8));
        card.add(msg2);
        card.add(Box.createVerticalStrut(4));
        card.add(msg3);
        p.add(card);
        return p;
    }

    private void showAddCourseDialog() {
        Course newCourse = dialogs.showAddCourseDialog();
        if (newCourse != null) {
            courses.add(newCourse);
            courseListModel.addElement(newCourse.getCourseName());
            courseJList.setSelectedIndex(courseListModel.size() - 1);
            updateSummary();
        }
    }

    private void showEditCourseDialog() {
        int idx = courseJList.getSelectedIndex();
        if (idx < 0) return;
        Course c = courses.get(idx);
        boolean saved = dialogs.showEditCourseDialog(c);
        if (saved) {
            courseListModel.set(idx, c.getCourseName());
            detailPanel.updateHeader(c);
            updateSummary();
        }
    }

    private void deleteSelectedCourse() {
        int idx = courseJList.getSelectedIndex();
        if (idx < 0) return;
        if (dialogs.confirmDeleteCourse(courses.get(idx).getCourseName())) {
            courses.remove(idx);
            courseListModel.remove(idx);
            rightCardLayout.show(rightPanel, "EMPTY");
            updateSummary();
        }
    }

    private void showSelectedCourse() {
        int idx = courseJList.getSelectedIndex();
        if (idx < 0) { rightCardLayout.show(rightPanel, "EMPTY"); return; }
        rightCardLayout.show(rightPanel, "DETAIL");
        refreshAssignmentTable(idx);
        detailPanel.updateHeader(courses.get(idx));
    }

    private void showAddAssignmentDialog() {
        int idx = courseJList.getSelectedIndex();
        if (idx < 0) return;
        Assignments a = dialogs.showAddAssignmentDialog();
        if (a != null) {
            courses.get(idx).addAssignment(a);
            refreshAssignmentTable(idx);
            detailPanel.updateHeader(courses.get(idx));
            updateSummary();
        }
    }

    private void deleteSelectedAssignment() {
        int ci = courseJList.getSelectedIndex();
        int ri = detailPanel.assignmentTable.getSelectedRow();
        if (ci < 0 || ri < 0) return;
        Course c = courses.get(ci);
        c.removeAssignment(c.getAssignments().get(ri));
        refreshAssignmentTable(ci);
        detailPanel.updateHeader(c);
        updateSummary();
    }

    private void refreshAssignmentTable(int idx) {
        updatingTable = true;
        Course c = courses.get(idx);
        detailPanel.assignmentTableModel.setRowCount(0);

        for (Assignments a : c.getAssignments()) {
            detailPanel.assignmentTableModel.addRow(new Object[]{
                a.getAssignmentName(), a.getScore(), a.getMaxScore(), a.getWeight(),
                String.format("%.1f%%", a.getPercentage())
            });
        }
        updatingTable = false;
        detailPanel.assignmentTable.revalidate();
        detailPanel.assignmentTable.repaint();

        detailPanel.assignmentTableModel.addTableModelListener(e -> onTableEdited());
    }

    private void onTableEdited() {
        if (updatingTable) return;
        int ci = courseJList.getSelectedIndex();
        if (ci < 0) return;
        Course c = courses.get(ci);
        List<Assignments> list = c.getAssignments();
        for (int i = 0; i < detailPanel.assignmentTableModel.getRowCount() && i < list.size(); i++) {
            try {
                Assignments a = list.get(i);
                Object n = detailPanel.assignmentTableModel.getValueAt(i, 0);
                Object s = detailPanel.assignmentTableModel.getValueAt(i, 1);
                Object m = detailPanel.assignmentTableModel.getValueAt(i, 2);
                Object w = detailPanel.assignmentTableModel.getValueAt(i, 3);
                if (n != null) a.setName(n.toString());
                if (s != null) a.setScore(Double.parseDouble(s.toString()));
                if (m != null) a.setMaxScore(Double.parseDouble(m.toString()));
                if (w != null) a.setWeight(Double.parseDouble(w.toString()));
                detailPanel.assignmentTableModel.setValueAt(
                    String.format("%.1f%%", a.getPercentage()), i, 4);
            } catch (NumberFormatException ignored) {}
        }
        detailPanel.updateHeader(c);
        updateSummary();
    }


    private void updateSummary() {
        double gpa = GPAtools.calculateOverallGPA(courses);
        boolean hasGrades = courses.stream().anyMatch(c -> !c.getAssignments().isEmpty());
        int totalCredits = courses.stream().mapToInt(Course::getCredits).sum();
        titleBar.update(gpa, totalCredits, hasGrades, !courses.isEmpty());
        courseJList.repaint();
    }

    public static void main(String[] args) {
        new MainGPAapp();
    }
}