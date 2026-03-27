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

public class Final_boarding_call extends AppCompatActivity {
    TextView fixed_Fboarding_option1;

    EditText type_Fboarding_option2;

    RadioGroup radio_group_Fboarding;

    Button announce_Fboarding;

    TextToSpeech text_t_s_Fboarding;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_final_boarding_call);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        fixed_Fboarding_option1 = findViewById(R.id.fixed_final_boardingA);
        type_Fboarding_option2 = findViewById(R.id.type_final_boardingA);
        announce_Fboarding = findViewById(R.id.announce_final_boarding);
        radio_group_Fboarding = findViewById(R.id.radioGroup_finalB);

        text_t_s_Fboarding = new TextToSpeech(getApplicationContext(), new TextToSpeech.OnInitListener() {
            @Override
            public void onInit(int i) {
                if (i != TextToSpeech.ERROR) {
                    text_t_s_Fboarding.setLanguage(Locale.UK);
                }
            }
        });

        announce_Fboarding.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int selected_id_Fboarding = radio_group_Fboarding.getCheckedRadioButtonId();

                if (selected_id_Fboarding == -1) {
                    Toast.makeText(getApplicationContext(),"Please select an option", Toast.LENGTH_SHORT).show();
                }

                else {

                    if (selected_id_Fboarding == R.id.radioButton1_finalB) {
                        String to_speak_boardin1 = fixed_Fboarding_option1.getText().toString();
                        text_t_s_Fboarding.speak(to_speak_boardin1, TextToSpeech.QUEUE_FLUSH, null);
                    } else if (selected_id_Fboarding == R.id.radioButton2_finalB) {
                        String to_speak_boarding2 = type_Fboarding_option2.getText().toString();
                        text_t_s_Fboarding.speak(to_speak_boarding2, TextToSpeech.QUEUE_FLUSH, null);

                    }
                }
            }
        });

    }
}