package com.example.lifecycleproject;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

import com.example.lifecycletracker.R;

public class LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        EditText etLogin = findViewById(R.id.etLogin);
        Button btnConnect = findViewById(R.id.btnConnect);

        btnConnect.setOnClickListener(v -> {
            String name = etLogin.getText().toString().trim();
            if (TextUtils.isEmpty(name)) {
                etLogin.setError(getString(R.string.error_empty));
            } else {
                Intent i = new Intent(LoginActivity.this, MainActivity.class);
                i.putExtra("USER", name);
                startActivity(i);
                finish();          // remove login from back-stack
            }
        });
    }
}