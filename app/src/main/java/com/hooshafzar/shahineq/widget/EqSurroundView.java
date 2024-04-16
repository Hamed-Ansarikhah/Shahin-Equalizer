package com.hooshafzar.shahineq.widget;

import java.math.BigDecimal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.PixelFormat;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;

import com.hooshafzar.shahineq.R;

public class EqSurroundView extends View {

	public interface OnValueChangeListener {
		void onValueChanged(int xValue, int yValue, boolean fromUser);
		
		void onHornDelayChanged(int fl, int fr, int rl, int rr, boolean fromUser);
	}

	protected int[] valuesBalance = new int[5];

	private int xValue;
	private int yValue;
	private Drawable speakerDrawable;
	private Drawable horizontalDrawable;
	private Drawable verticalDrawable;

	private int oldXValue;
	private int oldYValue;
	private OnValueChangeListener listener;

	private Bitmap flDrawable;

	private Bitmap frDrawable;

	private Bitmap rlDrawable;

	private Bitmap rrDrawable;

	private Bitmap rCenterDrawable;

	private Paint labaPaint;

	private PaintFlagsDrawFilter mFilter;

	private int width;

	private int height;

	private int speakerDrawableW;

	private int getX;

	private int speakerDrawableH;

	private int getY;

	private float flDegree;

	private float frDegree;

	private float rlDegree;

	private float rrDegree;

	private int maxValue;

	private float maxYValue;

	private float maxXValue;

	private int maxZoneValue=100;

	private int zoneY;

	private int zoneX;

	private Context mContext;

	public EqSurroundView(Context context) {
		this(context, null);
	}

	public EqSurroundView(Context context, AttributeSet attrs) {
		this(context, attrs, 0);
	}

	public EqSurroundView(Context context, AttributeSet attrs, int defStyle) {
		super(context, attrs, defStyle);
		initEqFadingView();
		mContext = context;
		TypedArray a = context.obtainStyledAttributes(attrs,
				R.styleable.EqFadingView, defStyle, 0);

		int n = a.getIndexCount();
		for (int i = 0; i < n; i++) {
			int attr = a.getIndex(i);
			switch (attr) {
			case R.styleable.EqFadingView_horizontalValue:
				xValue = a.getInt(attr, 0);
				break;

			case R.styleable.EqFadingView_verticalValue:
				yValue = a.getInt(attr, 0);
				break;

			case R.styleable.EqFadingView_maxZone:
				maxValue = a.getInt(attr, 100);
				double x = maxValue*(Math.cos(computingDegree(13, 10)));
//				maxXValue= (int) Math.round(x*10)/10;
				maxXValue= 8f;
//				double y = maxValue*(Math.sin(computingDegree(13, 17)));
				double y = x*(17/13);
//				maxYValue= (int) Math.round(y*10)/10;
				maxYValue= 10f;
				break;
			case R.styleable.EqFadingView_speakerDrawable:
				speakerDrawable = a.getDrawable(attr);
				break;
			case R.styleable.EqFadingView_horizontalDrawable:
				horizontalDrawable = a.getDrawable(attr);
				break;
			case R.styleable.EqFadingView_verticalDrawable:
				verticalDrawable = a.getDrawable(attr);
				break;
			case R.styleable.EqFadingView_FLDrawable:
				flDrawable = drawableToBitmap(a.getDrawable(attr));
				break;
			case R.styleable.EqFadingView_FRDrawable:
				frDrawable = drawableToBitmap(a.getDrawable(attr));
				break;
			case R.styleable.EqFadingView_RLDrawable:
				rlDrawable = drawableToBitmap(a.getDrawable(attr));
				break;
			case R.styleable.EqFadingView_RRDrawable:
				rrDrawable = drawableToBitmap(a.getDrawable(attr));
				break;
			case R.styleable.EqFadingView_RCenterDrawable:
				rCenterDrawable = drawableToBitmap(a.getDrawable(attr));
				break;
			default:
				break;
			}
		}

		a.recycle();
		setClickable(true);

		labaPaint = new Paint();
		labaPaint.setAntiAlias(true);
		labaPaint.setColor(Color.WHITE);
		labaPaint.setStyle(Paint.Style.STROKE);
		mFilter = new PaintFlagsDrawFilter(0, Paint.FILTER_BITMAP_FLAG);
		
		speakerDrawableW = speakerDrawable.getIntrinsicWidth();
		speakerDrawableH = speakerDrawable.getIntrinsicHeight();
	}

	public Bitmap drawableToBitmap(Drawable drawable) {
		if (drawable==null){
			return null;
		}
		int w = drawable.getIntrinsicWidth();
		int h = drawable.getIntrinsicHeight();
		Bitmap.Config config = drawable.getOpacity() != PixelFormat.OPAQUE ? Bitmap.Config.ARGB_8888
				: Bitmap.Config.RGB_565;
		Bitmap bitmap = Bitmap.createBitmap(w, h, config);
		// 注意，下面三行代码要用到，否则在View或者SurfaceView里的canvas.drawBitmap会看不到图
		Canvas canvas = new Canvas(bitmap);
		drawable.setBounds(0, 0, w, h);
		drawable.draw(canvas);
		int	W = mContext.getResources().getDimensionPixelSize(R.dimen.tw_dp_w120);
		int	H = mContext.getResources().getDimensionPixelSize(R.dimen.tw_dp_w120);
		Bitmap newBmp = Bitmap.createScaledBitmap(bitmap,W, H, true);
		return newBmp;
	}

	public void setOnFadingValueChangeListener(OnValueChangeListener l) {
		listener = l;
	}

	public int getHorizontalValue() {
		return xValue;
	}

	public int getVerticalValue() {
		return yValue;
	}

	public int getMax() {
		return maxValue;
	}
	public int getZoneMax() {
		return maxZoneValue;
	}
	public int getZoneX() {
		return maxZoneValue;
	}
	public int getZoneY() {
		return maxZoneValue;
	}

	public void setValues(int xValue, int yValue, boolean fromUser) {
		final float scaleH = (float) xValue / (float) maxZoneValue;
		final float scaleV = (float) yValue / (float) maxZoneValue;
		final int availableH = width - getPaddingLeft() - getPaddingRight()
				- speakerDrawableW;
		final int availableV = height - getPaddingTop() - getPaddingBottom()
				- speakerDrawableH;
		getX = getPaddingLeft() + (int) (scaleH * availableH)
				+ speakerDrawableW / 2;
		getY = getPaddingTop() + (int) (scaleV * availableV) + speakerDrawableH / 2;
		zoneX=xValue;
		zoneY=yValue;
		this.xValue = (int) (scaleH*maxXValue);
		this.yValue = (int) (scaleV*maxYValue);
		computingDegree4Horn();
		postInvalidate();
		if (listener != null)
			listener.onValueChanged(xValue, yValue, fromUser);
	}

	@Override
	protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
		width += getPaddingLeft() + getPaddingRight();
		height += getPaddingTop() + getPaddingBottom();

		width = Math.max(width, getSuggestedMinimumWidth());
		height = Math.max(height, getSuggestedMinimumHeight());
		setMeasuredDimension(resolveSizeAndState(width, widthMeasureSpec, 0),
				resolveSizeAndState(height, heightMeasureSpec, 0));
	}
	
	@Override
	protected void onSizeChanged(int w, int h, int oldw, int oldh) {
		// TODO Auto-generated method stub
		super.onSizeChanged(w, h, oldw, oldh);
		setValues(zoneX, zoneY, false);
	}
	@Override
	protected void onDraw(Canvas canvas) {
		draw5Laba(canvas);
		if (speakerDrawable != null) {
			int left = getX - speakerDrawableW / 2;
			int top = getY - speakerDrawableH / 2;
			int right = left + speakerDrawableW;
			int bottom = top + speakerDrawableH;

			speakerDrawable.setBounds(left, top, right, bottom);
			speakerDrawable.draw(canvas);
			if (horizontalDrawable != null) {
				int hw = horizontalDrawable.getIntrinsicWidth();
				int hh = horizontalDrawable.getIntrinsicHeight();
				top = top + speakerDrawableH / 2;
				bottom = top + hh;
				if (horizontalDrawable != null) {
					horizontalDrawable.setBounds(getPaddingLeft(), top,
							getPaddingLeft() + hw, bottom);
					horizontalDrawable.draw(canvas);
				}
			}
			if (verticalDrawable != null) {
				int vw = verticalDrawable.getIntrinsicWidth();
				int vh = verticalDrawable.getIntrinsicHeight();
				if (verticalDrawable != null) {
					left = left + speakerDrawableW / 2;
					verticalDrawable.setBounds(left, getPaddingTop(),
							left + vw, getPaddingTop() + vh);
					verticalDrawable.draw(canvas);
				}
			}
		}
	}

	/**
	 * 绘制五个喇叭
	 * 
	 * @param canvas
	 */
	private void draw5Laba(Canvas canvas) {
		width = (int)getContext().getResources().getDimension(R.dimen.tw_dp_w371);
		height = (int)getContext().getResources().getDimension(R.dimen.tw_dp_h438);
		canvas.setDrawFilter(mFilter);
		if (flDrawable != null) {
			// 保存当前画布状态
			canvas.save();
			// 旋转的是画布
			canvas.rotate(flDegree - 45, flDrawable.getWidth() / 2,
					flDrawable.getHeight() / 2);
			canvas.drawBitmap(flDrawable, 0, 0, labaPaint);
			// 恢复之前的画布状态
			canvas.restore();

		}

		if (frDrawable != null) {
			canvas.save();
			// px py 为旋转中心坐标
			canvas.rotate(45 - frDegree, width - frDrawable.getWidth() / 2,
					frDrawable.getHeight() / 2);
			canvas.drawBitmap(frDrawable, width - frDrawable.getWidth(), 0,
					labaPaint);
			canvas.restore();
		}

		if (rlDrawable != null) {
			canvas.save();
			canvas.rotate(45 - rlDegree, rlDrawable.getWidth() / 2, height*2/3);
			canvas.drawBitmap(rlDrawable, 0, height*2/3 - rlDrawable.getWidth()/2,
					labaPaint);
			canvas.restore();
		}

		if (rrDrawable != null) {
			canvas.save();
			canvas.rotate(rrDegree - 45, width - rrDrawable.getWidth() / 2,height*2/3);
			canvas.drawBitmap(rrDrawable, width - frDrawable.getWidth(), height*2/3
					- rlDrawable.getWidth()/2, labaPaint);
			canvas.restore();
		}
		
		if (rCenterDrawable != null) {
			canvas.save();
			canvas.drawBitmap(rCenterDrawable, width/2 - rCenterDrawable.getWidth()/2, height
					- rCenterDrawable.getWidth(), labaPaint);
			canvas.restore();
		}
	}

	@Override
	public boolean onTouchEvent(MotionEvent event) {
		final int action = event.getAction();
		int x = (int) event.getX();
		int y = (int) event.getY();
		if (x <= getPaddingLeft() + speakerDrawableW / 2) {
			x = getPaddingLeft() + speakerDrawableW / 2;
		} else if (x >= getWidth() - getPaddingRight() - speakerDrawableW / 2) {
			x = getWidth() - getPaddingRight() - speakerDrawableW / 2;
		}
		if (y <= getPaddingTop() + speakerDrawableH / 2) {
			y = getPaddingTop() + speakerDrawableH / 2;
		} else if (y >= getHeight() - getPaddingBottom() - speakerDrawableH / 2) {
			y = getHeight() - getPaddingBottom() - speakerDrawableH / 2;
		}
		getX = x;
		getY = y;
		switch (action & MotionEvent.ACTION_MASK) {
		case MotionEvent.ACTION_DOWN:
			oldXValue = xValue;
			oldYValue = yValue;
			invalidate();
			break;

		case MotionEvent.ACTION_MOVE:
			trackTouchEvent(event);
			break;

		case MotionEvent.ACTION_UP:
			trackTouchEvent(event);
			computTingDelayValue(xValue, yValue);
			break;

		case MotionEvent.ACTION_CANCEL:
			cancel();
			break;

		}
		return true;
	}

	private void initEqFadingView() {
		xValue = 0;
		yValue = 0;
		maxValue = 100;
	}
	/**
	 * 计算手指滑动x,y的值
	 * @param event
	 */
	private void trackTouchEvent(MotionEvent event) {
		final int w = getWidth();
		final int h = getHeight();
		final int availableH = w - getPaddingLeft() - getPaddingRight()
				- speakerDrawableW;
		final int availableV = h - getPaddingTop() - getPaddingBottom()
				- speakerDrawableH;
		final int x = (int) event.getX();
		final int y = (int) event.getY();
		float scaleH;
		float scaleV;

		if (x <= getPaddingLeft() + speakerDrawableW / 2) {
			scaleH = 0.0f;
		} else if (x >= w - getPaddingRight() - speakerDrawableW / 2) {
			scaleH = 1.0f;
		} else {
			scaleH = (float) (x - getPaddingLeft() - speakerDrawableH / 2)
					/ (float) availableH;
		}

		if (y <= getPaddingTop() + speakerDrawableH / 2) {
			scaleV = 0.0f;
		} else if (y >= h - getPaddingBottom() - speakerDrawableH / 2) {
			scaleV = 1.0f;
		} else {
			scaleV = (float) (y - getPaddingTop() - speakerDrawableH / 2)
					/ (float) availableV;
		}
		BigDecimal b = new BigDecimal(new Double(scaleV).toString());
		scaleV = (float) b.setScale(3, BigDecimal.ROUND_HALF_UP).doubleValue();
		BigDecimal b2 = new BigDecimal(new Double(scaleH).toString());
		scaleH = (float) b2.setScale(3, BigDecimal.ROUND_HALF_UP).doubleValue();
		xValue = (int) (scaleH * maxXValue);
		yValue = (int) (scaleV * maxYValue);
		zoneX = (int) (scaleH * maxZoneValue);
		zoneY = (int) (scaleV * maxZoneValue);
		computingDegree4Horn();
//		 Log.d("HYH", "horizontalValue=" + XValue
//		 + ", verticalValue=" +
//		 yValue+",scaleH="+scaleH+",scaleV="+scaleV);
		invalidate();
		if (oldXValue!=xValue||oldYValue!=yValue) {
			if (listener != null) {
				listener.onValueChanged(zoneX,zoneY, true);
			}
		}
		oldXValue=xValue;
		oldYValue=yValue;
	}

	private void computingDegree4Horn() {
		flDegree = computingDegree(zoneX, zoneY);
		frDegree = computingDegree(maxZoneValue - zoneX, zoneY);
		rlDegree = computingDegree(zoneX, Math.abs(maxZoneValue*2/3)- zoneY);
		rrDegree = computingDegree(maxZoneValue - zoneX, Math.abs(maxZoneValue*2/3)- zoneY);
	}

	/**
	 * 计算五个喇叭围绕触摸滑块的度数
	 * 
	 * @return
	 */
	private float computingDegree(int x, int y) {
		double radian = Math.atan2(y, x);
		if (radian < 0) {
			radian = radian + 2 * Math.PI;
		}
		return ((float) Math.round(Math.toDegrees(radian)));
	}

	/**
	 * 设置延时值 四个喇叭距离拖动点最远的延时为0
	 * 
	 * @param x
	 * @param y
	 */
	private void computTingDelayValue(int x, int y) {
		int fl = (int) Math.sqrt(x * x + y * y);
		int fr = (int) Math.sqrt((maxXValue - x) * (maxXValue - x) + y * y);
		int rl = (int) Math.sqrt(x * x + (maxYValue*2/3 - y) * (maxYValue*2/3 - y));
		int rr = (int) Math.sqrt((maxXValue - x) * (maxXValue - x)
				+ (maxYValue*2/3 - y) * (maxYValue*2/3 - y));
		int R = Math.max(Math.max(fl, fr), Math.max(rl, rr));// 取四个值中最大值
		if (listener!=null) {
			listener.onHornDelayChanged(R-fl, R-fr, R-rl, R-rr, true);
		}
	}

	private void cancel() {
		xValue = oldXValue;
		yValue = oldYValue;
		invalidate();
	}

	public void setLabaDrawable(Drawable fl, Drawable fr, Drawable rl, Drawable rc, Drawable rr){
		flDrawable = drawableToBitmap(fl);
		frDrawable = drawableToBitmap(fr);
		rlDrawable = drawableToBitmap(rl);
		rCenterDrawable = drawableToBitmap(rc);
		rrDrawable = drawableToBitmap(rr);
	}

	public void setSpeakerDrawable(Drawable drawable){
		if (drawable==null){
			speakerDrawable = drawable;
			return ;
		}
		int w = drawable.getIntrinsicWidth();
		int h = drawable.getIntrinsicHeight();
		Bitmap.Config config = drawable.getOpacity() != PixelFormat.OPAQUE ? Bitmap.Config.ARGB_8888
				: Bitmap.Config.RGB_565;
		Bitmap bitmap = Bitmap.createBitmap(w, h, config);
		Canvas canvas = new Canvas(bitmap);
		drawable.setBounds(0, 0, w, h);
		drawable.draw(canvas);
		int	W = mContext.getResources().getDimensionPixelSize(R.dimen.tw_dp_w60);
		int	H = mContext.getResources().getDimensionPixelSize(R.dimen.tw_dp_w60);
		Bitmap newBmp = Bitmap.createScaledBitmap(bitmap,W, H, true);
		Drawable newdrawable = new BitmapDrawable(mContext.getResources(), newBmp);
		speakerDrawable = newdrawable;
	}

}
