package com.renotlacuache.radarschool;

import com.formdev.flatlaf.intellijthemes.FlatMaterialDesignDarkIJTheme;

/**
 *
 * @author Axel
 */
public class RadarSchool {

    public static void main(String[] args) {
        //FlatMaterialDesignDarkIJTheme.setup();
        java.awt.EventQueue.invokeLater(() -> {
            new Login().setVisible(true);
            FlatMaterialDesignDarkIJTheme.setup();
            // new Dashboard().setVisible(true);
        });
    }
}
