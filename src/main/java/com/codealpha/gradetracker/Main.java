package com.codealpha.gradetracker;

import com.codealpha.gradetracker.ui.GradeTrackerGUI;
import javax.swing.SwingUtilities;

public class Main 
{
    public static void main(String[] args) 
    {
        SwingUtilities.invokeLater(() -> {
            GradeTrackerGUI gui = new GradeTrackerGUI();
            gui.setVisible(true);
        });
    }
}
