package com.hooshafzar.shahineq.widget;
/*
 * @Date 2020/8/12 --15:01
 * @Package: com.hooshafzar.shahineq.widget
 * @Author: xuexb
 */

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;

import androidx.annotation.Nullable;

import com.hooshafzar.shahineq.R;

public class AK7604EqBassFilterView extends View {

    private int mViewH, mViewW;
    private int zoneViewH, zoneViewW;
    private static final int zoneViewH_Default = 43;
    private static final int zoneViewW_Default = 42;
    private static int hornViewH = 86;
    private static int hornViewW = 86;
    private int mZone_Y;
    private int mZone_X;
    private double angleLaba1 = 45;
    private double angleLaba2 = 45;
    private double angleLaba3 = 90;
    private double angleLaba4 = 90;
    private double angleLaba5 = 90;
    private int mLaba3Y; //第3个和第4个喇叭的Y坐标
    private Drawable mZone_View;
    private Drawable mLaba1_View;
    private Drawable mLaba2_View;
    private Drawable mLaba3_View;
    private Drawable mLaba4_View;
    private Drawable mLaba5_View;
    private Context mContext;
    private PaintFlagsDrawFilter drawFilter;
    private float downX;
    private float downY;
    private float mAverageW; //宽度分为18段  每一段的长度 （0-18）
    private float mAverageH;
    private float[] mW_points = new float[19]; //整个view的宽度平均分为19个坐标点  为啥是19？  协议里面定义横竖的平衡点范围是0-18
    private float[] mH_points = new float[19];
    private int mEQWidth;
    public AK7604EqBassFilterView(Context context) {
        this(context, null);
    }

    public AK7604EqBassFilterView(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public AK7604EqBassFilterView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        TypedArray a = context.obtainStyledAttributes(attrs,
                R.styleable.EqZoneView, defStyleAttr, 0);

        int n = a.getIndexCount();
        for (int i = 0; i < n; i++) {
            int attr = a.getIndex(i);
            switch (attr) {
                case R.styleable.EqZoneView_zoneSizeH:
                    zoneViewH = a.getInt(attr, zoneViewH_Default);
                    break;

                case R.styleable.EqZoneView_zoneSizeW:
                    zoneViewW = a.getInt(attr, zoneViewW_Default);
                    break;
                default:
                    break;
            }
        }
        a.recycle();
        mContext = context;
        init();
    }

    private int[] labaIcans = {R.drawable.laba_0_ak7604bass,R.drawable.laba_1_ak7604bass,R.drawable.laba_2_ak7604bass,R.drawable.laba_3_ak7604bass,
            R.drawable.laba_4_ak7604bass,R.drawable.laba_5_ak7604bass,R.drawable.laba_6_ak7604bass,R.drawable.laba_7_ak7604bass,
            R.drawable.laba_8_ak7604bass,R.drawable.laba_9_ak7604bass,R.drawable.laba_10_ak7604bass,R.drawable.laba_11_ak7604bass,R.drawable.laba_11_ak7604bass};

    //刷新喇叭图标
    public void notifyLabaValueChanged(int laba1Value,int laba2Value,int laba3Value,int laba4Value,int laba5Value) {
        mLaba1_View = zoomImage(labaIcans[laba1Value], hornViewW, hornViewH);
        mLaba2_View = zoomImage(labaIcans[laba2Value], hornViewW, hornViewH);
        mLaba3_View = zoomImage(labaIcans[laba3Value], hornViewW, hornViewH);
        mLaba4_View = zoomImage(labaIcans[laba4Value], hornViewW, hornViewH);
        mLaba5_View = zoomImage(labaIcans[laba5Value], hornViewW, hornViewH);
        mLaba1_View.setBounds(0, 0, mLaba1_View.getIntrinsicWidth(), mLaba1_View.getIntrinsicHeight());
        mLaba2_View.setBounds(mViewW - mLaba2_View.getIntrinsicWidth(), 0, mViewW, mLaba2_View.getIntrinsicHeight());
        mLaba3_View.setBounds(0, mLaba3Y, mLaba1_View.getIntrinsicWidth(), mLaba1_View.getIntrinsicHeight() + mLaba3Y);
        mLaba4_View.setBounds(mViewW - mLaba2_View.getIntrinsicWidth(), mLaba3Y, mViewW, mLaba1_View.getIntrinsicHeight() + mLaba3Y);
        mLaba5_View.setBounds((mViewW - mLaba2_View.getIntrinsicWidth())/2 , 0,(mViewW - mLaba2_View.getIntrinsicWidth())/2 + mLaba2_View.getIntrinsicWidth() ,mLaba1_View.getIntrinsicHeight());
        invalidate();
    }

    private void init() {
        mEQWidth = getResources().getDisplayMetrics().widthPixels;
        mLaba3Y = getResources().getDimensionPixelSize(R.dimen.tw_dp_h182);
        hornViewW = hornViewH = getResources().getDimensionPixelSize(R.dimen.tw_dp_w108);
        mZone_View = zoomImage(R.drawable.zone, zoneViewW, zoneViewH);
        mLaba1_View = zoomImage(labaIcans[9], hornViewW, hornViewH);
        mLaba2_View = zoomImage(labaIcans[9], hornViewW, hornViewH);
        mLaba3_View = zoomImage(labaIcans[9], hornViewW, hornViewH);
        mLaba4_View = zoomImage(labaIcans[9], hornViewW, hornViewH);
        mLaba5_View = zoomImage(labaIcans[9], hornViewW, hornViewH);
        drawFilter = new PaintFlagsDrawFilter(0, Paint.ANTI_ALIAS_FLAG
                | Paint.FILTER_BITMAP_FLAG);
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        mViewH = h;
        mViewW = w;
        mAverageW = (mViewW - mZone_View.getIntrinsicWidth()) / 18f;
        mAverageH = (mViewH - mZone_View.getIntrinsicHeight()) / 18f;

        //初始化横屏19个坐标点
        for (int i = 0; i < mW_points.length; i++) {
            mW_points[i] = mZone_View.getIntrinsicWidth() / 2f + i * mAverageW;
        }

        for (int i = 0; i < mH_points.length; i++) {
            mH_points[i] = mZone_View.getIntrinsicHeight() / 2f + i * mAverageH;
        }

        //第一次打开圆点和喇叭显示位置
        mZone_View.setBounds(mViewW / 2 - mZone_View.getIntrinsicWidth() / 2, mViewH / 2 - mZone_View.getIntrinsicHeight() / 2,
                mZone_View.getIntrinsicWidth() / 2 + mViewW / 2, mViewH / 2 + mZone_View.getIntrinsicHeight() / 2);
        mLaba1_View.setBounds(0, 0, mLaba1_View.getIntrinsicWidth(), mLaba1_View.getIntrinsicHeight());
        mLaba2_View.setBounds(mViewW - mLaba2_View.getIntrinsicWidth(), 0, mViewW, mLaba2_View.getIntrinsicHeight());
        mLaba3_View.setBounds(0, mLaba3Y, mLaba1_View.getIntrinsicWidth(), mLaba1_View.getIntrinsicHeight() + mLaba3Y);
        mLaba4_View.setBounds(mViewW - mLaba2_View.getIntrinsicWidth(), mLaba3Y, mViewW, mLaba1_View.getIntrinsicHeight() + mLaba3Y);
        mLaba5_View.setBounds((mViewW - mLaba2_View.getIntrinsicWidth())/2 , 0,(mViewW + mLaba2_View.getIntrinsicWidth())/2,mLaba1_View.getIntrinsicHeight());
    }

    //传入X轴坐标点，返回0-18的值
    private int getIndexW(float downx) {
        int index = 0;
        for (int i = 0; i < mW_points.length; i++) {
            if (downx <= mW_points[i]) {
                index = i;
                break;
            }
        }
        return index;
    }

    //传入Y轴坐标点，返回0-18的值
    private int getIndexH(float downy) {
        int index = 0;
        for (int i = 0; i < mH_points.length; i++) {
            if (downy <= mH_points[i]) {
                index = i;
                break;
            }
        }
        return index;
    }

    //改变图标大小
    public Drawable zoomImage(int resId, int w, int h) {
        Resources res = mContext.getResources();
        Bitmap oldBmp = BitmapFactory.decodeResource(res, resId);
        Bitmap newBmp = Bitmap.createScaledBitmap(oldBmp, w, h, true);
        Drawable drawable = new BitmapDrawable(res, newBmp);
        return drawable;
    }

    //绘制
    @Override
    protected void onDraw(Canvas canvas) {
        canvas.setDrawFilter(drawFilter);
        draw4Laba(canvas);
        //mZone_View.draw(canvas); 改需求了， 不显示圆点
    }

    //返回x对角的角度
    private double getAngle1(float x, float y) {
        double tan = Math.atan2(x, y);
        return 180 * tan / Math.PI;
    }

    //返回x对角的角度
    private double getAngle2(float x, float y) {
        double tan = Math.atan2(x, y);
        return 180 * tan / Math.PI;
    }

    //返回x对角的角度
    private double getAngle3(float x, float y) {
        double tan = Math.atan2(x, y);
        return 180 * tan / Math.PI;
    }

    //返回x对角的角度
    private double getAngle4(float x, float y) {
        double tan = Math.atan2(x, y);
        return 180 * tan / Math.PI;
    }

    //绘制4个喇叭的位置 和旋转
    private void draw4Laba(Canvas canvas) {

        angleLaba1 = 45;
        angleLaba2 = 180;
        angleLaba3 = 0;
        angleLaba4 = 180; //
        angleLaba5 = 90;

        canvas.save();
        canvas.translate(5,-mLaba3_View.getIntrinsicHeight() / 3);
        canvas.rotate((float) (angleLaba1), 0, mLaba3_View.getIntrinsicHeight() / 2);
        mLaba1_View.draw(canvas);
        canvas.restore();

        canvas.save();
        canvas.rotate((float) (angleLaba2), mViewW - mLaba2_View.getIntrinsicWidth()*0.8f, mLaba2_View.getIntrinsicHeight()/2);
        canvas.translate(-mLaba2_View.getIntrinsicWidth()/2-10,mLaba2_View.getIntrinsicHeight()/3f);
        canvas.rotate(-45,mViewW-mLaba2_View.getIntrinsicWidth()*0.8f,mLaba2_View.getIntrinsicHeight()/4f);
        mLaba2_View.draw(canvas);
        canvas.restore();

        canvas.save();
        canvas.rotate((float) (angleLaba3), 0 + 16, mLaba3Y + mLaba3_View.getIntrinsicHeight() / 2);
        mLaba3_View.draw(canvas);
        canvas.restore();

        canvas.save();
        canvas.rotate((float) (angleLaba4), mViewW - mLaba3_View.getIntrinsicHeight() / 2, mLaba3Y + mLaba3_View.getIntrinsicHeight() / 2);
        mLaba4_View.draw(canvas);
        canvas.restore();

        canvas.save();
        canvas.rotate((float) (angleLaba5), mViewW/2, mLaba3_View.getIntrinsicHeight() / 2);
        mLaba5_View.draw(canvas);
        canvas.restore();
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        downX = event.getX();
        downY = event.getY();
        switch (event.getAction()) {
            case MotionEvent.ACTION_DOWN:
                break;
            case MotionEvent.ACTION_MOVE:
                mZone_Y = (int) downY;
                mZone_X = (int) downX;
                if (mZone_X < mZone_View.getIntrinsicWidth() / 2) {
                    mZone_X = mZone_View.getIntrinsicWidth() / 2;
                }
                if (mZone_X > mViewW - mZone_View.getIntrinsicWidth() / 2) {
                    mZone_X = mViewW - mZone_View.getIntrinsicWidth() / 2;
                }

                if (mZone_Y < mZone_View.getIntrinsicHeight() / 2) {
                    mZone_Y = mZone_View.getIntrinsicHeight() / 2;
                }
                if (mZone_Y > mViewH - mZone_View.getIntrinsicHeight() / 2 - 1) {
                    mZone_Y = mViewH - mZone_View.getIntrinsicHeight() / 2 - 1;
                }
                angleLaba1 = getAngle1(downX, downY);
                angleLaba2 = getAngle2(mViewW - downX, downY);
                angleLaba3 = getAngle3(downX, mLaba3Y - downY);
                angleLaba4 = getAngle4(mViewW - downX, mLaba3Y - downY);
                mZone_View.setBounds(mZone_X - mZone_View.getIntrinsicWidth() / 2, mZone_Y - mZone_View.getIntrinsicHeight() / 2,
                        mZone_X + mZone_View.getIntrinsicWidth() / 2, mZone_Y + mZone_View.getIntrinsicHeight() / 2);
                //listener.onFadingValueChanged(getIndexW(mZone_X), getIndexH(mZone_Y), true);
                //invalidate();
                break;
            case MotionEvent.ACTION_UP:
            case MotionEvent.ACTION_CANCEL:
                break;
        }
        return true;
    }

    //恢复圆点和4个喇叭默认显示位置
    public void setZoneDefault() {
        angleLaba1 = 45;
        angleLaba2 = 45;
        angleLaba3 = 90;
        angleLaba4 = 90;
        if (mZone_View != null) {
            mZone_View.setBounds(mViewW / 2 - mZone_View.getIntrinsicWidth() / 2, mViewH / 2 - mZone_View.getIntrinsicHeight() / 2,
                    mZone_View.getIntrinsicWidth() / 2 + mViewW / 2, mViewH / 2 + mZone_View.getIntrinsicHeight() / 2);
            //invalidate();
        }
    }

    public void setValues(int mRRZoneX, int mRRZoneY, boolean fromUser) {
        angleLaba1 = getAngle1(mW_points[mRRZoneX], mH_points[mRRZoneY]);
        angleLaba2 = getAngle2(mViewW - mW_points[mRRZoneX], mH_points[mRRZoneY]);
        angleLaba3 = getAngle3(mW_points[mRRZoneX], mLaba3Y - mH_points[mRRZoneY]);
        angleLaba4 = getAngle4(mViewW - mW_points[mRRZoneX], mLaba3Y - mH_points[mRRZoneY]);

        mZone_View.setBounds((int)mW_points[mRRZoneX] - mZone_View.getIntrinsicWidth() / 2, (int)mH_points[mRRZoneY] - mZone_View.getIntrinsicHeight() / 2,
                (int)mW_points[mRRZoneX] + mZone_View.getIntrinsicWidth() / 2, (int)mH_points[mRRZoneY] + mZone_View.getIntrinsicHeight() / 2);
        //postInvalidate();
        if (listener != null)
            listener.onFadingValueChanged(mRRZoneX, mRRZoneY,
                    fromUser);
    }

    //定义接口回传值给fragment
    public interface OnFadingValueChangeListener {
        void onFadingValueChanged(int horizontalValue, int verticalValue,
                                  boolean fromUser);
    }
    private OnFadingValueChangeListener listener;
    public void setOnFadingValueChangeListener(OnFadingValueChangeListener l) {
        listener = l;
    }
}
