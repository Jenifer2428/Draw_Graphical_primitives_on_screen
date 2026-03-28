package com.example.ex3;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    Button b;
    ImageView im;
    Canvas c;
    Paint p;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            b=(Button)findViewById(R.id.button);
            im=(ImageView)findViewById(R.id.imageView);
            Bitmap bg = Bitmap.createBitmap(720,1280, Bitmap.Config.ARGB_8888);
            c = new Canvas(bg);
            p = new Paint();
            p.setColor(Color.GRAY);
            p.setTextSize(25);
            im.setBackgroundDrawable(new BitmapDrawable(bg));
            b.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    p.setColor(Color.GRAY);
                    c.drawRect(300, 200, 600, 400, p);
                    p.setColor(Color.BLACK);
                    c.drawCircle(380, 300, 30, p);
                    c.drawCircle(520, 300, 30, p);
                    p.setColor(Color.DKGRAY);
                    c.drawRect(280, 400, 620, 750, p);
                    p.setColor(Color.GRAY);
                    c.drawRect(180, 420, 280, 700, p);
                    c.drawRect(620, 420, 720, 700, p);
                    c.drawCircle(230, 730, 40, p);
                    c.drawCircle(670, 730, 40, p);
                    c.drawRect(350, 750, 450, 1000, p);
                    c.drawRect(500, 750, 600, 1000, p);
                    c.drawRect(440, 120, 460, 200, p);
                    c.drawCircle(450, 100, 25, p);
                }

            });
            return insets;
        });
    }
}