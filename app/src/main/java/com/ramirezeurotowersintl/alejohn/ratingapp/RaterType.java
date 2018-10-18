package com.ramirezeurotowersintl.alejohn.ratingapp;

import android.content.Intent;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;

import java.util.ArrayList;
import java.util.Timer;

public class RaterType extends AppCompatActivity {
    private static final String TAG = "RaterType";

    //vars
    private ArrayList<String> mNames = new ArrayList<>();
    private ArrayList<Integer> mImageUrls = new ArrayList<>();
    private ArrayList<String> mRateeID = new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        setContentView(R.layout.activity_rater_type);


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
