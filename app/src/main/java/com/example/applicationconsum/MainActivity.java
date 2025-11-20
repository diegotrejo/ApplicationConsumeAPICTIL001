package com.example.applicationconsum;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText txtId, txtNombres, txtEmail;
    Users users;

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

        txtId = findViewById(R.id.txtId);
        txtNombres = findViewById(R.id.txtNombres);
        txtEmail = findViewById(R.id.txtEmail);

        // --------------------------  IMPORTANTE -----------------------------------
        // la Url usada está alojada en servidor que se detiene al poco tiempo de inactividad (50 segundos en unos casos)
        // por eso hay que primeramente re-activarla, para esto copie y pegue en un navegador una de las URL's siguientes
        // debe esperar que se cargue por completo:
        //
        //   (a) https://webapplication1-cy9n.onrender.com/api/users/
        //   (b) https://jsonplaceholder.typicode.com/users/
        //
        // La url (a) tiene funcionalidad completa de CRUD, la (b) únicamente permite lectura, nada de INSERT/UPDATE/DELETE

        users = new Users("https://webapplication1-cy9n.onrender.com/api/");  // url (a)
        //users = new Users("https://jsonplaceholder.typicode.com/");           // url (b)
    }

    public void cmdCreate_onClick(View v){
        User user = new User( getNombres(), getEmail());
        users.create(user, new UserCallBack() {
            @Override
            public void onSuccess(User user) {
                txtId.setText( ""+ user.getId() );
                Toast.makeText(MainActivity.this, "Datos creados", Toast.LENGTH_LONG).show();
            }

            @Override
            public void onError(String error) {
                Toast.makeText(MainActivity.this, error, Toast.LENGTH_LONG).show();
            }
        });
    }

    public void cmdGetById_onClick(View v){
        users.getById(getId(), new UserCallBack() {
            @Override
            public void onSuccess(User user) {
                txtNombres.setText( user.getName() );
                txtEmail.setText( user.getEmail() );
            }

            @Override
            public void onError(String error) {
                Toast.makeText(MainActivity.this, error, Toast.LENGTH_LONG).show();
            }
        });
    }

    public void cmdUpdate_onClick(View v){
        User user = new User( getNombres(), getEmail());
        users.update(getId(), user, new UserCallBack() {
            @Override
            public void onSuccess(User user) {
                Toast.makeText(MainActivity.this, "Datos actualizados", Toast.LENGTH_LONG).show();
            }

            @Override
            public void onError(String error) {
                Toast.makeText(MainActivity.this, error, Toast.LENGTH_LONG).show();
            }
        });
    }

    public void cmdDelete_onClick(View v){
        users.delete(getId(), new UserVoidCallBack() {
            @Override
            public void onSuccess() {
                txtId.setText("");
                txtNombres.setText("");
                txtEmail.setText("");
            }

            @Override
            public void onError(String error) {
                Toast.makeText(MainActivity.this, error, Toast.LENGTH_LONG).show();
            }
        });
    }

    private int getId() { return  Integer.parseInt( txtId.getText().toString() );}
    private String getNombres() { return txtNombres.getText().toString(); }
    private String getEmail() { return txtEmail.getText().toString();}
}