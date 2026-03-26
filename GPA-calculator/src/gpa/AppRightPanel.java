package gpa;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.List;

public class AppRightPanel extends JPanel {

    private JLabel courseNameLabel;
    private JLabel courseGradeLabel;
    private JLabel courseGPALabel;
    private JLabel weightWarningLabel;

    public JTable assignmentTable;
    public DefaultTableModel assignmentTableModel;

    private Runnable onEdit;
    private Runnable onDelete;
    private Runnable onAddAssignment;
    private Runnable onRemoveAssignment;

    public AppRightPanel(Runnable onEdit, Runnable onDelete,
                       Runnable onAddAssignment, Runnable onRemoveAssignment) {
        this.onEdit = onEdit;
        this.onDelete = onDelete;
        this.onAddAssignment = onAddAssignment;
        this.onRemoveAssignment = onRemoveAssignment;

        setLayout(new BorderLayout(0, 0));
        setBackground(AppTheme.BG);
        setBorder(new EmptyBorder(16, 16, 16, 16));

        add(buildCourseHeader(), BorderLayout.NORTH);
        add(buildTableSection(), BorderLayout.CENTER);
    }

    private JPanel buildCourseHeader() {
        JPanel card = new JPanel(new BorderLayout(12, 0));
        card.setBackground(AppTheme.PANEL);
        card.setBorder(new CompoundBorder(
            new LineBorder(AppTheme.BORDER_COL, 3),
            new EmptyBorder(12, 16, 12, 16)));

        courseNameLabel = new JLabel("Course Name");
        courseNameLabel.setFont(AppTheme.PIXEL);
        courseNameLabel.setForeground(AppTheme.DARK);

        courseGradeLabel = new JLabel("--");
        courseGradeLabel.setFont(AppTheme.PIXEL);
        courseGradeLabel.setOpaque(true);
        courseGradeLabel.setBackground(AppTheme.BLUE_LIGHT);
        courseGradeLabel.setForeground(AppTheme.DARK);
        courseGradeLabel.setBorder(new CompoundBorder(
            new LineBorder(AppTheme.BORDER_COL, 2),
            new EmptyBorder(4, 12, 4, 12)));

        courseGPALabel = new JLabel("pts: --");
        courseGPALabel.setFont(AppTheme.PIXEL_SM);
        courseGPALabel.setForeground(AppTheme.BROWN);

        JPanel gradeStack = new JPanel();
        gradeStack.setOpaque(false);
        gradeStack.setLayout(new BoxLayout(gradeStack, BoxLayout.Y_AXIS));
        courseGradeLabel.setAlignmentX(Component.RIGHT_ALIGNMENT);
        courseGPALabel.setAlignmentX(Component.RIGHT_ALIGNMENT);
        gradeStack.add(courseGradeLabel);
        gradeStack.add(Box.createVerticalStrut(4));
        gradeStack.add(courseGPALabel);

        JButton editBtn = AppWidgets.pixelButton("Edit", AppTheme.YELLOW, AppTheme.DARK);
        JButton delBtn  = AppWidgets.pixelButton("Delete", AppTheme.RED, Color.WHITE);
        editBtn.addActionListener(e -> onEdit.run());
        delBtn.addActionListener(e -> onDelete.run());

        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        btnRow.setOpaque(false);
        btnRow.add(editBtn);
        btnRow.add(delBtn);

        JPanel left = new JPanel(new BorderLayout(0, 8));
        left.setOpaque(false);
        left.add(courseNameLabel, BorderLayout.NORTH);
        left.add(btnRow, BorderLayout.SOUTH);

        card.add(left, BorderLayout.CENTER);
        card.add(gradeStack, BorderLayout.EAST);
        return card;
    }

    private JScrollPane buildTableSection() {
        JPanel tableCard = new JPanel(new BorderLayout(0, 8));
        tableCard.setBackground(AppTheme.PANEL);
        tableCard.setBorder(new CompoundBorder(
            new LineBorder(AppTheme.BORDER_COL, 3),
            new EmptyBorder(12, 16, 12, 16)));

        JLabel tableTitle = new JLabel("Assignments, Exams & ETC");
        tableTitle.setFont(AppTheme.PIXEL);
        tableTitle.setForeground(AppTheme.DARK);

        String[] cols = {"Name", "Score", "Out of", "Weight %", "Grade %"};
        assignmentTableModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return c < 4; }
        };
        assignmentTable = new JTable(assignmentTableModel);
        styleTable(assignmentTable);

        assignmentTable.setFillsViewportHeight(false);
        JScrollPane tableScroll = new JScrollPane(assignmentTable,
            JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
            JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        tableScroll.setBorder(new LineBorder(AppTheme.BORDER_COL, 2));
        tableScroll.getViewport().setBackground(AppTheme.PANEL);
        tableScroll.setPreferredSize(new Dimension(0, 200));

        weightWarningLabel = new JLabel(" ");
        weightWarningLabel.setFont(AppTheme.PIXEL_SM);
        weightWarningLabel.setForeground(AppTheme.ORANGE);

        tableCard.add(tableTitle, BorderLayout.NORTH);
        tableCard.add(tableScroll, BorderLayout.CENTER);
        tableCard.add(weightWarningLabel, BorderLayout.SOUTH);

        JButton addBtn = AppWidgets.pixelButton("Add Assignment +", AppTheme.GREEN, Color.WHITE);
        JButton removeBtn = AppWidgets.pixelButton("Remove -", AppTheme.RED, Color.WHITE);
        addBtn.addActionListener(e -> onAddAssignment.run());
        removeBtn.addActionListener(e -> onRemoveAssignment.run());

        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        btnRow.setOpaque(false);
        btnRow.add(addBtn);
        btnRow.add(removeBtn);

        JPanel wrap = new JPanel();
        wrap.setLayout(new BoxLayout(wrap, BoxLayout.Y_AXIS));
        wrap.setOpaque(false);
        wrap.setBorder(new EmptyBorder(10, 0, 0, 0));
        tableCard.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        wrap.add(tableCard);
        wrap.add(Box.createVerticalStrut(8));
        wrap.add(btnRow);

        JScrollPane outerScroll = new JScrollPane(wrap,
            JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
            JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        outerScroll.setBorder(null);
        outerScroll.getViewport().setBackground(AppTheme.BG);
        return outerScroll;
    }

    private void styleTable(JTable t) {
        t.setFont(AppTheme.BODY);
        t.setForeground(AppTheme.DARK);
        t.setBackground(AppTheme.PANEL);
        t.setRowHeight(28);
        t.setShowGrid(true);
        t.setGridColor(AppTheme.BG2);
        t.setIntercellSpacing(new Dimension(1, 1));
        t.setSelectionBackground(AppTheme.BLUE_LIGHT);
        t.setSelectionForeground(AppTheme.DARK);

        JTableHeader header = t.getTableHeader();
        header.setFont(AppTheme.PIXEL_SM);
        header.setBackground(AppTheme.BLUE);
        header.setForeground(AppTheme.DARK);
        header.setBorder(new MatteBorder(0, 0, 2, 0, AppTheme.BORDER_COL));
        header.setReorderingAllowed(false);

        t.getColumnModel().getColumn(4).setPreferredWidth(80);
        t.setDefaultRenderer(Object.class, new AppAssignmentTable());
    }

    public void updateHeader(Course c) {
        courseNameLabel.setText(c.getCourseName() + "  [" + c.getCredits() + " cr]");
        if (c.getAssignments().isEmpty()) {
            courseGradeLabel.setText("--");
            courseGradeLabel.setBackground(AppTheme.BLUE_LIGHT);
            courseGPALabel.setText("pts: --");
        } else {
            double pct = c.getCourseGrade();
            courseGradeLabel.setText(String.format("%.1f%%  %s", pct, c.getLetterGrade()));
            courseGradeLabel.setBackground(AppTheme.gradeColor(pct));
            courseGPALabel.setText(String.format("pts: %.1f / 4.0", c.getGPAPoints()));
        }
        double tw = c.getTotalWeight();
        weightWarningLabel.setText(tw > 0 && Math.abs(tw - 100) > 0.5
            ? String.format("Warning: weights total %.0f%% [should be = 100%%]", tw) : " ");
    }
}