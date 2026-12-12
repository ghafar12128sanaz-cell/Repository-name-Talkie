package com.ghafar.talkie;

import android.app.Activity;
import android.content.pm.PackageManager;
import android.Manifest;
import android.widget.Toast;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Button;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (checkSelfPermission(Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED || checkSelfPermission(Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.CAMERA, Manifest.permission.RECORD_AUDIO}, 100);
        }

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setBackgroundColor(Color.rgb(10, 15, 30));
        layout.setPadding(30, 30, 30, 30);

        TextView title = new TextView(this);
        title.setText("GHAFAR TALKIE");
        title.setTextSize(30);
        title.setTextColor(Color.CYAN);
        title.setGravity(Gravity.CENTER);

        TextView subtitle = new TextView(this);
        subtitle.setText("VIDEO CALL SYSTEM");
        subtitle.setTextSize(16);
        subtitle.setTextColor(Color.WHITE);
        subtitle.setGravity(Gravity.CENTER);

        Button call = new Button(this);
        call.setText("START VIDEO CALL");

        Button voice = new Button(this);
        voice.setText("START VOICE CALL");

        layout.addView(title);
        layout.addView(subtitle);
        layout.addView(call);
        layout.addView(voice);

        setContentView(layout);
    }
}
