package com.ramirezeurotowersintl.alejohn.ratingapp;



import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.preference.PreferenceManager;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.DefaultRetryPolicy;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;

import com.android.volley.Request;
import com.android.volley.VolleyLog;
import com.android.volley.error.AuthFailureError;
import com.android.volley.error.NetworkError;
import com.android.volley.error.NoConnectionError;
import com.android.volley.error.ParseError;
import com.android.volley.error.ServerError;
import com.android.volley.error.TimeoutError;
import com.android.volley.error.VolleyError;
import com.android.volley.request.JsonObjectRequest;
import com.android.volley.request.StringRequest;
import  com.android.volley.toolbox.*;
import com.android.volley.toolbox.Volley;

import com.android.volley.request.SimpleMultiPartRequest;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TimerTask;

/**
 * Created by alejohn.ramirez on 3/10/2016.
 */
public class WebServices {


    /**
     * Parsing json reponse and passing the data to feed view list adapter
     * */
/*    public ArrayList<String> getSingleJSONField(String URL_FEED, final String fieldName) {
        final ArrayList<String> listdata = new ArrayList<String>();
        Log.e("feed", URL_FEED);
        JsonObjectRequest jsonReq = new JsonObjectRequest(Request.Method.GET,
                URL_FEED, null, new Response.Listener<JSONObject>() {

            @Override
            public void onResponse(JSONObject response) {

                if (response != null) {
                    Log.e("", "parsing: ");

                    try {
                        Log.e("err1", response.getJSONArray("data").toString());
                        JSONArray feedArray = null;
                        feedArray = response.getJSONArray("data");

                        JSONObject json_data=null;
                        if ( feedArray != null) {
                            for (int i=0;i<feedArray.length();i++){
                                try {
                                    json_data = feedArray.getJSONObject(i);
                                    listdata.add(json_data.getString(fieldName));

                                } catch (JSONException e) {
                                    e.printStackTrace();
                                    Log.e("er",e.toString());
                                }
                            }
                        }


                    } catch (JSONException e) {
                        Log.e("err", e.toString());
                        e.printStackTrace();
                    }

                }else{
                    Log.e("err","null");
                }
            }
        }, new Response.ErrorListener() {


            @Override
            public void onErrorResponse(VolleyError error) {
                Log.e("error", "Response: " + error.toString());

            }
        });


        AppController.getInstance().addToRequestQueue(jsonReq);

        return listdata;

    }*/


    public   String getDefaults(String key, Context context) {
        SharedPreferences preferences = PreferenceManager.getDefaultSharedPreferences(context);
        return preferences.getString(key, "");
    }

    public static void setDefaults(String key, String value, Context context) {
        SharedPreferences prefs = PreferenceManager.getDefaultSharedPreferences(context);
        SharedPreferences.Editor editor = prefs.edit();
        editor.putString(key, value);
        editor.commit();
    }



    public void postData(final VolleyCallback callback, final Context context,final String loadingMsg, final String url,final HashMap<String, String> params ) {

        RequestQueue queue = Volley.newRequestQueue(context);

        final ProgressDialog progress = new ProgressDialog(context);
        if (loadingMsg.equalsIgnoreCase("")==false) {
            progress.setMessage(loadingMsg);
            progress.setProgressStyle(ProgressDialog.STYLE_SPINNER);
            progress.setIndeterminate(true);
            progress.setCancelable(false);

            progress.show();
        }
        StringRequest postRequest = new StringRequest(Request.Method.POST, url,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        // response
                        Log.d("Response1", response);
                        if (loadingMsg.equalsIgnoreCase("")==false) {
                            if (progress.isShowing()) {
                                progress.dismiss();
                            }
                        }
                        callback.onSuccess(response);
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
                        Toast.makeText(context, "Error encountered, Please try again later", Toast.LENGTH_SHORT);
                        Log.d("Error.Response", error.toString());
                    }
                }
        ) {
            @Override
            protected Map<String, String> getParams() {
                Log.d("res", params.toString());
                return params;
            }
        };
        //   postRequest.setRetryPolicy(new DefaultRetryPolicy(1000000000,
        //        3, DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
        postRequest.setRetryPolicy(new DefaultRetryPolicy(0, DefaultRetryPolicy.DEFAULT_MAX_RETRIES, DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
        Log.d("tiemout",   postRequest.getRetryPolicy().getCurrentTimeout() + "");
        queue.add(postRequest);
    }


    public interface VolleyCallback{
        void onSuccess(String result);
    }


}
