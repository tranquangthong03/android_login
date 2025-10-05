package com.example.login;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText edtUsername_2141;
    private EditText edtPassword_2141;
    private Button btnLogin_2141;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtUsername_2141 = findViewById(R.id.edtUsername_2141);
        edtPassword_2141 = findViewById(R.id.edtPassword_2141);
        btnLogin_2141 = findViewById(R.id.btnLogin_2141);

        btnLogin_2141.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username_2141 = edtUsername_2141.getText().toString().trim();
                String password_2141 = edtPassword_2141.getText().toString().trim();

                if (username_2141.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Vui lòng nhập tên đăng nhập", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (password_2141.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Vui lòng nhập mật khẩu", Toast.LENGTH_SHORT).show();
                    return;
                }

                Intent intent_2141 = new Intent(MainActivity.this, ProfileActivity.class);
                startActivity(intent_2141);
            }
        });
    }
}