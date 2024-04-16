package com.hooshafzar.shahineq.presenter.ak7604;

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
	private boolean AK7604isFirst = true;
	@Override
	public void onHandleMessage(byte[] obj) {
		super.onHandleMessage(obj);
		try {
			if (Debug) {
				Log.d(TAG, "onBass:" + obj[0x2A] + "," + obj[0x2B]);
			}
			if (getView()==null) {
				return;
			}
			if(!AK7604isFirst){
				return;
			}else{
				AK7604isFirst = false;
			}
			getView().onBassFrontValueChange(obj[0x29]);
			getView().onBassRearValueChange(obj[0x2A]);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public void bassFilterFrontChange(int position) {
		if(getView() != null) {
			getView().onBassFrontValueChange(position);
		}
		mTWUtil.write(CMD, 0x2A, position);
	}

	public void bassFilterRearChange(int position) {
		if(getView() != null) {
			getView().onBassRearValueChange(position);
		}
		mTWUtil.write(CMD, 0x2B, position);
	}

}
