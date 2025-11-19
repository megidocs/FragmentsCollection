package com.example.fragmentscollection;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentTransaction;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    Context context;
    FrameLayout FLforF;
    Button bYT, bSite, bImage, bList;
    CountriesFragment countriesFragment;
    ImageFragment imageFragment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initViews();

        bList.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                countriesFragment = new CountriesFragment();
                    FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
                ft.replace(R.id.FLforF, countriesFragment);
                ft.commit();
            }
        });

        bImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                imageFragment = new ImageFragment();
                FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
                ft.replace(R.id.FLforF, imageFragment);
                ft.commit();
            }
        });

        bYT.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                youtubeFragment youtubeFragment = new youtubeFragment();
                FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
                ft.replace(R.id.FLforF, youtubeFragment);
                ft.commit();

            }
        });
    }
    private void initViews(){
        bYT = findViewById(R.id.bYT);
        bSite = findViewById(R.id.bSite);
        bImage = findViewById(R.id.bImage);
        bList = findViewById(R.id.bLV);
    }

}