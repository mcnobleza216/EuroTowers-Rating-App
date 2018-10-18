package com.ramirezeurotowersintl.alejohn.ratingapp;

import android.app.Activity;
import android.content.Intent;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;

import de.hdodenhof.circleimageview.CircleImageView;

public class EmployeeList extends AppCompatActivity {
    private static final String TAG = "MainActivity";
    private Timer timer;
    //vars
    private ArrayList<String> mNames = new ArrayList<>();
    private ArrayList<Integer> mImageUrls = new ArrayList<>();
    private ArrayList<String> mRateeID = new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        setContentView(R.layout.activity_employee_list);
        getImages();

        timer = new Timer();
        Log.i("Main", "Invoking logout timer");
        ReturnToHomeScreen returnToHomeScreen = new ReturnToHomeScreen();
        timer.schedule(returnToHomeScreen, 300000);

  /*      CircleImageView image = (CircleImageView) findViewById(R.id.image_view);
        View view = LayoutInflater.from(this).inflate(R.layout.layout_listitem, parent, false);
        image.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Log.d(TAG, "onClick: 1: ");
            //    Toast.makeText(mContext, mNames.get(position), Toast.LENGTH_SHORT).show();
            }
        });*/
    }


    @Override
    public boolean dispatchTouchEvent(MotionEvent ev) {
        // Your code here
        if (timer != null) {
            timer.cancel();
            Log.i("Main", "cancel timer");
            timer = null;
        }

        timer = new Timer();
        Log.i("Main", "Invoking logout timer");
        ReturnToHomeScreen returnToHomeScreen = new ReturnToHomeScreen();
        timer.schedule(returnToHomeScreen, 300000);

        return super.dispatchTouchEvent(ev);
    }

    private class ReturnToHomeScreen extends TimerTask {

        @Override
        public void run() {

           Intent intent = new Intent(EmployeeList.this, RaterType.class);
           finishAffinity();
           startActivity(intent);

        }
    }

    private void getImages(){
        String office = "Cubao";
        String dept = "AMD";
        Log.d(TAG, "initImageBitmaps: preparing bitmaps.");
//VRC

        if (office.equalsIgnoreCase("Cubao")){


            if (dept.equalsIgnoreCase("AMD")){


            mImageUrls.add(R.drawable.arvin_salvador);
            mNames.add("Arvin");
            mRateeID.add("00000003");

            mImageUrls.add(R.drawable.doth_almero);
            mNames.add("Dorothy");
            mRateeID.add("00000002");


            mImageUrls.add(R.drawable.grace_manabat);
            mNames.add("Grace");
            mRateeID.add("00000001");


            mImageUrls.add(R.drawable.john_mark_masagca);
            mNames.add("JM");
            mRateeID.add("00000004");


            mImageUrls.add(R.drawable.leilanie_miranda);
            mNames.add("Lanie");
            mRateeID.add("00000012");


            mImageUrls.add(R.drawable.cheryl_mina);
            mNames.add("Chei");
            mRateeID.add("00000006");

            mImageUrls.add(R.drawable.noemi_san_pedro);
            mNames.add("Noemi");
            mRateeID.add("00000014");

            mImageUrls.add(R.drawable.donalee_talapian);
            mNames.add("Donna");
            mRateeID.add("00000007");

            mImageUrls.add(R.drawable.erica_rada);
            mNames.add("Erica");
            mRateeID.add("00000008");

            mImageUrls.add(R.drawable.julie_anne_layug);
            mNames.add("Julie");
            mRateeID.add("00000010");

            mImageUrls.add(R.drawable.julius_co);
            mNames.add("Julius");
            mRateeID.add("00000011");

            mImageUrls.add(R.drawable.michael_cruz);
            mNames.add("Michael");
            mRateeID.add("00000013");

            mImageUrls.add(R.drawable.rich_lingad);
            mNames.add("Rich");
            mRateeID.add("00000016");
            }
            else if (dept.equalsIgnoreCase("Sales")){ // Sales Cubao

                mImageUrls.add(R.drawable.adelina_pabico);
                mNames.add("Adelina Pabico");
                mRateeID.add("00000033");

                mImageUrls.add(R.drawable.jean_roxanne_lozada);
                mNames.add("Jean Roxanne Lozada");
                mRateeID.add("00000025");

                mImageUrls.add(R.drawable.kristel_pullan);
                mNames.add("Kristel Pullan");
                mRateeID.add("00000021");

                mImageUrls.add(R.drawable.grace_deleon);
                mNames.add("Grace De Leon");
                mRateeID.add("00000027");
            }

        }else if (office.equalsIgnoreCase("Davao")){


            if (dept.equalsIgnoreCase("AMD")) {

                mImageUrls.add(R.drawable.henrich_vanzuela);
                mNames.add("Henrich");
                mRateeID.add("00000009");


                mImageUrls.add(R.drawable.joy_fe_kinatagnan);
                mNames.add("Joy Fe");
                mRateeID.add("00000005");

                mImageUrls.add(R.drawable.noemi_san_pedro);
                mNames.add("Noemi");
                mRateeID.add("00000014");



            } else  if (dept.equalsIgnoreCase("Sales")) { //Davao Sales


                mImageUrls.add(R.drawable.charmainemae_pantorilla);
                mNames.add("Charmaine Mae Pantorilla");
                mRateeID.add("00000030");

                mImageUrls.add(R.drawable.evelyn_javier);
                mNames.add("Evelyn Javier");
                mRateeID.add("00000029");

                mImageUrls.add(R.drawable.hiezl_garcia);
                mNames.add("Hiezl Garcia");
                mRateeID.add("00000026");

                mImageUrls.add(R.drawable.janine_brato);
                mNames.add("Janine Brato");
                mRateeID.add("00000034");


                mImageUrls.add(R.drawable.karen_claire_angkos);
                mNames.add("Karen Claire Angkos");
                mRateeID.add("00000024");

                mImageUrls.add(R.drawable.kharen_mae_contayoso);
                mNames.add("Kharen Mae Contayoso");
                mRateeID.add("00000023");



                mImageUrls.add(R.drawable.marydianne_mejos);
                mNames.add("Mary Dianne Mejos");
                mRateeID.add("00000020");

                mImageUrls.add(R.drawable.shiely_depamallo);
                mNames.add("Shiely Depamallo");
                mRateeID.add("00000018");

                mImageUrls.add(R.drawable.vea_alegrado);
                mNames.add("Vea Alegrado");
                mRateeID.add("00000017");

                mImageUrls.add(R.drawable.grace_deleon);
                mNames.add("Grace De Leon");
                mRateeID.add("00000027");
            }

        } else if (office.equalsIgnoreCase("Fairview")){

            if (dept.equalsIgnoreCase("Sales")) { //Davao Sales


                mImageUrls.add(R.drawable.anamer_calma);
                mNames.add("Anamer Calma");
                mRateeID.add("00000032");

                mImageUrls.add(R.drawable.ann_kristine_bayangos);
                mNames.add("Ann Kristine Bayangos");
                mRateeID.add("00000031");


                mImageUrls.add(R.drawable.glicel_dagohoy);
                mNames.add("Glicel Dagohoy");
                mRateeID.add("00000028");



                mImageUrls.add(R.drawable.kriscyra_maglalang);
                mNames.add("Kris Cyra Maglalang");
                mRateeID.add("00000022");


                mImageUrls.add(R.drawable.sarah_pantoja);
                mNames.add("Sarah Pantoja");
                mRateeID.add("00000019");

                mImageUrls.add(R.drawable.grace_deleon);
                mNames.add("Grace De Leon");
                mRateeID.add("00000027");


            }


        }





















//        mImageUrls.add(R.drawable.noemi_san_pedro);
//        mNames.add("Noemi San Pedro");
//        mRateeID.add("00000014");

//        mImageUrls.add(R.drawable.resty_maddela);
//        mNames.add("Resty Maddela");
//        mRateeID.add("00000015");



        initRecyclerView();

    }


    private void initRecyclerView(){
        Log.d(TAG, "initRecyclerView: init recyclerview");

        LinearLayoutManager layoutManager = new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(layoutManager);
        RecyclerViewAdapter adapter = new RecyclerViewAdapter(this, mNames, mImageUrls,mRateeID);
        recyclerView.setAdapter(adapter);

    }
}
