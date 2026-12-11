package com.dlosinc.controller;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.widget.*;

public class MainActivity extends Activity {

    TextView status;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(30, 40, 30, 30);
        layout.setBackgroundColor(Color.BLACK);

        TextView title = new TextView(this);
        title.setText("DLOSINC");
        title.setTextSize(36);
        title.setTextColor(Color.GREEN);
        layout.addView(title);

        TextView slogan = new TextView(this);
        slogan.setText("BUILT DIFFERENT. GET IT DONE.");
        slogan.setTextColor(Color.GREEN);
        layout.addView(slogan);

        status = new TextView(this);
        status.setText("Status: Disconnected");
        status.setTextColor(Color.WHITE);
        layout.addView(status);

        addButton(layout, "CONNECT BLUETOOTH");
        addButton(layout, "FIND MY KEYS");
        addButton(layout, "SIGNAL STRENGTH");
        addButton(layout, "VOICE CONTROL");
        addButton(layout, "SMARTWATCH");

        setContentView(layout);
    }

    private void addButton(LinearLayout layout,
                           String name) {
        Button button = new Button(this);
        button.setText(name);
        button.setTextColor(Color.GREEN);
        button.setBackgroundColor(Color.DKGRAY);

        button.setOnClickListener(v ->
            status.setText(name + ": Not connected")
        );

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(-1, -2);
        params.setMargins(0, 15, 0, 0);

        layout.addView(button, params);
    }
}
