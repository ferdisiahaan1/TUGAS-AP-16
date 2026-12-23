package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterType;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.Arrays;
import java.util.List;

public final class MainWindow extends JFrame {
    private final List<Character> characters = Arrays.asList(
            new Character("Astra", CharacterType.MAGE, 18),
            new Character("Bram", CharacterType.TANK, 12),
            new Character("Cleo", CharacterType.ASSASSIN, 25),
            new Character("Damar", CharacterType.FIGHTER, 9),
            new Character("Elara", CharacterType.MARKSMAN, 21),
            new Character("Faris", CharacterType.SUPPORT, 14),
            new Character("Gita", CharacterType.MAGE, 7),
            new Character("Hana", CharacterType.TANK, 30),
            new Character("Ivo", CharacterType.FIGHTER, 16),
            new Character("Juno", CharacterType.MARKSMAN, 11)
    );

    public MainWindow() {
        super("Character Manager");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(12, 12));

        add(buildHeader(), BorderLayout.NORTH);
        add(buildCharacterList(), BorderLayout.CENTER);
        add(buildLegend(), BorderLayout.EAST);
        add(buildStatusBar(), BorderLayout.SOUTH);

        setMinimumSize(new Dimension(520, 360));
        pack();
        setLocationRelativeTo(null);
    }

    private JPanel buildHeader() {
        JPanel headerAndStats = new JPanel(new BorderLayout(0, 8));

        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEADING));
        header.setBorder(BorderFactory.createEmptyBorder(8, 8, 0, 8));
        JLabel title = new JLabel("Character Manager");
        title.setHorizontalAlignment(SwingConstants.LEADING);
        header.add(title);
        headerAndStats.add(header, BorderLayout.NORTH);

        JPanel statistics = new JPanel(new GridLayout(2, 2, 8, 4));
        statistics.setBorder(BorderFactory.createTitledBorder("Ringkasan"));
        statistics.add(new JLabel("Total karakter: " + characters.size()));
        statistics.add(new JLabel("Jumlah role: " + CharacterType.values().length));
        statistics.add(new JLabel("Level tertinggi: " + getHighestLevel()));
        statistics.add(new JLabel("Level rata-rata: " + getAverageLevel()));
        headerAndStats.add(statistics, BorderLayout.SOUTH);
        return headerAndStats;
    }

    private JScrollPane buildCharacterList() {
        JPanel cards = new JPanel(new GridLayout(0, 2, 10, 10));
        for (Character character : characters) {
            cards.add(buildCharacterCard(character));
        }

        JPanel listWrapper = new JPanel(new BorderLayout());
        listWrapper.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        listWrapper.add(cards, BorderLayout.NORTH);

        JScrollPane scroll = new JScrollPane(listWrapper);
        scroll.setPreferredSize(new Dimension(700, 420));
        scroll.setBorder(BorderFactory.createTitledBorder("Daftar karakter"));
        return scroll;
    }

    private JPanel buildCharacterCard(Character character) {
        JPanel card = new JPanel(new BorderLayout(8, 4));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEtchedBorder(),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));

        JLabel name = new JLabel(character.getName());
        JLabel details = new JLabel(
                character.getType().getDisplayName() + "  |  Level " + character.getLevel()
        );
        card.add(name, BorderLayout.NORTH);
        card.add(details, BorderLayout.CENTER);
        return card;
    }

    private JPanel buildLegend() {
        JPanel legend = new JPanel();
        legend.setLayout(new BoxLayout(legend, BoxLayout.Y_AXIS));
        legend.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder("Legenda role"),
                BorderFactory.createEmptyBorder(8, 8, 8, 8)
        ));

        for (CharacterType type : CharacterType.values()) {
            JLabel item = new JLabel(type.getDisplayName());
            item.setAlignmentX(LEFT_ALIGNMENT);
            legend.add(item);
            legend.add(Box.createVerticalStrut(8));
        }
        legend.add(Box.createVerticalGlue());
        return legend;
    }

    private JPanel buildStatusBar() {
        JPanel statusBar = new JPanel(new BorderLayout());
        statusBar.setBorder(BorderFactory.createEmptyBorder(6, 10, 6, 10));
        statusBar.add(new JLabel("Siap - " + characters.size() + " karakter dimuat"),
                BorderLayout.WEST);
        statusBar.add(new JLabel("v0.5"), BorderLayout.EAST);
        return statusBar;
    }

    private int getHighestLevel() {
        int highest = 0;
        for (Character character : characters) {
            highest = Math.max(highest, character.getLevel());
        }
        return highest;
    }

    private double getAverageLevel() {
        int total = 0;
        for (Character character : characters) {
            total += character.getLevel();
        }
        return (double) total / characters.size();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainWindow().setVisible(true));
    }
}
