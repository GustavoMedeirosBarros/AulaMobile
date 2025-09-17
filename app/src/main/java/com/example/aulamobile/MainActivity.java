package com.example.aulamobile;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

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
        TextView textViewMensagem = findViewById(R.id.textViewMensagem);
        textViewMensagem.setText("Novo texto exibido!");

        EditText editText = findViewById(R.id.editTextNome);
        editText.setHint("Digite seu nome");
        Toast.makeText(this, "Seu nome é:" + editText.getText(), Toast.LENGTH_SHORT).show();

        Button buttonEnviar = findViewById(R.id.buttonEnviar);
        buttonEnviar.setOnClickListener(v->{
            Toast.makeText(getApplicationContext(), "Botão pressionado!", Toast.LENGTH_SHORT).show();
        });

        CheckBox checkBox = findViewById(R.id.checkBox);
        checkBox.setOnCheckedChangeListener(((buttonView, isChecked) -> {
            if(isChecked){
                Toast.makeText(getApplicationContext(), "Opção Selecionada!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(getApplicationContext(), "Opção desmarcada!", Toast.LENGTH_SHORT).show();
            }
        }));
    }

    public void carregarActivityNova(View view){
        Intent intent = new Intent(MainActivity.this, NovaActivity.class);
        startActivity(intent);
    }
}