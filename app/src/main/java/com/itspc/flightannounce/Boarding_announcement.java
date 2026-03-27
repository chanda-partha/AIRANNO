package com.itspc.flightannounce;

import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Locale;

public class Boarding_announcement extends AppCompatActivity {

    TextView fixed_boarding_option1;

    EditText type_boarding_option2;

    RadioGroup radio_group_boarding;

    Button announce_boarding;

    TextToSpeech text_t_s_boarding;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_boarding_announcement);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        fixed_boarding_option1 = findViewById(R.id.fixed_boarding_announce);
        type_boarding_option2 = findViewById(R.id.type_boarding_announce);
        announce_boarding = findViewById(R.id.announce_bt_boarding);
        radio_group_boarding = findViewById(R.id.radioGroup_boarding);

        text_t_s_boarding = new TextToSpeech(getApplicationContext(), new TextToSpeech.OnInitListener() {
            @Override
            public void onInit(int i) {
                if (i != TextToSpeech.ERROR) {
                    text_t_s_boarding.setLanguage(Locale.UK);
                }
            }
        });

        announce_boarding.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int selected_id_boarding = radio_group_boarding.getCheckedRadioButtonId();

                if (selected_id_boarding == -1) {
                    Toast.makeText(getApplicationContext(),"Please select an option", Toast.LENGTH_SHORT).show();
                }

                else {

                    if (selected_id_boarding == R.id.radioButton1_boarding) {
                        String to_speak_boardin1 = fixed_boarding_option1.getText().toString();
                        text_t_s_boarding.speak(to_speak_boardin1, TextToSpeech.QUEUE_FLUSH, null);
                    } else if (selected_id_boarding == R.id.radioButton2_boarding) {
                        String to_speak_boarding2 = type_boarding_option2.getText().toString();
                        text_t_s_boarding.speak(to_speak_boarding2, TextToSpeech.QUEUE_FLUSH, null);

                    }
                }
            }
        });

    }
}