package com.example.kovenkopr28;

import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        ImageView cloudImageView = findViewById(R.id.cloud);
        Animation cloudMoveAnimation = AnimationUtils.loadAnimation(this, R.anim.cloud_move);
        cloudImageView.startAnimation(cloudMoveAnimation);



        ImageView sunImageView = findViewById(R.id.sun);
        final Animation sunRiseAnimation = AnimationUtils.loadAnimation(this, R.anim.sun_rise);
        final Animation sunSetAnimation = AnimationUtils.loadAnimation(this, R.anim.sun_set);


        sunRiseAnimation.setAnimationListener(new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) { }

            @Override
            public void onAnimationEnd(Animation animation) {
                // Восход закончился -> запускаем заход
                sunImageView.startAnimation(sunSetAnimation);
            }

            @Override
            public void onAnimationRepeat(Animation animation) { }
        });


        sunImageView.startAnimation(sunRiseAnimation);



        ImageView clockImageView = findViewById(R.id.clock);
        Animation clockTurnAnimation = AnimationUtils.loadAnimation(this, R.anim.clock_turn);
        clockImageView.startAnimation(clockTurnAnimation);

        ImageView hourImageView = findViewById(R.id.hour_hand);
        Animation hourTurnAnimation = AnimationUtils.loadAnimation(this, R.anim.hour_turn);
        hourImageView.startAnimation(hourTurnAnimation);
    }
}