package com.dictionary.pl;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.Font;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.UIManager;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;

import com.dictionary.bll.Facade;
import com.dictionary.bll.IFacade;
import com.dictionary.dal.PatternDTO;

public class DictionaryGUI extends JFrame {
    private final IFacade facade;
    private JTextField txtBaseForm, txtDescription;
    private JTable table;
    private DefaultTableModel model;

    public DictionaryGUI() {
        facade = new Facade();

        // Basic frame setup
        setTitle("Arabic-Urdu Dictionary - Pattern CRUD");
        setSize(900, 650);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(245, 245, 245)); // Light gray background

        // Set global font
        Font timesNewRoman = new Font("Times New Roman", Font.PLAIN, 16);
        UIManager.put("Label.font", timesNewRoman);
        UIManager.put("TextField.font", timesNewRoman);
        UIManager.put("Button.font", new Font("Times New Roman", Font.BOLD, 14));
        UIManager.put("Table.font", timesNewRoman);
        UIManager.put("TableHeader.font", new Font("Times New Roman", Font.BOLD, 16));

        // 🔹 Top Panel
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        topPanel.setBackground(new Color(230, 240, 255)); // Light blue background
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel baseLabel = new JLabel("Base Form:");
        baseLabel.setForeground(new Color(40, 40, 40));
        topPanel.add(baseLabel);

        txtBaseForm = new JTextField(15);
        txtBaseForm.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(150, 150, 150)),
            BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        topPanel.add(txtBaseForm);

        JLabel descLabel = new JLabel("Description:");
        descLabel.setForeground(new Color(40, 40, 40));
        topPanel.add(descLabel);

        txtDescription = new JTextField(15);
        txtDescription.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(150, 150, 150)),
            BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        topPanel.add(txtDescription);

        // 🔹 Styled Buttons
        JButton addBtn = createStyledButton("Add", new Color(46, 204, 113));
        JButton searchBtn = createStyledButton("Search", new Color(52, 152, 219));
        JButton updateBtn = createStyledButton("Update", new Color(241, 196, 15));
        JButton deleteBtn = createStyledButton("Delete", new Color(231, 76, 60));
        JButton loadBtn = createStyledButton("Load All", new Color(149, 165, 166));

        topPanel.add(addBtn);
        topPanel.add(searchBtn);
        topPanel.add(updateBtn);
        topPanel.add(deleteBtn);
        topPanel.add(loadBtn);

        add(topPanel, BorderLayout.NORTH);

        // 🔹 Table
        model = new DefaultTableModel(new Object[]{"ID", "Base Form", "Description", "Word Count"}, 0);
        table = new JTable(model) {
            @Override
            public Component prepareRenderer(TableCellRenderer renderer, int row, int column) {
                Component c = super.prepareRenderer(renderer, row, column);
                // Alternating row colors
                if (!isRowSelected(row)) {
                    c.setBackground(row % 2 == 0 ? new Color(240, 244, 255) : Color.WHITE);
                } else {
                    c.setBackground(new Color(200, 220, 255));
                }
                return c;
            }
        };
        table.setRowHeight(30);
        table.getTableHeader().setBackground(new Color(100, 150, 255));
        table.getTableHeader().setForeground(Color.WHITE);
        table.setGridColor(new Color(200, 200, 200));

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(scrollPane, BorderLayout.CENTER);

        // 🔹 Button Actions
        addBtn.addActionListener(e -> addPattern());
        searchBtn.addActionListener(e -> searchPattern());
        updateBtn.addActionListener(e -> updatePattern());
        deleteBtn.addActionListener(e -> deletePattern());
        loadBtn.addActionListener(e -> loadAllPatterns());

        loadAllPatterns();
    }

    private JButton createStyledButton(String text, Color baseColor) {
        JButton button = new JButton(text);
        button.setBackground(baseColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        button.setOpaque(true);

        // Hover effect
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(baseColor.brighter());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(baseColor);
            }
        });

        return button;
    }

    private void addPattern() {
        String base = txtBaseForm.getText().trim();
        String desc = txtDescription.getText().trim();

        if (base.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter Base Form!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        PatternDTO dto = new PatternDTO();
        dto.setBaseForm(base);
        dto.setDescription(desc);

        if (facade.addPattern(dto)) {
            JOptionPane.showMessageDialog(this, "✅ Pattern Added Successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            loadAllPatterns();
        } else {
            JOptionPane.showMessageDialog(this, "❌ Failed to add pattern!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void searchPattern() {
        String base = txtBaseForm.getText().trim();
        if (base.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter Base Form to search!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        PatternDTO dto = facade.getPatternByBaseForm(base);
        model.setRowCount(0);

        if (dto != null) {
            model.addRow(new Object[]{dto.getId(), dto.getBaseForm(), dto.getDescription(), dto.getWordCount()});
        } else {
            JOptionPane.showMessageDialog(this, "No record found for: " + base, "Info", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void updatePattern() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Select a row to update!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int id = (int) model.getValueAt(selectedRow, 0);
        String base = txtBaseForm.getText().trim();
        String desc = txtDescription.getText().trim();

        PatternDTO dto = new PatternDTO();
        dto.setId(id);
        dto.setBaseForm(base);
        dto.setDescription(desc);
        dto.setWordCount(0);

        if (facade.updatePattern(dto)) {
            JOptionPane.showMessageDialog(this, "✅ Pattern Updated Successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            loadAllPatterns();
        } else {
            JOptionPane.showMessageDialog(this, "❌ Failed to update pattern!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deletePattern() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Select a row to delete!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String base = (String) model.getValueAt(selectedRow, 1);
        if (facade.deletePattern(base)) {
            JOptionPane.showMessageDialog(this, "🗑️ Pattern Deleted Successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            loadAllPatterns();
        } else {
            JOptionPane.showMessageDialog(this, "❌ Failed to delete pattern!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadAllPatterns() {
        List<PatternDTO> list = facade.getAllPatterns();
        model.setRowCount(0);

        for (PatternDTO p : list) {
            model.addRow(new Object[]{p.getId(), p.getBaseForm(), p.getDescription(), p.getWordCount()});
        }
    }

}