package org.com.codsoft.task5;

import javax.swing.SwingUtilities;

public class SMS_Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Stud_Management_Syst_GUI().setVisible(true));
    }
}
