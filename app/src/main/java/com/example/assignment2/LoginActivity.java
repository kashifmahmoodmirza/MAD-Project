package com.example.assignment2;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    // Simulated (hardcoded) credentials
    private static final String VALID_EMAIL = "kashif@test.com";
    private static final String VALID_PASSWORD = "123456";

    private EditText etEmail, etPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        Button btnLogin = findViewById(R.id.btnLogin);
        TextView tvForgot = findViewById(R.id.tvForgot);
        TextView tvRegister = findViewById(R.id.tvRegister);

        btnLogin.setOnClickListener(v -> attemptLogin());

        // Activities banne ke baad in dono ko enable karenge
        tvForgot.setOnClickListener(v -> startActivity(new Intent(this, ForgotPasswordActivity.class)));
        tvRegister.setOnClickListener(v -> startActivity(new Intent(this, RegisterActivity.class)));
    }

    private void attemptLogin() {
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString();

        if (email.isEmpty()) {
            etEmail.setError(getString(R.string.err_empty));
            return;
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError(getString(R.string.err_email));
            return;
        }
        if (password.isEmpty()) {
            etPassword.setError(getString(R.string.err_empty));
            return;
        }
        if (password.length() < 6) {
            etPassword.setError(getString(R.string.err_password_short));
            return;
        }

        if (email.equals(VALID_EMAIL) && password.equals(VALID_PASSWORD)) {

            Intent intent = new Intent(LoginActivity.this, DashboardActivity.class);
            intent.putExtra("email", email);
            startActivity(intent);
        } else {
            Toast.makeText(this, R.string.err_wrong_credentials, Toast.LENGTH_SHORT).show();
        }
    }
}