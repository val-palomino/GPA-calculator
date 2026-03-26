package gpa;

import javax.swing.*;
import java.util.List;

// All popup dialogs: add course, edit course, add assignment, delete confirmations
public class AppDialogs {

    private JFrame parent;

    public AppDialogs(JFrame parent) {
        this.parent = parent;
    }

    // Shows the Add Course dialog and returns the new Course, or null if cancelled
    public Course showAddCourseDialog() {
        JTextField nameField = AppWidgets.styledField(20);
        JSpinner creditsSpinner = new JSpinner(new SpinnerNumberModel(3, 1, 6, 1));
        AppWidgets.styleSpinner(creditsSpinner);

        JPanel form = AppWidgets.buildForm("Course name:", nameField, "Credits:", creditsSpinner);

        int result = AppWidgets.showPixelDialog(parent, form, "Add New Course");
        if (result == JOptionPane.OK_OPTION) {
            String name = nameField.getText().trim();
            if (name.isEmpty()) name = "New Course";
            return new Course(name, (int) creditsSpinner.getValue());
        }
        return null;
    }

    public boolean showEditCourseDialog(Course course) {
        JTextField nameField = AppWidgets.styledField(20);
        nameField.setText(course.getCourseName());
        JSpinner creditsSpinner = new JSpinner(new SpinnerNumberModel(course.getCredits(), 1, 6, 1));
        AppWidgets.styleSpinner(creditsSpinner);

        JPanel form = AppWidgets.buildForm("Course name:", nameField, "Credits:", creditsSpinner);

        int result = AppWidgets.showPixelDialog(parent, form, "Edit Course");
        if (result == JOptionPane.OK_OPTION) {
            String name = nameField.getText().trim();
            if (name.isEmpty()) name = "Course";
            course.setCourseName(name);
            course.setCredits((int) creditsSpinner.getValue());
            return true;
        }
        return false;
    }

    public Assignments showAddAssignmentDialog() {
        JTextField nameField = AppWidgets.styledField(20);
        JTextField scoreField = AppWidgets.styledField(8); scoreField.setText("0");
        JTextField maxField = AppWidgets.styledField(8); maxField.setText("100");
        JTextField wtField = AppWidgets.styledField(8); wtField.setText("0");

        JPanel form = AppWidgets.buildForm(
            "Name:", nameField,
            "Score:", scoreField,
            "Out of:", maxField,
            "Weight (%):",wtField);

        int result = AppWidgets.showPixelDialog(parent, form, "Add Assignment / Exam / ETC");
        if (result == JOptionPane.OK_OPTION) {
            try {
                String name = nameField.getText().trim();
                if (name.isEmpty()) name = "Assignment";
                double score  = Double.parseDouble(scoreField.getText().trim());
                double max    = Double.parseDouble(maxField.getText().trim());
                double weight = Double.parseDouble(wtField.getText().trim());
                return new Assignments(name, score, max, weight);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(parent,
                    "Please enter valid numbers!", "OOPS!", JOptionPane.WARNING_MESSAGE);
            }
        }
        return null;
    }

    public boolean confirmDeleteCourse(String courseName) {
        int result = JOptionPane.showConfirmDialog(parent,
            "Delete \"" + courseName + "\"?",
            "Delete Course", JOptionPane.YES_NO_OPTION);
        return result == JOptionPane.YES_OPTION;
    }
}
