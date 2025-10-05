package com.example.prodocuinvent;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.prodocuinvent.R;

import java.util.List;

public class BenefitAdapter extends RecyclerView.Adapter<BenefitAdapter.VH> {

    private final List<Benefit> items;

    public BenefitAdapter(List<Benefit> items) { this.items = items; }

    static class VH extends RecyclerView.ViewHolder {
        ImageView ivIcon;
        TextView tvTitle, tvDesc;
        VH(@NonNull View v) {
            super(v);
            ivIcon = v.findViewById(R.id.ivIcon);
            tvTitle = v.findViewById(R.id.tvTitle);
            tvDesc  = v.findViewById(R.id.tvDesc);
        }
    }

    @NonNull
    @Override public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_benefit, parent, false);
        return new VH(v);
    }

    @Override public void onBindViewHolder(@NonNull VH h, int pos) {
        Benefit b = items.get(pos);
        h.ivIcon.setImageResource(b.imageRes);
        h.tvTitle.setText(b.title);
        h.tvDesc.setText(b.desc);
    }

    @Override public int getItemCount() { return items.size(); }
}