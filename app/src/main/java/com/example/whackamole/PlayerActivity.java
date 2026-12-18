package com.example.whackamole;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.content.res.AppCompatResources;

public class PlayerActivity extends AppCompatActivity {
    private TextView tv_playerscore;
    private EditText et_playername;
    private RadioGroup rg_avatar;
    private int finalScore;
    private Leaderboard leaderboardInstance;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);

        tv_playerscore = findViewById(R.id.tv_playerscore);
        et_playername = findViewById(R.id.et_playername);
        rg_avatar = findViewById(R.id.rg_avatar);

        finalScore = getIntent().getIntExtra("FINAL_SCORE", 0);
        tv_playerscore.setText("Score: " + finalScore);
        leaderboardInstance = Leaderboard.getInstance();
    }

    public void onclickSubmit(View view) {
        if (isFinishing()) {
            return;
        }

        String playerName = et_playername.getText().toString().trim();
        if (playerName.isEmpty()) {
            playerName = "Player";
        }

        // Grey also covers the case where no colour was selected.
        int selectedId = rg_avatar.getCheckedRadioButtonId();
        int avatarId = R.drawable.img_grey_mole;
        if (selectedId == R.id.rb_blue) {
            avatarId = R.drawable.img_blue_mole;
        } else if (selectedId == R.id.rb_orange) {
            avatarId = R.drawable.img_orange_mole;
        } else if (selectedId == R.id.rb_green) {
            avatarId = R.drawable.img_green_mole;
        } else if (selectedId == R.id.rb_purple) {
            avatarId = R.drawable.img_purple_mole;
        } else if (selectedId == R.id.rb_pink) {
            avatarId = R.drawable.img_pink_mole;
        }

        Drawable avatarDrawable = AppCompatResources.getDrawable(this, avatarId);
        Player newPlayer = new Player(playerName, avatarDrawable, finalScore);
        leaderboardInstance.updateLeaderboard(newPlayer);

        startActivity(new Intent(this, LeaderboardActivity.class));
        finish();
    }
}
