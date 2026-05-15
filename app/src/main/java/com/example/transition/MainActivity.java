package com.example.transition;

import android.graphics.drawable.TransitionDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Build;
import android.view.Window;
import android.view.WindowManager;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    ImageView imageview;
    Button button;
    Boolean turnOn = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            Window window = getWindow();
            window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
            window.setStatusBarColor(ContextCompat.getColor(this, R.color.blue_dark));
        }

        imageview = (ImageView) findViewById(R.id.imgLampu);
        button = (Button) findViewById(R.id.btnKlik);

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!turnOn) {
                    imageview.setImageResource(R.drawable.trans_on);
                    ((TransitionDrawable) imageview.getDrawable()).startTransition(5000);
                    turnOn = true;
                } else {
                    imageview.setImageResource(R.drawable.trans_off);
                    ((TransitionDrawable) imageview.getDrawable()).startTransition(5000);
                    turnOn = false;
                }
            }
        });
    }
}