package com.ramirezeurotowersintl.alejohn.ratingapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Environment;
import android.util.Log;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Created by alejohn.ramirez on 7/4/2016.
 */

public class DatabaseHandler extends SQLiteOpenHelper {

    // All Static variables
    // Database Version
    private static final int DATABASE_VERSION = 8;

    // Database Name
    private static final String DATABASE_NAME = "rating_app_db";

    // Contacts table name
    private static final String TABLE_SHIFTS = "tbl_shifts";
    private static final String TABLE_BRANCH_DESIGNATION = "tbl_branch_designation";
    private static final String TABLE_RATING_LOGS = "tbl_rating_logs";



    // Contacts Table Columns names
    private static final String SHIFT_NO = "shiftno";
    private static final String SHIFT_FROM = "shiftfrom";
    private static final String SHIFT_TO = "shiftto";
    private static final String PERSONNEL = "personnel";

    private static final String BRANCH = "branch";
    private static final String DESIGNATION = "designation";
    private static final String SOUND = "sound";
    private static final String HMHS_USER_NAME = "hmhs_user_name";
    private static final String HMHS_PASSWORD = "hmhs_password";

    private static final String OVERRIDE_USER_NAME = "override_user_name";
    private static final String OVERRIDE_PASSWORD = "override_password";

    private static final String SMS_RECIPIENTS = "sms_recipients";
    private static final String EMAIL_RECIPIENTS = "email_recipients";

    private static final String LOG_ID = "log_id";
    private static final String SHIFT_FROM_LOGS = "shiftfrom";
    private static final String SHIFT_TO_LOGS = "shiftto";
    private static final String PERSONNEL_LOGS = "personnel";
    private static final String BRANCH_LOGS = "branch";
    private static final String DESIGNATION_LOGS = "designation";
    private static final String LOG_DATE_TIME = "log_date_time";
    private static final String RATING = "rating";
    private static final String ISUPLOADED = "isuploaded";

/*
5 - Excellent
4 - Good
3 - Average
2 - Poor
1 - Very poor
*/

    public DatabaseHandler(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    // Creating Tables
    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_TABLE_SHIFTS = "CREATE TABLE " + TABLE_SHIFTS + "("
                + SHIFT_NO + " INTEGER PRIMARY KEY," + SHIFT_FROM + " DATETIME,"
                + SHIFT_TO + " DATETIME" + "," + PERSONNEL +" TEXT ) ";

        String CREATE_TABLE_BRANCH = " CREATE TABLE " + TABLE_BRANCH_DESIGNATION +  "" +
        "("+ BRANCH + " TEXT , " +  DESIGNATION + " TEXT, " + SOUND + " NUMERIC, " + HMHS_USER_NAME
        + " TEXT, " + HMHS_PASSWORD + " TEXT , " + OVERRIDE_USER_NAME + " TEXT, " + OVERRIDE_PASSWORD + " TEXT ," +
                SMS_RECIPIENTS + " TEXT , " + EMAIL_RECIPIENTS + " TEXT )  ";

        String CREATE_RATING_LOGS = " CREATE TABLE " + TABLE_RATING_LOGS +  "" +
                "("+ LOG_ID + " INTEGER PRIMARY KEY AUTOINCREMENT  , " +  SHIFT_FROM_LOGS + " TEXT, " + SHIFT_TO_LOGS + " TEXT, " + PERSONNEL_LOGS
                + " TEXT, " + BRANCH_LOGS + " TEXT , " + DESIGNATION_LOGS + " TEXT, " + LOG_DATE_TIME + " TEXT ," +
                RATING + " INTEGER , " + ISUPLOADED + " NUMERIC )  ";


        db.execSQL(CREATE_TABLE_SHIFTS);
        db.execSQL(CREATE_TABLE_BRANCH);
        db.execSQL(CREATE_RATING_LOGS);
    }

    // Upgrading database
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Drop older table if existed
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SHIFTS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_BRANCH_DESIGNATION);
        // Create tables again
        onCreate(db);
    }

public String exportDBtoExcel(){
    SQLiteDatabase db = this.getReadableDatabase();
    Date currentDate  = new Date();
    String  filenameLogs ="RatingLogs_" + new SimpleDateFormat("yyyy-MM-dd HHmmssSSS").format(currentDate) + ".csv";
    try {


    Cursor c = null;

    c = db.rawQuery("select * from " + TABLE_RATING_LOGS, null);
    int rowcount = 0;
    int colcount = 0;

    File sdCardDir = Environment.getExternalStorageDirectory();
    String filename = filenameLogs;
    // the name of the file to export with


    File saveFile = new File(sdCardDir, filename);
    FileWriter fw = new FileWriter(saveFile);
String colValue ="";
    BufferedWriter bw = new BufferedWriter(fw);
    rowcount = c.getCount();
    colcount = c.getColumnCount();
    if (rowcount > 0) {
        c.moveToFirst();

        for (int i = 0; i < colcount; i++) {
            if (i != colcount - 1) {

                bw.write(c.getColumnName(i) + ",");

            } else {

                bw.write(c.getColumnName(i));

            }
        }
        bw.newLine();

        for (int i = 0; i < rowcount; i++) {
            c.moveToPosition(i);

            for (int j = 0; j < colcount; j++) {
                if (c.getString(j)!= null){
                    colValue = c.getString(j).replace(",","/");
                }else
                {
                    colValue = c.getString(j);
                }

                if (j != colcount - 1)
                    bw.write(colValue + ",");
                else
                    bw.write(colValue);
            }
            bw.newLine();
        }
        bw.flush();
        Log.e("Export","Exported Successfully.");

     //  infotext.setText("Exported Successfully.");
    }
} catch (Exception ex) {
        if (db.isOpen()) {
            db.close();
            Log.e("Export",ex.getMessage());
        }
        filenameLogs = "error";
    } finally {

    }
    return filenameLogs;
}




    public Cursor getConfig() {
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query(TABLE_BRANCH_DESIGNATION, new String[] {
                        BRANCH, DESIGNATION,SOUND, HMHS_USER_NAME, HMHS_PASSWORD, OVERRIDE_USER_NAME, OVERRIDE_PASSWORD,
                        SMS_RECIPIENTS, EMAIL_RECIPIENTS },null,
             null, null, null, null, null);
        if (cursor != null)
            cursor.moveToFirst();

        return cursor;
    }

    public Boolean isAdmin(String userName , String passWord) {
        SQLiteDatabase db = this.getReadableDatabase();
        String selectQuery = "SELECT  " + BRANCH + " FROM " + TABLE_BRANCH_DESIGNATION + " WHERE "  + HMHS_USER_NAME + " ='"
                + userName + "' AND " + HMHS_PASSWORD + "='" + passWord + "'";

        Cursor cursor = db.rawQuery(selectQuery, null);
        if (cursor.getCount()!=0) {
            return true;
        }else{
            return false;
        }

    }

    public void saveRating(String Branch, String Designation, String shiftFrom,String shiftTo, String personnel,int rating){
SQLiteDatabase db = this.getReadableDatabase();

Date currentDate  = new Date();

        ContentValues values = new ContentValues();
        values.put(BRANCH_LOGS,Branch);
        values.put(DESIGNATION_LOGS,Designation);
        values.put(SHIFT_FROM_LOGS,shiftFrom);
        values.put(SHIFT_TO_LOGS,shiftTo);
        values.put(PERSONNEL_LOGS,personnel);
        values.put(RATING,rating);
        values.put(LOG_DATE_TIME,  new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").format(currentDate));
        values.put(ISUPLOADED,0);
        // Inserting Row
        db.insert(TABLE_RATING_LOGS  , null, values);
        db.close(); // Closing database connection


    }


public Cursor getSummaryPerShift(){
    SQLiteDatabase db = this.getReadableDatabase();
    String selectQuery = "select branch,designation,personnel,rating,COUNT(rating) as total from tbl_rating_logs where ((log_date_time between strftime('%Y-%m-%d','now','localtime') || ' ' || shiftfrom " +
            " || ':00.000' and strftime('%Y-%m-%d','now','localtime') || ' ' || shiftto || ':00.000') and shiftfrom < shiftto AND (strftime('%Y-%m-%d %H:%m:%S','now','localtime') between strftime('%Y-%m-%d','now','localtime') || ' ' || " +
            "  shiftfrom || ':00.000' and strftime('%Y-%m-%d','now','localtime') || ' ' || shiftto || ':00.000')     ) OR " +
            "  ((log_date_time between strftime('%Y-%m-%d',date('now','-1 day'),'localtime') || ' ' || " +
            "    shiftfrom || ':00.000' and strftime('%Y-%m-%d','now','localtime') || ' ' || shiftto || ':59.999') and shiftfrom > shiftto " +
            " AND (strftime('%Y-%m-%d %H:%m:%S','now','localtime') between strftime('%Y-%m-%d',date('now','-1 day'),'localtime') || ' ' || " +
            " shiftfrom || ':00.000' and strftime('%Y-%m-%d','now','localtime') || ' ' || shiftto || ':00.000') ) group by branch,designation,personnel,rating";

  //  String selectQuery = "select branch,designation,personnel,rating,COUNT(rating) as total from tbl_rating_logs group by branch,designation,personnel,rating";


    Cursor cursor = db.rawQuery(selectQuery, null);

  //  db.close();
    return cursor;

}

    public Boolean isOverride(String userName , String passWord) {
        SQLiteDatabase db = this.getReadableDatabase();
        String selectQuery = "SELECT  " + BRANCH + " FROM " + TABLE_BRANCH_DESIGNATION + " WHERE "  + OVERRIDE_USER_NAME + " ='"
                + userName + "' AND " + OVERRIDE_PASSWORD + "='" + passWord + "'";
        Cursor cursor = db.rawQuery(selectQuery, null);
        if (cursor.getCount()!=0) {
            return true;
        }else{
            return false;
        }
    }


    public Cursor getCurrentShift() {

        SQLiteDatabase db = this.getReadableDatabase();
Date dtcurrentTime = new Date();

    //    final DateFormat  sdf = new SimpleDateFormat("hh:mm a");
        // dtcurrentTime = sdf.parse(currentTime);

     String   currentTime = new SimpleDateFormat("HH:mm").format(dtcurrentTime);
        Log.e("fordtinitialTime1323",new SimpleDateFormat("HH:mm").format(dtcurrentTime));




        String selectQuery = "SELECT "  + SHIFT_NO + "," + SHIFT_FROM + "," +
                             SHIFT_TO + "," + PERSONNEL + " FROM " + TABLE_SHIFTS + " WHERE (('" +
                currentTime + "' >= shiftfrom and '" + currentTime + "' <= shiftto) " +
" and '" + currentTime + "' >= shiftfrom) or (('" + currentTime + "' >= shiftfrom and '" + currentTime + "' <= '24:00' " +
                "and shiftfrom > shiftto) OR ('" + currentTime + "' <= shiftto  and shiftfrom > shiftto))";

//select * from tbl_shifts where (('23:00' >= shiftfrom and '23:00' <= shiftto)
//and '23:00' >= shiftfrom) or (('23:00' >= shiftfrom and '23:00' <= '24:00'  and shiftfrom > shiftto) OR ('23:00' <= shiftto  and shiftfrom > shiftto))

        Cursor cursor = db.rawQuery(selectQuery, null);
     //   if (cursor.getCount()!=0) {
      //      return true;
     //   }else{
         //   return false;
      //  }
        return cursor;
    }


    public Cursor getShifts() {
       // List<Contact> contactList = new ArrayList<Contact>();
        // Select All Query
        String selectQuery = "SELECT  " + SHIFT_NO + "," + SHIFT_FROM + "," + SHIFT_TO + "," +  PERSONNEL + " FROM " + TABLE_SHIFTS;

        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);


        return cursor;
    }


    // Adding new contact
       void addShifts(int shiftno, String from, String to, String personnel) {
        SQLiteDatabase db = this.getWritableDatabase();
Log.e("SHIFT_NO",shiftno +"");
        Log.e("SHIFT_FROM",from);
        Log.e("SHIFT_TO",to);
        Log.e("PERSONNEL",personnel);

           Date dtFrom = new Date();
           Date dtTo = new Date();


           Log.e("dtinitialTime1",from );
           Log.e("dtfinalTime1",to);


           Date dtcurrentTime = new Date();

          // final DateFormat  sdf = new SimpleDateFormat("hh:mm a");
           // dtcurrentTime = sdf.parse(currentTime);


           Log.e("asdasd",new SimpleDateFormat("HH:mm").format(dtcurrentTime));


           try {
               final DateFormat  sdf = new SimpleDateFormat("hh:mm a");
               dtFrom = sdf.parse(from);
               dtTo = sdf.parse(to);

               Log.e("fordtinitialTime1323",new SimpleDateFormat("HH:mm").format(dtFrom));
           } catch (final ParseException e) {
               e.printStackTrace();
           }



        ContentValues values = new ContentValues();
        values.put(SHIFT_NO, shiftno);
        values.put(SHIFT_FROM,new SimpleDateFormat("HH:mm").format(dtFrom));
        values.put(SHIFT_TO,new SimpleDateFormat("HH:mm").format(dtTo));
        values.put(PERSONNEL,personnel);
        // Inserting Row
        db.insert(TABLE_SHIFTS  , null, values);
        db.close(); // Closing database connection
    }

       void SaveBranchDesignation( String branch, String designation, Integer isOn, String hrhs_username ,
                                   String hrhs_password , String override_username ,String override_password,
                                   String sms_recipients, String email_recipients) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(BRANCH, branch);
        values.put(DESIGNATION, designation);
        values.put(SOUND,isOn);
        values.put(HMHS_USER_NAME,hrhs_username);
        values.put(HMHS_PASSWORD,hrhs_password);
        values.put(OVERRIDE_USER_NAME,override_username);
        values.put(OVERRIDE_PASSWORD,override_password);
           values.put(SMS_RECIPIENTS,sms_recipients);
           values.put(EMAIL_RECIPIENTS,email_recipients);
        // Inserting Row
        db.insert(TABLE_BRANCH_DESIGNATION  , null, values);
        db.close(); // Closing database connection
    }


     void clearTables() {
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL("DELETE FROM " + TABLE_SHIFTS);
        db.execSQL("DELETE FROM " + TABLE_BRANCH_DESIGNATION);
    }

}