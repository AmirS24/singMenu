package com.vacral.myapplication;

import android.os.Bundle;
import androidx.activity.EdgeToEdge;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.graphics.drawable.Drawable;
import android.widget.TextView;

import androidx.core.content.ContextCompat;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.snackbar.Snackbar;

public class MainActivity extends AppCompatActivity {
    private EditText email;
    private EditText password;
    private Button button_sing;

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
        email = findViewById(R.id.email);
        password = findViewById(R.id.password);
        button_sing = findViewById(R.id.button_sing);
        button_sing.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                authenticateUser();
            }
        });
        setButtonState(false);
        TextWatcher textWatcher = new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                checkInputsAndToggleButton();
            }
        };
        email.addTextChangedListener(textWatcher);
        password.addTextChangedListener(textWatcher);



    }
    private void checkInputsAndToggleButton(){
        boolean loginIsNotEmpty = !email.getText().toString().trim().isEmpty();
        boolean passwordIsNotEmpty =!password.getText().toString().trim().isEmpty();
        boolean enableButton = loginIsNotEmpty && passwordIsNotEmpty;
        setButtonState(enableButton);
    }
    private void setButtonState(boolean isEnabled){
        button_sing.setEnabled(isEnabled);
        int backgroundResurse;
        if(isEnabled){
            backgroundResurse= R.drawable.orange_button_bg;
        }else {
            backgroundResurse= R.drawable.gray_button_bg;
        }
        Drawable backgroundDrawble = ContextCompat.getDrawable(this,backgroundResurse);
        button_sing.setBackground(backgroundDrawble);
    }
    private void authenticateUser(){
        String login = email.getText().toString().trim();
        String passwordAd = password.getText().toString().trim();
        final String CORRET_LOGIN = "admin";
        final String CORRET_PASSWORD = "admin";
        if(login.equals(CORRET_LOGIN) && passwordAd.equals(CORRET_PASSWORD)){
            showSnackBar("Вы успешно зарегестрировались", true);
            showWelcomeScreen();
        }else{
            showSnackBar("Неверный пороль и логин", false);

        }
    }
    private void showSnackBar(String massege, boolean isSuccefle){
View parentLayot = findViewById(R.id.main);
        Snackbar snackbar = Snackbar.make(parentLayot, massege, Snackbar.LENGTH_LONG);
        if(isSuccefle){

        }
        snackbar.show();
    }
    private void showWelcomeScreen(){
        TextView singTex = findViewById(R.id.tv_title);
        if(singTex != null){
            singTex.setVisibility(View.GONE);
            email.setVisibility(View.GONE);
            password.setVisibility(View.GONE);
            TextView textView = findViewById(R.id.welcome_massege);
            if(textView != null){
                textView.setText("Добро пожаловать");
                textView.setVisibility(View.VISIBLE);
            }
        }
    }

}