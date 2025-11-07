package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class LoginActivity extends AppCompatActivity {
    EditText email;
    EditText password;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Button btnForgotPass = findViewById(R.id.btn_forgot);
        email = findViewById(R.id.email);
        password = findViewById(R.id.password);


        btnForgotPass.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Log.e("Forgot Button", "Forgot button worked ");
             /*1.create an activity
             2.create design for the activity
             3.tyo activity ma switch hune code yo button click garda lekhna paryo
             4.switch garda data pani pathaune

             */
                Intent intent = new Intent(LoginActivity.this, ForgetPassActivity.class);
                intent.putExtra("data", "hello");
                intent.putExtra("roll", 10);
                intent.putExtra("isLoggedIn", true);

                startActivity(intent);
            }
        });

    }

    public void onLoginClick(View view) {
        String emails = email.getText().toString();
        String passwords = password.getText().toString();
        Log.e("Email tag",emails);
        Log.e("Password tag",passwords);
        if(email.getText().toString().isEmpty()){
            email.setError("This field is required");
        }
        if(password.getText().toString().isEmpty()){
            password.setError("This field is required");
        }

        if(!emails.isEmpty() && !passwords.isEmpty()) {
            Toast.makeText(this,
                    "hello i m toast",
                    Toast.LENGTH_LONG).show();
            Intent intent = new Intent(LoginActivity.this, DashBoardActivity.class);
            startActivity(intent);
        } else{
            Toast.makeText(LoginActivity.this,"Email and password required",Toast.LENGTH_LONG).show();
        }

    }
}