package com.hooshafzar.shahineq.adapter;
/*
 * @Date 2020/8/5 --9:28
 * @Package: com.hooshafzar.shahineq.adapter
 * @Author: xuexb
 */

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.hooshafzar.shahineq.R;
import com.hooshafzar.shahineq.Utils.Constant;
import com.hooshafzar.shahineq.Utils.ResourceUtils;
import com.hooshafzar.shahineq.Utils.TWEQ;
import com.hooshafzar.shahineq.widget.AK7604EQGraphView;
import com.hooshafzar.shahineq.widget.VerticalSeekBar1;


public class AK7604EqAdapter extends RecyclerView.Adapter<AK7604EqAdapter.ViewHolder> {

    private Context mContext;
    private RecyclerView mRecyclerView;
    private int eqValus[] = new int[48];
    private int oldeqValus[] = new int[48];
    private int qValus[] = new int[48];
    private int current_mode;
    private AK7604EQGraphView mAK7604EQGraphView;
    public boolean fromUser; //用户操作
    private Drawable mThumb; //滑块
    private int thumbH,thumbW; //滑块的大小

    public AK7604EqAdapter(Context context, RecyclerView mRecyclerView) {
        this.mRecyclerView = mRecyclerView;
        this.mContext = context;
    }

    public void notifyDataSetChanged(int eqValus[], int qValus[], AK7604EQGraphView mAK7604EQGraphView, int current_mode) {
        this.eqValus = eqValus;
        this.qValus = qValus;
        this.current_mode = current_mode;

        this.mAK7604EQGraphView = mAK7604EQGraphView;
        //this.notifyItemChanged(2);
        if(!isFromUser()) {
            this.notifyDataSetChanged();
        }
    }

    public void notifyDataSetChanged(int valus, int position) {
        qValus[position] = valus;
        this.notifyItemChanged(position);
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int viewType) {
        View view = LayoutInflater.from(mContext).inflate(R.layout.view_eq_scale_ak7604_item, viewGroup, false);
        ViewHolder myHolder = new ViewHolder(view);

        return myHolder;
    }

    private onEqAdapterItemListener mAdapterListener;

    public void setSeekBarProgressChanged(onEqAdapterItemListener listener) {
        this.mAdapterListener = listener;
    }

    public interface onEqAdapterItemListener {
        void onSeekBarStopTrackingTouch(int frequencyType, int value, int mQPosi, int index, int freq_HZ, boolean fromUser);
        void onSeekBarProgressChanged(int position, int i);
        void onClickQValue(int frequencyType, int value, int mQPosi, int index, int freq_HZ, boolean fromUser, int position);
    }

    public boolean isFromUser() {
        return fromUser;
    }

    public void setFromUser(boolean fromUser) {
        this.fromUser = fromUser;
    }

    @Override
    public void onBindViewHolder(final ViewHolder holder, @SuppressLint("RecyclerView") final int position) {
        holder.tv_fc.setText(Constant.eqTitles_48[position] + "");
        holder.tv_q.setText((qValus[position]) / 10f + "");

        holder.tv_q.setEnabled(current_mode == 0 ? true : false);

        if(oldeqValus[position] != eqValus[position]){
            TWEQ.updateScaleBar_adapter(eqValus[position], holder.mVerticalSeekBar1,oldeqValus[position]);
            oldeqValus[position] = eqValus[position];
        }else{
            holder.mVerticalSeekBar1.setProgress(eqValus[position]);
        }

//        holder.mVerticalSeekBar1.setEnabled(current_mode == 0 ? true : false);
        thumbW = mContext.getResources().getDimensionPixelSize(R.dimen.tw_dp_w32);
        thumbH = mContext.getResources().getDimensionPixelSize(R.dimen.tw_dp_w42);
        mThumb = ResourceUtils.zoomImage(mContext,R.drawable.seek,thumbW,thumbH);
        holder.mVerticalSeekBar1.setThumb(mThumb);
        holder.mVerticalSeekBar1.setThumbOffset(0);
        holder.mVerticalSeekBar1.setOnSeekBarChangeListener(new VerticalSeekBar1.OnSeekBarChangeListener() {

            @Override
            public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
                if(b) {
                    oldeqValus[position] = i;
                }
                mAdapterListener.onSeekBarProgressChanged(position,i);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
                oldeqValus[position] = seekBar.getProgress();
                mAdapterListener.onSeekBarProgressChanged(position,seekBar.getProgress());
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
                setFromUser(true);
                mAdapterListener.onSeekBarStopTrackingTouch(position / 3 + 1, seekBar.getProgress(), qValus[position], position % 3,
                        Constant.eqTitles_48_hz[position], true);
            }
        });

        holder.tv_q.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                mAdapterListener.onClickQValue(position / 3 + 1, holder.mVerticalSeekBar1.getProgress(), qValus[position], position % 3,
                        Constant.eqTitles_48_hz[position], true, position);
            }
        });
    }

    @Override
    public int getItemCount() {
        return 48;
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        VerticalSeekBar1 mVerticalSeekBar1;
        TextView tv_fc;
        TextView tv_q;

        public ViewHolder(View itemView) {
            super(itemView);
            mVerticalSeekBar1 = (VerticalSeekBar1) itemView.findViewById(R.id.seekbar);
            tv_fc = (TextView) itemView.findViewById(R.id.tv_title);
            tv_q = (TextView) itemView.findViewById(R.id.tv_q);
            ResourceUtils.expandTouchArea(tv_q,20);//扩大Q的点击范围  太小了  很难点到
        }
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

}
