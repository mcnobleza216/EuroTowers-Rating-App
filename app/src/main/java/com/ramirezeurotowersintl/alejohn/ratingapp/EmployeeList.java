package com.ramirezeurotowersintl.alejohn.ratingapp;


import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;

public class EmployeeList extends AppCompatActivity {

    /*final String jsonFileUrl = "http://derandroidpro.esy.es/Android_Beta/JsonReaderExample_GitHub/jsonscript_persons.json";*/

    final String jsonFileUrl = "https://github.com/mcnobleza216/Json_Data/blob/main/employee.json";
    private static final String TAG = "MainActivity";
    private Timer timer;
    //vars
    private final ArrayList<String> mNames = new ArrayList<>();

 private final ArrayList<String> mImageSrc = new ArrayList<>();

  //  private ArrayList<Integer> mImageSrc = new ArrayList<>();

    private final ArrayList<String> mRateeID = new ArrayList<>();
    @RequiresApi(api = Build.VERSION_CODES.KITKAT)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_HIDE_NAVIGATION);

        setContentView(R.layout.activity_employee_list);
        getEmployeeList(1,1);
       //new ReadJsonAsyncTask().execute();


        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_HIDE_NAVIGATION | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
        timer = new Timer();
        Log.i("Main", "Invoking logout timer");
        ReturnToHomeScreen returnToHomeScreen = new ReturnToHomeScreen();
        timer.schedule(returnToHomeScreen, 300000);

    }

    /*public void getFeedbackOptionss(int dept_id) {
        final ProgressDialog progress = new ProgressDialog(this);

        progress.setMessage("Loading Employee List...");
        progress.setProgressStyle(ProgressDialog.STYLE_SPINNER);
        progress.setIndeterminate(true);
        progress.setCancelable(false);
        progress.show();

        try {
            InputStream is = getJSONInputStreamFromAsset();
            BufferedReader reader = new BufferedReader(new InputStreamReader(is));

            Gson gson = new Gson();
            Employee[] employees = gson.fromJson(reader, Employee[].class);

            for (Employee employee : employees) {
                mImageSrc.add(employee.getImg_pic());
                mRateeID.add(employee.getCh_ratee_id());
                mNames.add(employee.getVc_nickname());
            }

            progress.dismiss();
        } catch (Exception e) {
            Log.e("err", e.toString());
            e.printStackTrace();
            if (progress.isShowing()) {
                progress.dismiss();
            }
        }

        initRecyclerView();
    }
    private InputStream getJSONInputStreamFromAsset() throws IOException {
        return getResources().openRawResource(R.raw.employee);
    }*/

    //WORKING

    public void getEmployeeList (int dept_id,int office_id){

        final ProgressDialog progress = new ProgressDialog(this);

        progress.setMessage("Loading Employee List...");
        progress.setProgressStyle(ProgressDialog.STYLE_SPINNER);
        progress.setIndeterminate(true);
        progress.setCancelable(false);

        if(AppPreferences.isFirstLaunch(this)){
            progress.show();

            Handler handler = new Handler();
            handler.postDelayed(new Runnable() {
                @Override
                public void run() {
                    progress.dismiss();
                }
            }, 10000);
            AppPreferences.setFirstLaunch(this, false);
        }

        try {
            JSONArray feedArray = null;
            String result = readJSONData();
            feedArray =   new JSONArray(result); ;// jsonObj.getJSONArray("data");

            JSONObject json_data = null;
            for (int i = 0; i < feedArray.length(); i++)
            {
                try {
                    json_data = feedArray.getJSONObject(i);

                    int officeId = json_data.getInt("_int_office_id");
                    int deptId = json_data.getInt("_int_dept_id");

                    if (deptId == dept_id && (officeId == office_id || officeId == 0)) {

                        mImageSrc.add(json_data.getString("_vc_profile_pic"));
                        mRateeID.add(json_data.getString("_ch_ratee_id"));
                        mNames.add(json_data.getString("_vc_nickname"));
                    }

                } catch (JSONException e) {
                    e.printStackTrace();
                    Log.e("er", e.toString());
                }
            }

        } catch (JSONException | IOException e) {
            Log.e("err", e.toString());
            e.printStackTrace();
        }

        initRecyclerView();
    }


  /*  public void getFeedbackOptions (int dept_id){

        final ProgressDialog progress = new ProgressDialog(this);

            progress.setMessage("Loading Employee List...");
            progress.setProgressStyle(ProgressDialog.STYLE_SPINNER);
            progress.setIndeterminate(true);
            progress.setCancelable(false);

            progress.show();

        Handler handler = new Handler();
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                progress.dismiss();
            }
        }, 5000);

        try {
            JSONArray feedArray = null;
            String result = readJSONData();
            feedArray =   new JSONArray(result); ;// jsonObj.getJSONArray("data");
            JSONObject json_data = null;
            for (int i = 0; i < feedArray.length(); i++)
            {
                try {
                    json_data = feedArray.getJSONObject(i);

                   mImageSrc.add(json_data.getString("_vc_profile_pic"));
                    mRateeID.add(json_data.getString("_ch_ratee_id"));
                    mNames.add(json_data.getString("_vc_nickname"));


                } catch (JSONException e) {
                    e.printStackTrace();
                    Log.e("er", e.toString());
                }
            }

        } catch (JSONException | IOException e) {
            Log.e("err", e.toString());
            e.printStackTrace();
        }
        finally {
            if (progress.isShowing()) {
                progress.dismiss();
            }
        }
        initRecyclerView();
    }*/

    public String loadJSONFromAsset() {
        String json = null;
        try {
            InputStream is = getAssets().open("employee.json");
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();
            json = new String(buffer, "UTF-8");
        } catch (IOException ex) {
            ex.printStackTrace();
            return null;
        }
        return json;
    }

    private String readJSONData() throws IOException {
        InputStream inputStream = null;
        StringBuilder builder = new StringBuilder();

        try {
            String jsonstring = null;
            inputStream = getResources().openRawResource(R.raw.employee);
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
        return builder.toString();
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

   /* private void getImages(){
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

    }*/


    //JSONREADER METHOD
/*
   @SuppressLint("StaticFieldLeak")
    private class ReadJsonAsyncTask extends AsyncTask<Void, Void,  ArrayList<Employee>> {
        @Override
        protected ArrayList<Employee> doInBackground(Void... voids) {
            // at first create the ArrayList where our persons will be stored in:
            ArrayList<Employee> employees = new ArrayList<>();

            try {

                InputStream inputStream = getResources().openRawResource(R.raw.employee_url);
                InputStreamReader isReader = new InputStreamReader(inputStream);

                JsonReader jsonReader = new JsonReader(isReader);

                jsonReader.beginObject();

                if (jsonReader.nextName().equals("employees")) {
                    // Begin reading the employee array
                    jsonReader.beginArray();

                    // Read each employee object in the array
                    while (jsonReader.hasNext()) {
                        // Begin reading the employee object
                        jsonReader.beginObject();
                        Employee currentEmployee = new Employee();

                        // Read the properties of the employee object
                        while (jsonReader.hasNext()) {
                            String name = jsonReader.nextName();
                            switch (name) {
                                case "vc_nickname":
                                    currentEmployee.setVc_nickname(jsonReader.nextString());
                                    break;
                                case "ch_ratee_id":
                                    currentEmployee.setCh_ratee_id(jsonReader.nextString());
                                    break;
                                case "img_url":
                                   currentEmployee.setImg_pic(jsonReader.nextString());
                            */
/*                                  String base64Image = jsonReader.nextString();
                                    byte[] decodedBytes = Base64.decode(base64Image, Base64.DEFAULT);
                                    Bitmap decodedBitmap = BitmapFactory.decodeByteArray(decodedBytes, 0, decodedBytes.length);
                                    currentEmployee.setImg_pic(decodedBitmap.toString());*//*

                                    break;
                                default:
                                    jsonReader.skipValue();
                                    break;
                            }
                        }

                        employees.add(currentEmployee);

                        jsonReader.endObject();
                    }

                    jsonReader.endArray();
                }

                jsonReader.endObject();
                jsonReader.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            return employees;
        }

        @Override
        protected void onPostExecute(ArrayList<Employee> employees) {

            for(int i = 0; i<employees.size(); i++){

                mImageSrc.add(employees.get(i).getImg_pic());
                mRateeID.add(employees.get(i).getCh_ratee_id());
                mNames.add(employees.get(i).getVc_nickname());

            }

            super.onPostExecute(employees);
            initRecyclerView();
        }

    }
*/

    private void initRecyclerView(){
        Log.d(TAG, "initRecyclerView: init recyclerview");

        LinearLayoutManager layoutManager = new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recyclerView);

        recyclerView.setLayoutManager(layoutManager);
        RecyclerViewAdapter adapter = new RecyclerViewAdapter(this, mNames, mImageSrc,mRateeID);
        recyclerView.setAdapter(adapter);

    }


}
