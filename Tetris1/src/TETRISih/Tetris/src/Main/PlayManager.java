package Main;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.ArrayList;
import java.util.Random;

import Mino.*;

public class PlayManager {
    final int WIDTH = 360;
    final int height = 600;
    public static int left_x;
    public static int right_x;
    public static int top_y;
    public static int bottom_y;

    Mino currentMino;
    final int MINO_START_X;
    final int MINO_START_Y;
    Mino nextMino;
    final int NEXT_BOX_X;
    final int NEXT_BOX_Y;
    public static ArrayList<Block> staticBlocks = new ArrayList<>();

    //others
    public static int dropInterval = 60; // mino drops in every 60 frames
    boolean gameOver; 

    // effect
    boolean effectCounterOn;
    int effectCounter;
    ArrayList<Integer> effectY = new ArrayList<>();

    // Score 
    int level = 1;
    int lines;
    int score;

    public PlayManager() {

        //main play Area frame
        left_x = (GamePanel.WIDTH - WIDTH) / 2;
        right_x = left_x + WIDTH;
        top_y = 20;
        bottom_y = top_y + height;

        MINO_START_X = left_x + (WIDTH / 2) - Block.SIZE;
        MINO_START_Y = top_y + Block.SIZE;

        NEXT_BOX_X = right_x + 40;
        NEXT_BOX_Y = bottom_y - 180; // rectangle en bas à droite

        // Set the starting Mino
        currentMino = pickMino();
        currentMino.setXY(MINO_START_X, MINO_START_Y);
        nextMino = pickMino();
        centerNextMino();
    }

    private Mino pickMino() {
        Mino mino = null;
        int i = new Random().nextInt(7);

        switch (i) {
            case 0: mino = new Mino_L1(); break;
            case 1: mino = new Mino_L2(); break;
            case 2: mino = new Mino_Square(); break;
            case 3: mino = new Mino_Bar(); break;
            case 4: mino = new Mino_T(); break;
            case 5: mino = new Mino_Z1(); break;
            case 6: mino = new Mino_Z2(); break;
        }
        return mino;
    }

    private void centerNextMino() {
        int boxCenterX = NEXT_BOX_X + 150 / 2;
        int centerX = boxCenterX -20;
        int centerY = NEXT_BOX_Y + 50; // au-dessus du mot NEXT
        nextMino.setXY(centerX, centerY);
    }

    public void update() {

        // if the mino in not active;put it into the staticBlocks
        if (!currentMino.active) {
            staticBlocks.add(currentMino.b[0]);
            staticBlocks.add(currentMino.b[1]);
            staticBlocks.add(currentMino.b[2]);
            staticBlocks.add(currentMino.b[3]);

            //check if the game is over 
            boolean isGameOver = false;
            for (int i = 0; i < 4; i++) {
                if (currentMino.b[i].y <= MINO_START_Y) {
                    isGameOver = true;
                    break;
                }
            }

            if (isGameOver) {
                gameOver = true;
                System.out.println("Game Over!"); // pour debug
              //  GamePanel.music.stop();
               // GamePanel.se.play(2, false); // 🔊 joue le son de game over
                return; // sortir pour éviter de créer un autre mino après game over
            }

            currentMino.deactivating = false;

            // replace the currentMino with the nextMino
            currentMino = nextMino;
            currentMino.setXY(MINO_START_X, MINO_START_Y);
            nextMino = pickMino();
            centerNextMino();

            // when a mino becomes inactive,check if lines(s) can be deleted
            checkDelete();
        } else {
            currentMino.update();
        }
    }


    private void checkDelete() {
        int x = left_x;
        int y = top_y;
        int blockCount = 0;
        int linesThisTurn = 0;

        while (y < bottom_y) {
            blockCount = 0;

            for (int i = 0; i < staticBlocks.size(); i++) {
                if (staticBlocks.get(i).y == y) {
                    blockCount++;
                }
            }

            if (blockCount == 12) {
                effectCounterOn = true;
                effectY.add(y);

                // Supprimer les blocs sur la ligne
                for (int i = staticBlocks.size() - 1; i >= 0; i--) {
                    if (staticBlocks.get(i).y == y) {
                        staticBlocks.remove(i); // ila 3mar lina star kaml kn7aydoh
                    }
                }

                // a line has been deleted so need to slide down blocks that are above it
                for (int i = 0; i < staticBlocks.size(); i++) {
                    //if a block is above the current y,move it down by the block size
                    if (staticBlocks.get(i).y < y) {
                        staticBlocks.get(i).y += Block.SIZE;
                    }
                }

                linesThisTurn++; // Nombre de lignes supprimées dans ce tour

                // Re-vérifier la même ligne après avoir glissé les blocs
                continue;
            }

            y += Block.SIZE;
        }

        // Mise à jour du score selon nombre de lignes supprimées en 1 tour (comme dans Tetris)
        switch (linesThisTurn) {
            case 1: score += 10 * level; break;
            case 2: score += 20 * level; break;
            case 3: score += 30 * level; break;
            case 4: score += 40 * level; break;
        }

        // 🔊 Joue le son de suppression SI au moins une ligne supprimée
        if (linesThisTurn > 0) {
            GamePanel.se.play(1, false);  // delete line
        }

        // Mise à jour du nombre total de lignes
        lines += linesThisTurn;

        // Mise à jour du niveau tous les 10 lignes
        int newLevel = (lines / 10) + 1;
        if (newLevel > level) {
            // Ajuster la vitesse
            if (dropInterval > 10) {
                dropInterval -= 10;
            } else if (dropInterval > 1) {
                dropInterval -= 1;
            }
            level = newLevel;
        }

    }

    public void draw(Graphics2D q2) {

        // Zone de jeu
        q2.setColor(Color.white);
        q2.setStroke(new BasicStroke(4f));
        q2.drawRect(left_x - 4, top_y - 4, WIDTH + 8, height + 8);

        // Zone "NEXT"
        q2.drawRect(NEXT_BOX_X , NEXT_BOX_Y, 160, 170);
        q2.setFont(new Font("Arial", Font.PLAIN, 36));
        q2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        q2.drawString("NEXT", NEXT_BOX_X + 35, NEXT_BOX_Y + 150); // hna dial next

        // Draw Score Frame
        q2.drawRect( right_x +35, top_y +50, 220, 280);
        int x3 = right_x + 45;
        int y3= top_y + 120;
        q2.drawString("LEVEL:" + level,x3 , y3); y3+=70;
        q2.drawString("LINES:" + lines,x3 , y3); y3+=70;
        q2.drawString("SCORE:" + score, x3, y3); 

        // Dessin du mino courant
        if (currentMino != null) {
            currentMino.draw(q2);
        }

        // draw the nextMino
        nextMino.draw(q2);

        // Draw static blocks
        for (Block b : staticBlocks) {
            b.draw(q2);
        }

        //draw effect
        if(effectCounterOn) {
            effectCounter++;

            q2.setColor(Color.red);
            for(int i=0;i<effectY.size();i++) {
                q2.fillRect(left_x, effectY.get(i), WIDTH, Block.SIZE);
            }

            if(effectCounter == 10) {
                effectCounterOn = false;
                effectCounter = 0;
                effectY.clear();
            }
        }

        // Texte pause
        q2.setColor(Color.yellow);
        q2.setFont(q2.getFont().deriveFont(50f));
        if(gameOver) {
            int x1 = left_x +30;
            int y1 = top_y +height/2;
            q2.drawString("GAME OVER", x1, y1);

        }
        else if (KeyHandler.pausePressed) {
            int textX = left_x + 73;
            int textY = top_y + height / 2;
            q2.drawString("PAUSED", textX, textY);
        }
        // DRAW the game title
    }
}

