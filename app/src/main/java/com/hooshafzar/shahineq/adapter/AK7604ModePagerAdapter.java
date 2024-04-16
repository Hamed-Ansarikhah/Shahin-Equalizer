package com.hooshafzar.shahineq.adapter;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.hooshafzar.shahineq.R;

/**
 * Created by Administrator on 2016/8/29.
 */
public class AK7604ModePagerAdapter extends RecyclingPagerAdapter {

    int modes_iv[] = {R.drawable.ic_standard, R.drawable.ic_jazz , R.drawable.ic_popular, R.drawable.ic_classic,
            R.drawable.ic_rock, R.drawable.ic_soft, R.drawable.ic_vocal, R.drawable.ic_heavymetal};

    int modes_tv[] = {R.string.normal, R.string.jazz,R.string.pop, R.string.classical,
            R.string.rock, R.string.soft, R.string.vocal, R.string.heavy_metal};
    @Override
    public View getView(int position, View convertView, ViewGroup container) {
        convertView = LayoutInflater.from(mContext).inflate(R.layout.mode_item, null);
        ImageView imgFlag = (ImageView) convertView.findViewById(R.id.iv_mode);
        TextView tv_mode = (TextView) convertView.findViewById(R.id.tv_mode);
        imgFlag.setImageDrawable(mContext.getResources().getDrawable(modes_iv[position%8]));
        tv_mode.setText(mContext.getString(modes_tv[position%8]));
        ImageView iv_bg = (ImageView) convertView.findViewById(R.id.iv_bg);
        if(selectedPosition%8 == position%8){
            iv_bg.setVisibility(View.VISIBLE);
        }else{
            iv_bg.setVisibility(View.GONE);
        }
        return convertView;

    }
    private Context mContext;

    public AK7604ModePagerAdapter(Activity context) {
        mContext = context;
    }

    @Override
    public int getCount() {
        return Integer.MAX_VALUE;  //循环滑动
    }

    int selectedPosition;
    public void setCurrentPostion(int position){
        selectedPosition = position;
        notifyDataSetChanged();

    }
}
