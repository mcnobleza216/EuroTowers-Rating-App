package com.ramirezeurotowersintl.alejohn.ratingapp;

import java.util.Date;

/**
 * Created by alejohn.ramirez on 7/4/2016.
 */
public class Shifts {
        //private variables
        int _shiftno;
    String _from;
    String _to;
         String _personnel;

        // Empty constructor
        public Shifts(){

        }
        // constructor
        public Shifts(int shiftno, String from, String to, String personnel){
            this._shiftno = shiftno;
            this._from = from;
            this._to = to;
            this._personnel = personnel;
        }

        // constructor
/*    public Branch(String branchname, String designation){
        this._name = branchname;
        this._phone_number = _phone_number;
    }*/
        // getting ID
        public int getShiftNo(){
            return this._shiftno;
        }

        // setting id
        public void setSetShiftNo(int shiftno){
            this._shiftno = shiftno;
        }

        // getting name
        public String getFrom(){
            return this._from;
        }

        // setting name
        public void setFrom(String from){
            this._from = from;
        }

        // getting phone number
        public String getTo(){
            return this._to;
        }

        // setting phone number
        public void setTo(String to){
            this._to = to;
        }

    // getting phone number
    public String getPersonnel(){
        return this._personnel;
    }

    // setting phone number
    public void setPersonnel(String personnel){
        this._personnel = personnel;
    }

    }
