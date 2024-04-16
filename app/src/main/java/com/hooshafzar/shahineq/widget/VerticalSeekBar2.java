package com.hooshafzar.shahineq.widget;
/*
 * @Date 2020/8/10 --15:19
 * @Package: com.xb.verticalseekbar
 * @Author: xuexb
 */
//这个自定义view本来是写来用滑动的时候  只能滑到 0-3-6-9-12的   滑动到1松开  进度会跳到0   滑到2松开跳到3
//但是需求变了  暂时不需要了
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;


import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

import com.hooshafzar.shahineq.R;

public class VerticalSeekBar2 extends View {

    private Context mContext;
    private Paint paint_bg;
    private Paint paint_pro;
    private Drawable mThumb;
    private PaintFlagsDrawFilter drawFilter;
    private int bg_left, bg_top, bg_right, bg_bottom;
    private int mViewH, mViewW;
    private int thumbViewH = 27, thumbViewW = 34;
    private int progressW = 6; //进度条宽度
    private int topMagin = 6; //顶部边距
    private int bottomMagin = 4;//底部边距
    private int roundR = 10;//圆角半径
    private int maxP = 24;
    private float xx[] = new float[maxP + 1];

    public VerticalSeekBar2(Context context) {
        this(context, null);
    }

    public VerticalSeekBar2(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public VerticalSeekBar2(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        mContext = context;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            init();
        }
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void init() {
        drawFilter = new PaintFlagsDrawFilter(0, Paint.ANTI_ALIAS_FLAG
                | Paint.FILTER_BITMAP_FLAG);
        paint_bg = new Paint();
        paint_pro = new Paint();

        paint_bg.setColor(Color.parseColor("#0E111C"));
        paint_pro.setColor(Color.parseColor("#FF406CFF"));
        paint_bg.setAntiAlias(true);
        paint_pro.setAntiAlias(true);
        mThumb = zoomImage(R.drawable.seek, thumbViewW, thumbViewH);
    }


    public Drawable zoomImage(int resId, int w, int h) {
        Resources res = mContext.getResources();
        Bitmap oldBmp = BitmapFactory.decodeResource(res, resId);
        Bitmap newBmp = Bitmap.createScaledBitmap(oldBmp, w, h, true);
        Drawable drawable = new BitmapDrawable(res, newBmp);
        return drawable;
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        mViewH = h;
        mViewW = w;
        bg_left = (w - progressW) / 2;
        bg_top = topMagin;
        bg_right = bg_left + progressW;
        bg_bottom = mViewH - bottomMagin;
        mThumb.setBounds(0, bg_bottom - mThumb.getIntrinsicHeight(), mThumb.getIntrinsicWidth(), bg_bottom);

        for (int i = 0; i < xx.length; i++) {
            xx[i] = (topMagin + mThumb.getIntrinsicHeight()) + i * (bg_bottom - mThumb.getIntrinsicHeight() - topMagin) / maxP;
        }
    }

    @Override
    protected void onDraw(Canvas canvas) {
        canvas.setDrawFilter(drawFilter);
        RectF r1 = new RectF(bg_left, bg_top, bg_right, bg_bottom);
        RectF r2 = new RectF(bg_left, getThumb_Y() - (mThumb.getIntrinsicHeight() / 2), bg_right, bg_bottom);
        canvas.drawRoundRect(r1, roundR, roundR, paint_bg);
        canvas.drawRoundRect(r2, roundR, roundR, paint_pro);
        mThumb.draw(canvas);
    }

    public void setProgress(int progress) {
        this.index = progress;
        mThumb.setBounds(0, getThumb_Y() - mThumb.getIntrinsicHeight(), mThumb.getIntrinsicWidth(), getThumb_Y());
        if (listener != null) {
            listener.onProgressChanged(this, progress, true);
        }
        invalidate();
    }

    private int getThumb_Y() {
        return (xx.length - 1 - index) * (bg_bottom - mThumb.getIntrinsicHeight() - topMagin) / maxP +
                mThumb.getIntrinsicHeight() + topMagin;
    }

    private int getProgress(float downY) {
        mThumb_Y = (int) downY;
        if (mThumb_Y - mThumb.getIntrinsicHeight() < topMagin) {
            mThumb_Y = mThumb.getIntrinsicHeight() + topMagin;
        }
        if (mThumb_Y > mViewH - bottomMagin) {
            mThumb_Y = mViewH - bottomMagin;
        }
        int new_index = getIndex(mThumb_Y);
        return new_index;
    }

    public int getProgress() {
        return index;
    }

    private float downX;
    private float downY;
    private int mThumb_Y;
    private int index = 0;

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        downX = event.getX();
        downY = event.getY();
        switch (event.getAction()) {
            case MotionEvent.ACTION_DOWN:
                break;
            case MotionEvent.ACTION_MOVE:
                mThumb_Y = (int) downY;
                if (mThumb_Y - mThumb.getIntrinsicHeight() < topMagin) {
                    mThumb_Y = mThumb.getIntrinsicHeight() + topMagin;
                }
                if (mThumb_Y > mViewH - bottomMagin) {
                    mThumb_Y = mViewH - bottomMagin;
                }
                int new_index = getIndex(mThumb_Y);
                index = new_index;
                mThumb.setBounds(0, mThumb_Y - mThumb.getIntrinsicHeight(), mThumb.getIntrinsicWidth(), mThumb_Y);
                invalidate();
                break;
            case MotionEvent.ACTION_UP:
            case MotionEvent.ACTION_CANCEL:
                if (isInnerMthum(mThumb, event)) {
                    if (listener != null) {
                        listener.onStopTrackingTouch(this, index);
                    }
                }
                if (mThumb_Y >= 170 + (236 - 170) / 2) {
                    mThumb_Y = 236;
                } else if (mThumb_Y >= 98 + (170 - 98) / 2) {
                    mThumb_Y = 170;
                } else if (mThumb_Y >= 33 + (98 - 33) / 2) {
                    mThumb_Y = 98;
                } else {
                    mThumb_Y = 33;
                }
                mThumb.setBounds(0, mThumb_Y - mThumb.getIntrinsicHeight(), mThumb.getIntrinsicWidth(), mThumb_Y);
                index = getIndex(mThumb_Y); // 0 7 16 24
                invalidate();
                break;
        }
        return true;
    }

    private int getIndex(float mThumb_y) {
        int index = 0;
        for (int i = 0; i < xx.length; i++) {
            if (i == xx.length - 2) {
                xx[i] = (topMagin + mThumb.getIntrinsicHeight()) + i * (bg_bottom - mThumb.getIntrinsicHeight() - topMagin) / maxP +
                        (bg_bottom - mThumb.getIntrinsicHeight() - topMagin) / maxP * 0.8f;
            }
            if (mThumb_y <= xx[i]) {
                index = xx.length - 1 - i;
                break;
            }
        }
        return index;
    }

    private boolean isInnerMthum(Drawable mDrawable, MotionEvent event) {
        float eventX = event.getX();
        float eventY = event.getY();
        return mDrawable.getBounds().contains((int) eventX, (int) eventY);
    }

    private OnSeekBarChangeListener listener;

    public void setOnSeekBarChangeListener(OnSeekBarChangeListener l) {
        this.listener = l;
    }

    //添加监听接口
    public interface OnSeekBarChangeListener {
        void onStartTrackingTouch(VerticalSeekBar2 slideView, int progress);
        void onProgressChanged(VerticalSeekBar2 seekBar, int progress, boolean b);
        void onStopTrackingTouch(VerticalSeekBar2 slideView, int progress);
    }
}
