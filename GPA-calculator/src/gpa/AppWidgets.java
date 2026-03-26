package gpa;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

public class AppWidgets {

    public static JButton pixelButton(String text, Color bg, Color fg) {
        JButton btn = new JButton(text);
        btn.setFont(AppTheme.PIXEL_SM);
        btn.setBackground(bg);
        btn.setForeground(fg);
        btn.setFocusPainted(false);
        btn.setBorder(new CompoundBorder(
            new LineBorder(AppTheme.BORDER_COL, 2),
            new EmptyBorder(6, 12, 6, 12)));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setOpaque(true);
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { btn.setBackground(bg.brighter()); }
            public void mouseExited(MouseEvent e)  { btn.setBackground(bg); }
        });
        return btn;
    }

    public static JTextField styledField(int cols) {
        JTextField f = new JTextField(cols);
        f.setFont(AppTheme.BODY);
        f.setForeground(AppTheme.DARK);
        f.setBackground(AppTheme.YELLOW_LIGHT);
        f.setBorder(new CompoundBorder(
            new LineBorder(AppTheme.BORDER_COL, 2),
            new EmptyBorder(4, 6, 4, 6)));
        return f;
    }

    public static void styleSpinner(JSpinner s) {
        s.setFont(AppTheme.BODY);
        JSpinner.DefaultEditor ed = (JSpinner.DefaultEditor) s.getEditor();
        ed.getTextField().setBackground(AppTheme.YELLOW_LIGHT);
        ed.getTextField().setForeground(AppTheme.DARK);
        ed.getTextField().setFont(AppTheme.BODY);
        s.setBorder(new LineBorder(AppTheme.BORDER_COL, 2));
    }

    public static JPanel buildForm(Object... pairs) {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(AppTheme.PANEL);
        form.setBorder(new EmptyBorder(10, 10, 10, 10));

        GridBagConstraints lc = new GridBagConstraints();
        lc.anchor = GridBagConstraints.EAST;
        lc.insets = new Insets(5, 4, 5, 10);

        GridBagConstraints fc = new GridBagConstraints();
        fc.fill = GridBagConstraints.HORIZONTAL;
        fc.weightx = 1;
        fc.insets = new Insets(5, 0, 5, 4);
        fc.gridwidth = GridBagConstraints.REMAINDER;

        for (int i = 0; i < pairs.length; i += 2) {
            lc.gridy = fc.gridy = i / 2;
            JLabel lbl = new JLabel(pairs[i].toString());
            lbl.setFont(AppTheme.PIXEL_SM);
            lbl.setForeground(AppTheme.DARK);
            form.add(lbl, lc);
            form.add((Component) pairs[i + 1], fc);
        }
        return form;
    }

    public static int showPixelDialog(JFrame parent, JPanel content, String title) {
        UIManager.put("OptionPane.background", AppTheme.PANEL);
        UIManager.put("Panel.background", AppTheme.PANEL);
        return JOptionPane.showConfirmDialog(parent, content, title,
            JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
    }
}
