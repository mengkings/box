package com.github.tvbox.osc.ui.activity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.DecelerateInterpolator;

import androidx.appcompat.app.AppCompatActivity;

import com.github.tvbox.osc.R;

/**
 * my影视 启动页：品牌字淡入 + 轻微缩放，约 1.4 秒进主页，任意键可跳过。
 */
public class SplashActivity extends AppCompatActivity {

    private static final long SPLASH_MS = 1400;

    private final Handler handler = new Handler(Looper.getMainLooper());
    private boolean jumped = false;

    private final Runnable goHome = new Runnable() {
        @Override
        public void run() {
            jump();
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        View brand = findViewById(R.id.splashBrand);
        View subtitle = findViewById(R.id.splashSubtitle);
        View line = findViewById(R.id.splashLine);

        brand.setAlpha(0f);
        brand.setScaleX(0.92f);
        brand.setScaleY(0.92f);
        brand.animate()
                .alpha(1f)
                .scaleX(1f)
                .scaleY(1f)
                .setDuration(700)
                .setInterpolator(new DecelerateInterpolator())
                .start();

        subtitle.setAlpha(0f);
        subtitle.setTranslationY(24f);
        subtitle.animate()
                .alpha(1f)
                .translationY(0f)
                .setStartDelay(280)
                .setDuration(550)
                .setInterpolator(new DecelerateInterpolator())
                .start();

        line.setAlpha(0f);
        line.setScaleX(0f);
        line.animate()
                .alpha(1f)
                .scaleX(1f)
                .setStartDelay(420)
                .setDuration(550)
                .setInterpolator(new DecelerateInterpolator())
                .start();

        findViewById(R.id.splashRoot).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                jump();
            }
        });

        handler.postDelayed(goHome, SPLASH_MS);
    }

    private void jump() {
        if (jumped || isFinishing()) return;
        jumped = true;
        handler.removeCallbacks(goHome);
        startActivity(new Intent(this, HomeActivity.class));
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
        finish();
    }

    @Override
    public boolean dispatchKeyEvent(KeyEvent event) {
        if (event.getAction() == KeyEvent.ACTION_DOWN) {
            jump();
            return true;
        }
        return super.dispatchKeyEvent(event);
    }

    @Override
    protected void onDestroy() {
        handler.removeCallbacks(goHome);
        super.onDestroy();
    }
}
