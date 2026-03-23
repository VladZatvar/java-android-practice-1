package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ReceiveMessageActivity extends AppCompatActivity {

    private static final String TAG = "States";
    private TextView messageView;
    private String receivedMessage = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_receive_message);

        messageView = findViewById(R.id.textViewMessage);

        if (savedInstanceState != null) {
            receivedMessage = savedInstanceState.getString("received_message", "");
            messageView.setText(receivedMessage);
            Log.d(TAG, "ReceiveMessageActivity: restored message = " + receivedMessage);
        } else {
            Intent intent = getIntent();
            receivedMessage = intent.getStringExtra("message");

            if (receivedMessage != null) {
                messageView.setText(receivedMessage);
            }
        }

        Log.d(TAG, "ReceiveMessageActivity: onCreate()");
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "ReceiveMessageActivity: onStart()");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Log.d(TAG, "ReceiveMessageActivity: onRestart()");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "ReceiveMessageActivity: onResume()");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "ReceiveMessageActivity: onPause()");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "ReceiveMessageActivity: onStop()");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "ReceiveMessageActivity: onDestroy()");
    }

    @Override
    public void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);

        outState.putString("received_message", receivedMessage);

        Log.d(TAG, "ReceiveMessageActivity: onSaveInstanceState()");
    }
}