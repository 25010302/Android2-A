package com.example.weak14;

import android.app.Application;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity2 extends Application {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText editText1 = findViewById(R.id.id);
        EditText editText2 = findViewById(R.id.pass);

        LinearLayout layout = findViewById(R.id.layout);
        CheckBox checkBox = findViewById(R.id.check);
        MyApplication application = (MyApplication) getApplication();
        application.setLayout(layout);
        application.setCheckBox(checkBox);

        PreferenceManager.setDefaultValues(this, R.xml.settings, false);
        SharedPreferences preferences = PreferenceManager.getDefaultSharedPreferences(this);

        String id = preferences.getString("id", "");
        String pass = preferences.getString("passWord", "");
        boolean auto = preferences.getBoolean("auto", false);
        String color = preferences.getString("color", "#FFFFFF");

        if (auto) {
            editText1.setText(id);
            editText2.setText(pass);
        } else {
            editText1.setText("");
            editText2.setText("");
        }
        try {
            layout.setBackgroundColor(Color.parseColor(color));
        } catch (Exception e) {
            layout.setBackgroundColor(Color.WHITE);
        }
        checkBox.setChecked(auto);
        checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull CompoundButton buttonView, boolean isChecked) {
                SharedPreferences.Editor editor = preferences.edit();
                editor.putBoolean("auto", isChecked);
                editor.apply();
                if (isChecked) {
                    editText1.setText(preferences.getString("id", ""));
                    editText2.setText(preferences.getString("passWord", ""));
                } else {
                    editText1.setText("");
                    editText2.setText("");
                }
            }
        });


        Button button = findViewById(R.id.login);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String id = editText1.getText().toString();
                String passWord = editText2.getText().toString();
                if (id.equals(preferences.getString("id", "")) &&
                        passWord.equals(preferences.getString("passWord", ""))) {
                    Intent intent = new Intent(getBaseContext(), LoginActivity.class);
                    intent.putExtra("id", id);
                    startActivity(intent);
                } else {
                    Toast.makeText(getBaseContext(),
                            "Id와 비밀번호를 확인해주세요.",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
