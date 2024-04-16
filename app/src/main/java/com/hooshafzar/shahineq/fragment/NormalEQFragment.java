package com.hooshafzar.shahineq.fragment;

import java.util.ArrayList;
import java.util.List;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;

import com.hooshafzar.shahineq.R;
import com.hooshafzar.shahineq.Utils.Constant;
import com.hooshafzar.shahineq.fragment.Rohm.BaseFragment;
import com.hooshafzar.shahineq.presenter.NormalEQPresenter;
import com.hooshafzar.shahineq.view.EQView;
import com.hooshafzar.shahineq.widget.EqScaleView;
import com.hooshafzar.shahineq.widget.EqScaleView.OnValueChangeListener;

/**
 * 老EQ协议：3段协议改为12段/36段
 *
 * @author HYH
 */
@SuppressLint("InflateParams")
public class NormalEQFragment extends BaseFragment<EQView, NormalEQPresenter> implements
		EQView, OnClickListener {
	private View pView;
	private PopupWindow popEQMode;
	private List<EqScaleView> mScaleViews_eq = new ArrayList<EqScaleView>();// 16断eq数据
	private View v;
	private ImageView point0;
	private ImageView point1;
	private ImageView point2;
	private ImageView point3;

	@Override
	public NormalEQPresenter createPresenter() {
		return new NormalEQPresenter(getActivity());
	}

	@Override
	public EQView createView() {
		return this;
	}

	@Override
	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
	}

	@Override
	public View onCreateView(LayoutInflater inflater, ViewGroup container,
	                         Bundle savedInstanceState) {
		v = inflater.inflate(R.layout.fragment_eq_normal, null, false);
		return v;
	}

	@Override
	public void onViewCreated(final View v, Bundle savedInstanceState) {
		super.onViewCreated(v, savedInstanceState);
		initView(v);
	}

	@Override
	public void onResume() {
		super.onResume();
	}

	@Override
	public void onDestroy() {
		super.onDestroy();
	}

	@Override
	public void onPause() {
		// TODO Auto-generated method stub
		super.onPause();
		getPresenter().onDestory();
	}

	@SuppressLint("NewApi")
	private void initView(final View v) {
		pView = LayoutInflater.from(getActivity()).inflate(
				R.layout.eq_mode_layout_rohm, null, false);
		final View pageLayout = v.findViewById(R.id.page_layout);
		point0 = (ImageView) v.findViewById(R.id.page0);
		point1 = (ImageView) v.findViewById(R.id.page1);
		point2 = (ImageView) v.findViewById(R.id.page2);
		point3 = (ImageView) v.findViewById(R.id.page3);
		Handler mHandler = new Handler();

		//初始化进度条，延时加载
		mHandler.postDelayed(new Runnable() {
			@Override
			public void run() {
				if (Constant.eqNum==12){
					View eq_normal_12 = LayoutInflater.from(getActivity()).inflate(
							R.layout.eq_normal_12, null, false);
					if (v instanceof RelativeLayout){
						((RelativeLayout)v).addView(eq_normal_12);
					} else if (v instanceof LinearLayout){
						((LinearLayout)v).addView(eq_normal_12);
					}
					//设置进度条下的频率HZ
					setChilden((LinearLayout) v.findViewById(R.id.eq_group), 0);
					for (int i=0;i<mScaleViews_eq.size();i++){
						mScaleViews_eq.get(i).setTitle(Constant.eqTitles_12[i]);
					}
					pageLayout.setVisibility(View.GONE);
				}else{
					View eq_normal_36 = LayoutInflater.from(getActivity()).inflate(
							R.layout.eq_normal_36, null, false);
					if (v instanceof RelativeLayout){
						((RelativeLayout)v).addView(eq_normal_36);
					} else if (v instanceof LinearLayout){
						((LinearLayout)v).addView(eq_normal_36);
					}
					setChilden((LinearLayout) v.findViewById(R.id.eq_group), 0);
					for (int i=0;i<mScaleViews_eq.size();i++){
						mScaleViews_eq.get(i).setTitle(Constant.eqTitles_36[i]);
					}
					pageLayout.setVisibility(View.GONE);
//					eqScrollView = (HorizontalScrollView) v.findViewById(R.id.eq_HScrollview);
//					eqScrollView.setOnScrollChangeListener(scrollChangeListener);
				}
				getPresenter().onResume();
			}
		},200);
	}


	/**
	 * 滚动监听显示下方页数
	 */
	@SuppressLint("NewApi")
	private View.OnScrollChangeListener scrollChangeListener = new View.OnScrollChangeListener() {

		private int scrollX;

		@Override
		public void onScrollChange(View arg0, int x, int arg2, int oldX, int arg4) {
			scrollX = x;
			if (x >= 666 && x < 900) {
				point0.setImageResource(R.drawable.dian1);
				point1.setImageResource(R.drawable.dian);
				point2.setImageResource(R.drawable.dian1);
				point3.setImageResource(R.drawable.dian1);
			} else if (x >= 900 && x < 1500) {
				point0.setImageResource(R.drawable.dian1);
				point1.setImageResource(R.drawable.dian1);
				point2.setImageResource(R.drawable.dian);
				point3.setImageResource(R.drawable.dian1);
			} else if (x >= 1500) {
				point0.setImageResource(R.drawable.dian1);
				point1.setImageResource(R.drawable.dian1);
				point2.setImageResource(R.drawable.dian1);
				point3.setImageResource(R.drawable.dian);
			} else {
				point0.setImageResource(R.drawable.dian);
				point1.setImageResource(R.drawable.dian1);
				point2.setImageResource(R.drawable.dian1);
				point3.setImageResource(R.drawable.dian1);
			}
		}
	};

	/**
	 * 初始化16根进度条
	 *
	 * @param vg
	 * @param mode
	 */
	private void setChilden(ViewGroup vg, int mode) {
		for (int j = 0, c = vg.getChildCount(); j < c; j++) {
			final View child = vg.getChildAt(j);
			if (child instanceof EqScaleView) {
				mScaleViews_eq.add((EqScaleView) child);
				((EqScaleView) child)
						.setValueChangeListener(new OnValueChangeListener() {

							@Override
							public void onValueChanged(EqScaleView scaleView,
							                           int frequencyType, int value, int index,
							                           int mQPosi, int freq_HZ, boolean fromUser) {
								Log.d("EQPresenter","fromUser:"+fromUser);
								if (fromUser) {
									getPresenter().setEqChange(frequencyType, value, index);
								}
							}

						});
			}
		}
	}

	@Override
	public void onClick(View view) {
		switch (view.getId()) {
			// case R.id.eq_defaut:
			// getPresenter().setEQDefaut();
			// break;
			default:
				break;
		}
	}

	@Override
	public void onEqMode(int mode) {
		// TODO Auto-generated method stub

	}

	@Override
	public void onEqValueChange(byte[] obj) {
	}

	@Override
	public void onEqValueChange(int[] obj) {
		for (int i = 0; i < mScaleViews_eq.size(); i++) {
			EqScaleView eqScaleView = mScaleViews_eq.get(i);
			if (!eqScaleView.fromUser) {
				eqScaleView.setValue(obj[i], 0, false);
			}
		}
	}

	@Override
	public void onEqValueChange(int[] obj, int[] qValues) {

	}

}
