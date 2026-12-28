package com.example.projectmad;

import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class AiSafetyAssistantActivity extends AppCompatActivity {

    private static final String GEMINI_API_KEY = "API_KEY_HERE";
    private static final String GEMINI_URL =
            "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent?key=" + GEMINI_API_KEY;

    private LinearLayout chatContainer;
    private ScrollView chatScrollView;
    private EditText etMessage;

    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final Handler mainHandler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ai_safety_assistant);

        chatContainer = findViewById(R.id.chatContainer);
        chatScrollView = findViewById(R.id.chatScrollView);
        etMessage = findViewById(R.id.etMessage);
        Button btnSend = findViewById(R.id.btnSend);

        Button btnQuickBanjir = findViewById(R.id.btnQuickBanjir);
        Button btnQuickJerebu = findViewById(R.id.btnQuickJerebu);
        Button btnQuickRibut = findViewById(R.id.btnQuickRibut);
        Button btnQuickKecemasan = findViewById(R.id.btnQuickKecemasan);

        addMessage("Hi! I am Alertify AI Assistant (UM Campus Safety). Ask me anything about floods, haze, storms, or safety around Universiti Malaya!", false);

        btnSend.setOnClickListener(v -> {
            String userText = etMessage.getText().toString().trim();
            if (!userText.isEmpty()) {
                sendMessageToGemini(userText);
                etMessage.setText("");
            }
        });

        btnQuickBanjir.setOnClickListener(v -> sendMessageToGemini("What should I do during a flash flood on the UM campus?"));
        btnQuickJerebu.setOnClickListener(v -> sendMessageToGemini("What are the safety SOPs during severe haze at the UM campus?"));
        btnQuickRibut.setOnClickListener(v -> sendMessageToGemini("What safety steps should I take during a storm or fallen tree incident at UM?"));
        btnQuickKecemasan.setOnClickListener(v -> sendMessageToGemini("Provide important emergency contact numbers for students at Universiti Malaya."));
    }

    private void sendMessageToGemini(String userText) {
        addMessage(userText, true);
        TextView loadingView = addMessage("Typing...", false);

        String systemContext = "You are Alertify AI, a disaster safety assistant (SDG 13 Climate Action) " +
                "specifically for students at the Universiti Malaya (UM) campus in
