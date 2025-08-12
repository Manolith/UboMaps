package com.example.ubomaps;

import androidx.appcompat.app.AppCompatActivity;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {
    Dialog myDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        myDialog = new Dialog(this);
        /*BottomNavigationView.OnNavigationItemSelectedListener { item ->
                when(item.itemId) {
            R.id.menu_1 -> {
                // Respond to navigation item 1 click
                true
            }
            R.id.menu_2 -> {
                // Respond to navigation item 2 click
                true
            }
        else -> false
        }
        }*/
    }
    public void ShowPopupSimbologia(View v){
        TextView txtclose;
        myDialog.setContentView(R.layout.simbologiaspopup);
        txtclose = myDialog.findViewById(R.id.txtclose);
        txtclose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                myDialog.dismiss();
            }
        });
        myDialog.show();
    }
    public void ShowPopupManual(View v){
        TextView txtclose;
        myDialog.setContentView(R.layout.manualpopup);
        txtclose = myDialog.findViewById(R.id.txtclose);
        txtclose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                myDialog.dismiss();
            }
        });
        myDialog.show();
    }
}