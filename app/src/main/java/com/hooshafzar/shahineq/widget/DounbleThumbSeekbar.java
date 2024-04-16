package com.hooshafzar.shahineq.widget;

import java.math.BigDecimal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Paint.Align;
import android.graphics.Paint.Style;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;

import com.hooshafzar.shahineq.R;
import com.hooshafzar.shahineq.Utils.ResourceUtils;

public class DounbleThumbSeekbar extends View {
	private Context _context;
	private static final int CLICK_ON_LOW = 1; // 手指在前滑块上滑动
	private static final int CLICK_ON_HIGH = 2; // 手指在后滑块上滑动
	private static final int CLICK_IN_LOW_AREA = 3; // 手指点击离前滑块近
	private static final int CLICK_IN_HIGH_AREA = 4; // 手指点击离后滑块近
	private static final int CLICK_OUT_AREA = 5; // 手指点击在view外
	private static final int CLICK_INVAILD = 0;
	private static final int[] STATE_NORMAL = {};
	private static final int[] STATE_PRESSED = {android.R.attr.state_pressed,
			android.R.attr.state_window_focused,};
	private static int mThumbMarginTop = 0; // 滑动块顶部离view顶部的距离
	private static int mTextViewMarginTop = 0; // 当前滑块文字距离view顶部距离
	private Drawable hasScrollBarBg; // 滑动条滑动后背景图
	private Drawable notScrollBarBg; // 滑动条未滑动背景图
	private Drawable mThumbLow; // 前滑块
	private Drawable mThumbHigh; // 后滑块
	private int mScollBarWidth; // 控件宽度 = 滑动条宽度 + 滑动块宽度
	private int mScollBarHeight; // 控件高度
	private int mThumbWidth; // 滑动块直径
	private double mOffsetLow = 0; // 前滑块中心坐标
	private double mOffsetHigh = 0; // 后滑块中心坐标
	private int mDistance = 0; // 总刻度是固定距离 两边各去掉半个滑块距离
	private int mFlag = CLICK_INVAILD; // 手指按下的类型
	private double defaultScreenLow = 0; // 默认前滑块位置百分比
	private double defaultScreenHigh = 100; // 默认后滑块位置百分比
	private OnSeekBarChangeListener mBarChangeListener;
	private boolean editable = true;// 是否处于可编辑状态
	private int miniGap = 5;// AB的最小间隔
	private double progressLow;// 起点(百分比)
	private double progressHigh;// 终点
	private int max = 11;
	public boolean fromUser;
	private Drawable textBg;
	private int mTextWidth;
	private int mTextHeight;
	private String[] tvValues = new String[]{"PASS", "25", "31.5", "40",
			"50", "63", "80", "100", "125", "160", "200", "250"};// 单位Hz
	private float mTextOffSetX = 25;
	private float mTextOffSety = 15;
	private int drawablePadding = 0;
	private int textSize = 12;
	private int mThumbHeight;
	private int dounbleSeekbarthumbOffSet = 0;
	private int textColor=Color.WHITE;

	public DounbleThumbSeekbar(Context context) {
		this(context, null);
	}

	public DounbleThumbSeekbar(Context context, AttributeSet attrs) {
		this(context, attrs, 0);
	}

	public DounbleThumbSeekbar(Context context, AttributeSet attrs, int defStyle) {
		super(context, attrs, defStyle);
		_context = context;
		TypedArray a = context.obtainStyledAttributes(attrs,
				R.styleable.DounbleThumbSeekbar, defStyle, 0);
		int n = a.getIndexCount();
		for (int i = 0; i < n; i++) {
			int attr = a.getIndex(i);
			switch (attr) {
				case R.styleable.DounbleThumbSeekbar_textOffSetX:
					this.mTextOffSetX = a.getInt(attr, 25);
					break;
				case R.styleable.DounbleThumbSeekbar_textOffSetY:
					this.mTextOffSety = a.getInt(attr, 15);
					break;
				case R.styleable.DounbleThumbSeekbar_textSize:
					textSize = a.getInt(attr, 12);
					break;
				case R.styleable.DounbleThumbSeekbar_backgroud:
					notScrollBarBg = a.getDrawable(attr);
					break;
				case R.styleable.DounbleThumbSeekbar_textBg:
					textBg = a.getDrawable(attr);
					break;
				case R.styleable.DounbleThumbSeekbar_progressDrawable:
					hasScrollBarBg = a.getDrawable(attr);
					break;
				case R.styleable.DounbleThumbSeekbar_thumb1:
					mThumbLow = a.getDrawable(attr);
					break;
				case R.styleable.DounbleThumbSeekbar_thumb2:
					mThumbHigh = a.getDrawable(attr);
					break;
				case R.styleable.DounbleThumbSeekbar_maxValue:
					max = a.getInt(attr, 11);
					break;
				case R.styleable.DounbleThumbSeekbar_drawablePadding:
					drawablePadding = a.getInt(attr, 10);
					break;
				case R.styleable.DounbleThumbSeekbar_dounbleSeekbarthumbOffSet:
					dounbleSeekbarthumbOffSet = a.getInt(attr, 0);
					break;
				default:
					break;
			}
		}
		a.recycle();

		int sbW = getResources().getDimensionPixelSize(R.dimen.tw_dp_w35);
		int sbH = getResources().getDimensionPixelSize(R.dimen.tw_dp_h38);
		mThumbLow = ResourceUtils.zoomImage(context,R.drawable.seek,sbW,sbH);
		mThumbHigh = ResourceUtils.zoomImage(context,R.drawable.seek,sbW,sbH);

		mThumbLow.setState(STATE_NORMAL);
		mThumbHigh.setState(STATE_NORMAL);
		// 设置滑动条高度
		mScollBarHeight = notScrollBarBg.getIntrinsicHeight();
		mScollBarWidth = notScrollBarBg.getIntrinsicWidth();
		// 设置滑动块直径
		mThumbWidth = mThumbLow.getIntrinsicWidth();
		mThumbHeight = mThumbLow.getIntrinsicHeight();

		// 设置tv的高度
		mTextHeight = textBg.getIntrinsicHeight();
		// 设置tv的宽度
		mTextWidth = textBg.getIntrinsicWidth();
	}

	/**
	 * 测量view尺寸（在onDraw()之前）
	 *
	 * @param widthMeasureSpec
	 * @param heightMeasureSpec
	 */
	protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
		int width = MeasureSpec.getSize(widthMeasureSpec);
		int height = MeasureSpec.getSize(heightMeasureSpec);
		mScollBarWidth = width;
		mScollBarHeight = height;
		if (mDistance == 0) {// 这里滑块中心坐标初始化的时候测量一下（根据mDistance是否赋值判断），并不需要不停地去测量。后面会根据进度计算滑块位置。
			mOffsetLow = mThumbWidth / 2;
			mOffsetHigh = height - mThumbWidth / 2;
		}
		mDistance = height - mThumbWidth ;
//		setProgressLow((int)defaultScreenLow);
//		setProgressHigh((int)defaultScreenHigh);
		setMeasuredDimension(width, height);
	}

	protected void onLayout(boolean changed, int l, int t, int r, int b) {
		super.onLayout(changed, l, t, r, b);
	}

	/**
	 * 绘制进度条
	 */
	protected void onDraw(Canvas canvas) {
		super.onDraw(canvas);
		// 设置绘制样式
		Paint text_Paint = new Paint();
		text_Paint.setTextAlign(Align.CENTER);
		text_Paint.setColor(textColor);
		text_Paint.setStyle(Style.FILL);
		text_Paint.setAntiAlias(true);
		text_Paint.setTextSize(textSize);

		int left = mThumbMarginTop + mThumbWidth / 2 - mScollBarWidth / 2;
		int right = mScollBarWidth;

		// 绘制是否可操作状态的下的不同样式，仅可编辑状态下显示进度条
		if (editable) {
			// 白色滑动条，两个滑块各两边部分
			notScrollBarBg.setBounds(0, 0, mThumbWidth, mScollBarHeight);
			notScrollBarBg.draw(canvas);

			// 红色滑动条，两个滑块中间部分
			hasScrollBarBg.setBounds(0, (int) mOffsetLow, mThumbWidth,
					(int) mOffsetHigh);
			hasScrollBarBg.draw(canvas);
		}

        // 前滑块
        if (mThumbLow != null) {
            int thumbLowLeft = (int) mThumbMarginTop;
            int thumbLowTop = (int) (mOffsetLow - mThumbHeight / 2) - dounbleSeekbarthumbOffSet;
            int thumbLowRight = (int) (thumbLowLeft + mThumbWidth);
            int thumbLowBottom = (int) (mOffsetLow + mThumbHeight / 2) - dounbleSeekbarthumbOffSet;
            mThumbLow.setBounds(thumbLowLeft, thumbLowTop, thumbLowRight, thumbLowBottom);
            mThumbLow.draw(canvas);
        }

        // 后滑块
        if (mThumbHigh != null) {
            int thumbHighLeft = (int) mThumbMarginTop;
            int thumbHighTop = (int) (mOffsetHigh - mThumbHeight / 2) - dounbleSeekbarthumbOffSet;
            int thumbHighRight = (int) (thumbHighLeft + mThumbWidth);
            int thumbHighBottom = (int) (mOffsetHigh + mThumbHeight / 2) - dounbleSeekbarthumbOffSet;
            mThumbHigh.setBounds(thumbHighLeft, thumbHighTop, thumbHighRight, thumbHighBottom);
            mThumbHigh.draw(canvas);
        }

        if (textBg != null) {
            // 前滑块tv
            int textLeft = (int) (mThumbWidth + drawablePadding);
            int textTop = (int) (mOffsetLow - mTextHeight / 2);
            int textRight = (int) (textLeft + mTextWidth);
            int textBottom = (int) (mOffsetLow + mTextHeight / 2);
            textBg.setBounds(textLeft, textTop, textRight, textBottom);
            textBg.draw(canvas);
            // 后滑块tv
            int textLeft2 = (int) (mThumbWidth + drawablePadding);
            int textTop2 = (int) (mOffsetHigh - mTextHeight / 2);
            int textRight2 = (int) (textLeft2 + mTextWidth);
            int textBottom2 = (int) (mOffsetHigh + mTextHeight / 2);
            textBg.setBounds(textLeft2, textTop2, textRight2, textBottom2);
            textBg.draw(canvas);
        }

        // 前滑块tv
        String textStr = tvValues[11 - (int) progressLow];
        float textX = (float) (mThumbWidth + drawablePadding + (mTextWidth / 2f));// 前滑块tv最左X轴往右偏移
        float textY = (float) (mOffsetLow + (mTextHeight / 2f) - (mTextHeight / 3.15f));// 前滑块tv最底部Y轴向上偏移
        canvas.drawText(textStr, textX, textY, text_Paint);
        // 后滑块tv
        String textStr2 = tvValues[11 - (int) progressHigh];
        float textX2 = (float) (mThumbWidth + drawablePadding + (mTextWidth / 2f));// 后滑块tv最左X轴往右偏移
        float textY2 = (float) (mOffsetHigh + (mTextHeight / 2f) - (mTextHeight / 3.15f));// 后滑块tv最底部Y轴上偏移
        canvas.drawText(textStr2, textX2, textY2, text_Paint);
    }

	// 手势监听
	@Override
	public boolean onTouchEvent(MotionEvent e) {
		if (!editable) {
			return false;
		}
		fromUser = true;
		if (e.getAction() == MotionEvent.ACTION_DOWN) {
			mFlag = getAreaFlag(e);
			if (mFlag == CLICK_ON_LOW) {
				mThumbLow.setState(STATE_PRESSED);
			} else if (mFlag == CLICK_ON_HIGH) {
				mThumbHigh.setState(STATE_PRESSED);
			} else if (mFlag == CLICK_IN_LOW_AREA) {
				mThumbLow.setState(STATE_PRESSED);
				mThumbHigh.setState(STATE_NORMAL);
				// 如果点击0-mThumbWidth/2坐标
				if (e.getY() < 0 || e.getY() <= mThumbHeight / 2) {
					mOffsetLow = mThumbHeight / 2;
				} else if (e.getY() > mScollBarHeight - mThumbHeight / 2) {
					mOffsetLow = mThumbHeight / 2 + mDistance;
				} else {
					mOffsetLow = formatInt(e.getY());

				}
			} else if (mFlag == CLICK_IN_HIGH_AREA) {
				mThumbHigh.setState(STATE_PRESSED);
				mThumbLow.setState(STATE_NORMAL);
				if (e.getY() >= mScollBarHeight - mThumbHeight / 2) {
					mOffsetHigh = mDistance + mThumbHeight / 2;
				} else {
					mOffsetHigh = formatInt(e.getY());
				}
			}
			// 更新滑块
			invalidate();
		} else if (e.getAction() == MotionEvent.ACTION_MOVE) {
			if (mFlag == CLICK_ON_LOW) {// 上
				if (e.getY() < 0 || e.getY() <= mThumbHeight / 2) {
					mOffsetLow = mThumbHeight / 2;
				} else if (e.getY() >= mScollBarHeight
						- (mThumbHeight + mThumbHeight / 2)) {
					mOffsetLow = mScollBarHeight - mThumbHeight / 2
							- mThumbHeight;
				} else {
					mOffsetLow = formatInt(e.getY());
					if (mOffsetLow > mOffsetHigh - mThumbHeight) {
						mOffsetHigh = mOffsetLow + mThumbHeight;
						return true;
					}
				}
			} else if (mFlag == CLICK_ON_HIGH) {
				if (e.getY() < mThumbHeight + mThumbHeight / 2) {
					mOffsetHigh = mThumbHeight + mThumbHeight / 2;
					mOffsetLow = mThumbHeight / 2;
				} else if (e.getY() > mScollBarHeight - mThumbHeight / 2) {
					mOffsetHigh = mScollBarHeight - mThumbHeight / 2;
				} else {
					mOffsetHigh = formatInt(e.getY());
					if (mOffsetHigh < mOffsetLow + mThumbHeight) {
						mOffsetLow = mOffsetHigh - mThumbHeight;
						return true;
					}

				}
			}
			// 更新滑块，每次滑块有动作都要执行此函数触发onDraw方法绘制新图片
			invalidate();
		} else if (e.getAction() == MotionEvent.ACTION_UP) {
			fromUser = false;
			mThumbLow.setState(STATE_NORMAL);
			mThumbHigh.setState(STATE_NORMAL);

		}
		// 当前滑块刻度
		progressLow = formatInt((mOffsetLow) * max
				/ (mDistance - mThumbHeight / 2)) - 1;
		progressHigh = formatInt((mOffsetHigh) * max
				/ (mDistance - mThumbHeight / 2)) - 1;
		if (mBarChangeListener != null) {
			if (progressLow < 0) {
				progressLow = 0;
			} else if (progressHigh > max) {
				progressHigh = max;
			}
			mBarChangeListener.onProgressChanged(this, progressLow,
					progressHigh, fromUser);
		}
		return true;
	}

	/**
	 * 设置是否可编辑状态，非可编辑状态将不能对AB点进行操作
	 *
	 * @param _b
	 */
	public void setEditable(boolean _b) {
		editable = _b;
		invalidate();
	}

	/**
	 * 获取当前手指位置
	 */
	public int getAreaFlag(MotionEvent e) {
		int left = mThumbMarginTop;
		int right = mThumbWidth + mThumbMarginTop;
		if (e.getX() >= left && e.getX() <= right
				&& e.getY() >= (mOffsetLow - mThumbWidth / 2)
				&& e.getY() <= mOffsetLow + mThumbWidth / 2) {
			return CLICK_ON_LOW;
		} else if (e.getX() >= left && e.getX() <= right
				&& e.getY() >= (mOffsetHigh - mThumbWidth / 2)
				&& e.getY() <= (mOffsetHigh + mThumbWidth / 2)) {
			return CLICK_ON_HIGH;
		} else if (e.getX() >= left
				&& e.getX() <= right
				&& ((e.getY() >= 0 && e.getY() < (mOffsetLow - mThumbWidth / 2)) || ((e
				.getY() > (mOffsetLow + mThumbWidth / 2)) && e.getY() <= ((double) mOffsetHigh + mOffsetLow) / 2))) {
			return CLICK_IN_LOW_AREA;
		} else if (e.getX() >= left
				&& e.getX() <= right
				&& (((e.getY() > ((double) mOffsetHigh + mOffsetLow) / 2) && e
				.getY() < (mOffsetHigh - mThumbWidth / 2)) || (e.getY() > (mOffsetHigh + mThumbWidth / 2) && e
				.getY() <= mScollBarWidth))) {
			return CLICK_IN_HIGH_AREA;
		} else if (!(e.getY() >= 0 && e.getY() <= mScollBarWidth
				&& e.getX() >= left && e.getX() <= right)) {
			return CLICK_OUT_AREA;
		} else {
			return CLICK_INVAILD;
		}
	}

	/**
	 * 设置前滑块位置
	 *
	 * @param progressLow
	 */
	public void setProgressLow(int progressLow) {
		this.defaultScreenLow = progressLow;
		this.progressLow = progressLow;
		mOffsetLow = ((progressLow + 1) * (mDistance - mThumbWidth / 2)) / max;
		invalidate();
	}

	/**
	 * 设置后滑块位置
	 *
	 * @param progressHigh
	 */
	public void setProgressHigh(int progressHigh) {
		this.defaultScreenHigh = progressHigh;
		this.progressHigh = progressHigh;
		mOffsetHigh = ((progressHigh + 1) * (mDistance - mThumbWidth / 2))
				/ max;
		invalidate();
	}

	/**
	 * 设置滑动监听
	 *
	 * @param mListener
	 */
	public void setOnSeekBarChangeListener(OnSeekBarChangeListener mListener) {
		this.mBarChangeListener = mListener;
	}

	/**
	 * 滑动监听，改变输入框的值
	 */
	public interface OnSeekBarChangeListener {
		// 滑动时
		void onProgressChanged(DounbleThumbSeekbar seekBar,
		                              double progressLow, double progressHigh, boolean fromUser);
	}

	/**
	 * 设置滑动结果为整数
	 */
	private int formatInt(double value) {
		BigDecimal bd = new BigDecimal(value);
		BigDecimal bd1 = bd.setScale(0, BigDecimal.ROUND_HALF_UP);
		return bd1.intValue();
	}

	public void setThumbTextOffSet(float x, float y) {
		this.mTextOffSetX = x;
		this.mTextOffSety = y;
	}

	public void setThumb(Drawable thumbLow, Drawable thumbHigh) {
		this.mThumbLow = thumbLow;
		this.mThumbHigh = thumbHigh;
	}

	public void setProgressDrawable(Drawable backgroud, Drawable progressDrawable) {
		this.notScrollBarBg=backgroud;
		this.hasScrollBarBg = progressDrawable;
	}

	public void setTextColor(int color){
		textColor=color;
	}
}
