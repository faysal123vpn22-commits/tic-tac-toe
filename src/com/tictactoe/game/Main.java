package com.tictactoe.game;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

public class Main extends Activity {

    private TicTacToeView gameView;
    private TextView statusText;

    private String[] board = new String[9];
    private String currentPlayer = "X";
    private boolean gameActive = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Color.WHITE);

        statusText = new TextView(this);
        statusText.setTextSize(24f);
        statusText.setTextColor(Color.BLACK);
        statusText.setPadding(20, 20, 20, 10);
        statusText.setText("دور اللاعب X");

        gameView = new TicTacToeView(this);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.MATCH_PARENT);
        gameView.setLayoutParams(params);

        root.addView(statusText);
        root.addView(gameView);

        setContentView(root);
        resetBoard();
    }

    private void resetBoard() {
        for (int i = 0; i < 9; i++) {
            board[i] = "";
        }
        currentPlayer = "X";
        gameActive = true;
        statusText.setText("دور اللاعب X");
        gameView.invalidate();
    }

    private void cellTapped(int index) {
        if (!gameActive) return;
        if (!board[index].equals("")) return;

        board[index] = currentPlayer;
        gameView.invalidate();

        if (checkWin()) {
            statusText.setText("فاز اللاعب " + currentPlayer + "!");
            gameActive = false;
        } else if (checkDraw()) {
            statusText.setText("تعادل!");
            gameActive = false;
        } else {
            currentPlayer = currentPlayer.equals("X") ? "O" : "X";
            statusText.setText("دور اللاعب " + currentPlayer);
        }
    }

    private boolean checkWin() {
        int[][] winPatterns = {
            {0, 1, 2}, {3, 4, 5}, {6, 7, 8},
            {0, 3, 6}, {1, 4, 7}, {2, 5, 8},
            {0, 4, 8}, {2, 4, 6}
        };
        for (int[] p : winPatterns) {
            String a = board[p[0]];
            String b = board[p[1]];
            String c = board[p[2]];
            if (!a.equals("") && a.equals(b) && b.equals(c)) {
                return true;
            }
        }
        return false;
    }

    private boolean checkDraw() {
        for (String cell : board) {
            if (cell.equals("")) return false;
        }
        return true;
    }

    private class TicTacToeView extends View {
        private Paint paint = new Paint();
        private float cellSize;

        public TicTacToeView(Context context) {
            super(context);
            paint.setAntiAlias(true);
            paint.setStrokeWidth(8f);
        }

        @Override
        protected void onSizeChanged(int w, int h, int oldw, int oldh) {
            super.onSizeChanged(w, h, oldw, oldh);
            int size = Math.min(w, h);
            cellSize = size / 3f;
        }

        @Override
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);

            int w = getWidth();
            int h = getHeight();
            float offsetX = (w - cellSize * 3) / 2f;
            float offsetY = (h - cellSize * 3) / 2f;

            paint.setColor(Color.BLACK);
            paint.setStyle(Paint.Style.STROKE);

            for (int i = 1; i <= 2; i++) {
                float pos = offsetX + cellSize * i;
                canvas.drawLine(pos, offsetY, pos, offsetY + cellSize * 3, paint);
                canvas.drawLine(offsetX, pos, offsetX + cellSize * 3, pos, paint);
            }

            paint.setTextSize(cellSize * 0.6f);
            paint.setTextAlign(Paint.Align.CENTER);

            for (int i = 0; i < 9; i++) {
                int row = i / 3;
                int col = i % 3;
                float cx = offsetX + col * cellSize + cellSize / 2f;
                float cy = offsetY + row * cellSize + cellSize / 2f;

                if (board[i].equals("X")) {
                    paint.setColor(Color.BLUE);
                    canvas.drawText("X", cx, cy + cellSize * 0.2f, paint);
                } else if (board[i].equals("O")) {
                    paint.setColor(Color.RED);
                    canvas.drawText("O", cx, cy + cellSize * 0.2f, paint);
                }
            }
        }

        @Override
        public boolean onTouchEvent(MotionEvent event) {
            if (event.getAction() != MotionEvent.ACTION_DOWN) return true;

            int w = getWidth();
            int h = getHeight();
            float offsetX = (w - cellSize * 3) / 2f;
            float offsetY = (h - cellSize * 3) / 2f;

            float x = event.getX();
            float y = event.getY();

            if (x < offsetX || x > offsetX + cellSize * 3 ||
                y < offsetY || y > offsetY + cellSize * 3) {
                return true;
            }

            int col = (int) ((x - offsetX) / cellSize);
            int row = (int) ((y - offsetY) / cellSize);
            if (col < 0) col = 0;
            if (col > 2) col = 2;
            if (row < 0) row = 0;
            if (row > 2) row = 2;

            cellTapped(row * 3 + col);
            return true;
        }
    }
}