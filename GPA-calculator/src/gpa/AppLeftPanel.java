package gpa;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.List;

public class AppLeftPanel extends JPanel {

    private JList<String> courseJList;
    private Runnable onAddCourse;
    private Runnable onCourseSelected; 

    public AppLeftPanel(JList<String> courseJList, List<Course> courses,
                     Runnable onAddCourse, Runnable onCourseSelected) {
        this.courseJList = courseJList;
        this.onAddCourse = onAddCourse;
        this.onCourseSelected = onCourseSelected;

        setLayout(new BorderLayout());
        setBackground(AppTheme.PANEL);
        setBorder(new MatteBorder(0, 0, 0, 4, AppTheme.BORDER_COL));

        add(buildHeader(), BorderLayout.NORTH);
        add(buildCourseList(courses), BorderLayout.CENTER);
        add(buildAddButton(), BorderLayout.SOUTH);
    }

    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(AppTheme.BLUE);
        header.setBorder(new CompoundBorder(
            new MatteBorder(0, 0, 3, 0, AppTheme.BORDER_COL),
            new EmptyBorder(10, 14, 10, 14)));

        JLabel lbl = new JLabel("My Courses");
        lbl.setFont(AppTheme.PIXEL);
        lbl.setForeground(AppTheme.DARK);
        header.add(lbl);
        return header;
    }

    private JScrollPane buildCourseList(List<Course> courses) {
        courseJList.setFont(AppTheme.BODY);
        courseJList.setBackground(AppTheme.PANEL);
        courseJList.setForeground(AppTheme.DARK);
        courseJList.setFixedCellHeight(54);
        courseJList.setBorder(new EmptyBorder(4, 4, 4, 4));
        courseJList.setCellRenderer(new AppCourseList(courses));
        courseJList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) onCourseSelected.run();
        });

        JScrollPane scroll = new JScrollPane(courseJList);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(AppTheme.PANEL);
        return scroll;
    }

    private JPanel buildAddButton() {
        JButton addBtn = AppWidgets.pixelButton("Add Course +", AppTheme.GREEN, Color.WHITE);
        addBtn.addActionListener(e -> onAddCourse.run());

        JPanel wrap = new JPanel(new BorderLayout());
        wrap.setBackground(AppTheme.PANEL);
        wrap.setBorder(new CompoundBorder(
            new MatteBorder(3, 0, 0, 0, AppTheme.BORDER_COL),
            new EmptyBorder(10, 10, 10, 10)));
        wrap.add(addBtn);
        return wrap;
    }
}

