package com.hooshafzar.shahineq.fragment;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.TextView;

import com.hooshafzar.shahineq.R;
import com.hooshafzar.shahineq.fragment.Rohm.BaseFragment;
import com.hooshafzar.shahineq.presenter.NormalZonePresenter;
import com.hooshafzar.shahineq.view.NormalZoneSoundView;
import com.hooshafzar.shahineq.widget.EqScaleView;
import com.hooshafzar.shahineq.widget.EqScaleView.FrequencyType;
import com.hooshafzar.shahineq.widget.EqScaleView.OnValueChangeListener;
import com.hooshafzar.shahineq.widget.ZoneView;

/**
 * 声场设置 3段协议
 * 
 * @author HYH
 * 
 */
public  class NormalZoneFragment extends BaseFragment<NormalZoneSoundView, NormalZonePresenter>
		implements NormalZoneSoundView, OnClickListener {
	private ZoneView zoneView;
	private int mRRZoneX, mRRZoneY;
	private boolean isFirst = true;
	private int mLoundValue;
	private EqScaleView subW;
	private EqScaleView lound;
	TextView txtDriver , txtFront , txtRear , txtUser ;
	SharedPreferences.Editor editor;
	SharedPreferences sharedpreferences;
	@Override
	public void onCreate(Bundle savedInstanceState) {
		// TODO Auto-generated method stub
		super.onCreate(savedInstanceState);

	}

	@Override
	public View onCreateView(LayoutInflater inflater, ViewGroup container,
							 Bundle savedInstanceState) {
		View v = inflater.inflate(R.layout.fragment_zone_normal, null);
		sharedpreferences = getContext().getSharedPreferences("MyPREFERENCES", getContext().MODE_PRIVATE);
		editor = sharedpreferences.edit();
		initView(v);
		txtDriver = v.findViewById(R.id.txtDriver);
		txtFront = v.findViewById(R.id.txtFront);
		txtRear = v.findViewById(R.id.txtRear);
		txtUser = v.findViewById(R.id.txtUser);
		myClick();

		return v;
	}

	private void myClick() {
		txtDriver.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View v) {
				mRRZoneY = 0;
				mRRZoneX = 0;
				setZoneValueChange();
				getPresenter().setZoneXY(mRRZoneX, mRRZoneY);
				Log.e("aaaaaaajhjsd", "DRIVERRRR");
			}
		});
		txtFront.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View v) {
				mRRZoneY = 0;
				mRRZoneX = 9;
				setZoneValueChange();
				getPresenter().setZoneXY(mRRZoneX, mRRZoneY);
			}
		});
		txtRear.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View v) {
				mRRZoneY = 18;
				mRRZoneX = 9;
				setZoneValueChange();
				getPresenter().setZoneXY(mRRZoneX, mRRZoneY);
			}
		});
		txtUser.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View v) {
				int y = sharedpreferences.getInt("mRRZoneY" , 0);
				int x = sharedpreferences.getInt("mRRZoneX" , 0);

				mRRZoneY = y;
				mRRZoneX = x;
				setZoneValueChange();
				getPresenter().setZoneXY(mRRZoneX, mRRZoneY);
				Log.e("ssswedefl" , "Y==>   " + y);
				Log.e("ssswedefl" , "X==>   " + x);
			}
		});
	}

	@Override
	public void onResume() {
		// TODO Auto-generated method stub
		super.onResume();
		getPresenter().onResume();
	}

	private void initView(View v) {

		v.findViewById(R.id.zone_l).setOnClickListener(this);
		v.findViewById(R.id.zone_r).setOnClickListener(this);
		v.findViewById(R.id.zone_u).setOnClickListener(this);
		v.findViewById(R.id.zone_d).setOnClickListener(this);
		v.findViewById(R.id.balance).setOnClickListener(this);
		subW = (EqScaleView) v.findViewById(R.id.zone_sub_w);

		subW.setValueChangeListener(changeListener);
		lound = (EqScaleView) v.findViewById(R.id.zone_lound);
		lound.setValueChangeListener(changeListener);
		zoneView = (ZoneView) v.findViewById(R.id.zone);
		zoneView.setOnZoneChangeListener(new ZoneView.OnZoneChangeListener() {
			@Override
			public void onStartTrackingTouch(ZoneView zone) {
			}

			@Override
			public void onStopTrackingTouch(ZoneView zone, boolean fromUser) {
				if (fromUser) {
					mRRZoneX = zone.getx();
					mRRZoneY = zone.gety();
					getPresenter().setZoneXY(mRRZoneX, mRRZoneY);
					editor.putInt("mRRZoneX" , mRRZoneX).apply();
					editor.putInt("mRRZoneY" , mRRZoneY).apply();
				}
			}
		});
	}

	private OnValueChangeListener changeListener = new OnValueChangeListener() {

		@Override
		public void onValueChanged(EqScaleView eqScaleView, int frequencyType,
								   int value, int index, int mQPosi, int freq_HZ, boolean fromUser) {
			if (fromUser) {
				switch (frequencyType) {
					case FrequencyType.SUB_W:
						getPresenter().setSubWoof(value);
						break;
					case FrequencyType.LOUND:
						getPresenter().setLound(value);
						break;
					default:
						break;
				}

				Log.e("aaaakjhnbsdnkj" , "22222222");
			}
		}
	};

	@Override
	public NormalZonePresenter createPresenter() {
		return new NormalZonePresenter(getActivity());
	}

	@Override
	public NormalZoneSoundView createView() {
		return this;
	}

	@Override
	public void onClick(View view) {
		switch (view.getId()) {
			case R.id.zone_l: {
				mRRZoneX -= 1;
				if (mRRZoneX < 0) {
					mRRZoneX = 0;
				}
				setZoneValueChange();
				getPresenter().setZoneXY(mRRZoneX, mRRZoneY);
			}
			break;
			case R.id.zone_r:
				mRRZoneX += 1;
				if (mRRZoneX > 18) {
					mRRZoneX = 18;
				}
				setZoneValueChange();
				getPresenter().setZoneXY(mRRZoneX, mRRZoneY);
				break;
			case R.id.zone_u: {
				mRRZoneY -= 1;
				if (mRRZoneY < 0) {
					mRRZoneY = 0;
				}
				setZoneValueChange();
				getPresenter().setZoneXY(mRRZoneX, mRRZoneY);
			}
			break;
			case R.id.zone_d: {
				mRRZoneY += 1;
				if (mRRZoneY > 18) {
					mRRZoneY = 18;
				}
				setZoneValueChange();
				getPresenter().setZoneXY(mRRZoneX, mRRZoneY);
			}
			break;
			case R.id.balance: {
				mRRZoneY = 9;
				mRRZoneX = 9;
				setZoneValueChange();
				getPresenter().setZoneXY(mRRZoneX, mRRZoneY);
				Log.e("aaaaaaajhjsd", "BALANCE");
			}

			break;
			case R.id.txtDriver: {
				mRRZoneY = 0;
				mRRZoneX = 0;
				setZoneValueChange();
				getPresenter().setZoneXY(mRRZoneX, mRRZoneY);
				Log.e("aaaaaaajhjsd", "DRIVER");
			}


			break;

			case R.id.txtFront:

				break;

			case R.id.txtRear:

				break;

			case R.id.txtUser:

				break;
			default:
				break;
		}
	}

	@Override
	public void onZoneXY(int x, int y) {
		mRRZoneX = x;
		mRRZoneY = y;
		if (isFirst) {
			isFirst = false;
			setZoneValueChange();
		}
	}

	private void setZoneValueChange() {
		if (zoneView != null) {
			zoneView.setValues(mRRZoneX, mRRZoneY, false);
		}
	}

	@Override
	public void onLoundValueChange(int value) {
		if (lound != null) {
			if (!lound.fromUser) {
				lound.setValue(value, 0, false);
			}
		}
	}

	@Override
	public void onSubWoofValueChange(int value) {
		// TODO Auto-generated method stub
		if (subW != null) {
			if (!subW.fromUser) {
				subW.setValue(value, 0, false);
			}
		}
	}

}
