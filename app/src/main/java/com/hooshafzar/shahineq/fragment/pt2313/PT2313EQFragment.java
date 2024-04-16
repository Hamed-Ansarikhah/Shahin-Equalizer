package com.hooshafzar.shahineq.fragment.pt2313;

import java.util.ArrayList;
import java.util.List;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.View.OnTouchListener;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.PopupWindow;

import com.hooshafzar.shahineq.R;
import com.hooshafzar.shahineq.Utils.Constant;
import com.hooshafzar.shahineq.fragment.Rohm.BaseFragment;
import com.hooshafzar.shahineq.presenter.pt2313.PT2313EQPresenter;
import com.hooshafzar.shahineq.view.PT2313EQView;
import com.hooshafzar.shahineq.widget.EqScaleView;
import com.hooshafzar.shahineq.widget.EqScaleView.OnValueChangeListener;

/**
 * EQ:pt2313硬件协议 新EQ
 * 
 * @author HYH
 * 
 */
@SuppressLint("InflateParams")
public class PT2313EQFragment extends BaseFragment<PT2313EQView, PT2313EQPresenter> implements
		PT2313EQView, OnClickListener {
	private int[] mEQMode = new int[] { R.string.user, R.string.normal,
			R.string.jazz, R.string.pop, R.string.classical, R.string.rock,
			R.string.soft, R.string.vocal, R.string.heavy_metal };
	private View pView;
	private PopupWindow popEQMode;
	private List<EqScaleView> mScaleViews_eq = new ArrayList<EqScaleView>();// 16断eq数据
	private View v;

	@Override
	public PT2313EQPresenter createPresenter() {
		// TODO Auto-generated method stub
		return new PT2313EQPresenter(getActivity());
	}

	@Override
	public PT2313EQView createView() {
		// TODO Auto-generated method stub
		return this;
	}

	@Override
	public void onCreate(Bundle savedInstanceState) {
		// TODO Auto-generated method stub
		super.onCreate(savedInstanceState);
	}

	@Override
	public View onCreateView(LayoutInflater inflater, ViewGroup container,
			Bundle savedInstanceState) {
		v = inflater.inflate(R.layout.fragment_eq_pt2313, null, false);
		// initView(v);
		return v;
	}

	@Override
	public void onViewCreated(final View v, Bundle savedInstanceState) {
		// TODO Auto-generated method stub
		super.onViewCreated(v, savedInstanceState);		
		initView(v);	
	}

	@Override
	public void onResume() {
		// TODO Auto-generated method stub
		super.onResume();
	}

	@Override
	public void onPause() {
		// TODO Auto-generated method stub
		super.onPause();
	}

	private void initView(View v) {
//		pView = LayoutInflater.from(getActivity()).inflate(
//				R.layout.popup_eq_mode_layout, null, false);
		// eqDefaut = (TextView) v.findViewById(R.id.eq_defaut);
		// eqDefaut.setOnClickListener(this);
		LinearLayout eq16Layout = (LinearLayout) v
				.findViewById(R.id.eq_16_group);
		setChilden(eq16Layout, 0);
		for (int i=0;i<mScaleViews_eq.size();i++){
			mScaleViews_eq.get(i).setTitle(Constant.eqTitles_pt2313[i]);
		}
	}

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
								if (fromUser) {
									getPresenter().setEqChange(
											frequencyType + 0x0a, value,
											mQPosi, freq_HZ);
								}
							}

						});

				(((EqScaleView) child).getSeekBar())
						.setOnTouchListener(new OnTouchListener() {

							@Override
							public boolean onTouch(View v, MotionEvent arg1) {
								((EqScaleView) child).fromUser = true;
								switch (arg1.getAction()) {
								case MotionEvent.ACTION_UP:
									((EqScaleView) child).fromUser = false;
									break;
								default:
									break;
								}
								if (getPresenter().getEqMode() >= 1) {
									return true;
								}
								return false;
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
	public void onEqValueChange(final byte[] obj) {
		for (int i = 0; i < mScaleViews_eq.size(); i++) {
			EqScaleView eqScaleView = mScaleViews_eq.get(i);
			if (!eqScaleView.fromUser) {
				if (i + 0x0b<obj.length) {
					eqScaleView.setValue(obj[i + 0x0b], 0, false);
				}
			} else {
				break;
			}
		}
	}

}
