package GUI;
import Model.Entry;
import Model.History;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import javax.swing.DefaultListCellRenderer;
import javax.swing.DefaultListModel;
import javax.swing.ImageIcon;
import javax.swing.JList;
import java.awt.Color;

public class GUI extends javax.swing.JFrame implements PropertyChangeListener {
    private final History history;
    private final DefaultListModel<Entry> entryListModel;
    private boolean syncingSelectionFromModel;

    public GUI() {
        this.history = new History();
        this.entryListModel = new DefaultListModel<>();
        initComponents();
        configureUiBindings();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jSplitPane1 = new javax.swing.JSplitPane();
        leftPanel = new javax.swing.JPanel();
        listScrollPane = new javax.swing.JScrollPane();
        entriesList = new javax.swing.JList<>();
        lblCount = new javax.swing.JLabel();
        rightPanel = new javax.swing.JPanel();
        imagePanel = new javax.swing.JPanel();
        imageLabel = new javax.swing.JLabel();
        descriptionScrollPane = new javax.swing.JScrollPane();
        descriptionTextArea = new javax.swing.JTextArea();
        controlsPanel = new javax.swing.JPanel();
        newEntryButton = new javax.swing.JButton();
        currentFileLabel = new javax.swing.JLabel();
        currentFileLocationLabel = new javax.swing.JLabel();
        heartButton = new javax.swing.JButton();
        trashButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Scrapbook");
        addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentResized(java.awt.event.ComponentEvent evt) {
                formComponentResized(evt);
            }
        });

        jSplitPane1.setDividerLocation(250);

        entriesList.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        entriesList.addListSelectionListener(new javax.swing.event.ListSelectionListener() {
            public void valueChanged(javax.swing.event.ListSelectionEvent evt) {
                entriesListValueChanged(evt);
            }
        });
        listScrollPane.setViewportView(entriesList);

        lblCount.setText("jLabel1");

        javax.swing.GroupLayout leftPanelLayout = new javax.swing.GroupLayout(leftPanel);
        leftPanel.setLayout(leftPanelLayout);
        leftPanelLayout.setHorizontalGroup(
            leftPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(listScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 250, Short.MAX_VALUE)
            .addGroup(leftPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblCount, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        leftPanelLayout.setVerticalGroup(
            leftPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(leftPanelLayout.createSequentialGroup()
                .addComponent(listScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 378, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblCount, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        jSplitPane1.setLeftComponent(leftPanel);

        imageLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        imageLabel.setText("No image selected");

        javax.swing.GroupLayout imagePanelLayout = new javax.swing.GroupLayout(imagePanel);
        imagePanel.setLayout(imagePanelLayout);
        imagePanelLayout.setHorizontalGroup(
            imagePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(imageLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        imagePanelLayout.setVerticalGroup(
            imagePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(imageLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 274, Short.MAX_VALUE)
        );

        descriptionTextArea.setEditable(false);
        descriptionTextArea.setColumns(20);
        descriptionTextArea.setLineWrap(true);
        descriptionTextArea.setRows(5);
        descriptionTextArea.setWrapStyleWord(true);
        descriptionScrollPane.setViewportView(descriptionTextArea);

        javax.swing.GroupLayout rightPanelLayout = new javax.swing.GroupLayout(rightPanel);
        rightPanel.setLayout(rightPanelLayout);
        rightPanelLayout.setHorizontalGroup(
            rightPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(imagePanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(descriptionScrollPane)
        );
        rightPanelLayout.setVerticalGroup(
            rightPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(rightPanelLayout.createSequentialGroup()
                .addComponent(imagePanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(descriptionScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        jSplitPane1.setRightComponent(rightPanel);

        newEntryButton.setText("New Entry");
        newEntryButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                newEntryButtonActionPerformed(evt);
            }
        });

        currentFileLabel.setText("Current file:");

        currentFileLocationLabel.setText("(none)");

        heartButton.setFont(new java.awt.Font("Segoe UI Symbol", 1, 24)); // NOI18N
        heartButton.setText("♥");

        trashButton.setFont(new java.awt.Font("Segoe UI Symbol", 1, 24)); // NOI18N
        trashButton.setText("🗑");

        javax.swing.GroupLayout controlsPanelLayout = new javax.swing.GroupLayout(controlsPanel);
        controlsPanel.setLayout(controlsPanelLayout);
        controlsPanelLayout.setHorizontalGroup(
            controlsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(controlsPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(newEntryButton)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(currentFileLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(currentFileLocationLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 482, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(heartButton, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(trashButton, javax.swing.GroupLayout.DEFAULT_SIZE, 61, Short.MAX_VALUE)
                .addContainerGap())
        );
        controlsPanelLayout.setVerticalGroup(
            controlsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(controlsPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(controlsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(currentFileLabel)
                    .addComponent(currentFileLocationLabel))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addComponent(trashButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(heartButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(newEntryButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jSplitPane1)
            .addComponent(controlsPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jSplitPane1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(controlsPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void entriesListValueChanged(javax.swing.event.ListSelectionEvent evt) {//GEN-FIRST:event_entriesListValueChanged
        if (!evt.getValueIsAdjusting()) {
            if (syncingSelectionFromModel) {
                return;
            }
            history.setCurrentlyShowingIndex(entriesList.getSelectedIndex());
        }
    }//GEN-LAST:event_entriesListValueChanged

    private void newEntryButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_newEntryButtonActionPerformed
        NewEntry newEntryDialog = new NewEntry(this, true);
        newEntryDialog.setVisible(true);

        Entry newEntry = newEntryDialog.getCreatedEntry();
        if (newEntry != null) {
            history.addEntry(newEntry);
        }
    }//GEN-LAST:event_newEntryButtonActionPerformed

    private void formComponentResized(java.awt.event.ComponentEvent evt) {//GEN-FIRST:event_formComponentResized
        renderEntry(history.getCurrentlyShowing());
    }//GEN-LAST:event_formComponentResized

    private void configureUiBindings() {
    entriesList.setModel(entryListModel);
    history.addPropertyChangeListener(this);

    entriesList.setCellRenderer(new DefaultListCellRenderer() {
        @Override
        public java.awt.Component getListCellRendererComponent(
                JList<?> list,
                Object value,
                int index,
                boolean isSelected,
                boolean cellHasFocus) {

            super.getListCellRendererComponent(
                    list, value, index, isSelected, cellHasFocus);

            if (value instanceof Entry entry) {
                setText(entry.getDisplayLabel(40));
            }

            return this;
        }
    });

    lblCount.setText("Entries: 0");

    heartButton.setForeground(Color.BLACK);

    heartButton.addActionListener(e -> {
        Entry selected = history.getCurrentlyShowing();

        if (selected != null) {
            selected.setLiked(!selected.isLiked());

            if (selected.isLiked()) {
                heartButton.setForeground(Color.RED);
            } else {
                heartButton.setForeground(Color.BLACK);
            }
        }
    });
}


    @Override
    public void propertyChange(PropertyChangeEvent evt) {
        if (History.PROPERTY_ENTRY_ADDED.equals(evt.getPropertyName())) {
    entryListModel.addElement((Entry) evt.getNewValue());
    lblCount.setText("Entries: " + entryListModel.getSize());
    return;
}

        if (History.PROPERTY_CURRENTLY_SHOWING.equals(evt.getPropertyName())) {
            Entry selected = (Entry) evt.getNewValue();
            if (selected==null ) entriesList.clearSelection();
            else entriesList.setSelectedValue(selected, true);
            renderEntry(selected);
        }
    }



    private void renderEntry(Entry selected) {
        if (selected == null) {
    descriptionTextArea.setText("");
    imageLabel.setIcon(null);
    imageLabel.setText("No image selected");
    currentFileLocationLabel.setText("(none)");
    heartButton.setForeground(Color.BLACK);
    return;
}

        descriptionTextArea.setText(selected.getDescription());
        currentFileLocationLabel.setText(
    selected.getFileLocation()
    + " (" + selected.getFileSizeBytes() + " bytes)"
);

        if (selected.isLiked()) {
    heartButton.setForeground(Color.RED);
} else {
    heartButton.setForeground(Color.BLACK);
}


        int maxW = Math.max(200, imagePanel.getWidth() - 8);
        int maxH = Math.max(120, imagePanel.getHeight() - 8);
        ImageIcon icon = selected.loadScaledImageIcon(maxW, maxH);

        if (icon == null) {
            imageLabel.setIcon(null);
            imageLabel.setText("Unable to load image from location");
        } else {
            imageLabel.setText("");
            imageLabel.setIcon(icon);
        }
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new GUI().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel controlsPanel;
    private javax.swing.JLabel currentFileLabel;
    private javax.swing.JLabel currentFileLocationLabel;
    private javax.swing.JScrollPane descriptionScrollPane;
    private javax.swing.JTextArea descriptionTextArea;
    private javax.swing.JList<Entry> entriesList;
    private javax.swing.JButton heartButton;
    private javax.swing.JLabel imageLabel;
    private javax.swing.JPanel imagePanel;
    private javax.swing.JSplitPane jSplitPane1;
    private javax.swing.JLabel lblCount;
    private javax.swing.JPanel leftPanel;
    private javax.swing.JScrollPane listScrollPane;
    private javax.swing.JButton newEntryButton;
    private javax.swing.JPanel rightPanel;
    private javax.swing.JButton trashButton;
    // End of variables declaration//GEN-END:variables
}
