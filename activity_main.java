package com.example.imagechangedemo;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
public class MainActivity extends AppCompatActivity {
    ImageView imageView;
    Button btnChange;
    boolean isImageOne = true;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        imageView = findViewById(R.id.imageView);
        btnChange = findViewById(R.id.btnChange);
        btnChange.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isImageOne) {
                    imageView.setImageResource(R.drawable.image2);
                } else {
                    imageView.setImageResource(R.drawable.image1);
                }
                isImageOne = !isImageOne;
            }
        });
    }
}