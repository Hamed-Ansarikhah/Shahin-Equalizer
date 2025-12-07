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
	TextView txtDriver , txtFront , txtRear , txtUser , txtBalance ;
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


		String faderState = sharedpreferences.getString("fader_state","user");
		TextView txtFader = txtUser ;
		switch (faderState){
			case "balance":
				txtFader = txtBalance ;
				break;
			case "driver":
				txtFader = txtDriver ;
				break;
			case "front":
				txtFader = txtFront ;
				break;
			case "rear":
				txtFader = txtRear ;
				break;
			case "user":
				txtFader = txtUser ;
				break;
		}

		setBtnSelected(txtFader,faderState);

		myClick();

		return v;
	}

	private void myClick() {

		txtDriver.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View v) {
				mRRZoneY = 0;
				mRRZoneX = 0;
				setZoneValueChange(true);
				getPresenter().setZoneXY(mRRZoneX, mRRZoneY);
				Log.e("aaaaaaajhjsd", "DRIVERRRR");

				setBtnSelected(txtDriver, "driver");
			}
		});
		txtFront.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View v) {
				mRRZoneY = 0;
				mRRZoneX = 9;
				setZoneValueChange(true);
				getPresenter().setZoneXY(mRRZoneX, mRRZoneY);

				setBtnSelected(txtFront, "front");

			}
		});
		txtRear.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View v) {
				mRRZoneY = 18;
				mRRZoneX = 9;
				setZoneValueChange(true);
				getPresenter().setZoneXY(mRRZoneX, mRRZoneY);

				setBtnSelected(txtRear, "rear");

			}
		});
		txtUser.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View v) {
				int y = sharedpreferences.getInt("mRRZoneY" , 0);
				int x = sharedpreferences.getInt("mRRZoneX" , 0);

				mRRZoneY = y;
				mRRZoneX = x;
				setZoneValueChange(true);
				getPresenter().setZoneXY(mRRZoneX, mRRZoneY);
				Log.e("ssswedefl" , "Y==>   " + y);
				Log.e("ssswedefl" , "X==>   " + x);

				setBtnSelected(txtUser, "user");

			}
		});
	}

	public void resetButtonViews(){
		txtDriver.setBackgroundResource(R.drawable.frame_background);
		txtFront.setBackgroundResource(R.drawable.frame_background);
		txtRear.setBackgroundResource(R.drawable.frame_background);
		txtUser.setBackgroundResource(R.drawable.frame_background);
		txtBalance.setBackgroundResource(R.drawable.frame_background);
	}

	@Override
	public void onResume() {
		// TODO Auto-generated method stub
		super.onResume();
		getPresenter().onResume();


	}

	private void initView(View v) {
		txtDriver = v.findViewById(R.id.txtDriver);
		txtFront = v.findViewById(R.id.txtFront);
		txtRear = v.findViewById(R.id.txtRear);
		txtUser = v.findViewById(R.id.txtUser);
		txtBalance = v.findViewById(R.id.balance);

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
		zoneView.setOnZoneChangeListener(new ZoneView.OnZoneChangeListener() {//important
			@Override
			public void onStartTrackingTouch(ZoneView zone) {

//				setBtnSelected(txtUser, "user");

				mRRZoneX = zone.getx();
				mRRZoneY = zone.gety();
				getPresenter().setZoneXY(mRRZoneX, mRRZoneY);
				editor.putInt("mRRZoneX" , mRRZoneX).apply();
				editor.putInt("mRRZoneY" , mRRZoneY).apply();

				Log.d("Equalizer", "User is dragging. Current position: x=" + mRRZoneX + ", y=" + mRRZoneY);
			}

			@Override
			public void onStopTrackingTouch(ZoneView zone, boolean fromUser) {
				if (fromUser) {
					mRRZoneX = zone.getx();
					mRRZoneY = zone.gety();
					getPresenter().setZoneXY(mRRZoneX, mRRZoneY);
					editor.putInt("mRRZoneX" , mRRZoneX).apply();
					editor.putInt("mRRZoneY" , mRRZoneY).apply();

					setBtnSelected(txtUser, "user");
				}
			}
		});
	}

	private void setBtnSelected(TextView txtUser, String user) {
		Log.i("setBtnSelected","user : "+user);
		resetButtonViews();
		txtUser.setBackgroundResource(R.drawable.frame_background_active);
		editor.putString("fader_state", user).apply();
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
				setZoneValueChange(false);
				getPresenter().setZoneXY(mRRZoneX, mRRZoneY);
			}
			break;
			case R.id.zone_r:
				mRRZoneX += 1;
				if (mRRZoneX > 18) {
					mRRZoneX = 18;
				}
				setZoneValueChange(false);
				getPresenter().setZoneXY(mRRZoneX, mRRZoneY);
				break;
			case R.id.zone_u: {
				mRRZoneY -= 1;
				if (mRRZoneY < 0) {
					mRRZoneY = 0;
				}
				setZoneValueChange(false);
				getPresenter().setZoneXY(mRRZoneX, mRRZoneY);
			}
			break;
			case R.id.zone_d: {
				mRRZoneY += 1;
				if (mRRZoneY > 18) {
					mRRZoneY = 18;
				}
				setZoneValueChange(false);
				getPresenter().setZoneXY(mRRZoneX, mRRZoneY);
			}
			break;
			case R.id.balance: {
				setBtnSelected(txtBalance, "balance");

				mRRZoneY = 9;
				mRRZoneX = 9;
				setZoneValueChange(true);
				getPresenter().setZoneXY(mRRZoneX, mRRZoneY);
				Log.e("aaaaaaajhjsd", "BALANCE");
			}

			break;
			case R.id.txtDriver: {
				setBtnSelected(txtDriver, "driver");

				mRRZoneY = 0;
				mRRZoneX = 0;
				setZoneValueChange(true);
				getPresenter().setZoneXY(mRRZoneX, mRRZoneY);
				Log.e("aaaaaaajhjsd", "DRIVER");
			}


			break;

			case R.id.txtFront:
				setBtnSelected(txtFront, "front");
				mRRZoneY = 0;
				mRRZoneX = 9;
				setZoneValueChange(true);
				getPresenter().setZoneXY(mRRZoneX, mRRZoneY);
				break;

			case R.id.txtRear:
				setBtnSelected(txtRear, "rear");
				mRRZoneY = 18;
				mRRZoneX = 9;
				setZoneValueChange(true);
				getPresenter().setZoneXY(mRRZoneX, mRRZoneY);
				break;

			case R.id.txtUser:
				setBtnSelected(txtUser, "user");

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
			setZoneValueChange(false);
			// Restore button selection based on saved fader_state
			restoreButtonSelection();
		}
	}
	
	private void restoreButtonSelection() {
		// Load saved fader state
		String faderState = sharedpreferences.getString("fader_state", "user");
		TextView txtFader = txtUser;
		
		// Check if current zone X/Y matches predefined zones
		// This helps ensure the correct button is selected even if hardware values differ slightly
		if (faderState.equals("driver") && mRRZoneX == 0 && mRRZoneY == 0) {
			txtFader = txtDriver;
		} else if (faderState.equals("front") && mRRZoneX == 9 && mRRZoneY == 0) {
			txtFader = txtFront;
		} else if (faderState.equals("rear") && mRRZoneX == 9 && mRRZoneY == 18) {
			txtFader = txtRear;
		} else if (faderState.equals("balance") && mRRZoneX == 9 && mRRZoneY == 9) {
			txtFader = txtBalance;
		} else {
			// Use saved state
			switch (faderState) {
				case "balance":
					txtFader = txtBalance;
					break;
				case "driver":
					txtFader = txtDriver;
					break;
				case "front":
					txtFader = txtFront;
					break;
				case "rear":
					txtFader = txtRear;
					break;
				case "user":
				default:
					txtFader = txtUser;
					break;
			}
		}
		
		setBtnSelected(txtFader, faderState);
	}

	private void setZoneValueChange(boolean btnPressed) {
		if (zoneView != null) {
			zoneView.setValues(mRRZoneX, mRRZoneY, false);
			if(!btnPressed){
//				setBtnSelected(txtUser, "user");

			}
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
