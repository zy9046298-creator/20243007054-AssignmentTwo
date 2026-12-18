package com.example.whackamole;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Random;

public class GameLogic {
    private static final long MOLE_DISPLAY_TIME = 1000L;
    private static final long GAME_DURATION = 30000L;

    private int currentScore;
    private int timeRemaining;
    private int currentMoleIndex;
    private Handler moleHandler;
    private Runnable moleRunnable;
    private CountDownTimer gameTimer;
    private Random random;
    private ArrayList<Mole> moles;
    private TextView scoreTextView;
    private TextView timerTextView;
    private boolean isGameRunning;
    private Context context;

    public GameLogic(Context context, ArrayList<ImageView> moleViews,
                     TextView scoreText, TextView timerText) {
        this.context = context;
        scoreTextView = scoreText;
        timerTextView = timerText;
        currentMoleIndex = -1;
        moleHandler = new Handler(Looper.getMainLooper());
        random = new Random();
        moles = new ArrayList<>();

        for (int i = 0; i < moleViews.size(); i++) {
            ImageView imageView = moleViews.get(i);
            Mole mole = new Mole(i, imageView);
            moles.add(mole);
            imageView.setOnClickListener(view -> {
                if (isGameRunning && mole.isVisible()) {
                    currentScore++;
                    // Hide it immediately so a second tap cannot score again.
                    hideMole();
                    updateScoreText();
                }
            });
        }
    }

    public void startGame() {
        cleanup();
        currentScore = 0;
        timeRemaining = (int) (GAME_DURATION / 1000);
        isGameRunning = true;
        for (Mole mole : moles) {
            mole.setVisible(false);
        }
        updateScoreText();
        timerTextView.setText("Time: " + timeRemaining);
        startMoleLoop();
        startTimer();
    }

    public void startTimer() {
        if (gameTimer != null) {
            gameTimer.cancel();
        }
        gameTimer = new CountDownTimer(GAME_DURATION, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                // Round up so the last fraction of a second still shows 1.
                timeRemaining = (int) ((millisUntilFinished + 999) / 1000);
                timerTextView.setText("Time: " + timeRemaining);
            }

            @Override
            public void onFinish() {
                if (!isGameRunning) {
                    return;
                }
                isGameRunning = false;
                timeRemaining = 0;
                timerTextView.setText("Time: 0");
                stopMoleLoop();
                hideMole();

                // Back may have been pressed just before the timer expired.
                if (context instanceof Activity && ((Activity) context).isFinishing()) {
                    return;
                }
                Intent intent = new Intent(context, PlayerActivity.class);
                intent.putExtra("FINAL_SCORE", currentScore);
                context.startActivity(intent);
                if (context instanceof Activity) {
                    ((Activity) context).finish();
                }
            }
        };
        gameTimer.start();
    }

    private void startMoleLoop() {
        moleRunnable = new Runnable() {
            @Override
            public void run() {
                if (isGameRunning) {
                    hideMole();
                    int index = random.nextInt(moles.size());
                    showMole(index);
                    moleHandler.postDelayed(this, MOLE_DISPLAY_TIME);
                }
            }
        };
        moleHandler.post(moleRunnable);
    }

    private void stopMoleLoop() {
        if (moleRunnable != null) {
            moleHandler.removeCallbacks(moleRunnable);
            moleRunnable = null;
        }
    }

    private void showMole(int index) {
        currentMoleIndex = index;
        moles.get(index).setVisible(true);
    }

    private void hideMole() {
        if (currentMoleIndex >= 0 && currentMoleIndex < moles.size()) {
            moles.get(currentMoleIndex).setVisible(false);
            currentMoleIndex = -1;
        }
    }

    private void updateScoreText() {
        scoreTextView.setText("Score: " + currentScore);
    }

    public void cleanup() {
        isGameRunning = false;
        if (gameTimer != null) {
            gameTimer.cancel();
            gameTimer = null;
        }
        stopMoleLoop();
        hideMole();
    }
}
