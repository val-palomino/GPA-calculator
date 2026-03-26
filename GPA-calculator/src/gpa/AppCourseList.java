package gpa;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.List;

public class AppCourseList extends DefaultListCellRenderer {

    private List<Course> courses;

    public AppCourseList(List<Course> courses) {
        this.courses = courses;
    }

    @Override
    public Component getListCellRendererComponent(JList<?> list, Object value,
            int index, boolean selected, boolean focused) {

        JPanel cell = new JPanel(new BorderLayout(8, 0));
        cell.setBorder(new CompoundBorder(
            new MatteBorder(0, 0, 2, 0, AppTheme.BG2),
            new EmptyBorder(8, 10, 8, 10)));
        cell.setBackground(selected ? AppTheme.BLUE_LIGHT : AppTheme.PANEL);

        JPanel dot = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                g.setColor(AppTheme.DOT_COLORS[index % AppTheme.DOT_COLORS.length]);
                g.fillRect(0, 0, 12, 12);
                g.setColor(AppTheme.BORDER_COL);
                g.drawRect(0, 0, 11, 11);
            }
        };
        dot.setPreferredSize(new Dimension(12, 12));
        dot.setOpaque(false);

        JLabel nameLabel = new JLabel(value.toString());
        nameLabel.setFont(AppTheme.PIXEL_SM);
        nameLabel.setForeground(AppTheme.DARK);

        String grade = "--";
        String credits = "";
        if (index < courses.size()) {
            Course c = courses.get(index);
            credits = c.getCredits() + "cr";
            if (!c.getAssignments().isEmpty())
                grade = String.format("%.0f%%", c.getCourseGrade());
        }

        JLabel gradeLabel = new JLabel(grade);
        gradeLabel.setFont(AppTheme.PIXEL_SM);
        gradeLabel.setForeground(selected ? AppTheme.GREEN_DARK : AppTheme.BROWN);

        JLabel credLabel = new JLabel(credits);
        credLabel.setFont(new Font("Monospaced", Font.PLAIN, 10));
        credLabel.setForeground(AppTheme.BROWN);

        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        left.setOpaque(false);
        left.add(dot);
        left.add(nameLabel);

        JPanel right = new JPanel();
        right.setLayout(new BoxLayout(right, BoxLayout.Y_AXIS));
        right.setOpaque(false);
        gradeLabel.setAlignmentX(Component.RIGHT_ALIGNMENT);
        credLabel.setAlignmentX(Component.RIGHT_ALIGNMENT);
        right.add(gradeLabel);
        right.add(credLabel);

        cell.add(left, BorderLayout.WEST);
        cell.add(right, BorderLayout.EAST);
        return cell;
    }
}
