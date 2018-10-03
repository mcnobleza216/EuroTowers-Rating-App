package com.ramirezeurotowersintl.alejohn.ratingapp;

/**
 * Created by alejohn.ramirez on 6/16/2018.
 */
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

//import com.bumptech.glide.Glide;

import java.util.ArrayList;

import de.hdodenhof.circleimageview.CircleImageView;

import static android.support.v4.content.ContextCompat.startActivity;

/**
 * Created by User on 2/12/2018.
 */

public class RecyclerViewAdapter extends RecyclerView.Adapter<RecyclerViewAdapter.ViewHolder> {

    private static final String TAG = "RecyclerViewAdapter";

    //vars
    private ArrayList<String> mNames = new ArrayList<>();
    private ArrayList<Integer> mImageUrls = new ArrayList<>();
    private ArrayList<String> mRateeID = new ArrayList<>();
    private Context mContext;

    public RecyclerViewAdapter(Context context, ArrayList<String> names, ArrayList<Integer> imageUrls,ArrayList<String> rateeid) {
        mNames = names;
        mImageUrls = imageUrls;
        mContext = context;
        mRateeID = rateeid;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_listitem, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, final int position) {
        Log.d(TAG, "onBindViewHolder: called.");


      // Glide.with(mContext)
           //    .asBitmap()
            //  .load(mImageUrls.get(position))
            //   .into(holder.image);

       holder.image.setImageResource(mImageUrls.get(position));

        holder.rateeid = mRateeID.get(position);

        holder.name.setText(mNames.get(position));

     holder.image.setOnClickListener(new View.OnClickListener() {
          @Override
            public void onClick(View view) {
              Log.d(TAG, "onClick: clicked on an image: " + mNames.get(position));

             // Toast.makeText(mContext, mNames.get(position), Toast.LENGTH_SHORT).show();
             Intent intent = new Intent(mContext, MainActivity.class);
    /*           Bundle bundle = new Bundle();
              bundle.putCharSequence("ratee_id", mRateeID.get(position));
              bundle.putCharSequence("ratee_name", mNames.get(position));
              bundle.putInt("ratee_image", mImageUrls.get(position));
              intent.putExtras(bundle);
*/


              WebServices webServices = new WebServices();

              webServices.setDefaults("rateeid" , mRateeID.get(position), mContext );
              webServices.setDefaults("ratee_name" , mNames.get(position), mContext );
              webServices.setDefaults("ratee_image" , mImageUrls.get(position) + "", mContext );


              mContext.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return mImageUrls.size();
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