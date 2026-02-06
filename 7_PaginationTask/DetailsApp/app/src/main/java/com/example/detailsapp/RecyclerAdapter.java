package com.example.detailsapp;

import static android.graphics.drawable.GradientDrawable.RECTANGLE;
import static android.widget.LinearLayout.HORIZONTAL;
import static android.widget.LinearLayout.VERTICAL;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class RecyclerAdapter extends RecyclerView.Adapter<RecyclerAdapter.ViewHolder> {
    private Context context;
    private ArrayList<PatientDetails> patientDetailsArrayList;

    public RecyclerAdapter(Context context, ArrayList<PatientDetails> patientDetailsArrayList){
        this.context = context;
        this.patientDetailsArrayList = patientDetailsArrayList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setShape(RECTANGLE);
        int stroke = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 2, context.getResources().getDisplayMetrics());
        int radius = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 0, context.getResources().getDisplayMetrics());
        drawable.setStroke(stroke, ContextCompat.getColor(context, R.color.lgreen));
        drawable.setCornerRadius(radius);

        LinearLayout parentLayout = new LinearLayout(context);
        parentLayout.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        parentLayout.setOrientation(VERTICAL);
        parentLayout.setBackground(drawable);

        CardView cardView = new CardView(context);
        cardView.setRadius(8);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(50, 30, 50, 30);
        cardView.setLayoutParams(layoutParams);

        LinearLayout dataLayout1 = new LinearLayout(context);
        LinearLayout.LayoutParams layoutParams1 = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams1.setMargins(50, 0, 0, 0);
        dataLayout1.setLayoutParams(layoutParams1);
        dataLayout1.setOrientation(HORIZONTAL);

        LinearLayout nameLayout = new LinearLayout(context);
        nameLayout.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        nameLayout.setOrientation(VERTICAL);
        nameLayout.setPadding(10, 20, 10, 20);

        TextView textName = new TextView(context);
        textName.setText("Patient Name ");
        textName.setTypeface(Typeface.DEFAULT_BOLD);
        textName.setTextSize(16);
        textName.setPadding(0, 10, 10, 10);

        TextView textReason = new TextView(context);
        textReason.setText("Admitted Reason ");
        textReason.setTypeface(Typeface.DEFAULT_BOLD);
        textReason.setTextSize(16);
        textReason.setPadding(0, 10, 10, 10);

        TextView textGender = new TextView(context);
        textGender.setText("Gender ");
        textGender.setTypeface(Typeface.DEFAULT_BOLD);
        textGender.setTextSize(16);
        textGender.setPadding(0, 10, 10, 10);

        TextView textDate = new TextView(context);
        textDate.setText("Admitted Date ");
        textDate.setTypeface(Typeface.DEFAULT_BOLD);
        textDate.setTextSize(16);
        textDate.setPadding(0, 10, 10, 10);

        nameLayout.addView(textName);
        nameLayout.addView(textReason);
        nameLayout.addView(textGender);
        nameLayout.addView(textDate);

        LinearLayout dataLayout = new LinearLayout(context);
        LinearLayout.LayoutParams dataParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        dataParams.setMargins(50, 20, 0, 20);
        dataLayout.setLayoutParams(dataParams);
        dataLayout.setOrientation(VERTICAL);
        dataLayout.setPadding(10, 10, 10, 10);

        TextView txt_name = new TextView(context);
        txt_name.setTextSize(16);
        txt_name.setPadding(0, 10, 10, 10);

        TextView txt_reason = new TextView(context);
        txt_reason.setTextSize(16);
        txt_reason.setPadding(0, 10, 10, 10);

        TextView txt_gender = new TextView(context);
        txt_gender.setTextSize(16);
        txt_gender.setPadding( 0, 10, 10, 10);

        TextView txt_date = new TextView(context);
        txt_date.setTextSize(16);
        txt_date.setPadding(0, 10, 10, 10);

        dataLayout.addView(txt_name);
        dataLayout.addView(txt_reason);
        dataLayout.addView(txt_gender);
        dataLayout.addView(txt_date);

        dataLayout1.addView(nameLayout);
        dataLayout1.addView(dataLayout);

        cardView.addView(dataLayout1);

        parentLayout.addView(cardView);

        return new ViewHolder(parentLayout, cardView,  txt_name, txt_reason, txt_gender, txt_date);

    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        PatientDetails patientDetails = patientDetailsArrayList.get(position);
        holder.txt_name.setText(patientDetails.getPatientName());
        holder.txt_reason.setText(patientDetails.getAdmittedReason());
        holder.txt_gender.setText(patientDetails.getGender());
        holder.txt_date.setText(patientDetails.getAdmittedDate());

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(context, PatientDetailsActivity.class);
                intent.putExtra("patientID", patientDetails.getPatientID());
                intent.putExtra("patientName", patientDetails.getPatientName());
                intent.putExtra("patientAge", patientDetails.getPatientAge());
                intent.putExtra("gender", patientDetails.getGender());
                intent.putExtra("admittedDate", patientDetails.getAdmittedDate());
                intent.putExtra("admittedReason", patientDetails.getAdmittedReason());
                intent.putExtra("attenderName", patientDetails.getAttenderName());
                intent.putExtra("doctorName", patientDetails.getDoctorName());
                intent.putExtra("hospitalName", patientDetails.getHospitalName());
                intent.putExtra("patientStatus", patientDetails.getPatientStatus());
                context.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return patientDetailsArrayList.size();
    }

    public void setFilteredList(ArrayList<PatientDetails> patientDetails){
        this.patientDetailsArrayList = patientDetails;
        notifyDataSetChanged();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        LinearLayout parentLayout;
        CardView cardView;
        TextView txt_name, txt_reason, txt_gender, txt_date;

        public ViewHolder(LinearLayout parentLayout, CardView cardView, TextView txt_name, TextView txt_reason, TextView txt_gender, TextView txt_date){
            super(parentLayout);
            this.parentLayout = parentLayout;
            this.cardView = cardView;
            this.txt_name = txt_name;
            this.txt_reason = txt_reason;
            this.txt_gender = txt_gender;
            this.txt_date = txt_date;
        }
    }
}

