package com.nct.quanlynuochoa.activity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.nct.quanlynuochoa.HeThongActivity;
import com.nct.quanlynuochoa.R;
import com.nct.quanlynuochoa.sqlite.UserDao;

public class MainActivity extends AppCompatActivity {
    private static final String PREF_LOGIN = "login_pref";
    private static final String KEY_SESSION_ACTIVE = "session_active";

    private EditText editUsername;
    private EditText editPassword;
    private SharedPreferences loginPreferences;
    private UserDao userDao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        loginPreferences = getSharedPreferences(PREF_LOGIN, MODE_PRIVATE);
        if (loginPreferences.getBoolean(KEY_SESSION_ACTIVE, false)) {
            openHeThong();
            finish();
            return;
        }

        editUsername = findViewById(R.id.editTextTaiKhoan);
        editPassword = findViewById(R.id.editTextMatKhau);
        Button btnDangNhap = findViewById(R.id.buttonDangNhap);
        Button btnDangKy = findViewById(R.id.buttonDangKy);

        userDao = new UserDao(this);

        btnDangNhap.setOnClickListener(v -> handleLogin());
        
        // Chuyển sang trang đăng ký mới
        btnDangKy.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, RegisterActivity.class);
            startActivity(intent);
        });
    }

    private void handleLogin() {
        String username = editUsername.getText().toString().trim();
        String password = editPassword.getText().toString().trim();

        if (TextUtils.isEmpty(username)) {
            editUsername.setError("Nhập tài khoản");
            return;
        }
        if (TextUtils.isEmpty(password)) {
            editPassword.setError("Nhập mật khẩu");
            return;
        }

        if (userDao.checkLogin(username, password)) {
            SharedPreferences.Editor editor = loginPreferences.edit();
            editor.putBoolean(KEY_SESSION_ACTIVE, true);
            editor.apply();

            Toast.makeText(this, "Đăng nhập thành công", Toast.LENGTH_SHORT).show();
            openHeThong();
            finish();
        } else {
            Toast.makeText(this, "Tài khoản hoặc mật khẩu không đúng", Toast.LENGTH_SHORT).show();
        }
    }

    private void openHeThong() {
        Intent intent = new Intent(this, HeThongActivity.class);
        startActivity(intent);
    }
}
