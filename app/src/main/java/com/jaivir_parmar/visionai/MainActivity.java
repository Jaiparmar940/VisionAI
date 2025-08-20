package com.jaivir_parmar.visionai;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import com.darwindeveloper.horizontalscrollmenulibrary.custom_views.HorizontalScrollMenuView;
import com.darwindeveloper.horizontalscrollmenulibrary.extras.MenuItem;

public class MainActivity extends AppCompatActivity {

    HorizontalScrollMenuView menu;
    TextView textView;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        menu = (HorizontalScrollMenuView)findViewById(R.id.menu);
        textView = (TextView)findViewById(R.id.txtText);

        initMenu();
    }

    private void initMenu() {

        menu.addItem("Dictate Colors",R.drawable.ic_color);
        menu.addItem("Dictate Text",R.drawable.ic_text);
        menu.addItem("Find Item",R.drawable.ic_search);
        menu.addItem("Save Item",R.drawable.ic_star);

        menu.setOnHSMenuClickListener(new HorizontalScrollMenuView.OnHSMenuClickListener() {
            @Override
            public void onHSMClick(MenuItem menuItem, int position) {
                Toast.makeText(MainActivity.this, ""+menuItem.getText(),Toast.LENGTH_SHORT).show();
                textView.setText(menuItem.getText());
            }
        });

    }
}