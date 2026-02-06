package com.example.registrationapp;

import static android.graphics.drawable.GradientDrawable.RECTANGLE;
import static android.graphics.drawable.GradientDrawable.RING;
import static android.widget.LinearLayout.HORIZONTAL;
import static android.widget.LinearLayout.VERTICAL;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class RecyclerAdapter extends RecyclerView.Adapter<RecyclerAdapter.ViewHolder> {
    private Context context;
    private ArrayList<Employee> employeeList;

    public RecyclerAdapter(Context context, ArrayList<Employee> employeeList){
        this.context = context;
        this.employeeList = employeeList;
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType){
        GradientDrawable drawable = new GradientDrawable();
        drawable.setShape(RECTANGLE);
        int stroke = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 2, context.getResources().getDisplayMetrics());
        int radius = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 0, context.getResources().getDisplayMetrics());
        drawable.setStroke(stroke, ContextCompat.getColor(context, R.color.lviolet));
        drawable.setCornerRadius(radius);

        GradientDrawable data_drawable = new GradientDrawable();
        data_drawable.setShape(RECTANGLE);
        int data_stroke = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 2, context.getResources().getDisplayMetrics());
        int data_radius = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 0, context.getResources().getDisplayMetrics());
        data_drawable.setStroke(data_stroke, ContextCompat.getColor(context, R.color.lviolet));
        data_drawable.setColor(ContextCompat.getColor(context, R.color.lash));
        drawable.setCornerRadius(data_radius);

        GradientDrawable bg_drawable_name = new GradientDrawable();
        bg_drawable_name.setShape(RECTANGLE);
        bg_drawable_name.setColor(ContextCompat.getColor(context, R.color.lviolet));

        GradientDrawable bg_drawable_image;
        bg_drawable_image = new GradientDrawable();
        bg_drawable_image.setShape(RING);
        float img_radius = TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 90, context.getResources().getDisplayMetrics());
        bg_drawable_image.setCornerRadii(new float[]{img_radius, img_radius, img_radius, img_radius, 0f, 0f, 0f, 0f});

        LinearLayout parentLayout = new LinearLayout(context);
        LinearLayout.LayoutParams parentLayoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
        parentLayoutParams.setMargins(30, 0, 30, 0);
        parentLayout.setLayoutParams(parentLayoutParams);
        parentLayout.setOrientation(VERTICAL);

        CardView cardView = new CardView(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(40, 30, 40, 20);
        cardView.setLayoutParams(layoutParams);
        cardView.setRadius(15);

        LinearLayout dataLayout = new LinearLayout(context);
        LinearLayout.LayoutParams dataLayoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
        dataLayoutParams.setMargins(0, 0, 0, 30);
        dataLayout.setLayoutParams(dataLayoutParams);
        dataLayout.setOrientation(VERTICAL);
        dataLayout.setGravity(Gravity.CENTER_HORIZONTAL);

        LinearLayout nameLayout = new LinearLayout(context);
        LinearLayout.LayoutParams nameLayoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        nameLayout.setLayoutParams(nameLayoutParams);
        nameLayout.setOrientation(VERTICAL);
        nameLayout.setGravity(Gravity.CENTER_HORIZONTAL);
        nameLayout.setBackground(bg_drawable_name);

        CardView imageView = new CardView(context);
        LinearLayout.LayoutParams imageCardviewLayoutParams = new LinearLayout.LayoutParams(300, 300);
        imageCardviewLayoutParams.setMargins(0, 10, 0, 10);
        imageView.setLayoutParams(imageCardviewLayoutParams);
        imageView.setCardElevation(8);
        imageView.setBackgroundResource(R.drawable.baseline_person_pin_24);
        imageView.setRadius(360);

        TextView edt_name = new TextView(context);
        LinearLayout.LayoutParams edt_name_params = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        edt_name.setLayoutParams(edt_name_params);
        edt_name.setPadding(20, 0, 20, 0);
        edt_name.setGravity(Gravity.CENTER);
        edt_name.setTypeface(Typeface.DEFAULT_BOLD);
        edt_name.setTextColor(ContextCompat.getColor(context, R.color.white));
        edt_name.setTextSize(19);

        TextView edt_qualification = new TextView(context);
        edt_qualification.setPadding(20, 10, 20, 0);
        edt_qualification.setGravity(Gravity.CENTER);
        edt_qualification.setTextSize(18);
        edt_qualification.setTextColor(ContextCompat.getColor(context, R.color.white));

        TextView edt_designation = new TextView(context);
        edt_designation.setPadding(20, 0, 20, 40);
        edt_designation.setGravity(Gravity.CENTER);
        edt_designation.setTextColor(ContextCompat.getColor(context, R.color.white));

        nameLayout.addView(imageView);
        nameLayout.addView(edt_name);
        nameLayout.addView(edt_qualification);
        nameLayout.addView(edt_designation);

        LinearLayout idLayout = new LinearLayout(context);
        LinearLayout.LayoutParams idParams2 = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        idParams2.setMargins(70, 60, 60, 20);
        idLayout.setLayoutParams(idParams2);
        idLayout.setOrientation(HORIZONTAL);
        idLayout.setGravity(Gravity.CENTER);

        ImageView idImage = new ImageView(context);
        idImage.setImageResource(R.drawable.round_person_pin_circle_24);
        LinearLayout.LayoutParams idImageParams = new LinearLayout.LayoutParams(80, 80);
        idImage.setLayoutParams(idImageParams);

        LinearLayout idLayout1 = new LinearLayout(context);
        LinearLayout.LayoutParams idParams1 = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        idParams1.setMargins(40, 0, 40, 0);
        idLayout1.setLayoutParams(idParams1);
        idLayout1.setOrientation(VERTICAL);

        TextView txt_id = new TextView(context);
        txt_id.setText("Emp id ");
        txt_id.setTextSize(14);
        LinearLayout.LayoutParams textIdParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        txt_id.setLayoutParams(textIdParams);
        txt_id.setAllCaps(true);
        txt_id.setTypeface(Typeface.DEFAULT_BOLD);

        TextView edt_id = new TextView(context);
        LinearLayout.LayoutParams edt_id_params = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
        edt_id.setLayoutParams(edt_id_params);
        edt_id.setPadding(0, 20, 0, 10);
        edt_id.setTextColor(context.getColor(R.color.violet));

        idLayout1.addView(txt_id);
        idLayout1.addView(edt_id);

        idLayout.addView(idImage);
        idLayout.addView(idLayout1);

        LinearLayout emailLayout = new LinearLayout(context);
        LinearLayout.LayoutParams idParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        idParams.setMargins(70, 30, 60, 20);
        emailLayout.setLayoutParams(idParams);
        emailLayout.setOrientation(HORIZONTAL);
        emailLayout.setGravity(Gravity.CENTER);

        ImageView emailImage = new ImageView(context);
        emailImage.setImageResource(R.drawable.baseline_email_24);
        emailImage.setLayoutParams(idImageParams);

        LinearLayout emailLayout1 = new LinearLayout(context);
        emailLayout1.setLayoutParams(idParams1);
        emailLayout1.setOrientation(VERTICAL);

        TextView txt_email = new TextView(context);
        txt_email.setText("Email ");
        txt_email.setTextSize(14);
        textIdParams.setMarginEnd(30);
        txt_email.setLayoutParams(textIdParams);
        txt_email.setAllCaps(true);
        txt_email.setTypeface(Typeface.DEFAULT_BOLD);

        TextView edt_email = new TextView(context);
        edt_email.setLayoutParams(edt_id_params);
        edt_email.setTextColor(context.getColor(R.color.violet));
        edt_email.setPadding(0, 20, 0, 10);

        emailLayout1.addView(txt_email);
        emailLayout1.addView(edt_email);

        emailLayout.addView(emailImage);
        emailLayout.addView(emailLayout1);

        LinearLayout phoneLayout = new LinearLayout(context);
        phoneLayout.setLayoutParams(idParams);
        phoneLayout.setOrientation(HORIZONTAL);
        phoneLayout.setGravity(Gravity.CENTER);

        ImageView phoneImage = new ImageView(context);
        phoneImage.setImageResource(R.drawable.outline_call_24);
        phoneImage.setLayoutParams(idImageParams);

        LinearLayout phoneLayout1 = new LinearLayout(context);
        phoneLayout1.setLayoutParams(idParams1);
        phoneLayout1.setOrientation(VERTICAL);

        TextView txt_phone = new TextView(context);
        txt_phone.setText("Phone ");
        txt_phone.setTextSize(14);
        textIdParams.setMarginEnd(30);
        txt_phone.setAllCaps(true);
        txt_phone.setLayoutParams(textIdParams);
        txt_phone.setTypeface(Typeface.DEFAULT_BOLD);

        TextView edt_phone = new TextView(context);
        edt_phone.setLayoutParams(edt_id_params);
        edt_phone.setTextColor(context.getColor(R.color.violet));
        edt_phone.setPadding(0, 20, 0, 10);

        phoneLayout1.addView(txt_phone);
        phoneLayout1.addView(edt_phone);

        phoneLayout.addView(phoneImage);
        phoneLayout.addView(phoneLayout1);

        LinearLayout dobLayout = new LinearLayout(context);
        dobLayout.setLayoutParams(idParams);
        dobLayout.setOrientation(HORIZONTAL);
        dobLayout.setGravity(Gravity.CENTER);

        ImageView dobImage = new ImageView(context);
        dobImage.setImageResource(R.drawable.outline_calendar_month_24);
        dobImage.setLayoutParams(idImageParams);

        LinearLayout dobLayout1 = new LinearLayout(context);
        dobLayout1.setLayoutParams(idParams1);
        dobLayout1.setOrientation(VERTICAL);

        TextView txt_dob = new TextView(context);
        txt_dob.setText("Dob");
        txt_dob.setTextSize(14);
        textIdParams.setMarginEnd(30);
        txt_dob.setAllCaps(true);
        txt_dob.setLayoutParams(textIdParams);
        txt_dob.setTypeface(Typeface.DEFAULT_BOLD);

        TextView edt_dob = new TextView(context);
        edt_dob.setLayoutParams(edt_id_params);
        edt_dob.setTextColor(context.getColor(R.color.violet));
        edt_dob.setPadding(0, 20, 0, 10);

        dobLayout1.addView(txt_dob);
        dobLayout1.addView(edt_dob);

        dobLayout.addView(dobImage);
        dobLayout.addView(dobLayout1);

        LinearLayout ageLayout = new LinearLayout(context);
        ageLayout.setLayoutParams(idParams);
        ageLayout.setOrientation(HORIZONTAL);
        ageLayout.setGravity(Gravity.CENTER);

        ImageView ageImage = new ImageView(context);
        ageImage.setImageResource(R.drawable.outline_cake_add_24);
        ageImage.setLayoutParams(idImageParams);

        LinearLayout ageLayout1 = new LinearLayout(context);
        ageLayout1.setLayoutParams(idParams1);
        ageLayout1.setOrientation(VERTICAL);

        TextView txt_age = new TextView(context);
        txt_age.setText("Age");
        txt_age.setTextSize(14);
        txt_age.setAllCaps(true);
        textIdParams.setMarginEnd(30);
        txt_age.setLayoutParams(textIdParams);
        txt_age.setTypeface(Typeface.DEFAULT_BOLD);

        TextView edt_age = new TextView(context);
        edt_age.setLayoutParams(edt_id_params);
        edt_age.setTextColor(context.getColor(R.color.violet));
        edt_age.setPadding(0, 20, 0, 10);

        ageLayout1.addView(txt_age);
        ageLayout1.addView(edt_age);

        ageLayout.addView(ageImage);
        ageLayout.addView(ageLayout1);

        LinearLayout bloodLayout = new LinearLayout(context);
        bloodLayout.setLayoutParams(idParams);
        bloodLayout.setOrientation(HORIZONTAL);
        bloodLayout.setGravity(Gravity.CENTER);

        ImageView bloodImage = new ImageView(context);
        bloodImage.setImageResource(R.drawable.outline_bloodtype_24);
        bloodImage.setLayoutParams(idImageParams);

        LinearLayout bloodLayout1 = new LinearLayout(context);
        bloodLayout1.setLayoutParams(idParams1);
        bloodLayout1.setOrientation(VERTICAL);

        TextView txt_blood = new TextView(context);
        txt_blood.setText("Blood Group");
        txt_blood.setTextSize(14);
        txt_blood.setAllCaps(true);
        textIdParams.setMarginEnd(30);
        txt_blood.setLayoutParams(textIdParams);
        txt_blood.setTypeface(Typeface.DEFAULT_BOLD);

        TextView edt_blood = new TextView(context);
        edt_blood.setLayoutParams(edt_id_params);
        edt_blood.setTextColor(context.getColor(R.color.violet));
        edt_blood.setPadding(0, 20, 0, 10);

        bloodLayout1.addView(txt_blood);
        bloodLayout1.addView(edt_blood);

        bloodLayout.addView(bloodImage);
        bloodLayout.addView(bloodLayout1);

        LinearLayout addressLayout = new LinearLayout(context);
        LinearLayout.LayoutParams addressParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
        addressParams.setMargins(70, 30, 60, 20);
        addressLayout.setLayoutParams(addressParams);
        addressLayout.setOrientation(HORIZONTAL);
        addressLayout.setGravity(Gravity.CENTER);

        ImageView addressImage = new ImageView(context);
        addressImage.setImageResource(R.drawable.outline_location_on_24);
        addressImage.setLayoutParams(idImageParams);

        LinearLayout addressLayout1 = new LinearLayout(context);
        addressLayout1.setLayoutParams(idParams1);
        addressLayout1.setOrientation(VERTICAL);

        TextView txt_address = new TextView(context);
        txt_address.setText("Address ");
        txt_address.setTextSize(14);
        txt_address.setAllCaps(true);
        textIdParams.setMarginEnd(30);
        txt_address.setLayoutParams(textIdParams);
        txt_address.setTypeface(Typeface.DEFAULT_BOLD);

        TextView edt_address = new TextView(context);
        edt_address.setLayoutParams(edt_id_params);
        edt_address.setPadding(0, 20, 0, 10);
        edt_address.setTextColor(context.getColor(R.color.violet));

        addressLayout1.addView(txt_address);
        addressLayout1.addView(edt_address);

        addressLayout.addView(addressImage);
        addressLayout.addView(addressLayout1);

        LinearLayout Layout = new LinearLayout(context);
        LinearLayout.LayoutParams Params = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        Params.setMargins(0, 40, 0, 0);
        Layout.setLayoutParams(Params);
        Layout.setOrientation(HORIZONTAL);
        Layout.setGravity(Gravity.CENTER);

        dataLayout.addView(nameLayout);
        dataLayout.addView(idLayout);
        dataLayout.addView(emailLayout);
        dataLayout.addView(phoneLayout);
        dataLayout.addView(dobLayout);
        dataLayout.addView(ageLayout);
        dataLayout.addView(bloodLayout);
        dataLayout.addView(addressLayout);
        dataLayout.addView(Layout);

        cardView.addView(dataLayout);

        parentLayout.addView(cardView);

        return new ViewHolder(parentLayout, imageView, edt_id, edt_name, edt_designation, edt_email, edt_phone, edt_dob, edt_age, edt_qualification, edt_blood, edt_address);
    }

    public void onBindViewHolder(ViewHolder holder, int position){
        holder.edt_id.setText(employeeList.get(position).getEmpID());
        holder.edt_name.setText(employeeList.get(position).getName());
        holder.edt_designation.setText(employeeList.get(position).getDesignation());
        holder.edt_email.setText(employeeList.get(position).getEmail());
        holder.edt_phone.setText(String.valueOf(employeeList.get(position).getPhone()));
        holder.edt_dob.setText(employeeList.get(position).getDateOfBirth());
        holder.edt_age.setText(String.valueOf(employeeList.get(position).getAge()));
        holder.edt_qualification.setText(employeeList.get(position).getQualification());
        holder.edt_blood.setText(employeeList.get(position).getBloodGroup());
        holder.edt_address.setText(employeeList.get(position).getAddress());
    }

    public int getItemCount(){
        return employeeList.size();
    }

    public void getListItems(ArrayList<Employee> list){
        this.employeeList = list;
        notifyDataSetChanged();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        LinearLayout parentLayout;
        CardView imageView;
        TextView edt_id, edt_name, edt_designation, edt_email, edt_phone, edt_dob, edt_age, edt_qualification, edt_blood, edt_address;
        public ViewHolder(LinearLayout parentLayout, CardView imageView, TextView edt_id, TextView edt_name, TextView edt_designation, TextView edt_email, TextView edt_phone, TextView edt_dob, TextView edt_age,
                          TextView edt_qualification, TextView edt_blood, TextView edt_address){
            super(parentLayout);
            this.parentLayout = parentLayout;
            this.imageView = imageView;
            this.edt_id = edt_id;
            this.edt_name = edt_name;
            this.edt_designation = edt_designation;
            this.edt_email = edt_email;
            this.edt_phone = edt_phone;
            this.edt_dob = edt_dob;
            this.edt_age = edt_age;
            this.edt_qualification = edt_qualification;
            this.edt_blood = edt_blood;
            this.edt_address = edt_address;
        }
    }
}
