package com.jlearn.view.screens;

/**
 * Enum of predefined desctiption and titles for dialog.
 *
 */
public enum Dialogs {

    /**
     * Help dialog.
     */
    HELP("DON'T WORRY WE CAN HELP YOU", "1) Click on the menu and select theory.\n"
            + "2) Click on practice and start exercice.\n"
            + "3) Click on statistics and see your stats.\n"
            + "4) Only one player at time.\n"
            + "ENJOY!!!",
            Dim.SMALL);
    private final String titolo;
    private final String descrizione;
    private final Dim dim;

    /**
     * Costructor of the Dialog enumeration.
     *
     * @param title
     *            the String title of the dialog
     * @param description
     *            the String description of the dialog
     */
    Dialogs(final String title, final String description, final Dim size) {
        this.titolo = title;
        this.descrizione = description;
        this.dim = size;
    }

    /**
     * Get the title Dialog.
     *
     * @return the String title.
     */
    public String getTitle() {
        return this.titolo;
    }

    /**
     * Get the description Dialog.
     *
     * @return the String description
     */
    public String getDescription() {
        return this.descrizione;
    }

    /**
     * Get the dim.
     *
     * @return the Dim
     */
    public Dim getDim() {
        return this.dim;
    }

    /**
     * Enum for text dim.
     *
     */
    public enum Dim {
        /**
         * Dims.
         */
        BIG(3), MEDIUM(2), SMALL(1);

        private int dim;

        Dim(final int size) {
            this.dim = size;
        }

        /**
         * Get the dim.
         *
         * @return the dim
         */
        public int getDim() {
            return this.dim;
        }

    }

}
