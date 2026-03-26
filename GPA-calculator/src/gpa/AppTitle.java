package gpa;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

// The green top bar showing the app title, overall GPA, and total credits
public class AppTitle extends JPanel {

    private JLabel gpaValueLabel;
    private JLabel gpaStandingLabel;
    private JLabel totalCreditsLabel;

    public AppTitle() {
        setLayout(new BorderLayout());
        setBackground(AppTheme.GREEN_DARK);
        setBorder(new MatteBorder(0, 0, 4, 0, AppTheme.BORDER_COL));

        add(buildTitleLabel(), BorderLayout.WEST);
        add(buildStatsBox(), BorderLayout.EAST);
    }

    private JLabel buildTitleLabel() {
        JLabel title = new JLabel("  * GPA Logbook *");
        title.setFont(AppTheme.PIXEL_LG);
        title.setForeground(AppTheme.YELLOW);
        title.setBorder(new EmptyBorder(14, 16, 14, 0));
        return title;
    }

    private JPanel buildStatsBox() {
        JPanel box = new JPanel(new FlowLayout(FlowLayout.RIGHT, 16, 10));
        box.setOpaque(false);
        box.add(buildGPACard());
        box.add(buildCreditsCard());
        return box;
    }

    private JPanel buildGPACard() {
        JPanel card = new JPanel(new FlowLayout(FlowLayout.CENTER, 6, 4));
        card.setBackground(AppTheme.GREEN);
        card.setBorder(new CompoundBorder(
            new LineBorder(AppTheme.BORDER_COL, 2),
            new EmptyBorder(2, 8, 2, 8)));

        JLabel lbl = new JLabel("GPA:");
        lbl.setFont(AppTheme.PIXEL_SM);
        lbl.setForeground(AppTheme.YELLOW_LIGHT);

        gpaValueLabel = new JLabel("--");
        gpaValueLabel.setFont(AppTheme.PIXEL);
        gpaValueLabel.setForeground(Color.WHITE);

        gpaStandingLabel = new JLabel("add some courses!");
        gpaStandingLabel.setFont(AppTheme.PIXEL_SM);
        gpaStandingLabel.setForeground(AppTheme.YELLOW_LIGHT);

        card.add(lbl);
        card.add(gpaValueLabel);
        card.add(Box.createHorizontalStrut(8));
        card.add(gpaStandingLabel);
        return card;
    }

    private JPanel buildCreditsCard() {
        JPanel card = new JPanel(new FlowLayout(FlowLayout.CENTER, 6, 4));
        card.setBackground(AppTheme.BROWN);
        card.setBorder(new CompoundBorder(
            new LineBorder(AppTheme.BORDER_COL, 2),
            new EmptyBorder(2, 8, 2, 8)));

        JLabel lbl = new JLabel("Credits:");
        lbl.setFont(AppTheme.PIXEL_SM);
        lbl.setForeground(AppTheme.BG2);

        totalCreditsLabel = new JLabel("0");
        totalCreditsLabel.setFont(AppTheme.PIXEL);
        totalCreditsLabel.setForeground(AppTheme.YELLOW);

        card.add(lbl);
        card.add(totalCreditsLabel);
        return card;
    }

    public void update(double gpa, int totalCredits, boolean hasGrades, boolean hasCourses) {
        totalCreditsLabel.setText(String.valueOf(totalCredits));
        if (!hasGrades) {
            gpaValueLabel.setText("--");
            gpaStandingLabel.setText(hasCourses ? "enter grades!" : "add courses!");
        } else {
            gpaValueLabel.setText(String.format("%.2f", gpa));
            gpaStandingLabel.setText(GPAtools.gpaStanding(gpa));
        }
    }
}
