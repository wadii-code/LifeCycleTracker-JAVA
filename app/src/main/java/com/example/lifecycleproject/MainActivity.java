package com.example.lifecycleproject;

import android.app.AlertDialog;
import android.os.Bundle;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.lifecycletracker.R;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "LIFECYCLE";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        String user = getIntent().getStringExtra("USER");
        TextView tv = findViewById(R.id.tvWelcome);
        // use resource with placeholder to remove lint warning
        tv.setText(getString(R.string.welcome_message, user));

        ListView lv = findViewById(R.id.lvData);
        String[] items = getResources().getStringArray(R.array.task_names);
        lv.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, items));
    }

    /* ---------- mandatory life-cycle actions ---------- */
    @Override
    protected void onStart() {
        super.onStart();
        Toast.makeText(this, R.string.app_visible, Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        Toast.makeText(this, R.string.app_ready, Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onPause() {
        super.onPause();
        Toast.makeText(this, R.string.app_pause, Toast.LENGTH_SHORT).show();
        Log.d(TAG, "onPause – mise en pause");
    }

    @Override
    protected void onStop() {
        super.onStop();
        new AlertDialog.Builder(this)
                .setTitle(R.string.dialog_bg_title)
                .setMessage(R.string.dialog_bg_msg)
                .setPositiveButton(android.R.string.ok, null)
                .show();
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        new AlertDialog.Builder(this)
                .setTitle(R.string.dialog_resume_title)
                .setMessage(R.string.dialog_resume_msg)
                .setPositiveButton(R.string.yes, null)
                .setNegativeButton(R.string.no, (d, i) -> finish())
                .show();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy – fermeture définitive");
    }
}