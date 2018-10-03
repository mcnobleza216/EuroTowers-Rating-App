package com.ramirezeurotowersintl.alejohn.ratingapp;

/**
 * Created by alejohn.ramirez on 7/4/2016.
 */
public class Branch {
    //private variables
    int _id;
    String _branchname;
    String _designation;

    // Empty constructor
    public Branch(){

    }
    // constructor
    public Branch(int id, String branchname, String designation){
        this._id = id;
        this._branchname = branchname;
        this._designation = designation;
    }

    // constructor
/*    public Branch(String branchname, String designation){
        this._name = branchname;
        this._phone_number = _phone_number;
    }*/
    // getting ID
    public int getID(){
        return this._id;
    }

    // setting id
    public void setID(int id){
        this._id = id;
    }

    // getting name
    public String getBranchName(){
        return this._branchname;
    }

    // setting name
    public void setBranchName(String branchname){
        this._branchname = branchname;
    }

    // getting phone number
    public String getDesignation(){
        return this._designation;
    }

    // setting phone number
    public void setDesignation(String designation){
        this._designation = designation;
    }
}