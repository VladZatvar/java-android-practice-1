package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class CreateMessageActivity extends AppCompatActivity {

    private static final String TAG = "States";
    private EditText messageView;
    private String currentMessage = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        messageView = findViewById(R.id.editTextMessage);

        if (savedInstanceState != null) {
            currentMessage = savedInstanceState.getString("message_text", "");
            messageView.setText(currentMessage);
            Log.d(TAG, "CreateMessageActivity: restored message = " + currentMessage);
        }

        Log.d(TAG, "CreateMessageActivity: onCreate()");
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "CreateMessageActivity: onStart()");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Log.d(TAG, "CreateMessageActivity: onRestart()");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "CreateMessageActivity: onResume()");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "CreateMessageActivity: onPause()");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "CreateMessageActivity: onStop()");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "CreateMessageActivity: onDestroy()");
    }

    @Override
    public void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);

        if (messageView != null) {
            outState.putString("message_text", messageView.getText().toString());
        }

        Log.d(TAG, "CreateMessageActivity: onSaveInstanceState()");
    }

    public void onSendMessage(View view) {
        EditText messageView = findViewById(R.id.editTextMessage);
        String messageText = messageView.getText().toString();

        Intent intent = new Intent(this, ReceiveMessageActivity.class);
        intent.putExtra("message", messageText);

        startActivity(intent);
    }
}