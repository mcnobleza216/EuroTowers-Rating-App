package com.ramirezeurotowersintl.alejohn.ratingapp;


import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.Base64;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.TextView;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.squareup.picasso.Picasso;

import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;

import de.hdodenhof.circleimageview.CircleImageView;

public class MainActivity extends AppCompatActivity {

    TextView txtSendSMS;
    private Timer timer;
    public String webservices_host_url;
    String rateeid="" , ratee_image_path ,ratee_name ;
    WebServices webServices;
    // smsManager;
    public static final int SENT = 0;
    public static final int DELIVERED = 1;
    private final SimpleDateFormat _sdfWatchTime = new SimpleDateFormat("HH:mm");
    @RequiresApi(api = Build.VERSION_CODES.KITKAT)
    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        this.getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_HIDE_NAVIGATION);

        setContentView(R.layout.activity_main);


        Intent intent= getIntent();
        Bundle bundle = intent.getExtras();
        CircleImageView ratee_image = (CircleImageView) findViewById(R.id.selected_image_view);
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_HIDE_NAVIGATION | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
        TextView txtratee_name = (TextView) findViewById(R.id.ratee_name);
        webservices_host_url = getString(R.string.web_url);
         webServices = new WebServices();
        rateeid=  webServices.getDefaults("rateeid", this);
        ratee_image_path=  webServices.getDefaults("ratee_image", this);
        ratee_name=  webServices.getDefaults("ratee_name", this);




        Picasso.get().load(ratee_image_path).into(ratee_image);

        txtratee_name.setText(ratee_name);
          // ratee_image.setImageResource(getImage(ratee_image_path));


        timer = new Timer();
        Log.i("Main", "Invoking logout timer");
        ReturnToHomeScreen returnToHomeScreen = new ReturnToHomeScreen();
        timer.schedule(returnToHomeScreen, 300000);

    /*    Stetho.newInitializerBuilder(this)
                .enableDumpapp(
                        Stetho.defaultDumperPluginsProvider(this))
                .enableWebKitInspector(
                        Stetho.defaultInspectorModulesProvider(this))
                .build();
         txtSetUp = (TextView) findViewById(R.id.lblSetup);
        txtSetUp.setOnLongClickListener(new View.OnLongClickListener() {

            @Override
            public boolean onLongClick(View v) {
             //   sendSMSReport();
          loadSetup();
          //  sendSMSReportViaInternet();
return true;
            }

            });

        getCurrentShift();
      //  send();*/

    }

    public Bitmap getImage(String base64img) {

        byte[] decodedString = Base64.decode(base64img, Base64.DEFAULT);
        Bitmap decodedByte = BitmapFactory.decodeByteArray(decodedString, 0,decodedString.length);

        return decodedByte;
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

            Intent intent = new Intent(MainActivity.this, RaterType.class);
            finishAffinity();
            startActivity(intent);

        }
    }


    public void submitRate(View view){

        WebServices.setDefaults("rate" , view.getTag().toString(),this);
        if (!view.getTag().toString().equalsIgnoreCase("1")){

            Intent intent = new Intent(this, SecondQuestionList.class);

            this.startActivity(intent);
        }else{
            submitRating();
        }


    }



    @Override
    public void onResume() {
        super.onResume();  // Always call the superclass method first
      //  txtSendSMS.setText("");
     //   getCurrentShift();
       // sendSMSReport();
    }


    @Override
    protected void onDestroy() {
        super.onDestroy();

    }

    @RequiresApi(api = Build.VERSION_CODES.KITKAT)
    @Override
    public void onStart() {

        super.onStart();


    /*    _broadcastReceiver = new BroadcastReceiver() {
            @Override
            public void onReceive(Context ctx, Intent intent) {
                if (intent.getAction().compareTo(Intent.ACTION_TIME_TICK) == 0){
Log.e(currentShiftTo, _sdfWatchTime.format(new Date()));

 *//*                             if(currentShiftTo.compareTo(_sdfWatchTime.format(new Date())) == 0) {
                                  Log.e("same", "same");
                    try {
                        sendSMSReport();
                    }catch (Exception e){
                        Toast.makeText(getBaseContext(),"Error In Sending", Toast.LENGTH_SHORT);
                        Log.e("Error SMS","ERROR");
                    }


                }*//*

                    if(currentShiftTo.equalsIgnoreCase (_sdfWatchTime.format(new Date()).trim())){
                        Log.e("same1", "same1");
                    try {
                             //  sendSMSReport();
                        sendSMSReportViaInternet();

                    }catch (Exception e){
                       Toast.makeText(getBaseContext(),"Error In Sending", Toast.LENGTH_SHORT);
                        Log.e("Error SMS","ERROR");
                    }
                }


                else if(currentShiftTo.compareTo(_sdfWatchTime.format(new Date())) < 0){
Log.e("timetime", "greater");
                      //  Toast.makeText(MainActivity.this, "greater", Toast.LENGTH_SHORT).show();
                        getCurrentShift();
                    }else{
                        Log.e("timetime", "not greater" + currentShiftTo.compareTo(_sdfWatchTime.format(new Date())));}
                }
                //  if (_sdfWatchTime.format(new Date()));
            }
        };

        registerReceiver(_broadcastReceiver, new IntentFilter(Intent.ACTION_TIME_TICK));*/
    }

    @Override
    public void onStop() {
        super.onStop();
      /*  if (_broadcastReceiver != null)
            unregisterReceiver(_broadcastReceiver);*/
    }


    public void submitRating(){

        final HashMap< String, String > params = new HashMap < > ();

        params.put("rateeid", rateeid);
        params.put("ratee", webServices.getDefaults("rate", this));
        params.put("FeedBackMsg", "");
        //params.put("RaterType", webServices.getDefaults("rater_type", this));
        params.put("FeedBackID", "");

        String rate = webServices.getDefaults("rate", this);
        String ratertype = webServices.getDefaults("rater_type", this);

        final Context cntxt = this;
        RequestQueue queue = Volley.newRequestQueue(this);
        final String loadingMsg="Submiting...";
        final ProgressDialog progress = new ProgressDialog(this);
        progress.setMessage(loadingMsg);
        //progress.setProgressStyle(ProgressDialog.STYLE_SPINNER);
        progress.setIndeterminate(true);
        progress.setCancelable(false);
        Log.d("PARAMETERS", params.toString());
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_HIDE_NAVIGATION | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
        progress.show();

        StringRequest postRequest = new StringRequest(Request.Method.GET, "http://rating.eurotowersintl.com/WebServices/save_rate?rate=" + rate  +  "&" + "RateeID=" + rateeid + "&" + "FeedBackMsg=" + "&" + "RaterType=" + ratertype,
          /*  StringRequest postRequest = new StringRequest(Request.Method.GET, webservices_host_url + "save_rate",*/
                    response -> {
                        // response
                        Log.d("Response1", response);
                        if (progress.isShowing()) {
                            progress.dismiss();

                            if (response.equals("1")) {
                                // Toast.makeText(this,rating, Toast.LENGTH_LONG).show();
                                LayoutInflater factory = LayoutInflater.from(cntxt);
                                final View deleteDialogView = factory.inflate(
                                        R.layout.thank_you, null);
                                final AlertDialog.Builder builder = new AlertDialog.Builder(cntxt);
                                builder.setView(deleteDialogView);
                                //   AlertDialog.Builder builder = new AlertDialog.Builder(this);
                                // builder.setMessage("Thank You");
                                //  builder.setView(R.layout.thank_you);
                                final AlertDialog alert = builder.create();
                                alert.show();

                                // Hide after some seconds
                                final Handler handler = new Handler();
                                final Runnable runnable = new Runnable() {
                                    @Override
                                    public void run() {
                                        if (alert.isShowing()) {
                                            alert.dismiss();
                                            Intent intent = new Intent(cntxt, RaterType.class);
                                            finishAffinity();
                                            cntxt.startActivity(intent);

                                        }
                                    }
                                };

                                alert.setOnDismissListener(new DialogInterface.OnDismissListener() {
                                    @Override
                                    public void onDismiss(DialogInterface dialog) {
                                        handler.removeCallbacks(runnable);
                                    }
                                });

                                handler.postDelayed(runnable, 1400);
                            }else{
                                Log.d("err1",  "ERROR");
                                androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(cntxt);

                                builder.setTitle("Unable to save your rating, Please try again");

                                builder.setNegativeButton("Try Again", new DialogInterface.OnClickListener() {
                                    public void onClick(DialogInterface dialog, int id) {
                                        // User cancelled the dialog
                                        dialog.dismiss();
                                    }
                                });

                                androidx.appcompat.app.AlertDialog dialog = builder.create();
                                dialog.show();


                            }

                        }
                        //callback.onSuccess(response);
                    },
                    error -> {
                        // error
                        //   reQresponse[0]= error.toString();
                        Log.d("err1",  error.toString());
                        Log.d("PARAMETERS", params.toString());
                        error.printStackTrace();

                        if (progress.isShowing()) {
                            progress.dismiss();
                        }
                        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(cntxt);

                        builder.setTitle("Unable to save your rating, Please try again");

                        builder.setNegativeButton("Try Again", new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int id) {
                                // User cancelled the dialog
                                dialog.dismiss();
                            }
                        });

                        androidx.appcompat.app.AlertDialog dialog = builder.create();
                        dialog.show();
                    }
            )

            {
                @Override
                protected Map<String, String> getParams() {
                     Log.d("PARAMETERS", params.toString());

                    return params;
                }
            };

          /*   postRequest.setRetryPolicy(new DefaultRetryPolicy(1000000000,
                 3, DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
            postRequest.setRetryPolicy(new DefaultRetryPolicy(0, DefaultRetryPolicy.DEFAULT_MAX_RETRIES, DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
           Log.d("tiemout",   postRequest.getRetryPolicy().getCurrentTimeout() + "");*/

            queue.add(postRequest);


    }


    public void hideSystemUI(Window window) { //pass getWindow();

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {

            window.getInsetsController().hide(WindowInsets.Type.systemBars());

        } else {

            View decorView = window.getDecorView();

            int uiVisibility = decorView.getSystemUiVisibility();

            uiVisibility |= View.SYSTEM_UI_FLAG_LOW_PROFILE;
            uiVisibility |= View.SYSTEM_UI_FLAG_FULLSCREEN;
            uiVisibility |= View.SYSTEM_UI_FLAG_HIDE_NAVIGATION;
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
                uiVisibility |= View.SYSTEM_UI_FLAG_IMMERSIVE;
                uiVisibility |= View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY;
            }

            decorView.setSystemUiVisibility(uiVisibility);
        }
    }


    public void showSystemUI(Window window) { //pass getWindow();

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {

            window.getInsetsController().show(WindowInsets.Type.systemBars());

        } else {
            View decorView = window.getDecorView();

            int uiVisibility = decorView.getSystemUiVisibility();

            uiVisibility &= ~View.SYSTEM_UI_FLAG_LOW_PROFILE;
            uiVisibility &= ~View.SYSTEM_UI_FLAG_FULLSCREEN;
            uiVisibility &= ~View.SYSTEM_UI_FLAG_HIDE_NAVIGATION;
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
                uiVisibility &= ~View.SYSTEM_UI_FLAG_IMMERSIVE;
                uiVisibility &= ~View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY;
            }

            decorView.setSystemUiVisibility(uiVisibility);
        }
    }



}
