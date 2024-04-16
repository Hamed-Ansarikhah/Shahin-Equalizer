package com.hooshafzar.shahineq.adapter;
/*
 * @Date 2020/8/5 --9:28
 * @Package: com.hooshafzar.shahineq.adapter
 * @Author: xuexb
 */

import android.content.Context;
import android.os.Build;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.RecyclerView;

import com.hooshafzar.shahineq.R;


public class modeAdapter extends RecyclerView.Adapter<modeAdapter.ViewHolder> {

    private Context mContext;
    public modeAdapter(Context context) {
        this.mContext = context;
    }

    int modes_iv[] = {R.drawable.ic_standard, R.drawable.ic_jazz , R.drawable.ic_popular, R.drawable.ic_classic,
            R.drawable.ic_rock, R.drawable.ic_soft, R.drawable.ic_vocal, R.drawable.ic_heavymetal};

    int modes_tv[] = {R.string.normal, R.string.jazz,R.string.pop, R.string.classical,
            R.string.rock, R.string.soft, R.string.vocal, R.string.heavy_metal};

    public void notifyMusicDataSetChanged(int selectedPosition) {
        this.selectedPosition = selectedPosition;
        notifyDataSetChanged();
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int viewType) {
        View view = LayoutInflater.from(mContext).inflate(R.layout.mode_item, viewGroup, false);
        ViewHolder myHolder = new ViewHolder(view);
        return myHolder;
    }


    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(final ViewHolder holder, final int position) {
        holder.iv_mode.setImageDrawable(mContext.getDrawable(modes_iv[position]));
        holder.tv_mode.setText(mContext.getString(modes_tv[position]));
        if(selectedPosition == position){
            holder.iv_bg.setVisibility(View.VISIBLE);
        }else{
            holder.iv_bg.setVisibility(View.GONE);
        }
    }

    private int selectedPosition;
    @Override
    public int getItemCount() {
        return 8;//Integer.MAX_VALUE;
    }

    @Override
    public long getItemId(final int position) {
        return position;
    }

    public class ViewHolder extends RecyclerView.ViewHolder{
        ImageView iv_mode;
        TextView tv_mode;
        ImageView iv_bg;
        public ViewHolder(View itemView) {
            super(itemView);
            iv_bg = (ImageView) itemView.findViewById(R.id.iv_bg);;
            iv_mode = (ImageView) itemView.findViewById(R.id.iv_mode);
            tv_mode = (TextView) itemView.findViewById(R.id.tv_mode);
        }
    }
}
