package com.itspc.flightannounce;

import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Locale;

public class Pre_boarding_announncement extends AppCompatActivity {

    EditText type_announcement_option2 ;
    TextView fixed_announcement_option1;

    TextToSpeech textToSpeech;
    RadioGroup radioGroup ;
    Button button_announce;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_pre_boarding_announncement);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        type_announcement_option2 = findViewById(R.id.fixed_announcement);
        fixed_announcement_option1 = findViewById(R.id.fixed_actual);
        radioGroup = findViewById(R.id.radioGroup);
        button_announce = findViewById(R.id.announce_button);

        textToSpeech = new TextToSpeech(getApplicationContext(), new TextToSpeech.OnInitListener() {
            @Override
            public void onInit(int status) {
                if (status != TextToSpeech.ERROR) {
                    textToSpeech.setLanguage(Locale.UK);
                }
            }
        });

        button_announce.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int selected_id = radioGroup.getCheckedRadioButtonId();

                if (selected_id == -1) {
                    Toast.makeText(getApplicationContext(),"Pleace select an optaion" , Toast.LENGTH_SHORT).show();
                }
                else {

                    if (selected_id == R.id.radioButton) {

                        String to_speak = fixed_announcement_option1.getText().toString();
                        textToSpeech.speak(to_speak, TextToSpeech.QUEUE_FLUSH, null);

                    } else if (selected_id == R.id.radioButton2) {

                        String to_speak2 = type_announcement_option2.getText().toString();
                        textToSpeech.speak(to_speak2, TextToSpeech.QUEUE_FLUSH, null);
                    }
                }
            }
        });

    }
}