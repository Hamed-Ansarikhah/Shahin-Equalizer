
package com.hooshafzar.shahineq.widget;

import android.content.Context;
import android.graphics.PixelFormat;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;

import com.hooshafzar.shahineq.R;
import com.hooshafzar.shahineq.Utils.ResourceUtils;

/**
 * @Package com.tw.music
 * @author xuexb
 * @date 2019-8-22 下午5:28:58
 */

public final class AK7604QValueDialog extends View {

	private static final Object LOCK = new Object();
    public static final int DEFAULT_DURATION = 5000; //默认窗口的显示时间 5秒
    private Context mContext = null;
    private WindowManager.LayoutParams mWindowParams = null;
    private LinearLayout mLayout = null;
    private boolean mIsDisplayed = false;
    private Handler mHandler = null;
    private int mDuration = DEFAULT_DURATION;
    private boolean isWorking; //是否正在操作   操作的时候，一直显示   不操作过5秒自动关闭
    private int mEQWidth;
    private int leftMargin;
    private int topMargin;
    private VerticalSeekBar mVerticalSeekBar;
    private TextView q_text;
    private LinearLayout qvalue_layout;
    private Drawable mThumb; //滑块
    private int thumbH,thumbW;

    private final Runnable mDismissionRunnable = new Runnable() {
        @Override
        public void run() {
            if(isWorking) {//在操作中。。
                isWorking = false;
                mHandler.postDelayed(mDismissionRunnable, mDuration);
            }else {
                AK7604QValueDialog.this.dismiss();
            }
        }
    };

    public interface onQValueListener {
        void setQValue(int mode);
    }

    public static synchronized AK7604QValueDialog make(Context context, onQValueListener mActionListener, int position, int qvalue) {
        AK7604QValueDialog instance = new AK7604QValueDialog(context,mActionListener, position,qvalue);
        return instance;
    }

    private AK7604QValueDialog(Context context, onQValueListener mActionListener, int position, int qvalue) {
        super(context);
        init(context, mActionListener, position,qvalue);
    }

    private void init(Context context,final onQValueListener mActionListener , int position,int qvalue) {
        mContext = context;
        mHandler = new Handler();
        mLayout = (LinearLayout) LinearLayout.inflate(context, R.layout.qvalue_main, null);
        mWindowParams = new WindowManager.LayoutParams();
        mWindowParams.type = WindowManager.LayoutParams.TYPE_APPLICATION;
        mWindowParams.flags = WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE| WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL ;
        mWindowParams.format = PixelFormat.RGBA_8888;
        mWindowParams.gravity = Gravity.LEFT | Gravity.TOP;
        mWindowParams.width = WindowManager.LayoutParams.MATCH_PARENT;
        mWindowParams.height = WindowManager.LayoutParams.MATCH_PARENT;

        qvalue_layout = (LinearLayout) mLayout.findViewById(R.id.qvalue_layout);
        mVerticalSeekBar = (VerticalSeekBar) qvalue_layout.findViewById(R.id.q_seekbar);
        thumbW = context.getResources().getDimensionPixelSize(R.dimen.tw_dp_w32);
        thumbH = context.getResources().getDimensionPixelSize(R.dimen.tw_dp_w42);
        mThumb = ResourceUtils.zoomImage(context,R.drawable.seek,thumbW,thumbH);
        mVerticalSeekBar.setThumb(mThumb);
        mVerticalSeekBar.setThumbOffset(0);
        mVerticalSeekBar.setProgress(qvalue-7);
        q_text = (TextView) qvalue_layout.findViewById(R.id.q_text);
        q_text.setText((qvalue)/10f+"");
        mVerticalSeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
                isWorking = true;
                int position = seekBar.getProgress()+7;
                mActionListener.setQValue(position);
                q_text.setText(((double) position / 10)+"");
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
                isWorking = true;
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });

        mEQWidth = mContext.getResources().getDisplayMetrics().widthPixels;
        switch (mEQWidth){
            case 1024:
                leftMargin = 15;
                topMargin = 120;
                break;
            case 1280:
                leftMargin = 20;
                topMargin = 150;
                break;
            case 800:
                leftMargin = 13;
                topMargin = 100;
                break;
            default:
                leftMargin = 17;
                topMargin = 120;
                break;
        }
        LinearLayout.LayoutParams lp = (LinearLayout.LayoutParams) qvalue_layout.getLayoutParams();
        lp.leftMargin = leftMargin+position*context.getResources().getDimensionPixelSize(R.dimen.tw_dp_w50);
        lp.topMargin = topMargin;
        qvalue_layout.setLayoutParams(lp);

        mLayout.setOnTouchListener(new OnTouchListener() {
            @Override
            public boolean onTouch(View view, MotionEvent motionEvent) {
                AK7604QValueDialog.this.dismiss();
                return false;
            }
        });
    }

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
