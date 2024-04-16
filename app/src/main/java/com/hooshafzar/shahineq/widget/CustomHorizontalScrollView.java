package com.hooshafzar.shahineq.widget;
/*
 * @Date 2020/8/21 --10:14
 * @Package: com.hooshafzar.shahineq.widget
 * @Author: xuexb
 */

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HorizontalScrollView;

public class CustomHorizontalScrollView extends HorizontalScrollView {
    public CustomHorizontalScrollView(Context context) {
        this(context,null);
    }

    public CustomHorizontalScrollView(Context context, AttributeSet attrs) {
        this(context, attrs,0);
    }

    public CustomHorizontalScrollView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    @Override
    protected void onScrollChanged(int l, int t, int oldl, int oldt) {
        super.onScrollChanged(l, t, oldl, oldt);
        if(mScrollViewListener != null){
            mScrollViewListener.onScrollChanged(l,fromUser);
        }
    }

    private boolean fromUser;
    @Override
    public boolean onTouchEvent(MotionEvent ev) {
        switch (ev.getAction()){
            case KeyEvent.ACTION_DOWN:
                fromUser = true;
                break;
            case KeyEvent.ACTION_UP:
                fromUser = false;
                break;
        }
        return super.onTouchEvent(ev);
    }

    public interface ScrollViewListener{
        void onScrollChanged(int offset,boolean fromUser);
    }

    private ScrollViewListener mScrollViewListener;
    public void setScrollViewListener(ScrollViewListener mScrollViewListener){
        this.mScrollViewListener = mScrollViewListener;
    }

    @Override
    public void fling(int velocityX) {
        super.fling(velocityX/1000);
    }
}
