package com.example.myapplication;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.LinearLayout;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SecondActivity extends AppCompatActivity {
    LinearLayout LL;
    Intent gi = getIntent();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_second);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            LL = (LinearLayout) findViewById(R.id.ll2);
            return insets;
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main, menu);
        menu.add(0, 0, 300,"FirstScreen");
        menu.add(0, 0, 250, "Yellow");
//        return super.onCreateOptionsMenu(menu);
        return true;
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        String st = item.getTitle().toString();
        if (st.equals("Black")) {
            LL.setBackgroundColor(Color.BLACK);
        } else if (st.equals("Green")) {
            LL.setBackgroundColor(Color.GREEN);
        } else if (st.equals("Yellow")) {
            LL.setBackgroundColor(Color.YELLOW);
        } else if (st.equals("White")) {
            LL.setBackgroundColor(Color.WHITE);
        } else if (st.equals("FirstScreen")) {
            finish();
        }
        return super.onOptionsItemSelected(item);
    }
}