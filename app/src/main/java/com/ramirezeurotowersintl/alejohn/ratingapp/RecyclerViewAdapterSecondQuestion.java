package com.ramirezeurotowersintl.alejohn.ratingapp;

/**
 * Created by alejohn.ramirez on 6/16/2018.
 */

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.ArrayList;

//import com.bumptech.glide.Glide;

/**
 * Created by User on 2/12/2018.
 */

public class RecyclerViewAdapterSecondQuestion extends RecyclerView.Adapter<RecyclerViewAdapterSecondQuestion.ViewHolder> {

    private static final String TAG = "RecyclerViewAdapterSecondQuestion";
private String feedBacks = "";
    //vars
    private ArrayList<String> mFeedbacks = new ArrayList<>();
    private ArrayList<String> mImageUrls = new ArrayList<>();

    private ArrayList<Integer> imgInts = new ArrayList<>();
    private ArrayList<String> mFeedbackID = new ArrayList<>();
    private ArrayList<String> mSubtitle = new ArrayList<>();
    private Context mContext;

    public RecyclerViewAdapterSecondQuestion(Context context, ArrayList<String> feedbacks,
                                             ArrayList<String> ImageUrls, ArrayList<String> feedbackid,
                                             ArrayList<String> subtitle) {
        mFeedbacks = feedbacks;
        mImageUrls = ImageUrls;
        mContext = context;
        mFeedbackID = feedbackid;
        mSubtitle = subtitle;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_listitem_with_checkbox, parent, false);
        return new ViewHolder(view);
    }

    public int getImage(String imageName) {

        Integer drawableResourceId =   mContext.getResources().getIdentifier(imageName, "drawable", mContext.getPackageName());

        return drawableResourceId;
    }
    @Override
    public void onBindViewHolder(ViewHolder holder, @SuppressLint("RecyclerView") final int position) {
      //  Log.d(TAG, "onBindViewHolder: called.");


        Glide.with(mContext)
                .asBitmap()
                .load(getImage(mImageUrls.get(position)))
                .into(holder.image);

        //holder.image.setImageResource(mImageUrls.get(position));
        holder.subtitle.setText(mSubtitle.get(position));
        holder.feedbackid = mFeedbackID.get(position);

        holder.feedback.setText(mFeedbacks.get(position));
        holder.feedback.setTag(mFeedbackID.get(position));
        holder.feedback.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener()
        {
        @Override
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked)
        {
             if ( isChecked )
             {

                 // perform logic
                 feedBacks = feedBacks + ",|" + mFeedbackID.get(position) + "|";
             }else{
                 feedBacks = feedBacks.replace(",|" + mFeedbackID.get(position) + "|","");
             }

             Log.e("feed",feedBacks);
             WebServices webServices = new WebServices();

             webServices.setDefaults("FeedbackID",feedBacks , mContext);


         }
     });
    }

    @Override
    public int getItemCount() {
        return mImageUrls.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder  {

        ImageView image;
        CheckBox feedback;
        String feedbackid;
        TextView subtitle;
        public ViewHolder(View itemView) {
            super(itemView);
            image = (ImageView) itemView.findViewById(R.id.image_view_IconOption);
            feedback = (CheckBox) itemView.findViewById(R.id.chkOption);
            feedbackid ="";
            subtitle = (TextView) itemView.findViewById(R.id.subtitle);
        }

    }
}