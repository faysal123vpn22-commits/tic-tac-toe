package com.tictactoe.game;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.TextView;
import android.widget.Toast;

public class Main extends Activity {

    private String[] board = new String[9];
    private String currentPlayer = "X";
    private boolean gameActive = true;

    private GridLayout grid;
    private TextView statusText;
    private Button resetButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        grid = findViewById(R.id.grid);
        statusText = findViewById(R.id.status);
        resetButton = findViewById(R.id.reset);

        resetBoard();

        resetButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetBoard();
            }
        });
    }

    private void resetBoard() {
        for (int i = 0; i < 9; i++) {
            board[i] = "";
        }
        currentPlayer = "X";
        gameActive = true;
        statusText.setText("دور اللاعب X");

        for (int i = 0; i < grid.getChildCount(); i++) {
            View cell = grid.getChildAt(i);
            if (cell instanceof Button) {
                ((Button) cell).setText("");
                cell.setEnabled(true);
            }
        }
    }

    public void cellClicked(View view) {
        if (!gameActive) return;

        Button btn = (Button) view;
        int tag = Integer.parseInt(btn.getTag().toString());

        if (!board[tag].equals("")) return;

        board[tag] = currentPlayer;
        btn.setText(currentPlayer);

        if (checkWin()) {
            statusText.setText("فاز اللاعب " + currentPlayer + "!");
            gameActive = false;
            Toast.makeText(this, "فاز اللاعب " + currentPlayer, Toast.LENGTH_LONG).show();
            disableAllCells();
        } else if (checkDraw()) {
            statusText.setText("تعادل!");
            gameActive = false;
            Toast.makeText(this, "تعادل", Toast.LENGTH_LONG).show();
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

        for (int[] pattern : winPatterns) {
            String a = board[pattern[0]];
            String b = board[pattern[1]];
            String c = board[pattern[2]];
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

    private void disableAllCells() {
        for (int i = 0; i < grid.getChildCount(); i++) {
            grid.getChildAt(i).setEnabled(false);
        }
    }
}