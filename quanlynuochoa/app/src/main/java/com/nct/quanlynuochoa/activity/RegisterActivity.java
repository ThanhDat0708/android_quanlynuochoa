package com.nct.quanlynuochoa.activity;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.nct.quanlynuochoa.R;
import com.nct.quanlynuochoa.sqlite.UserDao;

public class RegisterActivity extends AppCompatActivity {

    private EditText editUsername;
    private EditText editPassword;
    private EditText editConfirmPassword;
    private UserDao userDao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        editUsername = findViewById(R.id.editTextRegTaiKhoan);
        editPassword = findViewById(R.id.editTextRegMatKhau);
        editConfirmPassword = findViewById(R.id.editTextRegXacNhanMatKhau);
        Button btnRegister = findViewById(R.id.buttonThucHienDangKy);
        Button btnBack = findViewById(R.id.buttonQuayLai);

        userDao = new UserDao(this);

        btnRegister.setOnClickListener(v -> handleRegister());
        btnBack.setOnClickListener(v -> finish());
    }

    private void handleRegister() {
        String username = editUsername.getText().toString().trim();
        String password = editPassword.getText().toString().trim();
        String confirmPassword = editConfirmPassword.getText().toString().trim();

        if (TextUtils.isEmpty(username)) {
            editUsername.setError("Nhập tài khoản");
            return;
        }
        if (TextUtils.isEmpty(password)) {
            editPassword.setError("Nhập mật khẩu");
            return;
        }
        if (password.length() < 3) {
            editPassword.setError("Mật khẩu phải ít nhất 3 ký tự");
            return;
        }
        if (!password.equals(confirmPassword)) {
            editConfirmPassword.setError("Mật khẩu xác nhận không khớp");
            return;
        }

        if (userDao.registerUser(username, password)) {
            Toast.makeText(this, "Đăng ký thành công!", Toast.LENGTH_SHORT).show();
            finish(); // Quay lại màn hình đăng nhập
        } else {
            Toast.makeText(this, "Đăng ký thất bại (Tài khoản đã tồn tại)", Toast.LENGTH_SHORT).show();
        }
    }
}
