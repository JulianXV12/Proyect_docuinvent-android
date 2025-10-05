package com.example.prodocuinvent;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class SpaceItemDecoration extends RecyclerView.ItemDecoration {
    private final int spacePx;
    public SpaceItemDecoration(int spaceDp) { this.spacePx = (int) (spaceDp * 1f *  getDensity()); }

    private float getDensity() { return Resources.getSystem().getDisplayMetrics().density; }

    @Override
    public void getItemOffsets(@NonNull Rect outRect, @NonNull View view,
                               @NonNull RecyclerView parent, @NonNull RecyclerView.State state) {
        outRect.right = spacePx;
        if (parent.getChildAdapterPosition(view) == 0) outRect.left = spacePx;
    }
}

