package gpa;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;

// Controls how each row in the assignments table looks
public class AppAssignmentTable extends DefaultTableCellRenderer {

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value,
            boolean selected, boolean focused, int row, int col) {

        super.getTableCellRendererComponent(table, value, selected, focused, row, col);
        setFont(AppTheme.BODY);
        setBorder(new EmptyBorder(0, 8, 0, 8));

        if (selected) {
            setBackground(AppTheme.BLUE_LIGHT);
            setForeground(AppTheme.DARK);
        } else {
            // Alternate between two background colors for easier reading
            setBackground(row % 2 == 0 ? AppTheme.PANEL : AppTheme.BG);
            setForeground(AppTheme.DARK);
        }
        return this;
    }
}
