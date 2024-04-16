package com.hooshafzar.shahineq.presenter.ak7602;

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
				Log.d(TAG, "onBass:" + obj[37] + "," + obj[38]);
			}
			if (getView()==null) {
				return;
			}
			getView().onBassFrontValueChange(obj[37]);
			getView().onBassRearValueChange(obj[38]);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public void bassFilterFrontChange(int position) {
		mTWUtil.write(CMD, 0x26, position);
	}

	public void bassFilterRearChange(int position) {
		mTWUtil.write(CMD, 0x27, position);
	}

}
