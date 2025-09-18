package br.edu.utfpr.rgiovann.rachid_rateio_inteligente;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class SobreActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sobre_actiivity);
        setTitle(getString(R.string.sobre));

    }

}