package com.example.weak14;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.TaskStackBuilder;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private LinearLayout layout;

    static final String FILENAME = "UserID";
    private SharedPreferences preferences;
    private SharedPreferences.Editor editor;

    private CheckBox checkBox;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        layout = findViewById(R.id.main);

        EditText editText1 = findViewById(R.id.editText1);
        EditText editText2 = findViewById(R.id.editText2);

        preferences = getSharedPreferences(FILENAME, MODE_PRIVATE);
        editor = preferences.edit();

        if (!preferences.contains("color") && !preferences.contains("id")) {
            editor.putString("id", "");
            editor.putString("password", "");
            editor.putString("color", "#FFFFFF");
            editor.putBoolean("auto", false);
            editor.apply();
        }

        if (id.isEmpty()) {
            preferenceDialog();
        }  else if (check){
            editText1.setText(id);
            editText2.setText(pass);
        } else {
            editText1.setText("");
            editText2.setText("");
        }
        String id = preferences.getString("id", "");
        String pass = preferences.getString("passWord", "");
        boolean check = preferences.getBoolean("auto", false);
        String color = preferences.getString("color", "");

        layout.setBackgroundColor(Color.parseColor(color));

        Button button = findViewById(R.id.button);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String id = editText1.getText().toString();
                String pass = editText2.getText().toString();
                if (id.isEmpty() || pass.isEmpty()) {
                    Toast.makeText(getBaseContext(),"입력하세요",
                            Toast.LENGTH_SHORT).show();
                } else {
                    if (id.equals(preferences.getString("id","")) &&
                            passWord.equals(preferences.getString("passWord", ""))) {
                        Intent intent = new Intent(getBaseContext(), LoginActivity.class);
                        intent.putExtra("id", id);
                        startActivity(intent);
                    } else {
                        Toast.makeText(getBaseContext(), "Id와 비밀번호를 확인해주세요.",
                                Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });
        checkBox = findViewById(R.id.check);
        checkBox.setChecked(check);
        checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull CompoundButton buttonView, boolean isChecked) {
                editor.putBoolean("auto",isChecked);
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
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.action_settings) {
            preferenceDialog();
            checkBox.setChecked(false);
        } else {
            colorDialog();
            item.setChecked(true);
        }
        return true;
    }

    private void preferenceDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("비밀 번호 설정");
        View view = View.inflate(this, R.layout.diloag, null);
        builder.setView(view);
        EditText editText1 = view.findViewById(R.id.id);
        EditText editText2 = view.findViewById(R.id.pass);
        builder.setPositiveButton("확인", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                String id = editText1.getText().toString();
                String passWord = editText2.getText().toString();
                if (id.isEmpty() || passWord.isEmpty()) {
                    Toast.makeText(getBaseContext(), "입력하세요",
                            Toast.LENGTH_SHORT).show();
                } else {
                    editor.putString("id",id);
                    editor.putString("passWord", passWord);
                    editor.apply();
                    Toast.makeText(getBaseContext(),
                            "프리퍼런스에 정보가 저장되었습니다.",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });
        builder.setNegativeButton("취소", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                Toast.makeText(getBaseContext(), "취소 되었습니다",
                        Toast.LENGTH_SHORT).show();
            }
        });
        builder.show();
    }
}