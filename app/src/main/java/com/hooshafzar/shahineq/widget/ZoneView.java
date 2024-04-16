package com.hooshafzar.shahineq.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PixelFormat;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;

import com.hooshafzar.shahineq.R;
import com.hooshafzar.shahineq.Utils.Constant;

public class ZoneView extends View {
	private static final String TAG = "ZoneView";

	private int xmax = 9, ymax = 9;
	private int x, y;
	private Bitmap mBitmap = null;
	private Context mContext;
	public ZoneView(Context context) {
		this(context, null);
	}

	public ZoneView(Context context, AttributeSet attrs) {
		this(context, attrs, 0);
	}

	public ZoneView(Context context, AttributeSet attrs, int defStyle) {
		super(context, attrs, defStyle);
		mContext = context;
		TypedArray a = context.obtainStyledAttributes(attrs,
				R.styleable.EqFadingView, defStyle, 0);

		int n = a.getIndexCount();
		for (int i = 0; i < n; i++) {
			int attr = a.getIndex(i);
			switch (attr) {
				case R.styleable.EqFadingView_speakerDrawable:
					mBitmap = drawableToBitmap(a.getDrawable(attr));
					break;
				default:
					break;
			}
		}

		a.recycle();
		setClickable(true);
	}

	@Override
	protected void onDraw(Canvas canvas) {
		if(mBitmap != null) {
			canvas.drawBitmap(mBitmap, x - mBitmap.getWidth() / 2, y - mBitmap.getHeight() / 2, new Paint());
		}
		super.onDraw(canvas);
	}

	public interface OnZoneChangeListener {
		void onStartTrackingTouch(ZoneView zone);
		void onStopTrackingTouch(ZoneView zone,boolean mFromUser);
	}

	private OnZoneChangeListener mOnZoneChangeListener;

	public void setOnZoneChangeListener(OnZoneChangeListener l) {
		mOnZoneChangeListener = l;
	}

	void onStartTrackingTouch() {
		if (mOnZoneChangeListener != null) {
			mOnZoneChangeListener.onStartTrackingTouch(this);
		}
	}

	void onStopTrackingTouch() {
		if (mOnZoneChangeListener != null) {
			mOnZoneChangeListener.onStopTrackingTouch(this,mFromUser);
		}
	}

	public void setConf(int _xmax, int _ymax) {
		xmax = _xmax;
		ymax = _ymax;
	}

	public void setXYF(int _x, int _y) {
		if(mBitmap != null) {
			if(_x < 0) {
				_x = 0;
			}
			_x -= xmax;
			if(_x > xmax) {
				_x = xmax;
			}
			x = (_x * (getWidth() - mBitmap.getWidth()) / xmax + getWidth()) / 2;
			if(_y < 0) {
				_y = 0;
			}
			_y -= ymax;
			if(_y > ymax) {
				_y = ymax;
			}
			y = (_y * (getHeight() - mBitmap.getHeight()) / ymax + getHeight()) / 2;
			invalidate();
		}
	}

	private boolean mFromUser;
	public void setValues(int _x, int _y,boolean fromUser) {
		mFromUser = fromUser;
		if(mBitmap != null) {
			if(_x < 0) {
				_x = 0;
			}
			_x -= xmax;
			if(_x > xmax) {
				_x = xmax;
			}
			if(_x != ((x * 2 - getWidth()) * xmax / (getWidth() - mBitmap.getWidth()))) {
				x = (_x * (getWidth() - mBitmap.getWidth()) / xmax + getWidth()) / 2;
			}
			if(_y < 0) {
				_y = 0;
			}
			_y -= ymax;
			if(_y > ymax) {
				_y = ymax;
			}
			if(_y != ((y * 2 - getHeight()) * ymax / (getHeight() - mBitmap.getHeight()))) {
				y = (_y * (getHeight() - mBitmap.getHeight()) / ymax + getHeight()) / 2;
			}
			invalidate();
		}
	}

	public int getx() {
		return (x * 2 - getWidth()) * xmax / (getWidth() - mBitmap.getWidth()) + xmax;
	}

	public int gety() {
		return (y * 2 - getHeight()) * ymax / (getHeight() - mBitmap.getHeight()) + ymax;
	}

	@Override
	public boolean onTouchEvent(MotionEvent event) {
		mFromUser = true;
		switch(event.getAction()) {
			case MotionEvent.ACTION_DOWN:
			case MotionEvent.ACTION_MOVE: {
				x = (int)event.getX();
				y = (int)event.getY();
				if(x < (mBitmap.getWidth() / 2)) {
					x = mBitmap.getWidth() / 2;
				} else if(x > (getWidth() - mBitmap.getWidth() / 2)) {
					x = getWidth() - mBitmap.getWidth() / 2;
				}
				if(y < (mBitmap.getHeight() / 2)) {
					y = mBitmap.getHeight() / 2;
				} else if(y > (getHeight() - mBitmap.getHeight() / 2)) {
					y = getHeight() - mBitmap.getHeight() / 2;
				}
				invalidate();
				onStartTrackingTouch();
				break;
			}
			case MotionEvent.ACTION_UP: {
				onStopTrackingTouch();
				break;
			}
		}
		return true;
	}

	@Override
	protected void onDetachedFromWindow() {
		super.onDetachedFromWindow();
		if(mBitmap != null) {
			mBitmap.recycle();
			mBitmap = null;
		}
	}

	public void setSpeakerDrawable(Drawable bitmap){
		mBitmap = drawableToBitmap(bitmap);
	}

	public Bitmap drawableToBitmap(Drawable drawable) {
		if(drawable == null) return null;
		Bitmap bitmap = Bitmap.createBitmap( drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(),
				drawable.getOpacity() != PixelFormat.OPAQUE ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
		Canvas canvas = new Canvas(bitmap);
		drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
		drawable.draw(canvas);
		int W;
		int H;
		switch (Constant.eqType){
			case Constant.EQ_2313: {
				W = mContext.getResources().getDimensionPixelSize(R.dimen.tw_dp_w60);
				H = mContext.getResources().getDimensionPixelSize(R.dimen.tw_dp_w60);
				break;
			}
			case Constant.EQ_ROHM: {
				W = mContext.getResources().getDimensionPixelSize(R.dimen.tw_dp_w60);
				H = mContext.getResources().getDimensionPixelSize(R.dimen.tw_dp_w60);
				break;
			}
			default: {
				W = mContext.getResources().getDimensionPixelSize(R.dimen.tw_dp_w140);
				H = mContext.getResources().getDimensionPixelSize(R.dimen.tw_dp_w140);
				break;
			}
		}
		Bitmap newBmp = Bitmap.createScaledBitmap(bitmap,W, H, true);
		return newBmp;
	}
	public int getMax(){
		return xmax;
	}
}
