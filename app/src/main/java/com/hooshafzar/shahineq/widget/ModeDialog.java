
package com.hooshafzar.shahineq.widget;

import android.content.Context;
import android.graphics.PixelFormat;
import android.os.Handler;

import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.RelativeLayout;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSnapHelper;
import androidx.recyclerview.widget.RecyclerView;

import com.hooshafzar.shahineq.R;
import com.hooshafzar.shahineq.adapter.modeAdapter;
import com.hooshafzar.shahineq.widget.azoft.CarouselLayoutManager;
import com.hooshafzar.shahineq.widget.azoft.CarouselZoomPostLayoutListener;
import com.hooshafzar.shahineq.widget.azoft.CenterScrollListener;
import com.hooshafzar.shahineq.widget.azoft.DefaultChildSelectionListener;

import java.lang.reflect.Field;

/**
 * @Package com.tw.music
 * @author xuexb
 * @date 2019-8-22 下午5:28:58
 */

public final class ModeDialog extends View {

	private static final Object LOCK = new Object();
    public static final int DEFAULT_DURATION = 5000;
    public static final int MIN_DURATION = 1000;
    private Context mContext = null;
    private WindowManager.LayoutParams mWindowParams = null;
    private RelativeLayout mLayout = null;
    private boolean mIsDisplayed = false;
    private Handler mHandler = null;
    private int mDuration = DEFAULT_DURATION;
    private boolean isWorking;

    private final Runnable mDismissionRunnable = new Runnable() {
        @Override
        public void run() {
            if(isWorking) {//在操作中。。
                isWorking = false;
                mHandler.postDelayed(mDismissionRunnable, mDuration);
            }else {
                ModeDialog.this.dismiss();
            }
        }
    };

    public interface onEQModeListener {
        void setEQMode(int mode);
    }

    public static synchronized ModeDialog make(Context context, onEQModeListener mActionListener,int current_mode) {
        ModeDialog instance = new ModeDialog(context,mActionListener,current_mode);
        return instance;
    }

    private ModeDialog(Context context,onEQModeListener mActionListener,int current_mode) {
        super(context);
        init(context, mActionListener,current_mode);
    }

    private void init(Context context,final onEQModeListener mActionListener,int current_mode) {
        mContext = context;
        mHandler = new Handler();
        mLayout = (RelativeLayout) RelativeLayout.inflate(context, R.layout.mode_main, null);
        mWindowParams = new WindowManager.LayoutParams();
        mWindowParams.type = WindowManager.LayoutParams.TYPE_APPLICATION;
        mWindowParams.flags = WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE| WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL ;
        mWindowParams.format = PixelFormat.RGBA_8888;
        mWindowParams.gravity = Gravity.CENTER;
        mWindowParams.width = WindowManager.LayoutParams.MATCH_PARENT;
        mWindowParams.height = WindowManager.LayoutParams.MATCH_PARENT;

        mRecyclerView = (RecyclerView) mLayout.findViewById(R.id.rv_mode);
        modeAdapter = new modeAdapter(mContext);
        LinearLayoutManager layoutManager = new LinearLayoutManager(mContext);
        layoutManager.setOrientation(LinearLayoutManager.HORIZONTAL);

        CarouselLayoutManager layoutManager1 = new CarouselLayoutManager(CarouselLayoutManager.HORIZONTAL, true);
        layoutManager1.setPostLayoutListener(new CarouselZoomPostLayoutListener());
        layoutManager1.setMaxVisibleItems(2);

        mRecyclerView.setLayoutManager(layoutManager1);
        mRecyclerView.setHasFixedSize(true);
        mRecyclerView.setAdapter(modeAdapter);
        mRecyclerView.addOnScrollListener(new CenterScrollListener());
        mRecyclerView.scrollToPosition(current_mode==0?0:current_mode-1);

        layoutManager1.addOnItemSelectionListener(new CarouselLayoutManager.OnCenterItemSelectionListener() {
            @Override
            public void onCenterItemChanged(int adapterPosition) {
                if(!isWorking) modeAdapter.notifyMusicDataSetChanged(adapterPosition);
                mActionListener.setEQMode(adapterPosition);
                isWorking = true;
            }
        });

        LinearSnapHelper helper = new LinearSnapHelper(); //可以让RecyclerView滚动停止时相应的Item停留中间位置
        helper.attachToRecyclerView(mRecyclerView);
        setMaxFlingVelocity(mRecyclerView, 100);

        DefaultChildSelectionListener.initCenterItemListener(new DefaultChildSelectionListener.OnCenterItemClickListener() {
            @Override
            public void onCenterItemClicked(@NonNull RecyclerView recyclerView, @NonNull CarouselLayoutManager carouselLayoutManager, @NonNull View v) {
                final int position = recyclerView.getChildLayoutPosition(v);
                isWorking = true;
            }
        }, mRecyclerView, layoutManager1);


        mLayout.setOnTouchListener(new OnTouchListener() {
            @Override
            public boolean onTouch(View view, MotionEvent motionEvent) {
                ModeDialog.this.dismiss();
                return false;
            }
        });

    }

    private void setMaxFlingVelocity(RecyclerView recycleview, int velocity) {
        try{
            Field field = recycleview.getClass().getDeclaredField("mMaxFlingVelocity");
            field.setAccessible(true);
            field.set(recycleview, velocity);
        }catch (Exception e){
            e.printStackTrace();
        }
    }
    private modeAdapter modeAdapter;
    private RecyclerView mRecyclerView;

    public boolean IsDisplay() {
    	return mIsDisplayed;
    }
    public void setDisplay(boolean isDisplayed) {
    	mIsDisplayed = isDisplayed;
    }
    public void show() {
        synchronized (LOCK) {
            WindowManager manager = (WindowManager) mContext.getSystemService(Context.WINDOW_SERVICE);
            if (mIsDisplayed) {
                manager.removeViewImmediate(mLayout);
            }
            manager.addView(mLayout, mWindowParams);
            mIsDisplayed = true;
            mHandler.postDelayed(mDismissionRunnable, mDuration);
        }
    }

    public void dismiss() {
        synchronized (LOCK) {
            WindowManager manager = (WindowManager) mContext
                    .getSystemService(Context.WINDOW_SERVICE);
            if (mIsDisplayed) {
                try {
                    manager.removeViewImmediate(mLayout);
                } catch (IllegalArgumentException e) {
                }
            }
            mIsDisplayed = false;
        }
    }
}
