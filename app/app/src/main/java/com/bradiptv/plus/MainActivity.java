
package com.bradiptv.plus;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {

    private EditText server, username, password;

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

        server = new EditText(this);
        server.setHint("Servidor ou código");
        server.setSingleLine(true);
        layout.addView(server);

        username = new EditText(this);
        username.setHint("Usuário");
        username.setSingleLine(true);
        layout.addView(username);

        password = new EditText(this);
        password.setHint("Senha");
        password.setSingleLine(true);
        password.setInputType(129);
        layout.addView(password);

        Button login = new Button(this);
        login.setText("ENTRAR");
        layout.addView(login);

        login.setOnClickListener(v -> {
            String s = server.getText().toString().trim();
            String u = username.getText().toString().trim();
            String p = password.getText().toString();

            if (s.isEmpty() || u.isEmpty() || p.isEmpty()) {
                Toast.makeText(this,
                    "Preencha todos os campos",
                    Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this,
                    "Dados preenchidos. Próxima etapa: conexão com o servidor.",
                    Toast.LENGTH_LONG).show();
            }
        });

        setContentView(layout);
    }
}
