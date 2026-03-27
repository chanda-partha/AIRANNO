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

public class Check_in_annoucement extends AppCompatActivity {

    TextView fixed_check_in_option1;

    EditText type_check_in_option2;

    RadioGroup radio_group_check_in;

    Button announce_check_in;

    TextToSpeech text_t_s_check_in;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_check_in_annoucement);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        fixed_check_in_option1 = findViewById(R.id.fixed_checkIn_announce);
        type_check_in_option2 = findViewById(R.id.type_checkIn);
        announce_check_in = findViewById(R.id.button_announce_checkin);
        radio_group_check_in = findViewById(R.id.radioGroup_checkIn);

        text_t_s_check_in = new TextToSpeech(getApplicationContext(), new TextToSpeech.OnInitListener() {
            @Override
            public void onInit(int i) {
                if (i != TextToSpeech.ERROR) {
                    text_t_s_check_in.setLanguage(Locale.UK);
                }
            }
        });

        announce_check_in.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int selected_id_checkIn = radio_group_check_in.getCheckedRadioButtonId();

                if (selected_id_checkIn == -1) {
                    Toast.makeText(getApplicationContext(),"Please select an option", Toast.LENGTH_SHORT).show();
                }

                else {

                    if (selected_id_checkIn == R.id.radioButton1_checkIn) {
                        String to_speak_boardin1 = fixed_check_in_option1.getText().toString();
                        text_t_s_check_in.speak(to_speak_boardin1, TextToSpeech.QUEUE_FLUSH, null);
                    } else if (selected_id_checkIn == R.id.radioButton2_checkIn) {
                        String to_speak_boarding2 = type_check_in_option2.getText().toString();
                        text_t_s_check_in.speak(to_speak_boarding2, TextToSpeech.QUEUE_FLUSH, null);

                    }
                }
            }
        });
    }
}