package ui;

import model.Cell;
import model.GameManager;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;

public class GamePanel extends JPanel {
    private static final int GRID_SIZE = 7;
    private static final String GRID_IMAGE_PATH = "./resources/7x7 grid.png";

    private GameManager gameManager;
    private Image gridImage;
    private boolean showGeneratedTrail = true;

    public GamePanel(GameManager gameManager) {
        this.gameManager = gameManager;
    
        setPreferredSize(new Dimension(700, 700));
        setFocusable(true);
        requestFocusInWindow();
        try {
            gridImage = ImageIO.read(new File(GRID_IMAGE_PATH));
        } catch (IOException e) {
            e.printStackTrace();
        }
        addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                handleKeyPress(e.getKeyCode());
                repaint();
            }
        });
    }

    @Override
    public void addNotify() {
        super.addNotify();
        requestFocusInWindow();
    }

    // EFFECTS: handles key inputs
    private void handleKeyPress(int keyCode) {
        if (showGeneratedTrail) {
            showGeneratedTrail = false;
        }
        
        handleMovement(keyCode);
    
        gameManager.checkTrailLength();
        if (gameManager.isPlayerPathCorrect()) {
            gameManager.nextLevel();
            showGeneratedTrail = true;
            ((GameFrame) SwingUtilities.getWindowAncestor(this)).updateInfoPanel();
        } else if (!gameManager.isGameActive()) {
            JOptionPane.showMessageDialog(this, "Game Over! You did not follow the trail.");
        }
    }
    
    // MODIFIES: gameManager
    // EFFECTS: Handles player movement based on key input
    private void handleMovement(int keyCode) {
        switch (keyCode) {
            case KeyEvent.VK_UP:
                gameManager.getGameBoard().getPlayerDot().moveUp(gameManager.getGameBoard());
                break;
            case KeyEvent.VK_DOWN:
                gameManager.getGameBoard().getPlayerDot().moveDown(gameManager.getGameBoard());
                break;
            case KeyEvent.VK_LEFT:
                gameManager.getGameBoard().getPlayerDot().moveLeft(gameManager.getGameBoard());
                break;
            case KeyEvent.VK_RIGHT:
                gameManager.getGameBoard().getPlayerDot().moveRight(gameManager.getGameBoard());
                break;
        }
    }
    

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (gridImage != null) {
            g.drawImage(gridImage, 0, 0, getWidth(), getHeight(), this);
        }

        if (showGeneratedTrail) {
            drawTrail(g, gameManager.getGameBoard().getGeneratedTrail(), Color.LIGHT_GRAY);
        }
        drawTrail(g, gameManager.getGameBoard().getPlayerTrail(), Color.BLUE);
        drawPlayer(g);
    }

    // EFFECTS: draws the trail onto the gameboard
    public void drawTrail(Graphics g, java.util.List<Cell> trail, Color color) {
        g.setColor(color);
        int cellWidth = getWidth() / GRID_SIZE;
        int cellHeight = getHeight() / GRID_SIZE;
    
        g.setFont(new Font("Arial", Font.BOLD, cellWidth / 2));

        for (int i = 0; i < trail.size(); i++) {
            Cell cell = trail.get(i);
            int x = cell.getColumn() * cellWidth;
            int y = cell.getRow() * cellHeight;

            g.fillRect(x, y, cellWidth, cellHeight);
            g.setColor(Color.BLACK);
            String stepNumber = String.valueOf(i + 1);

            FontMetrics fm = g.getFontMetrics();
            int textWidth = fm.stringWidth(stepNumber);
            int textHeight = fm.getAscent();
            int textX = x + (cellWidth - textWidth) / 2;
            int textY = y + (cellHeight + textHeight) / 2 - fm.getDescent();

            g.drawString(stepNumber, textX, textY);
            g.setColor(color);
        }
    }
    
    // EFFECTS: draws the player dot onto the gameboard
    private void drawPlayer(Graphics g) {
        g.setColor(gameManager.getGameBoard().getPlayerDot().getColor());
        int playerCol = gameManager.getGameBoard().getPlayerDot().getDotColumn();
        int playerRow = gameManager.getGameBoard().getPlayerDot().getDotRow();
        int cellWidth = getWidth() / GRID_SIZE;
        int cellHeight = getHeight() / GRID_SIZE;
        g.fillOval(playerCol * cellWidth, playerRow * cellHeight, cellWidth, cellHeight);
    }

    // MODIFIES: this
    // EFFECTS: updates the GameManager reference
    public void updateGameManager(GameManager newGameManager) {
        this.gameManager = newGameManager;
        showGeneratedTrail = true;
        repaint();
    }

    // MODIFIES: this
    // EFFECTS: Resets the trail visibility to ensure the generated trail is visible
    public void resetTrailVisibility() {
        showGeneratedTrail = true;
    }
}
