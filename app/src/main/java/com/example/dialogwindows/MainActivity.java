package com.example.dialogwindows;

import static android.graphics.Color.RED;
import static android.view.View.INVISIBLE;

import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements Dialogs {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        frame1 = findViewById(R.id.MainFrame);

    }

    private ConstraintLayout frame1;


    @Override
    public void showToast(String text) {
        Toast toast = Toast.makeText(this, text, Toast.LENGTH_SHORT);
        toast.setGravity(Gravity.TOP, 0,160);
        toast.show();

    }

    public void showShortDial(View view){
        showToast("кнопка номер 1\n" +
                "нажата");

    }


    public void showLongDial(View view){
        Toast toast = Toast.makeText(this, "кнопка номер 2\n" +
                "нажата", Toast.LENGTH_LONG);
        toast.setGravity(Gravity.BOTTOM, 0,160);
        toast.show();
    }

    public void showBoolDial(View v){
        BoolDialog dialog = new BoolDialog();
        dialog.show(getSupportFragmentManager(), "Bool");

    }

    @Override
    public void changeBtnColor(){


        for (int i = 0; i < frame1.getChildCount(); i++){
            Button child = (Button) frame1.getChildAt(i);
            child.setTextColor(RED);
        }

    }

    public void showTestDialog(View v){
        TestSelectDialog dialog = new TestSelectDialog();
        dialog.show(getSupportFragmentManager(), "Test");
    }

    public void hideButtons(){

        for (int i = 0; i < frame1.getChildCount(); i++){
            Button child = (Button) frame1.getChildAt(i);
            child.setVisibility(INVISIBLE);
        }
    }


}