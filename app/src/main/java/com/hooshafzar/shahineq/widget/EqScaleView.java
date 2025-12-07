package com.hooshafzar.shahineq.widget;


import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.VerticalSeekBar;
import android.widget.VerticalSeekBar.OnSeekBarChangeListener;

import com.hooshafzar.shahineq.R;
import com.hooshafzar.shahineq.Utils.Constant;
import com.hooshafzar.shahineq.Utils.ResourceUtils;
import com.hooshafzar.shahineq.theme.ThemeHelper;
import com.hooshafzar.shahineq.theme.ThemeSwitchInfo;

public class EqScaleView extends LinearLayout implements
		OnSeekBarChangeListener {

	private SeekBar seekBarPop;
	private View pView;
	private ThemeSwitchInfo themeSwitchInfo;

	public interface FrequencyType {
		int eq1 = 1;
		int eq2 = 2;
		int eq3 = 3;
		int eq4 = 4;
		int eq5 = 5;
		int eq6 = 6;
		int eq7 = 7;
		int eq8 = 8;
		int eq9 = 9;
		int eq10 = 10;
		int eq11 = 11;
		int eq12 = 12;
		int eq13 = 13;
		int eq14 = 14;
		int eq15 = 15;
		int eq16 = 16;

		int SPDIF = 17;
		int CENTER = 18;
		int SUB_GAIN = 19;
		int SUB_FREQ = 20;
		int SUB_W = 21;
		int LOUND = 22;
	}

	public interface OnValueChangeListener {
		void onValueChanged(EqScaleView eqScaleView, int frequencyType,
				int value, int index, int mQPosi, int freq_HZ, boolean fromUser);
	}

	// private static final String TAG = EqScaleView.class.getSimpleName();
	private int maxValue = 14;
	private MultiLangTextView titleTxt;
	private MultiLangTextView tv_q;
	// private TextView valueTxt;
	private VerticalSeekBar scaleBar;
	private int frequencyType = FrequencyType.eq1;
	private int value = -100;
	private int minValue = -12;
	private OnValueChangeListener listener;
	private int progressMax = 24;
	private int index = -1;
	private MultiLangTextView valueTxt;
	public boolean fromUser;
	private Context context;

	public EqScaleView(Context context) {
		this(context, null);
	}

	public EqScaleView(Context context, AttributeSet attrs) {
		this(context, attrs, 0);
	}

	public EqScaleView(Context context, AttributeSet attrs, int defStyle) {
		super(context, attrs, defStyle);
		this.context = context;
		TypedArray a = context.obtainStyledAttributes(attrs,
				R.styleable.EqScaleView, defStyle, 0);

		int n = a.getIndexCount();
		for (int i = 0; i < n; i++) {
			int attr = a.getIndex(i);
			switch (attr) {
			case R.styleable.EqScaleView_value:
				value = a.getInt(attr, -100);
				break;
			case R.styleable.EqScaleView_frequencyType:
				frequencyType = a.getInt(attr, FrequencyType.eq1);
				break;
			case R.styleable.EqScaleView_min:
				this.minValue = a.getInt(attr, -12);
				break;
			case R.styleable.EqScaleView_max:
				this.maxValue = a.getInt(attr, 12);
				break;
			case R.styleable.EqScaleView_maxProgress:
				progressMax = a.getInt(attr, 28);
				break;
			case R.styleable.EqScaleView_index:
				index = a.getInt(attr, -1);
				break;
			default:
				break;
			}
		}
		a.recycle();
	}

	@Override
	protected void onFinishInflate() {
		super.onFinishInflate();
		valueTxt = (MultiLangTextView) findViewById(R.id.tv_value);
		titleTxt = (MultiLangTextView) findViewById(R.id.tv_title);
		tv_q = (MultiLangTextView) findViewById(R.id.tv_q);// Q值
		scaleBar = (VerticalSeekBar) findViewById(R.id.seekbar);
		scaleBar.setMax(progressMax);
		scaleBar.setOnSeekBarChangeListener(this);
		scaleBar.setOnTouchListener(new OnTouchListener() {

			@Override
			public boolean onTouch(View arg0, MotionEvent arg1) {
				fromUser = true;
				switch (arg1.getAction()) {
					case MotionEvent.ACTION_UP:
						fromUser = false;
						break;
					default:
						break;
				}
				arg0.getParent().requestDisallowInterceptTouchEvent(true);
				return false;
			}
		});

		int sbW;
		int sbH;
		Drawable mRbBF;
		switch (Constant.eqType) {
			case Constant.EQ_2313: {
				sbW = getResources().getDimensionPixelSize(R.dimen.tw_dp_w70);
				sbH = getResources().getDimensionPixelSize(R.dimen.tw_dp_w70);
				mRbBF = ResourceUtils.zoomImage(context, R.drawable.seek, sbW, sbH);
				scaleBar.setThumb(mRbBF);
				scaleBar.setThumbOffset(getResources().getDimensionPixelSize(R.dimen.tw_dp_w15));
				break;
			}
			case Constant.EQ_ROHM: {
				sbW = getResources().getDimensionPixelSize(R.dimen.tw_dp_w38);
				sbH = getResources().getDimensionPixelSize(R.dimen.tw_dp_w35);
				mRbBF = ResourceUtils.zoomImage(context, R.drawable.seek, sbW, sbH);
				scaleBar.setThumb(mRbBF);
				scaleBar.setThumbOffset(getResources().getDimensionPixelSize(R.dimen.tw_dp_w2));
				break;
			}
			case Constant.EQ_AK7602: {
				sbW = getResources().getDimensionPixelSize(R.dimen.tw_dp_w32);
				sbH = getResources().getDimensionPixelSize(R.dimen.tw_dp_w42);
				mRbBF = ResourceUtils.zoomImage(context, R.drawable.seek, sbW, sbH);
				scaleBar.setThumb(mRbBF);
				scaleBar.setThumbOffset(getResources().getDimensionPixelSize(R.dimen.tw_dp_w2));
				break;
			}
			case Constant.EQ_AK7604: {
				sbW = getResources().getDimensionPixelSize(R.dimen.tw_dp_w32);
				sbH = getResources().getDimensionPixelSize(R.dimen.tw_dp_w42);
				mRbBF = ResourceUtils.zoomImage(context, R.drawable.seek, sbW, sbH);
				scaleBar.setThumb(mRbBF);
				scaleBar.setThumbOffset(getResources().getDimensionPixelSize(R.dimen.tw_dp_w2));
				break;
			}
			default: {
				sbW = getResources().getDimensionPixelSize(R.dimen.tw_dp_w38);
				sbH = getResources().getDimensionPixelSize(R.dimen.tw_dp_w35);
				mRbBF = ResourceUtils.zoomImage(context, R.drawable.seek, sbW, sbH);
				scaleBar.setThumb(mRbBF);
				scaleBar.setThumbOffset(getResources().getDimensionPixelSize(R.dimen.tw_dp_w2));
				break;
			}
		}

		if (value == -100) {
			value = measureValue(scaleBar.getProgress());
			// EQLogUtils.i(TAG, "onFinishInflate(),value = " + value);
		}
		updateTitle();
		updateScaleBar(scaleBar.getProgress());
	}

	public VerticalSeekBar getSeekBar() {
		return scaleBar;
	}

	public int getMax() {
		return scaleBar.getMax();
	}

	public void setValueChangeListener(OnValueChangeListener l) {
		this.listener = l;
	}

	public void setMinValue(int minValue) {
		this.minValue = minValue;
	}

	public void setMaxValue(int maxValue) {
		this.progressMax = maxValue;
		scaleBar.setMax(progressMax);
	}

	public void setValue(int value, int mQPosi, boolean fromUser) {
		this.mQPosi = mQPosi;
		this.value=value;
		this.fromUser = fromUser;
		updateScaleBar(value);
		updateValue(measureValue(value));
		updateQS();
	}

	public int getFrequencyType() {
		return frequencyType;
	}

	public int getIndex() {
		return index;
	}

	public int[] mQValue = new int[] { R.string.qvalue0, R.string.qvalue1,
			R.string.qvalue2, R.string.qvalue3, R.string.qvalue4,
			R.string.qvalue5, R.string.qvalue6, R.string.qvalue7 };

	private int mQPosi = 0;
	private int freq_HZ;

	public void setTitle(String title,int freq_HZ){
		if (titleTxt!=null){
			titleTxt.setText(title);
			this.freq_HZ=freq_HZ;
		}
	}

	public void setTitle(String title){
		if (titleTxt!=null){
			titleTxt.setText(title);
			this.freq_HZ=freq_HZ;
		}
	}
	private void updateTitle() {
		if (titleTxt == null && tv_q == null)
			return;
		tv_q.setText(((double) mQPosi / 10)+"");
		tv_q.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View arg0) {
				popQValue(tv_q);
			}
		});
		switch (frequencyType) {
		case FrequencyType.eq1:
			titleTxt.setText("20");
			freq_HZ = 20;
			break;
		case FrequencyType.eq2:
			titleTxt.setText("50");
			freq_HZ = 50;
			break;
		case FrequencyType.eq3:
			titleTxt.setText("80");
			freq_HZ = 80;
			break;
		case FrequencyType.eq4:
			titleTxt.setText("125");
			freq_HZ = 125;
			break;
		case FrequencyType.eq5:
			titleTxt.setText("200");
			freq_HZ = 200;
			break;
		case FrequencyType.eq6:
			titleTxt.setText("315");
			freq_HZ = 500;
			break;
		case FrequencyType.eq7:
			titleTxt.setText("500");
			freq_HZ = 500;
			break;
		case FrequencyType.eq8:
			titleTxt.setText("800");
			freq_HZ = 800;
			break;
		case FrequencyType.eq9:
			titleTxt.setText("1K");
			freq_HZ = 1000;
			break;
		case FrequencyType.eq10:
			titleTxt.setText("1.25K");
			freq_HZ = 1250;
			break;
		case FrequencyType.eq11:
			titleTxt.setText("2K");
			freq_HZ = 2000;
			break;
		case FrequencyType.eq12:
			titleTxt.setText("3.15K");
			freq_HZ = 3150;
			break;
		case FrequencyType.eq13:
			titleTxt.setText("5K");
			freq_HZ = 5000;
			break;
		case FrequencyType.eq14:
			titleTxt.setText("8K");
			freq_HZ = 8000;
			break;
		case FrequencyType.eq15:
			titleTxt.setText("12.5K");
			freq_HZ = 12500;
			break;
		case FrequencyType.eq16:
			titleTxt.setText("16K");
			freq_HZ = 16000;
			break;
		case FrequencyType.SPDIF:
			titleTxt.setText(R.string.spidf);
			break;
		case FrequencyType.CENTER:
			titleTxt.setText(R.string.center);
			break;
		case FrequencyType.SUB_GAIN:
			titleTxt.setText(R.string.sub_gain);
			break;
		case FrequencyType.SUB_FREQ:
			titleTxt.setText(R.string.sub_freq);
			break;
		case FrequencyType.SUB_W:
			titleTxt.setText(R.string.subw);
			break;
		case FrequencyType.LOUND:
			titleTxt.setText(R.string.loud);
			break;


		default:
			break;
		}

	}

	public TextView getValueView(){
		return valueTxt;
	}

	public TextView getQView(){
		return tv_q;
	}

	public TextView getFCView(){
		return titleTxt;
	}
	
	private void updateValue(int value) {
		if (valueTxt == null) {
			return;
		}
		valueTxt.setText(value + "");
		if (frequencyType==FrequencyType.SPDIF) {
			if (value==0) {
				valueTxt.setText("24bits");
			}else if (value==1) {
				valueTxt.setText("20bits");
			}else if (value==2) {
				valueTxt.setText("16bits");
			}else if (value==3) {
				valueTxt.setText("32bits");
			}
		}
	}

	private void updateScaleBar(final int progress) {
		if (scaleBar == null)
			return;
		scaleBar.setProgress(progress);
//		final int oldProgress = scaleBar.getProgress();
//		ValueAnimator animator = ValueAnimator.ofFloat(0, 30);
//		animator.setDuration(1300);
//		animator.setInterpolator(new AccelerateDecelerateInterpolator());
//		animator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
//			@Override
//			public void onAnimationUpdate(ValueAnimator animation) {
//				float animatedValue = (float) animation.getAnimatedValue();
//				scaleBar.setProgress((int) (oldProgress + (progress - oldProgress)*animatedValue/30));
//			}
//		});
//		animator.start();
	}

	private void updateQS() {
		if (tv_q==null) {
			return;
		}
		tv_q.setText(((double) mQPosi / 10)+"");
	}

	private int measureValue(int progress) {
		return value = (int) ((progress / (float) scaleBar
				.getMax()) * (maxValue - minValue)) + minValue;
	}

	private int measureProgress() {
		return (int) (((float) (value - minValue) / (float) (maxValue - minValue)) * scaleBar
				.getMax());
	}

	@Override
	public void onProgressChanged(VerticalSeekBar arg0, int progress,
			boolean fromUser1) {
		// TODO Auto-generated method stub
		if (measureProgress()==arg0.getProgress()){
			return;
		}
		if (listener != null) {
			listener.onValueChanged(this, frequencyType, progress, index,
					mQPosi, freq_HZ, fromUser);
		}
		updateValue(measureValue(progress));
	}

	@Override
	public void onStartTrackingTouch(VerticalSeekBar arg0) {
		// TODO Auto-generated method stub
		if (measureProgress()==arg0.getProgress()){
			return;
		}
		if (listener != null) {
			listener.onValueChanged(this, frequencyType, arg0.getProgress(),
					index, mQPosi, freq_HZ, fromUser);
		}
		updateValue(measureValue(arg0.getProgress()));
	}

	@Override
	public void onStopTrackingTouch(VerticalSeekBar seekBar) {
		Log.d("EQPresente", "onStopTrackingTouch");
		if (measureProgress()==seekBar.getProgress()){
			return;
		}
		if (listener != null) {
			listener.onValueChanged(this, frequencyType, seekBar.getProgress(),
					index, mQPosi, freq_HZ, fromUser);
		}
		updateValue(measureValue(seekBar.getProgress()));
	}

	@SuppressLint("NewApi")
	private void popQValue(View view) {
		// 1.把对应的xml布局文件转换成View
		pView = LayoutInflater.from(context).inflate(
				R.layout.popup_eq_q_layout, null, false);
		// 2.创建PopupWindow实例
        int popW = (int) context.getResources().getDimensionPixelSize(R.dimen.tw_dp_w604);
        int popH = (int) context.getResources().getDimensionPixelSize(R.dimen.tw_dp_h130);
		final PopupWindow pop = new PopupWindow(pView, popW, popH);
		// 要让该PopupWindow点击四周消失，首先设置背景透明
		pop.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
		// 设置其四周可点击
		pop.setOutsideTouchable(true);
		seekBarPop = (SeekBar) pView.findViewById(R.id.seekbar_eq_pop);
		seekBarPop.setProgress(mQPosi);
		int sbW = getResources().getDimensionPixelSize(R.dimen.tw_dp_w31);
		int sbH = getResources().getDimensionPixelSize(R.dimen.tw_dp_h80);
		seekBarPop.setThumb(ResourceUtils.zoomImage(context,R.drawable.thumd_eq_q,sbW,sbH));
		seekBarPop.setThumbOffset(getResources().getDimensionPixelSize(R.dimen.tw_dp_w2));
		seekBarPop.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {

					@Override
					public void onStopTrackingTouch(SeekBar arg0) {
						// TODO Auto-generated method stub

					}

					@Override
					public void onStartTrackingTouch(SeekBar arg0) {
						// TODO Auto-generated method stub

					}

					@Override
					public void onProgressChanged(SeekBar bar,
							int position, boolean fromUser) {
						if (fromUser) {
							position += 7;
							listener.onValueChanged(EqScaleView.this,
									frequencyType, scaleBar.getProgress(),
									index, position, freq_HZ, true);
							tv_q.setText(((double) position / 10)+"");
						}
					}
				});
		// 4.显示
		// pop.showAsDropDown(view,-1,-262);//显示在view的下方，有两个相应的参数为偏移量
		// // 显示在屏幕中间：后面两个参数为偏移量
		if (themeSwitchInfo!=null){
			Context pluginContext = themeSwitchInfo.getPlugin().getPluginContext();
			pView.setBackground(ThemeHelper.getDrawable(pluginContext,themeSwitchInfo.getRohmEQFragmentPlugin().getEq_qValue_pop_bg()));
			seekBarPop.setBackground(ThemeHelper.getDrawable(pluginContext,themeSwitchInfo.getRohmEQFragmentPlugin().getEq_qValue_pop_seekbar_backgroud()));
			seekBarPop.setProgressDrawableTiled(ThemeHelper.getDrawable(pluginContext,themeSwitchInfo.getRohmEQFragmentPlugin().getEq_qValue_pop_seekbar_drawable()));
			seekBarPop.setThumb(ThemeHelper.getDrawable(pluginContext,themeSwitchInfo.getRohmEQFragmentPlugin().getEq_qValue_pop_seekbar_thumb()));
			seekBarPop.setThumbOffset(themeSwitchInfo.getRohmEQFragmentPlugin().getEq_seekbar_thumbOffset());
		}
		pop.showAtLocation(view, Gravity.CENTER, 0, 00);
		//
	}

	public void setThemeSwitchInfo(ThemeSwitchInfo info) {
		themeSwitchInfo =info;
	}

}
