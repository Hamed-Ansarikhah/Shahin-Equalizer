package com.hooshafzar.shahineq.presenter.Rohm;

import android.content.Context;
import android.util.Log;

import com.hooshafzar.shahineq.modle.BaseModel;
import com.hooshafzar.shahineq.presenter.BasePresenter;
import com.hooshafzar.shahineq.view.BassFilterView;

public  class BassFilterPresenter extends BasePresenter<BassFilterView, BaseModel> {

	private static final String TAG = "BassFilterPresenter";

	public BassFilterPresenter(Context context) {
		super(context);
	}

	@Override
	public BaseModel bindModel() {
		return null;
	}

	@Override
	public void onHandleMessage(byte[] obj) {
		super.onHandleMessage(obj);
		try {
			if (Debug) {
				Log.d(TAG, "onBass:" + obj[0x28] + "," + obj[0x29]);
			}
			if (getView()==null) {
				return;
			}
			getView().onBassFrontValueChange(obj[0x28]);
			getView().onBassRearValueChange(obj[0x29]);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public void bassFilterFrontChange(int position) {
		mTWUtil.write(CMD, 0x28, position);
	}

	public void bassFilterRearChange(int position) {
		mTWUtil.write(CMD, 0x29, position);
	}

}
