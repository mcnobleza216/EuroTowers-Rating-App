package com.ramirezeurotowersintl.alejohn.ratingapp;

import android.app.DatePickerDialog;
import android.app.Dialog;
import android.app.TimePickerDialog;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.app.DialogFragment;
import android.text.format.DateFormat;
import android.util.Log;
import android.widget.DatePicker;
import android.widget.TextView;
import android.widget.TimePicker;



import java.text.DateFormatSymbols;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;



/**
 * Created by alejohn.ramirez on 3/1/2016.
 */
public class DateTimePicker {
    public String test="";

    public static class DatePickerFragment extends DialogFragment
            implements DatePickerDialog.OnDateSetListener,DatePickerDialog.OnDismissListener  {

        private DialogInterface.OnDismissListener onDismissListener;



        public void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
            this.onDismissListener = onDismissListener;
        }


        @Override
        public void onDismiss(DialogInterface dialog) {
            super.onDismiss(dialog);
            if (onDismissListener != null) {
                onDismissListener.onDismiss(dialog);
            }
        }




        @Override
        public Dialog onCreateDialog(Bundle savedInstanceState) {
            // Use the current date as the default date in the picker

            final Calendar c = Calendar.getInstance();

            int  month = c.get(Calendar.MONTH);
            //  }
            int year = c.get(Calendar.YEAR);

            int day = c.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePicker = new DatePickerDialog(getActivity(), this, year, month, day);
            // Create a new instance of DatePickerDialog and return it
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.HONEYCOMB) {
                datePicker.getDatePicker().setCalendarViewShown(false);
            }
            return datePicker;
        }



        public void onDateSet(DatePicker view, int year, int month, int day) {
            // Do something with the date chosen by the user
            final Calendar c = Calendar.getInstance();
            TextView textView = null;
            c.set(Calendar.MONTH, month);
            c.set(Calendar.DATE, day);
            c.set(Calendar.YEAR, year);
            SimpleDateFormat mSDF = new SimpleDateFormat("MMM. dd, yyyy");
            String date = mSDF.format(c.getTime());


            if (this.getTag().equalsIgnoreCase("filterdate")) {

                textView = (TextView) getActivity().findViewById(R.id.txtshift2from);

                textView.setText(date);


            }else if (this.getTag().equalsIgnoreCase("newvisit")){
                textView = (TextView) getActivity().findViewById(R.id.txtshift2from);
                textView.setText(date);
                Log.e("Date",date);
            }






        }
    }

    public static class TimePickerFragment extends DialogFragment
            implements TimePickerDialog.OnTimeSetListener {
        final Calendar c = Calendar.getInstance();
        @Override
        public Dialog onCreateDialog(Bundle savedInstanceState) {
            // Use the current time as the default values for the picker

            int hour = c.get(Calendar.HOUR_OF_DAY);
            int minute = c.get(Calendar.MINUTE);

            // Create a new instance of TimePickerDialog and return it
            return new TimePickerDialog(getActivity(), this, hour, minute,
                    false);
        }

        public void onTimeSet(TimePicker view, int hourOfDay, int minute) {
            // Do something with the time chosen by the user
            TextView textView = (TextView) getActivity().findViewById(Integer.parseInt(this.getTag()));
            c.set(Calendar.HOUR_OF_DAY, hourOfDay);
            c.set(Calendar.MINUTE, minute);
            SimpleDateFormat mSDF = new SimpleDateFormat("hh:mm a");
            String time = mSDF.format(c.getTime());

            textView.setText(time );
            Log.e("time", time);

        }
    }
}
