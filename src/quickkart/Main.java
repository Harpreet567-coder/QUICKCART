package quickkart;

import quickkart.ui.DashboardFrame;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(new Runnable() {

            @Override
            public void run() {

                new DashboardFrame().setVisible(true);
            }
        });
    }
}