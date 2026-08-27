package com.ramirezeurotowersintl.alejohn.ratingapp;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class RaterType extends AppCompatActivity {
    private static final String TAG = "RaterType";

    //vars
    private ArrayList<String> mNames = new ArrayList<>();
    private ArrayList<Integer> mImageUrls = new ArrayList<>();
    private ArrayList<String> mRateeID = new ArrayList<>();
    @RequiresApi(api = Build.VERSION_CODES.KITKAT)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);

        setContentView(R.layout.activity_rater_type);

        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_HIDE_NAVIGATION | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY | View.SYSTEM_UI_FLAG_LAYOUT_STABLE | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION);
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
    public void onBackPressed() {
return;
    }


public void buyerRaterType(View view){

    WebServices webServices = new WebServices();

    webServices.setDefaults("rater_type" , "buyer" , this);

    Intent intent = new Intent(this, EmployeeList.class);
    this.startActivity(intent);
}

    public  void sellerRaterType(View view){

        WebServices webServices = new WebServices();

        webServices.setDefaults("rater_type" , "seller",this );
        Intent intent = new Intent(this, EmployeeList.class);
        this.startActivity(intent);
    }




}
