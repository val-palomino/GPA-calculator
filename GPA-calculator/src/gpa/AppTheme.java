package gpa;

import java.awt.*;

public class AppTheme {


    public static final Color BG = new Color(0xF5ECD7);
    public static final Color BG2 = new Color(0xEDE0C4);
    public static final Color PANEL = new Color(0xFAF3E0);

    public static final Color DARK = new Color(0x3D2B1F);
    public static final Color BROWN = new Color(0x7A5C3E);
    public static final Color BORDER_COL = new Color(0x3D2B1F);

    public static final Color GREEN = new Color(0x6A9E5B);
    public static final Color GREEN_DARK = new Color(0x4A7A3D);
    public static final Color GREEN_LIGHT = new Color(0xD4EDBB);
    public static final Color BLUE = new Color(0x7BB8C9);
    public static final Color BLUE_LIGHT = new Color(0xD6EEF5);
    public static final Color YELLOW = new Color(0xF0C44A);
    public static final Color YELLOW_LIGHT = new Color(0xFDF3C0);
    public static final Color RED = new Color(0xC75B4E);
    public static final Color RED_LIGHT = new Color(0xF9D8D4);
    public static final Color ORANGE = new Color(0xE08C45);

    public static final Color[] DOT_COLORS = {
        new Color(0x6A9E5B), new Color(0x7BB8C9), new Color(0xE08C45),
        new Color(0xC75B4E), new Color(0xA07CC5), new Color(0xF0C44A),
        new Color(0x5BA8A0)
    };

    public static final Font PIXEL    = new Font("Monospaced", Font.BOLD, 13);
    public static final Font PIXEL_SM = new Font("Monospaced", Font.BOLD, 11);
    public static final Font PIXEL_LG = new Font("Monospaced", Font.BOLD, 20);
    public static final Font BODY     = new Font("Monospaced", Font.PLAIN, 12);

    public static Color gradeColor(double pct) {
        if (pct >= 90) return GREEN_LIGHT;
        if (pct >= 80) return BLUE_LIGHT;
        if (pct >= 70) return YELLOW_LIGHT;
        if (pct >= 60) return new Color(0xFFE0C0);
        return RED_LIGHT;
    }
}

