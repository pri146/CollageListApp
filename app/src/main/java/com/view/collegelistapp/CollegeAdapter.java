package com.view.collegelistapp;


import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class CollegeAdapter extends RecyclerView.Adapter<CollegeAdapter.CollegeViewHolder> {

    private List<College> collegeList;

    public CollegeAdapter(List<College> collegeList) {
        this.collegeList = collegeList;
    }

    @NonNull
    @Override
    public CollegeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.college_item, parent, false);
        return new CollegeViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CollegeViewHolder holder, int position) {
        College college = collegeList.get(position);

        holder.tvName.setText(college.getName());
        holder.tvLocation.setText(college.getLocation());
        holder.imgLogo.setImageResource(college.getLogoResId());

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(holder.itemView.getContext(), CollegeActivity.class);
            intent.putExtra("college_name", college.getName());
            intent.putExtra("college_location", college.getLocation());
            intent.putExtra("college_logo", college.getLogoResId());
            intent.putExtra("college_description", college.getDescription());
            holder.itemView.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return collegeList.size();
    }

    public static class CollegeViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvLocation;
        ImageView imgLogo;

        public CollegeViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvName);
            tvLocation = itemView.findViewById(R.id.tvLocation);
            imgLogo = itemView.findViewById(R.id.imgLogo);
        }
    }
}
