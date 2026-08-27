package com.ramirezeurotowersintl.alejohn.ratingapp;

/**
 * Created by alejohn.ramirez on 6/16/2018.
 */

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.ArrayList;

import de.hdodenhof.circleimageview.CircleImageView;

/**
 * Created by User on 2/12/2018.
 */

public class RecyclerViewAdapter extends RecyclerView.Adapter<RecyclerViewAdapter.ViewHolder> {

    private static final String TAG = "RecyclerViewAdapter";

    //vars
    private ArrayList<String> mNames = new ArrayList<>();
  //  private ArrayList<String> mImageSrc = new ArrayList<>();
  private ArrayList<String> mImageSrc = new ArrayList<>();
    private ArrayList<String> mRateeID = new ArrayList<>();

    private Context mContext;

   public RecyclerViewAdapter(Context context, ArrayList<String> names, ArrayList<String> ImageSrc, ArrayList<String> rateeid) {

        mNames = names;
        mImageSrc = ImageSrc;
        mContext = context;
        mRateeID = rateeid;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_listitem, parent, false);
        return new ViewHolder(view);
    }

 /*   public Bitmap getImage(String base64img) {

      *//*  byte[] decodedString = Base64.decode(base64img, Base64.DEFAULT);

        return BitmapFactory.decodeByteArray(decodedString, 0,decodedString.length);*//*
    }*/

    @Override
    public void onBindViewHolder(ViewHolder holder, @SuppressLint("RecyclerView") final int position) {
        Log.d(TAG, "onBindViewHolder: called.");
    //    Bitmap decodedBitmap = mImageSrc.get(position);

        Glide.with(mContext)
                .asBitmap()
                .load(mImageSrc.get(position))
                .into(holder.image);

        //holder.image.setImageBitmap(BitmapFactory.decodeByteArray(decodedBytes, 0, decodedBytes.length));

      /*  Glide.with(mContext)
                .asBitmap()
                .load(BitmapFactory.decodeByteArray(decodedBytes, 0, decodedBytes.length))
                .into(holder.image);*/

     /*   Picasso.get().load(imageUri).into(holder.image);*/

      //  holder.image.setImageResource(mImageSrc.get(position));

        holder.rateeid = mRateeID.get(position);

        holder.name.setText(mNames.get(position));

     holder.image.setOnClickListener(new View.OnClickListener() {
          @Override
            public void onClick(View view) {

                  Log.d(TAG, "onClick: clicked on an image: " + mNames.get(position));
                  // Toast.makeText(mContext, mNames.get(position), Toast.LENGTH_SHORT).show();
                  Intent intent = new Intent(mContext, MainActivity.class);

                  WebServices webServices = new WebServices();
                  webServices.setDefaults("rateeid" , mRateeID.get(position), mContext );
                  webServices.setDefaults("ratee_name" , mNames.get(position), mContext );
                  webServices.setDefaults("ratee_image" , mImageSrc.get(position) + "", mContext );


              mContext.startActivity(intent);



            }
        });
    }

    @Override
    public int getItemCount() {
        return mImageSrc.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder{

        CircleImageView image;
        TextView name;
        String rateeid;

        public ViewHolder(View itemView) {
            super(itemView);
            image = (CircleImageView) itemView.findViewById(R.id.image_view);
            name = (TextView) itemView.findViewById(R.id.name);
            rateeid ="";
        }
    }
}