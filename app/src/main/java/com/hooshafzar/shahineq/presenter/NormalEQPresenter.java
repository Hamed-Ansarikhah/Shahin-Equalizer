package com.hooshafzar.shahineq.presenter;


import android.content.Context;
import android.util.Log;

import com.hooshafzar.shahineq.Utils.Constant;
import com.hooshafzar.shahineq.Utils.SharedPreferencesUtils;
import com.hooshafzar.shahineq.activity.NormalActivity;
import com.hooshafzar.shahineq.modle.EqModel;
import com.hooshafzar.shahineq.view.EQView;

import java.util.Arrays;

public class NormalEQPresenter extends BasePresenter<EQView, EqModel> {
	private static final String TAG = "EQPresenter";
	private int mEqMode;

	public NormalEQPresenter(Context context) {
		super(context);
		getModel().initModeValue(Constant.eqNum);
	}

	@Override
	public EqModel bindModel() {
		return new EqModel(mContext);
	}

	@Override
	public void onResume() {
		// TODO Auto-generated method stub
		super.onResume();
		getModel().getModeValue(getEqMode());
	}

	public void onDestory() {
		getModel().setModeValue(getEqMode());
	}

	@Override
	public void onHandleMessage(byte[] obj) {
		try {
			mEqMode = obj[0]-1;
			if (Debug) {
				StringBuffer buffer = new StringBuffer();
				buffer.append("obj:");
				for (int i = 0; i < obj.length; i++) {
					buffer.append(obj[i] + ",");
				}
				Log.d(TAG, buffer.toString());
			}
			if (getView() == null) {
				Log.d(TAG, "getView() == null");
				return;
			}
			getView().onEqMode(mEqMode);
			
			// Special handling for user mode (mode 0)
			if (getEqMode() == 0) {
				// Load saved custom values from NormalEQValues
				int[] savedValues = SharedPreferencesUtils.getIntArrPref(mContext, Constant.NormalEQValues);
				if (savedValues != null && savedValues.length > 0 && savedValues.length == getModel().modeValues.length) {
					// Use saved custom values
					getModel().modeValues = Arrays.copyOf(savedValues, savedValues.length);
					getView().onEqValueChange(getModel().modeValues);
					getModel().saveEQMode(0);
				} else {
					// Fallback to default or current modeValues
					if (getModel().getSaveEqMode() == 0) {
						getView().onEqValueChange(getModel().modeValues);
					} else {
						int[] modeArray = getModel().getModeArray(getEqMode());
						getModel().modeValues = Arrays.copyOf(modeArray, modeArray.length);
						getView().onEqValueChange(getModel().modeValues);
						getModel().saveEQMode(getEqMode());
					}
				}
			} else {
				// For non-user modes, use existing logic
				if (getModel().getSaveEqMode() == getEqMode()) {
					getView().onEqValueChange(getModel().modeValues);
				} else {
					int[] modeArray = getModel().getModeArray(getEqMode());
					getModel().modeValues= Arrays.copyOf(modeArray,modeArray.length);
					getView().onEqValueChange(getModel().modeValues);
					getModel().saveEQMode(getEqMode());
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}



	/**
	 * EQ模式下发
	 * 
	 * @param mModePosi
	 */
	public void setEQMode(int mModePosi) {
		mTWUtil.write(0x0101, 0x00, mModePosi);
	}

	/**
	 * EQ 模式
	 * 
	 * @return
	 */
	public int getEqMode() {
		// TODO Auto-generated method stub
		return mEqMode;
	}


	/**
	 * pt2313协议
	 * 
	 * @param freqType
	 * @param gainValue
	 */
	public void setEqChange(int freqType, int gainValue) {
		mTWUtil.write(0x0101, freqType, gainValue);
	}

	/**
	 * 老协议（3段改12段）下发
	 *
	 * @param freqType
	 * @param progress
	 * @param index
	 */
	public void setEqChange(int freqType, int progress, int index) {
		if (Debug){
			Log.d("EQPresenter", "freqType:" + freqType + ",index:" + index);
		}
		int position=0;
		if (Constant.eqNum==Constant.EQ_TYPE_12){
			mTWUtil.write(0x0101, 0x07 + freqType, index);
			position = (freqType - 1) * 4 + index;
		}else {
			mTWUtil.write(0x0101, 0x07 + freqType, index/4);
			position = (freqType - 1) * 12 + index;
		}
		mTWUtil.write(0x0101, freqType, progress);
		if (position>=0&&position<getModel().modeValues.length){
			getModel().modeValues[position] = progress;
		}
		// Save to NormalEQValues
		SharedPreferencesUtils.setIntArrPref(mContext,Constant.NormalEQValues,getModel().modeValues);
		
		// If in user mode, also save to customValues in activity's SharedPreferences
		NormalActivity activity = NormalActivity.instance != null ? NormalActivity.instance.get() : null;
		if (activity != null && activity.userMode && activity.getModePos() == 0) {
			// Convert to string and save to activity's SharedPreferences
			StringBuilder sb = new StringBuilder();
			for (int i = 0; i < getModel().modeValues.length; i++) {
				sb.append(getModel().modeValues[i]);
				if (i < getModel().modeValues.length - 1) {
					sb.append(",");
				}
			}
			android.content.SharedPreferences prefs = activity.getApplicationContext().getSharedPreferences("MyPREFERENCES", android.content.Context.MODE_PRIVATE);
			prefs.edit().putString("customValues", sb.toString()).apply();
		}
	}

	/**
	 * 默认值
	 */
	public void setEQDefaut() {
		mTWUtil.write(0x0101, 0x21);
	}


}
