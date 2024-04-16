package com.hooshafzar.shahineq.widget;

import java.util.ArrayList;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.graphics.Path;
import android.graphics.Point;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;

import com.hooshafzar.shahineq.R;

public class LineGraphicView extends View {

    /**
     * 公共部分
     */

    private static enum Linestyle {
        Line, Curve
    }

    private Context mContext;
    private Paint mPaint;
    private Resources res;
    private DisplayMetrics dm;
    private int w;

    /**
     * data
     */
    private Linestyle mStyle = Linestyle.Curve;

    private int canvasHeight;
    private int canvasWidth;
    private int bheight = 20;
    private int blwidh;
    private boolean isMeasure = true;
    /**
     * Y轴最大值
     */
    private int maxValue = 100;
    /**
     * 曲线上总点数
     */
    private Point[] mPoints;
    /**
     * 纵坐标值
     */
    private ArrayList<Integer> yRawData = new ArrayList<Integer>();
    /**
     * 横坐标值
     */
    private ArrayList<Integer> xList = new ArrayList<Integer>();// 记录每个x的值

    public LineGraphicView(Context context) {
        this(context, null);
    }

    public LineGraphicView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mContext = context;
        initView();
    }

    private void initView() {
        this.res = mContext.getResources();
        this.mPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        mPaint.setColor(Color.BLUE);
        dm = new DisplayMetrics();
        WindowManager wm = (WindowManager) mContext
                .getSystemService(Context.WINDOW_SERVICE);
        wm.getDefaultDisplay().getMetrics(dm);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        // 点的操作设置
        mPoints = getPoints();
        mPaint.setStrokeWidth(dip2px(2f));
        mPaint.setStyle(Style.STROKE);
        if (mStyle == Linestyle.Curve) {
            drawScrollLine(canvas);
        } else {
            drawLine(canvas);
        }

        mPaint.setStyle(Style.FILL);
        // for (int i = 0; i < mPoints.length; i++) {
        // canvas.drawCircle(mPoints[i].x, mPoints[i].y, CIRCLE_SIZE / 2,
        // mPaint);
        // }

    }

    private Point[] getPoints() {
        if (mPoints == null) {
            mPoints = new Point[yRawData.size()];
            for (int i = 0; i < mPoints.length; i++) {
                mPoints[i] = new Point(xList.get(i), bheight);
            }
        }
        if (mPoints.length==0) {
        	mPoints = new Point[yRawData.size()];
            for (int i = 0; i < mPoints.length; i++) {
                mPoints[i] = new Point(xList.get(i), bheight);
            }
		}
        for (int i = 0; i < yRawData.size(); i++) {
            bheight = canvasHeight - yRawData.get(i);
            if (i < mPoints.length&&i<xList.size()) {
                mPoints[i].x = xList.get(i);
                mPoints[i].y = bheight;
            }
        }

        return mPoints;
    }

    private void drawAllYLine() {
        xList.clear();
        int b = w / yRawData.size();
        for (int i = 0; i < yRawData.size(); i++) {
            xList.add(blwidh + b * i);
        }
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {

        if (isMeasure) {
            this.canvasHeight = getHeight();
            this.canvasWidth = getWidth();
            isMeasure = false;
        }

    }

    @Override
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        super.onLayout(changed, left, top, right, bottom);
        w=getWidth();
    }

    private void drawScrollLine(Canvas canvas) {
        Point startp = new Point();
        Point endp = new Point();
        for (int i = 0; i < mPoints.length - 1; i++) {
            startp = mPoints[i];
            endp = mPoints[i + 1];
            int wt = (startp.x + endp.x)/2;
            Point p3 = new Point();
            Point p4 = new Point();
            p3.y = startp.y;
            p3.x = wt;
            p4.y = endp.y;
            p4.x = wt;
            Path path = new Path();
            path.moveTo(startp.x, startp.y);
            path.cubicTo(p3.x, p3.y, p4.x, p4.y, endp.x, endp.y);
            canvas.drawPath(path, mPaint);
        }
    }

    /*
     * WindowManager wm1 = this.getWindowManager(); int width1 =
     * wm1.getDefaultDisplay().getWidth(); int height1 =
     * wm1.getDefaultDisplay().getHeight();
     */
    private void drawLine(Canvas canvas) {
        Point startp = new Point();
        Point endp = new Point();
        for (int i = 0; i < mPoints.length - 1; i++) {
            startp = mPoints[i];
            endp = mPoints[i + 1];
            canvas.drawLine(startp.x, startp.y, endp.x, endp.y, mPaint);
        }
    }
    /**
     * 
     * @param max 数据大小 在原有数据大小上+2 头尾预留一个数据
     * @param width 线的宽度 线的宽度要比控件的宽度大
     * @param color 线的颜色
     * @param defValue
     */
    public void initDate(int max, int width,int color, int defValue) {
    	mPaint.setColor(color);
        yRawData.clear();
        for (int i = 0; i < max; i++) {
            yRawData.add(defValue);
        }
        yRawData.set(0,defValue*2 + (int)mContext.getResources().getDimension(R.dimen.tw_dp_h5));
        yRawData.set(max-1,defValue*2 + (int)mContext.getResources().getDimension(R.dimen.tw_dp_h5));
        w=width;
        drawAllYLine();
        invalidate();
    }

    public void setItemChange(ArrayList<Integer> list) {
//        if (yIndex<yRawData.size()){
//            yRawData.set(yIndex, value);
//        }
        this.yRawData=list;
        invalidate();
    }

    public ArrayList<Integer> getDate() {
        return yRawData;
    }
    /**
     * 根据手机的分辨率从 dp 的单位 转成为 px(像素)
     */
    private int dip2px(float dpValue) {
        return (int) (dpValue * dm.density + 0.5f);
    }

}
