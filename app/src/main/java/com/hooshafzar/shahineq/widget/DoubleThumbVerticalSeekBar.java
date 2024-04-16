package com.hooshafzar.shahineq.widget;
/*
 * @Date 2020/8/10 --15:19
 * @Package: com.xb.verticalseekbar
 * @Author: xuexb
 */

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;

import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

import com.hooshafzar.shahineq.R;

public class DoubleThumbVerticalSeekBar extends View {

    private int bg_left,bg_top,bg_right,bg_bottom; //未选中进度条的左，上，右，下
    private int mViewH,mViewW;
    private int progressBg_W; //进度条部分的宽度
    private int thumbViewH,thumbViewW;
    private static final int topMagin_default = 6,bottomMagin_default = 4 ,Max_default = 11,
            progressW_default = 6,thumbViewH_default = 27,thumbViewW_default = 34 ,thumbNumber_default = 1;
    private int progressW; //进度条宽度
    private int topMagin; //顶部边距
    private int bottomMagin;//底部边距
    private int roundR = 10 ;//圆角半径
    private int maxP; //最大进度值
    private float pointsThumb1[];  //存储滑块1的y坐标
    private float pointsThumb2[];  //存储滑块2的y坐标
    private float pointsThumb[];  //存储滑块的y坐标  只有一个滑块的情况
    private Context mContext;
    private Paint paint_text; //文本的画笔
    private Paint paint_bg;//未选中进度的画笔
    private Paint paint_pro; //选中进度的画笔
    private Drawable mThumb1;
    private Drawable mThumb2; //滑块2的图标
    private float downX;
    private float downY;
    private int mThumb1_Y;  //滑块1的Y坐标
    private int mThumb2_Y;
    private int mThumb1index;  //滑块1的下标   1-11
    private int mThumb2index;  //滑块2的下标   0-10
    private boolean isMoveThumb1;
    private boolean isMoveThumb2; //滑块2是否移动
    private PaintFlagsDrawFilter drawFilter;
    private int mThumbH; //滑块的高度
    private int mThumbW; //滑块的宽度
    private int textBgW; //右侧文本背景的宽度
    private int textBgH; //右侧文本背景的高度
    private String[] tvValues = new String[]{"PASS", "25", "31.5", "40",
            "50", "63", "80", "100", "125", "160", "200", "250"};// 单位Hz
    private RectF mRectF_Bg; //未选择进度 矩形4个点表示
    private RectF RectF2_Pro;
    private RectF RectF_Tv1; //右侧文本1
    private RectF RectF_Tv2;
    private Rect bounds1; //文本内容1
    private Rect bounds2;
    private int isShowText; //是否显示右侧文本  1显示  0不显示
    private static final int SHOW_TEXT = 1;
    private static final int NO_SHOW_TEXT = 0;
    private int mTextBg_MaginLeft = 4; //文本背景和滑块的左边距
    private int mTextBg_MaginRinght = 4; //文本背景和滑块的右边距
    private int mTextBg_paddingTop = 3;
    private int ThumbNumber;  //滑块的数量   1和2

    public DoubleThumbVerticalSeekBar(Context context) {
        this(context,null);
    }

    public DoubleThumbVerticalSeekBar(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs,0);
    }

    public DoubleThumbVerticalSeekBar(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        TypedArray a = context.obtainStyledAttributes(attrs, R.styleable.DoubleThumbVerticalSeekBar, defStyleAttr, 0);
        thumbViewH = a.getInt(R.styleable.DoubleThumbVerticalSeekBar_ThumbSizeH, thumbViewH_default);
        thumbViewW = a.getInt(R.styleable.DoubleThumbVerticalSeekBar_ThumbSizeW, thumbViewW_default);
        maxP = a.getInt(R.styleable.DoubleThumbVerticalSeekBar_Max, Max_default);
        topMagin = a.getInt(R.styleable.DoubleThumbVerticalSeekBar_topMagin, topMagin_default);
        bottomMagin = a.getInt(R.styleable.DoubleThumbVerticalSeekBar_bottomMagin, bottomMagin_default);
        progressW = a.getInt(R.styleable.DoubleThumbVerticalSeekBar_progressW, progressW_default);
        isShowText = a.getInt(R.styleable.DoubleThumbVerticalSeekBar_isShowText, SHOW_TEXT);
        ThumbNumber = a.getInt(R.styleable.DoubleThumbVerticalSeekBar_ThumbNumber, thumbNumber_default);

        thumbViewW = getResources().getDimensionPixelSize(R.dimen.tw_dp_w42);
        thumbViewH = getResources().getDimensionPixelSize(R.dimen.tw_dp_w32);
        progressW = getResources().getDimensionPixelSize(R.dimen.tw_dp_w8);
        a.recycle();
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
        paint_text = new Paint();
        mTextBg_MaginRinght = mContext.getResources().getDimensionPixelSize(R.dimen.tw_dp_w10);
        pointsThumb1 = new float[maxP];
        pointsThumb2 = new float[maxP];
        pointsThumb = new float[maxP+1];
        mThumb1index = maxP;
        paint_bg.setColor(Color.parseColor("#0E111C")); //进度条背景颜色
        //paint_pro.setColor(Color.parseColor("#FF406CFF"));//进度条的颜色
        paint_text.setColor(Color.parseColor("#FFFFFF"));//右侧文本颜色
        paint_text.setTextAlign(Paint.Align.LEFT);
        paint_text.setTextSize(mContext.getResources().getDimensionPixelSize(R.dimen.tw_dp_w16));
        paint_text.setAntiAlias(true);
        paint_bg.setAntiAlias(true);
        paint_pro.setAntiAlias(true);
        mThumb1 = zoomImage(R.drawable.seek,thumbViewW,thumbViewH);
        mThumb2 = zoomImage(R.drawable.seek,thumbViewW,thumbViewH);
    }

    //设置图标大小
    public Drawable zoomImage(int resId, int w, int h){
        Resources res = mContext.getResources();
        Bitmap oldBmp = BitmapFactory.decodeResource(res, resId);
        Bitmap newBmp = Bitmap.createScaledBitmap(oldBmp,w, h, true);
        Drawable drawable = new BitmapDrawable(res, newBmp);
        return drawable;
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        mViewH = h;
        mViewW = w;
        mThumbH = mThumb1.getIntrinsicHeight();
        mThumbW = mThumb1.getIntrinsicWidth();
        progressBg_W = mThumbW;
        bg_left = (progressBg_W-progressW)/2;
        bg_top = topMagin;
        bg_right = bg_left+progressW;
        bg_bottom = mViewH-bottomMagin;

        LinearGradient lg = new LinearGradient(0, 0, mViewW, mViewH, new int[]{Color.parseColor("#FF406CFF"),
                Color.parseColor("#FF19B4FF")}, null, Shader.TileMode.CLAMP);//
        paint_pro.setShader(lg);

        for(int i = 0; i < pointsThumb.length ; i++){
            pointsThumb[i] = (topMagin+mThumbH) + i*(bg_bottom - mThumbH -topMagin)/(maxP);
        }

        for(int i = 0; i < pointsThumb1.length ; i++){
            pointsThumb1[i] = (topMagin+mThumbH) + i*(bg_bottom - mThumbH*2 -topMagin)/(maxP-1);
        }
        for(int i = 0; i < pointsThumb2.length ; i++){
            pointsThumb2[i] = (topMagin+mThumbH*2) + i*(bg_bottom - mThumbH*2 -topMagin)/(maxP-1);
        }

        mThumb1.setBounds(0,bg_top,mThumbW,bg_top+mThumbH);
        mThumb2.setBounds(0,bg_bottom-mThumbH,mThumbW,bg_bottom);
        textBgW = mViewW-mTextBg_MaginLeft-mTextBg_MaginRinght-progressBg_W;
        textBgH = mThumbH - mTextBg_paddingTop*2;
        RectF2_Pro = new RectF(bg_left,getThumb1_Y()-mThumbH,bg_right,getThumb2_Y());
        mRectF_Bg = new RectF(bg_left,bg_top,bg_right,bg_bottom);
        RectF_Tv1 = new RectF(progressBg_W+mTextBg_MaginLeft,getThumb1_Y()-mThumbH+mTextBg_paddingTop,mViewW-mTextBg_MaginRinght,getThumb1_Y()-mTextBg_paddingTop);
        RectF_Tv2 = new RectF(progressBg_W+mTextBg_MaginLeft,getThumb2_Y()-mThumbH+mTextBg_paddingTop,mViewW-mTextBg_MaginRinght,getThumb2_Y()-mTextBg_paddingTop);
        bounds1 = new Rect();
        bounds2 = new Rect();
    }

    //绘制滑块1，滑块2 和选中进度 未选中进度
    @Override
    protected void onDraw(Canvas canvas) {
        canvas.setDrawFilter(drawFilter);
        drawProgressBg(canvas); //未选择进度
        drawProgressBar(canvas); //选中的进度
        mThumb1.draw(canvas); //滑块1
        if(ThumbNumber == 2) {
            mThumb2.draw(canvas);//滑块2
        }
        if(isShowText == SHOW_TEXT) { //是否显示右侧文本
            drawText1Bg(canvas); //右侧文本1背景
            drawText1(canvas);  //右侧文本1
            if(ThumbNumber == 2) {
                drawText2Bg(canvas); //右侧文本2背景
                drawText2(canvas);  //右侧文本2
            }
        }
    }

    //未选择进度
    private void drawProgressBg(Canvas canvas) {
        mRectF_Bg.set(bg_left,bg_top,bg_right,bg_bottom);
        canvas.drawRoundRect(mRectF_Bg, roundR, roundR, paint_bg); //未选中进度
    }

    //选中的进度
    private void drawProgressBar(Canvas canvas) {
        RectF2_Pro.set(bg_left,getThumb1_Y()-mThumbH/2,bg_right,getThumb2_Y());
        canvas.drawRoundRect(RectF2_Pro, roundR, roundR, paint_pro);//选中的进度
    }

    //右侧文本1背景
    private void drawText1Bg(Canvas canvas) {
        RectF_Tv1.set(progressBg_W+mTextBg_MaginLeft,getThumb1_Y()-mThumbH+3,mViewW-mTextBg_MaginRinght,getThumb1_Y()-3);
        canvas.drawRoundRect(RectF_Tv1, 4, 4, paint_bg); //上面滑块的text值 背景
    }

    //右侧文本2背景
    private void drawText2Bg(Canvas canvas) {
        RectF_Tv2.set(progressBg_W+mTextBg_MaginLeft,getThumb2_Y()-mThumbH+3,mViewW-mTextBg_MaginRinght,getThumb2_Y()-3);
        canvas.drawRoundRect(RectF_Tv2, 4, 4, paint_bg);//下面滑块的text值 背景
    }

    //右侧文本1
    private void drawText1(Canvas canvas) {
        paint_text.getTextBounds(tvValues[mThumb1index], 0, tvValues[mThumb1index].length(), bounds1);
        canvas.drawText(tvValues[mThumb1index],progressBg_W+4+(textBgW-bounds1.width())/2,getThumb1_Y()-mThumbH+3+(textBgH-bounds1.height())/2+bounds1.height(),paint_text);
    }

    //右侧文本2
    private void drawText2(Canvas canvas) {
        paint_text.getTextBounds(tvValues[mThumb2index], 0, tvValues[mThumb2index].length(), bounds2);
        canvas.drawText(tvValues[mThumb2index],progressBg_W+4+(textBgW-bounds2.width())/2,getThumb2_Y()-mThumbH+3+(textBgH-bounds2.height())/2+bounds2.height(),paint_text);
    }

    //s设置滑块1的位置
    public void setThumb1Progress(int progress) {
        if(progress < mThumb2index +1){   //不能低于滑块2的位置
            progress = mThumb2index +1;
        }
        if(progress > maxP){
            progress = maxP;
        }
        this.mThumb1index = progress;
        mThumb1.setBounds(0,getThumb1_Y()-mThumbH,mThumbW,getThumb1_Y());
        invalidate();
    }

    //设置滑块的位置
    public void setThumbProgress(int progress) {
        if(progress < 0){
            progress = 0;
        }
        if(progress > maxP){
            progress = maxP;
        }
        this.mThumb1index = progress;
        mThumb1.setBounds(0,getThumb1_Y()-mThumbH,mThumbW,getThumb1_Y());
        invalidate();
    }

    //s设置滑块2的位置
    public void setThumb2Progress(int progress) {
        if(progress < 0){
            progress = 0;
        }
        if(progress > mThumb1index -1 ){//不能高于滑块1的位置
            progress = mThumb1index -1;
        }
        this.mThumb2index = progress;
        mThumb2.setBounds(0,getThumb2_Y()-mThumbH,mThumbW,getThumb2_Y());
        invalidate();
    }

    //获取滑块2的y坐标
    private int getThumb1_Y(){
        if(ThumbNumber == 2) {
            return ((pointsThumb1.length - mThumb1index) * (bg_bottom - mThumbH * 2 - topMagin) / (maxP - 1) + mThumbH + topMagin);
        }else{
            return ((pointsThumb.length -1 - mThumb1index) * (bg_bottom - mThumbH - topMagin) / (maxP) + mThumbH + topMagin);
        }
    }

    //获取滑块2的y坐标
    private int getThumb2_Y(){
        if(ThumbNumber == 1){
            return bg_bottom;
        }else {
            return ((pointsThumb2.length - 1 - mThumb2index) * (bg_bottom - mThumbH * 2 - topMagin) / (maxP - 1) + mThumbH * 2 + topMagin);
        }
    }

    public int getThumb1Progress() {
        return mThumb1index;
    }
    public int getThumb2Progress() {
        return mThumb2index;
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        downX = event.getX();
        downY = event.getY();
        switch (event.getAction()) {
            case MotionEvent.ACTION_DOWN:
                if(isInnerMthum(mThumb1,event)){
                    isMoveThumb1 = true;
                }else if(isInnerMthum(mThumb2,event)){
                    isMoveThumb2 = true;
                }
                break;
            case MotionEvent.ACTION_MOVE:
                if(isMoveThumb1){
                    mThumb1_Y = (int) downY;
                    if(mThumb1_Y - mThumbH < topMagin){
                        mThumb1_Y = mThumbH + topMagin;
                    }
                    if(mThumb1_Y> getThumb2_Y() - (ThumbNumber == 1 ? 0 :mThumbH)){
                        mThumb1_Y = getThumb2_Y() - (ThumbNumber == 1 ? 0 :mThumbH);
                    }
                    int new_index = getIndex1(mThumb1_Y);
                    mThumb1index = new_index;
                    mThumb1.setBounds(0,getThumb1_Y() - mThumbH ,mThumbW,getThumb1_Y());
                    invalidate();
                }else if(isMoveThumb2){
                    mThumb2_Y = (int) downY;
                    if(mThumb2_Y < getThumb1_Y() + mThumbH){
                        mThumb2_Y = getThumb1_Y() + mThumbH;
                    }
                    if(mThumb2_Y > mViewH - bottomMagin){
                        mThumb2_Y = mViewH - bottomMagin;
                    }
                    int new_index = getIndex2(mThumb2_Y);
                    mThumb2index = new_index;
                    mThumb2.setBounds(0,getThumb2_Y() - mThumbH ,mThumbW ,getThumb2_Y());
                    invalidate();
                }
                break;
            case MotionEvent.ACTION_UP:
            case MotionEvent.ACTION_CANCEL:
                isMoveThumb1 = false;
                isMoveThumb2 = false;
                if(listener != null) {
                    if(ThumbNumber == 1){
                        listener.onStopTrackingTouch(this, mThumb1index, true);
                    }else {
                        listener.onStopTrackingTouch(this, mThumb1index, mThumb2index, true);
                    }
                }
                break;
        }
        return true;
    }

    //通过滑块的y坐标 返回滑块1的位置 （0-11）
    private int getIndex(float mThumb_y) {
        int index = 0 ;
        for(int i = 0; i < pointsThumb.length ; i++){

            if(mThumb_y <= pointsThumb[i]){
                index = pointsThumb.length -1 - i;
                break;
            }
        }
        return index;
    }

    //通过滑块1的y坐标 返回滑块1的位置 （1-11）
    private int getIndex1(float mThumb_y) {
        if(ThumbNumber == 1){
            return getIndex(mThumb_y);
        }
        int index = 0 ;
        for(int i = 0; i < pointsThumb1.length ; i++){
            if(mThumb_y <= pointsThumb1[i]){
                index = pointsThumb1.length - i;
                break;
            }
        }
        return index;
    }

    //通过滑块2的y坐标 返回滑块2的位置 （0-10）
    private int getIndex2(float mThumb_y) {
        int index = 0 ;
        for(int i = 0; i < pointsThumb2.length ; i++){
            if(i == pointsThumb2.length -1){
                pointsThumb2[i] = (topMagin+mThumbH*2) + i*(bg_bottom - mThumbH*2 -topMagin)/(maxP-1) + (bg_bottom - mThumbH*2 -topMagin)/(maxP-1)*0.8f;
            }
            if(mThumb_y <= pointsThumb2[i]){
                index = pointsThumb2.length -1 - i;
                break;
            }
        }
        return index;
    }

    //判断触摸点是否在滑块上
    private boolean isInnerMthum(Drawable mDrawable ,MotionEvent event) {
        float eventX = event.getX();
        float eventY = event.getY();
        return mDrawable.getBounds().contains((int) eventX, (int) eventY);
    }

    private OnSeekBarChangeListener listener;
    public void setOnSeekBarChangeListener(OnSeekBarChangeListener l) {
        this.listener = l;
    }

    //添加监听接口 把进度值回传给fragment
    public interface OnSeekBarChangeListener {
        void onStopTrackingTouch(DoubleThumbVerticalSeekBar slideView, int progress1,int progress2,boolean fromUser);
        void onStopTrackingTouch(DoubleThumbVerticalSeekBar slideView, int progress,boolean fromUser);
    }
}
