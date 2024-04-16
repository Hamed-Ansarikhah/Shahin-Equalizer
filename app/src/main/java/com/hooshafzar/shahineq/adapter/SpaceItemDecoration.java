package com.hooshafzar.shahineq.adapter;

import android.graphics.Rect;

import android.view.View;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class SpaceItemDecoration extends RecyclerView.ItemDecoration {
    int mSpace;

    @Override
    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        super.getItemOffsets(outRect, view, parent, state);
        outRect.left = mSpace;
        outRect.right = 0;
        outRect.bottom = 0;
        outRect.top = 0;
        layoutManager = (LinearLayoutManager) parent.getLayoutManager();
        if (parent.getChildAdapterPosition(view) == 0) {
            //outRect.left = 0;
        }

    }
    LinearLayoutManager layoutManager;
    public SpaceItemDecoration(int space) {
        this.mSpace = space;
    }
}
