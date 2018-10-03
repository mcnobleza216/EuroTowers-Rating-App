package com.ramirezeurotowersintl.alejohn.ratingapp;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.database.Cursor;
import android.support.v4.app.DialogFragment;
import android.support.v7.app.AlertDialog;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.text.Editable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class SetupActivity extends AppCompatActivity  {
    EditText txtPersonnel1 ;
    EditText txtPersonnel2  ;
    EditText txtPersonnel3  ;
    TextView txtShiftFrom1 ;
    TextView txtShiftFrom2  ;
    TextView txtShiftFrom3   ;
    TextView txtShiftTo1 ;
    TextView txtShiftTo2  ;
    TextView txtShiftTo3   ;
    Spinner spnBranch;
    Spinner spnDesignation;
    Switch swSound ;

    TextView lblHMHS_UserName,lblHMHS_Password   ;
    EditText txtSMSRecipients, txtEmailRecipients, txtHMHS_UserName, txtHMHS_Password,
    txtOverrideUsername , txtOverridePassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_setup);
        Intent intent  = getIntent();
   String UserType = intent.getStringExtra("USERTYPE");


        swSound = (Switch)  findViewById(R.id.swtSound);
         spnBranch = (Spinner) findViewById(R.id.spnBranch);
         spnDesignation = (Spinner) findViewById(R.id.spnDesignation);
        Resources res = getResources();
        String[] strbranches = res.getStringArray(R.array.branch);
        String[] strdesignation = res.getStringArray(R.array.designation);
        ArrayAdapter<String> branchadapter = new ArrayAdapter<String>(this, R.layout.spinner_item,strbranches);
        ArrayAdapter<String> designationadapter = new ArrayAdapter<String>(this, R.layout.spinner_item,strdesignation);

        spnBranch.setAdapter(branchadapter);
        spnDesignation.setAdapter(designationadapter);

        txtPersonnel1  = (EditText) findViewById(R.id.txtPersonnel1) ;
        txtPersonnel2  = (EditText) findViewById(R.id.txtPersonnel2) ;
        txtPersonnel3  = (EditText) findViewById(R.id.txtPersonnel3) ;

        txtShiftFrom1  = (TextView) findViewById(R.id.txtshift1from) ;
        txtShiftFrom2  = (TextView) findViewById(R.id.txtshift2from) ;
        txtShiftFrom3  = (TextView) findViewById(R.id.txtshift3from) ;
        txtShiftTo1  = (TextView) findViewById(R.id.txtshift1to) ;
        txtShiftTo2  = (TextView) findViewById(R.id.txtshift2to) ;
        txtShiftTo3  = (TextView) findViewById(R.id.txtshift3to) ;

        txtSMSRecipients = (EditText) findViewById(R.id.txtSMSRecipients);
        txtEmailRecipients = (EditText) findViewById(R.id.txtEmailRecipients);
        txtHMHS_UserName = (EditText) findViewById(R.id.txtHMHSusername);
        txtHMHS_Password = (EditText) findViewById(R.id.txtHMHSpassword);
        txtOverrideUsername = (EditText) findViewById(R.id.txtOverrideusername);
        txtOverridePassword = (EditText) findViewById(R.id.txtOverridepassword);

        lblHMHS_UserName = (TextView) findViewById(R.id.lblHMHSusername);
        lblHMHS_Password = (TextView) findViewById(R.id.lblHMHSpassword);


      /*  if (UserType.equalsIgnoreCase("SUPER ADMIN")){

        } else*/
        if (UserType.equalsIgnoreCase("ADMIN")){
            spnBranch.setEnabled(false);
            spnDesignation.setEnabled(false);
        }else if (UserType.equalsIgnoreCase("OVERRIDER")){
            spnBranch.setEnabled(false);
            spnDesignation.setEnabled(false);
            txtHMHS_UserName.setVisibility(View.GONE);
            txtHMHS_Password.setVisibility(View.GONE);
            lblHMHS_UserName.setVisibility(View.GONE);
            lblHMHS_Password.setVisibility(View.GONE);
            txtOverrideUsername.setEnabled(false);
            txtOverridePassword.setEnabled(false);
            txtSMSRecipients.setEnabled(false);
            txtEmailRecipients.setEnabled(false);
        }


        DatabaseHandler db = new DatabaseHandler(this);

    //    Button btnUpdate = (Button) findViewById(R.id.b)

        //db.addShifts(1,"2", "3", "4");
        LoadConfig();
    }


        public void showTimePickerDialog(View v) {
            DialogFragment newFragment = new DateTimePicker.TimePickerFragment();
            newFragment.show(getSupportFragmentManager(),v.getId() +"");
        }

    public void UpdateConfig(View view){
       // SimpleDateFormat dateFormat = new SimpleDateFormat("HH:mm:ss");
    //   Time time = (Time) txtShiftFrom1.getText() ;
     //   String time = "15:30:18";
     //   DateFormat sdf = new SimpleDateFormat("hh:mm:ss");
      //  Date date = sdf.parse(time);
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        if (txtHMHS_UserName.getText().toString().equals("")){
            builder.setTitle("Message");
            builder.setMessage("Please input admin user name");
            builder.setPositiveButton("OK", new DialogInterface.OnClickListener() {
                public void onClick(DialogInterface dialog, int id) {

                    txtHMHS_UserName.requestFocus();

                }
            });
            AlertDialog alert = builder.create();
            alert.show();
          return;
        }else  if (txtHMHS_Password.getText().toString().equals("")){
            builder.setTitle("Message");
            builder.setMessage("Please input admin password");
            builder.setPositiveButton("OK", new DialogInterface.OnClickListener() {
                public void onClick(DialogInterface dialog, int id) {

                    txtHMHS_Password.requestFocus();
                }
            });
            AlertDialog alert = builder.create();
            alert.show();
            return;
        }else  if (txtOverrideUsername.getText().toString().equals("")){
            builder.setTitle("Message");
            builder.setMessage("Please input override user name");
            builder.setPositiveButton("OK", new DialogInterface.OnClickListener() {
                public void onClick(DialogInterface dialog, int id) {

                    txtOverrideUsername.requestFocus();
                }
            });
            AlertDialog alert = builder.create();
            alert.show();
            return;
        }else  if (txtOverridePassword.getText().toString().equals("")){
            builder.setTitle("Message");
            builder.setMessage("Please input override password");
            builder.setPositiveButton("OK", new DialogInterface.OnClickListener() {
                public void onClick(DialogInterface dialog, int id) {

                    txtOverridePassword.requestFocus();
                }
            });
            AlertDialog alert = builder.create();
            alert.show();
            return;
        }



        String ShiftFrom1 =  txtShiftFrom1.getText().toString().trim() ;
        String ShiftFrom2 =  txtShiftFrom2.getText().toString().trim() ;
        String ShiftFrom3 =  txtShiftFrom3.getText().toString().trim() ;

        String ShiftTo1 =  txtShiftTo1.getText().toString().trim() ;
        String ShiftTo2 =  txtShiftTo2.getText().toString().trim() ;
        String ShiftTo3 =  txtShiftTo3.getText().toString().trim() ;

       if (ShiftFrom1.equals("00:00")==false) {
          ShiftFrom1 = ShiftFrom1.substring(0, 5) + ":00 " + ShiftFrom1.substring(6, 8);
       }
        if (ShiftFrom2.equals("00:00")==false) {
            ShiftFrom2 = ShiftFrom2.substring(0, 5) + ":00 " + ShiftFrom2.substring(6, 8);
        }

        if (ShiftFrom3.equals("00:00")==false) {
            ShiftFrom3 = ShiftFrom3.substring(0, 5) + ":00 " + ShiftFrom3.substring(6, 8);
        }
        if (ShiftTo1.equals("00:00")==false) {
            ShiftTo1 = ShiftTo1.substring(0, 5) + ":00 " + ShiftTo1.substring(6, 8);
        }
        if (ShiftTo2.equals("00:00")==false) {
            ShiftTo2 = ShiftTo2.substring(0, 5) + ":00 " + ShiftTo2.substring(6, 8);
        }
        if (ShiftTo3.equals("00:00")==false) {
            ShiftTo3 = ShiftTo3.substring(0, 5) + ":00 " + ShiftTo3.substring(6, 8);
        }

 /*       String time = "03:30 PM";
        DateFormat formatter = new SimpleDateFormat("hh:mm:ss");
        Log.e("newval" , time.substring(0,5) + ":00 " + time.substring(6,8));
        try {
            Date dtcurrentTime = formatter.parse(time);
            Log.e("dtinitialTime1",formatter.format(dtcurrentTime) );
        } catch (ParseException e) {
            e.printStackTrace();
        }
*/


/*
        try {
            if (isTimeBetweenTwoTime(ShiftFrom2,ShiftTo2,ShiftFrom1)==true)
            {
                Toast.makeText(this,"Invalid Shift Dates", Toast.LENGTH_SHORT);
                return;
            }

            if (isTimeBetweenTwoTime(ShiftFrom2,ShiftTo2,ShiftFrom1)==true)
            {
                Toast.makeText(this,"Invalid Shift Dates", Toast.LENGTH_SHORT);
                return;
            }

            if (isTimeBetweenTwoTime(ShiftFrom2,ShiftTo2,ShiftFrom1)==true)
            {
                Toast.makeText(this,"Invalid Shift Dates", Toast.LENGTH_SHORT);
                return;
            }


        } catch (ParseException e) {
            e.printStackTrace();
        }*/






        Integer isOn ;
        DatabaseHandler db = new DatabaseHandler(this);
        if(swSound.isChecked()){
            isOn = 1;
        }
        else {
            isOn = 0;
        }
        db.clearTables();
      db.SaveBranchDesignation(spnBranch.getSelectedItem().toString().trim(),spnDesignation.getSelectedItem().toString().trim(), isOn,txtHMHS_UserName.getText().toString().trim(),
              txtHMHS_Password.getText().toString().trim(),txtOverrideUsername.getText().toString().trim(), txtOverridePassword.getText().toString().trim(),
              txtSMSRecipients.getText().toString().trim().trim(), txtEmailRecipients.getText().toString().trim().trim());
      //  db.addShifts(1,"2", "3", "4");
      // db.addShifts(1,txtShiftFrom1.getText().toString().trim(), txtShiftTo1.getText().toString().trim(), txtPersonnel1.getText().toString().trim());
        db.addShifts(1, txtShiftFrom1.getText().toString().trim(), txtShiftTo1.getText().toString().trim(), txtPersonnel1.getText().toString().trim());
        db.addShifts(2,  txtShiftFrom2.getText().toString().trim(), txtShiftTo2.getText().toString().trim(), txtPersonnel2.getText().toString().trim());
        db.addShifts(3,  txtShiftFrom3.getText().toString().trim(), txtShiftTo3.getText().toString().trim(), txtPersonnel3.getText().toString().trim());
;
        builder.setTitle("Settings");
        builder.setMessage("Update Successfully");
        builder.setPositiveButton("OK", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int id) {
                // FIRE ZE MISSILES!

            }
        });
        AlertDialog alert = builder.create();
        alert.show();

    }


    public void LoadConfig(){
        DatabaseHandler db = new DatabaseHandler(this);
     Cursor config =   db.getConfig();

        if ( config.getCount() != 0) {
            Log.e("config", config.getCount() + "");






            txtHMHS_UserName.setText(config.getString(3));
            txtHMHS_Password.setText(config.getString(4));
            txtOverrideUsername.setText(config.getString(5));
            txtOverridePassword.setText(config.getString(6));
            txtSMSRecipients.setText(config.getString(7));
            txtEmailRecipients.setText(config.getString(8));
            if (config.getString(2).equals(("1"))) {
                swSound.setChecked(true);

            }else{

                swSound.setChecked(false);
            }


            spnBranch.setSelection(((ArrayAdapter<String>) spnBranch.getAdapter()).getPosition(config.getString(0)));
            spnDesignation.setSelection(((ArrayAdapter<String>) spnDesignation.getAdapter()).getPosition(config.getString(1)));
            Date  dtFrom =  new Date();
            Date  dtTo = new Date();
            final DateFormat  sdf = new SimpleDateFormat("HH:mm");
        Cursor shifts =   db.getShifts();

        shifts.move(1);
            try {
                dtFrom = sdf.parse(shifts.getString(1));
                dtTo = sdf.parse(shifts.getString(2));
                Log.e("fordtinitialTime1323",new SimpleDateFormat("hh:mm a").format(dtFrom));
            } catch (final ParseException e) {
                e.printStackTrace();
            }
        txtShiftFrom1.setText(new SimpleDateFormat("hh:mm a").format(dtFrom));
        txtShiftTo1.setText(new SimpleDateFormat("hh:mm a").format(dtTo));
        txtPersonnel1.setText(shifts.getString(3));
        Log.e("shift", shifts.getString(0));
        shifts.move(1);
            try {
                dtFrom = sdf.parse(shifts.getString(1));
                dtTo = sdf.parse(shifts.getString(2));
                Log.e("fordtinitialTime1323",new SimpleDateFormat("hh:mm a").format(dtFrom));
            } catch (final ParseException e) {
                e.printStackTrace();
            }
        txtShiftFrom2.setText(new SimpleDateFormat("hh:mm a").format(dtFrom));
        txtShiftTo2.setText(new SimpleDateFormat("hh:mm a").format(dtTo));
        txtPersonnel2.setText(shifts.getString(3));
        Log.e("shift", shifts.getString(0));
        shifts.move(1);
            try {
                dtFrom = sdf.parse(shifts.getString(1));
                dtTo = sdf.parse(shifts.getString(2));
                Log.e("fordtinitialTime1323",new SimpleDateFormat("hh:mm a").format(dtFrom));
            } catch (final ParseException e) {
                e.printStackTrace();
            }
        txtShiftFrom3.setText(new SimpleDateFormat("hh:mm a").format(dtFrom));
        txtShiftTo3.setText(new SimpleDateFormat("hh:mm a").format(dtTo));
        txtPersonnel3.setText(shifts.getString(3));
        Log.e("shift", shifts.getString(0));
        }
/*
        if (shifts.moveToFirst()) {
            do {
                Contact contact = new Contact();
                contact.setID(Integer.parseInt(cursor.getString(0)));
                contact.setName(cursor.getString(1));
                contact.setPhoneNumber(cursor.getString(2));
                // Adding contact to list
                contactList.add(contact);
            } while (cursor.moveToNext());
        }
        */

    }

    public void export(View view){
        DatabaseHandler db = new DatabaseHandler(getBaseContext());
        String exportStatus =db.exportDBtoExcel();
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
      if (exportStatus.equals("error"))
      {
          builder.setTitle("Exporting Error");
         builder.setMessage("There's an error in exporting logs");

      }else{
          builder.setTitle("Exporting Successfully");
          builder.setMessage("File Name : " + exportStatus );

      }
        AlertDialog alert = builder.create();
        alert.show();
        //   SQLiteDatabase db = this.getReadableDatabase();

        // SQLiteDatabase sqldb = controller.getReadableDatabase(); //My Database class


    }

    public static boolean isTimeBetweenTwoTime(String initialTime, String finalTime, String currentTime) throws ParseException {
        Date dtinitialTime = new Date();
        Date dtfinalTime = new Date();
        Date dtcurrentTime = new Date();

        Log.e("dtinitialTime1",initialTime );
        Log.e("dtfinalTime1",finalTime);
        Log.e("dtcurrentTime1",currentTime );

        DateFormat formatter = new SimpleDateFormat("hh:mm:ss");
        try {
            dtinitialTime = formatter.parse(initialTime);
            dtfinalTime = formatter.parse(finalTime);
            dtcurrentTime = formatter.parse(currentTime);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        Log.e("dtinitialTime",formatter.format(dtinitialTime) );
        Log.e("dtfinalTime",formatter.format(dtfinalTime) );
        Log.e("dtcurrentTime",formatter.format(dtcurrentTime) );
        initialTime = formatter.format(dtinitialTime).toString();
        finalTime = formatter.format(dtfinalTime).toString();
        currentTime = formatter.format(dtcurrentTime).toString();


        String reg = "^([0-1][0-9]|2[0-3]):([0-5][0-9]):([0-5][0-9])$";
        if (initialTime.matches(reg) && finalTime.matches(reg) && currentTime.matches(reg)) {
            boolean valid = false;
            //Start Time
            java.util.Date inTime = new SimpleDateFormat("HH:mm:ss").parse(initialTime);
            Calendar calendar1 = Calendar.getInstance();
            calendar1.setTime(inTime);

            //Current Time
            java.util.Date checkTime = new SimpleDateFormat("HH:mm:ss").parse(currentTime);
            Calendar calendar3 = Calendar.getInstance();
            calendar3.setTime(checkTime);

            //End Time
            java.util.Date finTime = new SimpleDateFormat("HH:mm:ss").parse(finalTime);
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTime(finTime);

            if (finalTime.compareTo(initialTime) < 0) {
                calendar2.add(Calendar.DATE, 1);
                calendar3.add(Calendar.DATE, 1);
            }

            java.util.Date actualTime = calendar3.getTime();
            if ((actualTime.after(calendar1.getTime()) || actualTime.compareTo(calendar1.getTime()) == 0)
                    && actualTime.before(calendar2.getTime())) {
                valid = true;
            }
            return valid;
        } else {
            throw new IllegalArgumentException("Not a valid time, expecting HH:MM:SS format");
        }

    }

}
