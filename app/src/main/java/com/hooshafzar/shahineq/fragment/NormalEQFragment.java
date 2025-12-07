package com.hooshafzar.shahineq.fragment;

import java.util.ArrayList;
import java.util.List;

import android.annotation.SuppressLint;
import android.content.Context;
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
import com.hooshafzar.shahineq.activity.NormalActivity;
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



	// Inside NormalEQFragment.java, but outside any class methods
	public interface OnUserEqChangeListener {
		void onUserEqChange(int[] obj);
	}

	// Create a listener variable in your fragment
	private OnUserEqChangeListener mListener;

	// In onAttach(), check if the hosting activity implements the interface
	@Override
	public void onAttach(Context context) {
		super.onAttach(context);
		if (context instanceof OnUserEqChangeListener) {
			mListener = (OnUserEqChangeListener) context;
		} else {
			// This is a good practice to ensure the Activity implements the listener
			throw new RuntimeException(context.toString()
					+ " must implement OnUserEqChangeListener");
		}
	}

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

		Log.i("NormalEQFragment","onCreate");
	}

	@Override
	public View onCreateView(LayoutInflater inflater, ViewGroup container,
	                         Bundle savedInstanceState) {
		v = inflater.inflate(R.layout.fragment_eq_normal, null, false);

		Log.i("NormalEQFragment","onCreateView");

		return v;
	}

	@Override
	public void onViewCreated(final View v, Bundle savedInstanceState) {
		super.onViewCreated(v, savedInstanceState);
		initView(v);

		Log.i("NormalEQFragment","onViewCreated");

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
//				if (Constant.eqNum==12){
//					View eq_normal_12 = LayoutInflater.from(getActivity()).inflate(
//							R.layout.eq_normal_12, null, false);
//					if (v instanceof RelativeLayout){
//						((RelativeLayout)v).addView(eq_normal_12);
//					} else if (v instanceof LinearLayout){
//						((LinearLayout)v).addView(eq_normal_12);
//					}
//					//设置进度条下的频率HZ
//					setChilden((LinearLayout) v.findViewById(R.id.eq_group), 0);
//					for (int i=0;i<mScaleViews_eq.size();i++){
//						mScaleViews_eq.get(i).setTitle(Constant.eqTitles_12[i]);
//					}
//					pageLayout.setVisibility(View.GONE);
//				}else{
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
//				}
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
									// Check if we're currently in a non-user mode
									// If so, collect all current values and switch to user mode
									if (mListener != null) {
										// Get current mode from activity
										NormalActivity activity = (NormalActivity) getActivity();
										if (activity != null && activity.getModePos() != 0) {
											// We're in a non-user mode, collect all current values
											int[] currentValues = new int[mScaleViews_eq.size()];
											for (int i = 0; i < mScaleViews_eq.size(); i++) {
												EqScaleView eqView = mScaleViews_eq.get(i);
												// Get the current value from the seekbar
												if (eqView.getSeekBar() != null) {
													currentValues[i] = eqView.getSeekBar().getProgress();
												} else {
													currentValues[i] = value; // fallback to the changed value
												}
											}
											// Update the changed value in the array
											int position = 0;
											if (Constant.eqNum == Constant.EQ_TYPE_12) {
												position = (frequencyType - 1) * 4 + index;
											} else {
												position = (frequencyType - 1) * 12 + index;
											}
											if (position >= 0 && position < currentValues.length) {
												currentValues[position] = value;
											}
											// Switch to user mode and save values
											mListener.onUserEqChange(currentValues);
										}
									}

									getPresenter().setEqChange(frequencyType, value, index);
									Log.d("EQPresenter","setChilden fromUser- frequencyType:"+frequencyType+"-value:"+value+"-index:"+index);

								}else{
									Log.d("EQPresenter","setChilden !fromUser- frequencyType:"+frequencyType+"-value:"+value+"-index:"+index);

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

//	@Override
//	public void onEqValueChange(int[] obj) {
//		for (int i = 0; i < mScaleViews_eq.size(); i++) {
//			EqScaleView eqScaleView = mScaleViews_eq.get(i);
//			if (!eqScaleView.fromUser) {
//				eqScaleView.setValue(obj[i], 0, false);
//			}
//		}
//
//	}

	@Override
	public void onEqValueChange(int[] obj) {
		// Log that the method has been called and show the incoming EQ values.
//		Log.d("NormalEQFragment", "onEqValueChange called. Received values: " + java.util.Arrays.toString(obj));

		// Ensure the number of sliders matches the number of values received to prevent crashes.
		if (obj.length != mScaleViews_eq.size()) {
//			Log.e("NormalEQFragment", "Mismatch between received values (" + obj.length + ") and number of EqScaleViews (" + mScaleViews_eq.size() + "). Aborting update.");
			return;
		}

		for (int i = 0; i < mScaleViews_eq.size(); i++) {
			EqScaleView eqScaleView = mScaleViews_eq.get(i);

			if (!eqScaleView.fromUser) {
				// Setting the value on the UI slider. The 'false' indicates this change is not from the user.
				eqScaleView.setValue(obj[i], 0, false);

			} else {
//				int lastMode = NormalActivity.mEqMode;
//
				mListener.onUserEqChange(obj);
//
//				if(lastMode!=0){
//					changeUserValues(obj);
//				}
//				jump to user mode
//				Log.d("NormalEQFragment", "Skipping update for slider " + i + " because it is being controlled by the user (fromUser=true).");
			}
		}

	}




	@Override
	public void onEqValueChange(int[] obj, int[] qValues) {

	}

	public void setEQModeToUser(int[] customEqValues) {
		changeUserValues(customEqValues);
	}

	private void changeUserValues(int[] obj) {
		Log.d("NormalEQFragment", "changeUserValues mScaleViews_eq.size(): "+mScaleViews_eq.size());

		for (int i = 0; i < mScaleViews_eq.size(); i++) {
			EqScaleView eqScaleView = mScaleViews_eq.get(i);
			// The 'fromUser' flag on the EqScaleView is used to prevent an infinite loop.
			// If the user is currently dragging this slider, we don't want to override their action
			// with a value coming from the system.
			// Setting the value on the UI slider. The 'false' indicates this change is not from the user.
//			eqScaleView.setValue(obj[i], 0, false);
			eqScaleView.setValue(obj[i], 0, false);

			if(i == 0 || i == 2 || i == 4 || i == 8 || i == 12 || i == 17 || i == 26 || i == 30 || i==35){
				getPresenter().setEqChange(eqScaleView.getFrequencyType(), obj[i], eqScaleView.getIndex());
			}

		}
	}


}
