
package com.bradiptv.plus;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(30, 30, 30, 30);
        layout.setBackgroundColor(Color.rgb(15, 15, 25));

        TextView title = new TextView(this);
        title.setText("BRAD IPTV PLUS");
        title.setTextSize(28);
        title.setTextColor(Color.WHITE);
        title.setGravity(Gravity.CENTER);
        layout.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("Entre com seus dados de acesso");
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setGravity(Gravity.CENTER);
        layout.addView(subtitle);

        EditText server = new EditText(this);
        server.setHint("Servidor ou código");
        server.setSingleLine(true);
        layout.addView(server);

        EditText username = new EditText(this);
        username.setHint("Usuário");
        username.setSingleLine(true);
        layout.addView(username);

        EditText password = new EditText(this);
        password.setHint("Senha");
        password.setSingleLine(true);
        password.setInputType(129);
        layout.addView(password);

        Button login = new Button(this);
        login.setText("ENTRAR");
        layout.addView(login);

        login.setOnClickListener(v -> {
            if (server.getText().toString().trim().isEmpty()
                    || username.getText().toString().trim().isEmpty()
                    || password.getText().toString().isEmpty()) {
                Toast.makeText(this, "Preencha todos os campos",
                        Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Dados preenchidos!",
                        Toast.LENGTH_SHORT).show();
            }
        });

        setContentView(layout);
    }
}
