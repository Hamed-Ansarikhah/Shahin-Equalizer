package com.hooshafzar.shahineq.presenter.Rohm;

import android.content.Context;
import android.util.Log;

import com.hooshafzar.shahineq.modle.BaseModel;
import com.hooshafzar.shahineq.presenter.BasePresenter;
import com.hooshafzar.shahineq.view.BassBoostView;

public class BassBoostPresenter extends BasePresenter<BassBoostView,BaseModel> {

	private static final String TAG = "BassBoostPresenter";

	public BassBoostPresenter(Context context) {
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
			if (getView()==null) {
				Log.d(TAG, "bassBoostView ==null");
				return;
			}
			if (getView()==null) {
				return;
			}
			getView().onFrontBassBoost(obj[0x24]);
			getView().onFrontBassFreq(obj[0x25]);
			getView().onRearBassBoost(obj[0x26]);
			getView().onRearBassFreq(obj[0x27]);
			if (Debug) {
				Log.d(TAG, "BassBoostPresenter:" + obj[0x24] + "," + obj[0x25]
						+ "," + obj[0x26] + "," + obj[0x27]);
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	/**
	 * 前喇叭低音增强增益 0-12 DB
	 * 
	 * @param progress
	 */
	public void setBassBoostGainFront(int progress) {
		mTWUtil.write(0x0101, 0x24, progress);
	}

	/**
	 * 前喇叭低音增强频率 0：PASS；1：50Hz；2:63Hz ；3:80Hz ；4:100Hz；5:125Hz；6:160Hz；7:200Hz
	 * 
	 * @param progress
	 */
	public void setBassBoostFreqFront(int progress) {
		mTWUtil.write(0x0101, 0x25, progress);
	}

	/**
	 * 后喇叭低音增强增益 0-12 DB
	 * 
	 * @param progress
	 */
	public void setBassBoostGainRear(int progress) {
		mTWUtil.write(0x0101, 0x26, progress);
	}

	/**
	 * 后喇叭低音增强频率 0：PASS；1：50Hz；2:63Hz ；3:80Hz ；4:100Hz；5:125Hz；6:160Hz；7:200Hz
	 * 
	 * @param progress
	 */
	public void setBassBoostFreqRear(int progress) {
		mTWUtil.write(0x0101, 0x27, progress);
	}

}
