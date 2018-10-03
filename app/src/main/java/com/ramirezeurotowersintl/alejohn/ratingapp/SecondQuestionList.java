package com.ramirezeurotowersintl.alejohn.ratingapp;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.error.VolleyError;
import com.android.volley.request.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.w3c.dom.Text;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;

import de.hdodenhof.circleimageview.CircleImageView;

public class SecondQuestionList extends AppCompatActivity {
    private static final String TAG = "SecondQuestionList";
   public String webservices_host_url;
    String rateeid="" , ratee_image_path ,ratee_name ;
    //vars
    private Timer timer;
    private ArrayList<String> mFeedbacks = new ArrayList<>();
    private ArrayList<String> mImageUrls = new ArrayList<>();
    private ArrayList<String> mFeedbackID = new ArrayList<>();
    private ArrayList<String> mSubtitle = new ArrayList<>();
    WebServices webServices;
    TextView txtFeedbackMsg ;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second_question);
        this.getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        webservices_host_url = getString(R.string.web_url);
         txtFeedbackMsg = (TextView) findViewById(R.id.txtFeedback);

        webServices.setDefaults("FeedbackID","" , this);

        CircleImageView ratee_image = (CircleImageView) findViewById(R.id.selected_image_view);
        TextView txtratee_name = (TextView) findViewById(R.id.ratee_name);

       webServices = new WebServices();
        rateeid =  webServices.getDefaults("rateeid", this);
        ratee_image_path =  webServices.getDefaults("ratee_image", this);
        ratee_name =  webServices.getDefaults("ratee_name", this);


        txtratee_name.setText(ratee_name);
        ratee_image.setImageResource( Integer.parseInt(ratee_image_path));

        getFeedbackOptions(1);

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

            Intent intent = new Intent(SecondQuestionList.this, RaterType.class);
            finishAffinity();
            startActivity(intent);

        }
    }


    public void getFeedbackOptions (int dept_id){

        final ProgressDialog progress = new ProgressDialog(this);

            progress.setMessage("Loading Feedback Options...");
            progress.setProgressStyle(ProgressDialog.STYLE_SPINNER);
            progress.setIndeterminate(true);
            progress.setCancelable(false);

            progress.show();

        WebServices webServices = new WebServices();

        HashMap<String, String> params = new HashMap<>();
        params.put("DepartmentID",dept_id + "");
        //  params.put("password", txtPassword.getText().toString().trim());

        //  } catch ( e) {
        webServices.postData(new WebServices.VolleyCallback() {
            @Override
            public void onSuccess(String result) {
                //  Log.e("result", result);

                if (result.trim().equalsIgnoreCase("0") == false) {
                    try {
                //     JSONObject jsonObj = new JSONObject(result);
                  //     Log.e("err1", jsonObj.getJSONArray("data").toString());
                       JSONArray feedArray = null;

                        feedArray =     new JSONArray(result); ;// jsonObj.getJSONArray("data");
                     //   feedArray =   result;

                        JSONObject json_data = null;
                        if (feedArray != null) {
                            for (int i = 0; i < feedArray.length(); i++) {
                                try {
                                    json_data = feedArray.getJSONObject(i);


                                    mImageUrls.add(json_data.getString("FeedBackIcon"));
                                    mFeedbacks.add(json_data.getString("FeedBack"));
                                    mFeedbackID.add(json_data.getString("FeedBackID"));
                                    mSubtitle.add(json_data.getString("Subtitle"));


                                    //  listdata.add(json_data.getString(fieldName));
                                } catch (JSONException e) {
                                    e.printStackTrace();
                                    Log.e("er", e.toString());
                                }
                            }
                        }
                        //   Log.e("Minutes", minutes_to_finish +"");

                        // initiate a chronometer
                        //  simpleChronometer.setBase(SystemClock.elapsedRealtime());
                        //  simpleChronometer.start();

                    } catch (JSONException e) {
                        Log.e("err", e.toString());
                        e.printStackTrace();
                    }
                } else {
                    Toast.makeText(getApplicationContext(), "Job Order Not Found", Toast.LENGTH_SHORT).show();
                }
                if (progress.isShowing()) {
                    progress.dismiss();
                }
                initRecyclerView();

            }
        }, getApplicationContext(), "", webservices_host_url + "GetFeedbackOptions", params);


    }



    private void initRecyclerView(){
        Log.d(TAG, "initRecyclerView: init recyclerview");

        LinearLayoutManager layoutManager = new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recyclerViewSecondQuestion);
        recyclerView.setLayoutManager(layoutManager);
        RecyclerViewAdapterSecondQuestion adapter = new RecyclerViewAdapterSecondQuestion(this, mFeedbacks, mImageUrls,mFeedbackID,mSubtitle);
        recyclerView.setAdapter(adapter);

    }


    public void submitRating(View view){

        final HashMap< String, String > params = new HashMap < > ();
        String feedbackid = webServices.getDefaults("FeedbackID", this).replace("|","");

        params.put("Rate", webServices.getDefaults("rate", this));
        params.put("RaterType", webServices.getDefaults("rater_type", this));
        params.put("FeedBackID", feedbackid.substring(1,feedbackid.length()));
        params.put("FeedBackMsg", txtFeedbackMsg.getText().toString());
        params.put("RateeID", rateeid);
        final Context cntxt = this;
        RequestQueue queue = Volley.newRequestQueue(this);
        final String loadingMsg="Submiting...";
        final ProgressDialog progress = new ProgressDialog(this);
        if (loadingMsg.equalsIgnoreCase("")==false) {
            progress.setMessage(loadingMsg);
            progress.setProgressStyle(ProgressDialog.STYLE_SPINNER);
            progress.setIndeterminate(true);
            progress.setCancelable(false);

            progress.show();
        }
        StringRequest postRequest = new StringRequest(Request.Method.GET, webservices_host_url + "save_rate",
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        // response
                        Log.d("Response1", response);
                        if (loadingMsg.equalsIgnoreCase("")==false) {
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

                                    android.support.v7.app.AlertDialog.Builder builder = new android.support.v7.app.AlertDialog.Builder(cntxt);

                                    builder.setTitle("Unable to save your rating, Please try again");

                                    builder.setNegativeButton("Try Again", new DialogInterface.OnClickListener() {
                                        public void onClick(DialogInterface dialog, int id) {
                                            // User cancelled the dialog
                                            dialog.dismiss();
                                        }
                                    });

                                    android.support.v7.app.AlertDialog dialog = builder.create();
                                    dialog.show();


                                }

                            }
                        }
                        //callback.onSuccess(response);
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        // error
                        //   reQresponse[0]= error.toString();
                        Log.d("err1",  error.toString());
                        if (progress.isShowing()) {
                            progress.dismiss();
                        }
                        android.support.v7.app.AlertDialog.Builder builder = new android.support.v7.app.AlertDialog.Builder(cntxt);

                        builder.setTitle("Unable to save your rating, Please try again");

                        builder.setNegativeButton("Try Again", new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int id) {
                                // User cancelled the dialog
                                dialog.dismiss();
                            }
                        });

                        android.support.v7.app.AlertDialog dialog = builder.create();
                        dialog.show();
                    }
                }
        ) {
            @Override
            protected Map<String, String> getParams() {
                // Log.d("res", params.toString());


                return params;
            }
        };
        //   postRequest.setRetryPolicy(new DefaultRetryPolicy(1000000000,
        //        3, DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
        // postRequest.setRetryPolicy(new DefaultRetryPolicy(0, DefaultRetryPolicy.DEFAULT_MAX_RETRIES, DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
        //  Log.d("tiemout",   postRequest.getRetryPolicy().getCurrentTimeout() + "");
        queue.add(postRequest);
    }



}
