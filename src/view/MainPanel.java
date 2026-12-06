package view;

import javax.swing.*;

/**
 * Represents the main panel of the graphical user interface.
 * Responsible for initializing and containing the left and
 * right panels of the application.
 */
public class MainPanel extends JPanel {
    private LPanel lPanel;
    private RPanel rPanel;

    /**
     * Initializes the main panel and its two subpanels.
     *
     * @param width the width of the main panel
     * @param height the height of the main panel
     * @param mainFrame the reference to the main application window
     */
    public MainPanel(int width, int height, MainFrame mainFrame) {
        super(null);
        this.setSize(width, height);

        lPanel = new LPanel(width / 2 +60, height, mainFrame);
        add(lPanel);

        rPanel = new RPanel(width / 2 +70, height, mainFrame);
        add(rPanel);
    }

    /**
     * Returns the left panel of the main panel.
     *
     * @return the left panel
     */
    protected LPanel getLeftPanel() {
        return lPanel;
    }

    /**
     * Returns the right panel of the main panel.
     *
     * @return the right panel
     */
    protected RPanel getRightPanel() {
        return rPanel;
    }

}
