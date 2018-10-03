package com.ramirezeurotowersintl.alejohn.ratingapp;

import android.app.Service;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.os.IBinder;
import android.telephony.SmsManager;
import android.util.Log;
import android.widget.Toast;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class MyAlarm extends Service {

    String smsNumberToSend, smsTextToSend,currentShiftFrom,currentShiftTo,Branch,currentPersonnel,Designation;

    @Override
    public void onCreate() {
        // TODO Auto-generated method stub

        Toast.makeText(this, "MyAlarmService.onCreate()", Toast.LENGTH_LONG).show();
    }

    @Override
    public IBinder onBind(Intent arg0) {
        // TODO Auto-generated method stub
        Toast.makeText(this, "MyAlarmService.onBind()", Toast.LENGTH_LONG).show();
        return null;
    }

    @Override
    public void onDestroy() {
        // TODO Auto-generated method stub
        super.onDestroy();
        Toast.makeText(this, "MyAlarmService.onDestroy()", Toast.LENGTH_LONG).show();
    }

    @Override
    public void onStart(Intent intent, int startId) {
        // TODO Auto-generated method stub
        super.onStart(intent, startId);

        Bundle bundle = intent.getExtras();
        smsNumberToSend = (String) bundle.getCharSequence("extraSmsNumber");
        smsTextToSend = (String) bundle.getCharSequence("extraSmsText");
        currentShiftFrom = (String) bundle.getCharSequence("currentShiftFrom");
        currentShiftTo = (String) bundle.getCharSequence("currentShiftTo");
        Branch = (String) bundle.getCharSequence("Branch");
        currentPersonnel = (String) bundle.getCharSequence("currentPersonnel");
        Designation= (String) bundle.getCharSequence("Designation");
/*
        Toast.makeText(this, "MyAlarmService.onStart()", Toast.LENGTH_LONG).show();
        Toast.makeText(this,
                "MyAlarmService.onStart() with \n" +
                        "smsNumberToSend = " + smsNumberToSend + "\n" +
                        "smsTextToSend = " + smsTextToSend,
                Toast.LENGTH_LONG).show();
*/

     //   SmsManager smsManager = SmsManager.getDefault();
      //  smsManager.sendTextMessage(smsNumberToSend, null, smsTextToSend, null, null);



        DatabaseHandler db = new DatabaseHandler(this);
        Cursor shift_logs = db.getSummaryPerShift();
        int Poor=0,VeryPoor=0,Average=0,Good=0,Excellent=0;
        if (shift_logs!=null && shift_logs.getCount()!=0 ){

            shift_logs.moveToFirst();

            do {

                if (shift_logs.getInt(3)==1){
                    Poor = shift_logs.getInt(4);
                }else if(shift_logs.getInt(3)==2){
                    VeryPoor = shift_logs.getInt(4);
                }else if (shift_logs.getInt(3)==3){
                    Average = shift_logs.getInt(4);
                }else if(shift_logs.getInt(3)==4){
                    Good = shift_logs.getInt(4);
                }else if(shift_logs.getInt(3)==5){
                    Excellent = shift_logs.getInt(4);
                }
            } while (shift_logs.moveToNext());
        }


  /*      Date dtFrom = new Date();
        Date dtTo = new Date();



        try {
            final DateFormat sdf = new SimpleDateFormat("HH:mm");
            dtFrom = sdf.parse(currentShiftFrom);
            dtTo = sdf.parse(currentShiftTo);

            Log.e("fordtinitialTime1323",new SimpleDateFormat("HH:mm").format(dtFrom));
        } catch (final ParseException e) {
            e.printStackTrace();
        }*/

        String SMSMsg = "Branch : " + Branch + "\n"
                + "Shift Time : " + currentShiftFrom + " - " + currentShiftTo + "\n"
                + "Personnel : " + currentPersonnel + "\n"
                + "Designation : " + Designation + "\n"
                + "Ratings : \n"
                + "Excellent = " + Excellent + "\n"
                + "Good = " + Good  + "\n"
                + "Average = " + Average + "\n"
                + "Poor = " + Poor + "\n"
                + "Very Poor = " + VeryPoor + "";

    //    Toast.makeText(this,SMSMsg, Toast.LENGTH_LONG ).show();
      //  Log.e("contact",smsNumberToSend);
        SmsManager smsManager = SmsManager.getDefault();
        smsManager.sendTextMessage(smsNumberToSend, null, SMSMsg, null, null);

    }

    @Override
    public boolean onUnbind(Intent intent) {
        // TODO Auto-generated method stub
        Toast.makeText(this, "MyAlarmService.onUnbind()", Toast.LENGTH_LONG).show();
        return super.onUnbind(intent);
    }

}