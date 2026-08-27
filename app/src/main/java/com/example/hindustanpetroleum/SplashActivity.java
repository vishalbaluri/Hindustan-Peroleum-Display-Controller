package com.example.hindustanpetroleum;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

@SuppressLint("CustomSplashScreen")
public class SplashActivity extends AppCompatActivity {

    private static final int NAVIGATE_DELAY_MS = 2600;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        CardView logoCard = findViewById(R.id.logoCard);
        TextView title = findViewById(R.id.splashTitle);
        TextView subtitle = findViewById(R.id.splashSubtitle);
        ProgressBar progress = findViewById(R.id.splashProgress);

        // Logo: scale up from 0 with an overshoot bounce, plus fade in
        logoCard.setScaleX(0f);
        logoCard.setScaleY(0f);
        logoCard.setAlpha(0f);

        ObjectAnimator scaleX = ObjectAnimator.ofFloat(logoCard, View.SCALE_X, 0f, 1f);
        ObjectAnimator scaleY = ObjectAnimator.ofFloat(logoCard, View.SCALE_Y, 0f, 1f);
        ObjectAnimator logoAlpha = ObjectAnimator.ofFloat(logoCard, View.ALPHA, 0f, 1f);

        AnimatorSet logoAnim = new AnimatorSet();
        logoAnim.playTogether(scaleX, scaleY, logoAlpha);
        logoAnim.setDuration(700);
        logoAnim.setInterpolator(new OvershootInterpolator(1.4f));

        // Text: fade in after the logo settles
        ObjectAnimator titleAlpha = ObjectAnimator.ofFloat(title, View.ALPHA, 0f, 1f);
        titleAlpha.setDuration(500);
        titleAlpha.setStartDelay(600);

        ObjectAnimator subtitleAlpha = ObjectAnimator.ofFloat(subtitle, View.ALPHA, 0f, 1f);
        subtitleAlpha.setDuration(500);
        subtitleAlpha.setStartDelay(750);

        ObjectAnimator progressAlpha = ObjectAnimator.ofFloat(progress, View.ALPHA, 0f, 1f);
        progressAlpha.setDuration(400);
        progressAlpha.setStartDelay(900);

        AnimatorSet fullAnim = new AnimatorSet();
        fullAnim.playTogether(logoAnim, titleAlpha, subtitleAlpha, progressAlpha);
        fullAnim.start();

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            startActivity(new Intent(SplashActivity.this, MainActivity.class));
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
            finish();
        }, NAVIGATE_DELAY_MS);
    }
}