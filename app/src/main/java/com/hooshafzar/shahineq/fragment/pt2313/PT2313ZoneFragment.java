package com.hooshafzar.shahineq.fragment.pt2313;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.Button;

import com.hooshafzar.shahineq.R;
import com.hooshafzar.shahineq.fragment.Rohm.BaseFragment;
import com.hooshafzar.shahineq.presenter.pt2313.PT2313ZonePresenter;
import com.hooshafzar.shahineq.view.PT2313ZoneSoundView;
import com.hooshafzar.shahineq.widget.ZoneView;

/**
 * 声场设置
 * 
 * @author HYH
 * 
 */
public class PT2313ZoneFragment extends BaseFragment<PT2313ZoneSoundView, PT2313ZonePresenter>
		implements PT2313ZoneSoundView, OnClickListener {
	private ZoneView zoneView;
	private int mRRZoneX, mRRZoneY;
	private boolean isFirst = true;
	private Button mLound;
	private int mLoundValue;

	@Override
	public void onCreate(Bundle savedInstanceState) {
		// TODO Auto-generated method stub
		super.onCreate(savedInstanceState);
	}

	@Override
	public View onCreateView(LayoutInflater inflater, ViewGroup container,
			Bundle savedInstanceState) {
		View v = inflater.inflate(R.layout.fragment_zone_pt2313, null);
		initView(v);
		return v;
	}

	@Override
	public void onResume() {
		// TODO Auto-generated method stub
		super.onResume();
		getPresenter().onResume();
		setLoundChange();
	}

	private void setLoundChange() {
		Drawable drawable = mLound.getCompoundDrawables()[3];
		if (drawable != null) {
			if (mLoundValue == 0) {
				drawable.setLevel(0);
			} else {
				drawable.setLevel(1);
			}
		}
	}

	private void initView(View v) {

		v.findViewById(R.id.zone_l).setOnClickListener(this);
		v.findViewById(R.id.zone_r).setOnClickListener(this);
		v.findViewById(R.id.zone_u).setOnClickListener(this);
		v.findViewById(R.id.zone_d).setOnClickListener(this);
		v.findViewById(R.id.balance).setOnClickListener(this);
		mLound = (Button) v.findViewById(R.id.btn_lound);
		mLound.setOnClickListener(this);
		zoneView = (ZoneView) v.findViewById(R.id.zone);
		zoneView.setOnZoneChangeListener(new ZoneView.OnZoneChangeListener() {
			@Override
			public void onStartTrackingTouch(ZoneView zone) { }
			@Override
			public void onStopTrackingTouch(ZoneView zone,boolean fromUser) {
				if(fromUser) {
					mRRZoneX = zone.getx();
					mRRZoneY = zone.gety();
					getPresenter().setZoneXY(mRRZoneX, mRRZoneY);
				}
			}
		});

	}

	@Override
	public PT2313ZonePresenter createPresenter() {
		// TODO Auto-generated method stub
		return new PT2313ZonePresenter(getActivity());
	}

	@Override
	public PT2313ZoneSoundView createView() {
		// TODO Auto-generated method stub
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
		}
			break;
		case R.id.btn_lound: {
			mLoundValue = mLoundValue > 0 ? 0 : 2;
			setLoundChange();
			getPresenter().setLound(mLoundValue);
		}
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
			zoneView.setValues(mRRZoneX, mRRZoneY,false);
		}
	}

	@Override
	public void onLoundValueChange(int value) {
		mLoundValue = value;
		setLoundChange();
	}

	@Override
	public void onSubWoofValueChange(int value) {
		// TODO Auto-generated method stub
		
	}

}
