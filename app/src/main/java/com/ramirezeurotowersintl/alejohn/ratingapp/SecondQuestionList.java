package com.ramirezeurotowersintl.alejohn.ratingapp;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.squareup.picasso.Picasso;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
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

    ArrayList<Integer> imgInts = new ArrayList<>();
    private ArrayList<String> mSubtitle = new ArrayList<>();
    WebServices webServices;
    TextView txtFeedbackMsg ;

    EditText medit;
    @RequiresApi(api = Build.VERSION_CODES.KITKAT)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second_question);
        this.getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_HIDE_NAVIGATION);

        webservices_host_url = getString(R.string.web_url);
         txtFeedbackMsg = (TextView) findViewById(R.id.txtFeedback);
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_HIDE_NAVIGATION | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
        WebServices.setDefaults("FeedbackID","" , this);

        CircleImageView ratee_image = (CircleImageView) findViewById(R.id.selected_image_view);
        TextView txtratee_name = (TextView) findViewById(R.id.ratee_name);

       webServices = new WebServices();
        rateeid =  webServices.getDefaults("rateeid", this);
        ratee_image_path =  webServices.getDefaults("ratee_image", this);
        ratee_name =  webServices.getDefaults("ratee_name", this);

        txtratee_name.setText(ratee_name);
       /* ratee_image.setImageResource( Integer.parseInt(ratee_image_path));*/
        Picasso.get().load(ratee_image_path).into(ratee_image);

       //getFeedbackOptions(1);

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


    /*public void getFeedbackOptions (int dept_id){

        final ProgressDialog progress = new ProgressDialog(this);

            progress.setMessage("Loading Feedback Option...");
            progress.setProgressStyle(ProgressDialog.STYLE_SPINNER);
            progress.setIndeterminate(true);
            progress.setCancelable(false);

           progress.show();

        WebServices webServices = new WebServices();

        HashMap<String, String> params = new HashMap<>();
        params.put("DepartmentID",dept_id + "");
        Log.d("DEPART PARAM", params.toString());
        //  params.put("password", txtPassword.getText().toString().trim());

        //  } catch ( e) {
        webServices.postData(result -> {
            //  Log.e("result", result);

            if (!result.trim().equalsIgnoreCase("0")) {
                try {
            //     JSONObject jsonObj = new JSONObject(result);
              //     Log.e("err1", jsonObj.getJSONArray("data").toString());
                   JSONArray feedArray = null;




                    feedArray =     new JSONArray(result); ;// jsonObj.getJSONArray("data");
                 //   feedArray =   result;

                    JSONObject json_data = null;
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

                    //   Log.e("Minutes", minutes_to_finish +"");

                    // initiate a chronometer
                    //  simpleChronometer.setBase(SystemClock.elapsedRealtime());
                    //  simpleChronometer.start();

                } catch (JSONException e) {
                    Log.e("err", e.toString());
                    e.printStackTrace();
                    if (progress.isShowing()) {
                        progress.dismiss();
                    }
                }
            } else {
                Toast.makeText(getApplicationContext(), "Job Order Not Found", Toast.LENGTH_SHORT).show();
                if (progress.isShowing()) {
                    progress.dismiss();
                }
            }

            initRecyclerView();

        }, getApplicationContext(), "", webservices_host_url + "GetFeedbackOptions", params);


    }
*/

    public void getFeedbackOptions (int dept_id){

        final ProgressDialog progress = new ProgressDialog(this);

        progress.setMessage("Loading Feedback Option...");
        progress.setProgressStyle(ProgressDialog.STYLE_SPINNER);
        progress.setIndeterminate(true);
        progress.setCancelable(false);

        progress.show();

                try {

                    JSONArray feedArray = null;
                    String result = readJSONData();
                    feedArray =   new JSONArray(result); ;// jsonObj.getJSONArray("data");
                    JSONObject json_data = null;
                    for (int i = 0; i < feedArray.length(); i++)
                    {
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
                   progress.dismiss();
                } catch (JSONException | IOException e) {
                    Log.e("err", e.toString());
                    e.printStackTrace();
                    if (progress.isShowing()) {
                        progress.dismiss();
                    }
                }
            initRecyclerView();
    }

    private String readJSONData() throws IOException {
        InputStream inputStream = null;
        StringBuilder builder = new StringBuilder();

        try {
            String jsonstring = null;
            inputStream = getResources().openRawResource(R.raw.feebackoption);
            BufferedReader bufferedReader = new BufferedReader(
                    new InputStreamReader(inputStream, "UTF-8"));

            while ((jsonstring = bufferedReader.readLine()) != null){
                builder.append(jsonstring);
            }

        } finally {
            if(inputStream != null){
                inputStream.close();
            }
        }
        return  new String(builder);
    }


    private void initRecyclerView(){
        Log.d(TAG, "initRecyclerView: init recyclerview");

        LinearLayoutManager layoutManager = new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recyclerViewSecondQuestion);
        recyclerView.setLayoutManager(layoutManager);

       /* for (int y=0;y < mImageUrls.size();y++) {
            String imageUrl = mImageUrls.get(y);
            int resourceId = getResources().getIdentifier(imageUrl, "drawable", getPackageName());
            imgInts.add(resourceId);
        }*/

        RecyclerViewAdapterSecondQuestion adapter = new RecyclerViewAdapterSecondQuestion(this, mFeedbacks, mImageUrls,mFeedbackID,mSubtitle);
        recyclerView.setAdapter(adapter);

    }


    public void submitRating(View view) {

        final HashMap<String, String> params = new HashMap<>();
        String feedbackid = webServices.getDefaults("FeedbackID", this).replace("|", "");
        medit = (EditText) findViewById(R.id.txtFeedback);

        params.put("rateeid", rateeid);
        params.put("rate", webServices.getDefaults("rate", this));
        params.put("FeedBackMsg", "");
        //params.put("RaterType", webServices.getDefaults("rater_type", this));
        params.put("FeedBackID", "");

        String rate = webServices.getDefaults("rate", this);
        String ratertype = webServices.getDefaults("rater_type", this);
        String feedbackmsg = medit.getText().toString();

        if (feedbackmsg.equals("")) {
            Toast toast = Toast.makeText(getApplicationContext(), "Please input your thoughts inside the suggestion box", Toast.LENGTH_SHORT);
            toast.setMargin(50, 50);
            toast.show();
        } else {

            final Context cntxt = this;
            RequestQueue queue = Volley.newRequestQueue(this);
            final String loadingMsg = "Submiting...";
            final ProgressDialog progress = new ProgressDialog(this);
            if (!loadingMsg.equalsIgnoreCase("")) {
                progress.setMessage(loadingMsg);
                progress.setProgressStyle(ProgressDialog.STYLE_SPINNER);
                progress.setIndeterminate(true);
                progress.setCancelable(false);

                progress.show();
            }
            StringRequest postRequest = new StringRequest(Request.Method.GET, "http://rating.eurotowersintl.com/WebServices/save_rate?rate=" + rate + "&" + "RateeID=" + rateeid + "&" + "FeedBackMsg=" + feedbackmsg + "&" + "RaterType=" + ratertype,
                    response -> {
                        // response
                        Log.d("Response1", response);
                        if (!loadingMsg.equalsIgnoreCase("")) {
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
                                } else {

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
                        }
                        //callback.onSuccess(response);
                    },
                    error -> {
                        // error
                        //   reQresponse[0]= error.toString();
                        Log.d("err1", error.toString());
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

}
