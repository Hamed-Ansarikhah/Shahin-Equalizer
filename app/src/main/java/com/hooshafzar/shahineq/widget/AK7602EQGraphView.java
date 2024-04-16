package com.hooshafzar.shahineq.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Path;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;

import androidx.annotation.Nullable;

import com.hooshafzar.shahineq.R;
import com.hooshafzar.shahineq.Utils.Constant;

/*
 * @Date 2020/8/3 --14:41
 * @Package: com.hooshafzar.shahineq.widget
 * @Author: xuexb
 */

public class AK7602EQGraphView extends View {

    private float[] xValues;    //曲线上X轴坐标
    private float[] yValues;    //曲线上Y轴坐标
    private PaintFlagsDrawFilter drawFilter;
    private Paint paint;
    private Paint textPaint; //曲线
    private Paint dashPaint;  //闭合曲线
    private float space;  //进度条之间的间隔
    private int midHeight;  //View高度的中间位置
    private int mViewWidth;
    private int mViewHeight; //view的高度

    public AK7602EQGraphView(Context context) {
        this(context, null);
    }
    public AK7602EQGraphView(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public AK7602EQGraphView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context, attrs);
    }

    private void init(Context context, AttributeSet attrs) {
        //在画布上去除锯齿
        drawFilter = new PaintFlagsDrawFilter(0, Paint.ANTI_ALIAS_FLAG
                | Paint.FILTER_BITMAP_FLAG);
        paint = new Paint();
        paint.setColor(Color.RED);
        textPaint = new Paint();
        textPaint.setStrokeWidth(2);//画笔的宽度
        textPaint.setStyle(Paint.Style.STROKE);
        textPaint.setColor(Color.parseColor("#0068FF"));
        dashPaint = new Paint();
        space = context.getResources().getDimensionPixelSize(R.dimen.tw_dp_w80);
        mViewHeight = context.getResources().getDimensionPixelSize(R.dimen.tw_dp_w204);
        xValues = new float[Constant.EQ_NUMBER_AK7602+2];
        yValues = new float[Constant.EQ_NUMBER_AK7602+2]; //加2是因为  除了显示48跟进度条的曲线外，  开始和结束也有两个点  不然曲线断层不好看
    }

    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        setMeasuredDimension((int) (space*(xValues.length-1)),mViewHeight);
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        mViewWidth = w;
        mViewHeight = h;
        midHeight = mViewHeight / 2;

        //还没有传值过来的时候 初始化50个点坐标  默认显示中间一条线  Y坐标一样
        for (int i = 0; i < xValues.length; i++) {
            xValues[i] = space * i;
        }
        for (int i = 0; i < yValues.length; i++) {
            yValues[i] = midHeight;
        }

        LinearGradient lg = new LinearGradient(0, 0, mViewWidth, mViewHeight, new int[]{Color.parseColor("#7E55F5"),
                Color.parseColor("#4095EF"), Color.parseColor("#0DF6EB"), Color.parseColor("#FFCF7B"),},
                null, Shader.TileMode.MIRROR);//闭合曲线用渐变的颜色   这四个颜色是UI提供的
        dashPaint.setShader(lg);
        dashPaint.setXfermode(new PorterDuffXfermode(
                android.graphics.PorterDuff.Mode.SRC_ATOP));
    }

    @Override
    protected void onDraw(Canvas canvas) {
        canvas.setDrawFilter(drawFilter);

        Path path = new Path();
        Path path2 = new Path();
        for (int i = 0; i < xValues.length - 1; i++) {
            float x, y, x2, y2, x3, y3, x4, y4;
            x = xValues[i];
            x4 = xValues[i + 1];
            x2 = x3 = (x + x4) / 2;

            y = yValues[i];
            y4 = yValues[i + 1];
            if (y == y4) {
                y2 = y3 = y;
            } else {
                y2 = y;
                y3 = y4;
            }
            if (i == xValues.length - 1) {
                x4 = mViewWidth;
                y4 = midHeight;
            }

            if (i == 0) {
                path.moveTo(x, y);
                path2.moveTo(x, y);
            }
            path.cubicTo(x2, y2, x3, y3, x4, y4); //闭合曲线
            path2.cubicTo(x2, y2, x3, y3, x4, y4);//正常曲线
        }

        path.lineTo(xValues[xValues.length - 1], mViewHeight / 2);
        path.lineTo(mViewWidth, mViewHeight / 2);
        path.lineTo(mViewWidth, mViewHeight);
        path.lineTo(0, mViewHeight);
        path.lineTo(0, mViewHeight / 2);
        path.lineTo(xValues[0], mViewHeight / 2);
        canvas.drawPath(path, dashPaint);  //绘制闭合曲线
        canvas.drawPath(path2, textPaint);//绘制曲线
    }

    //刷新曲线
    public void notifyGraphChanged(float[] xValues, float[] yValues) {
        this.xValues = xValues;
        this.yValues = yValues;
        invalidate();
    }
}
