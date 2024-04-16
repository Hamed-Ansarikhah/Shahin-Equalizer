package com.hooshafzar.shahineq.presenter.ak7604;

import android.content.Context;
import android.util.Log;

import com.hooshafzar.shahineq.modle.BaseModel;
import com.hooshafzar.shahineq.presenter.BasePresenter;
import com.hooshafzar.shahineq.view.Ak7604BassBoostView;

public class BassBoostPresenter extends BasePresenter<Ak7604BassBoostView,BaseModel> {

	private static final String TAG = "BassBoostPresenter";

	public BassBoostPresenter(Context context) {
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
			if (getView()==null) {
				Log.d(TAG, "bassBoostView ==null");
				return;
			}

			if(!AK7604isFirst){
				return;
			}else{
				AK7604isFirst = false;
			}

			getView().onHfExtendValueChange(obj[0x21]); //高频扩展
			getView().onYseffectorValueChange(obj[0x22]); //压缩效应器
			getView().onSurroundSoundValueChange(obj[0x23]); //环绕音
			getView().onLoudnessValueChange(obj[0x24]); //响度

			getView().onBassBoost(obj[0x27]); //低音增强增益 0-12
			getView().onBassFreq(obj[0x28]); //低音增强频率
			getView().onYINSE(obj[0x36]); //低音增强频率
			if (true) {
				Log.d(TAG, "BassBoostPresenter:" + obj[35] + "," + obj[36]
						+ "," + obj[29] + "," + obj[30]+"," + obj[31]+"," + obj[32]);
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	//高频扩展
	public void setHfExtendValue(int value) {
		if(getView() != null) {
			getView().onHfExtendValueChange(value);
		}
		mTWUtil.write(0x0101, 0x22, value);
	}

	//压缩效果器
	public void setYseffectorValue(int value) {
		if(getView() != null) {
			getView().onYseffectorValueChange(value);
		}
		mTWUtil.write(0x0101, 0x23, value);
	}

	//环绕音
	public void setSurroundSoundValue(int value) {
		if(getView() != null) {
			getView().onSurroundSoundValueChange(value);
		}
		mTWUtil.write(0x0101, 0x24, value);
	}

	//响度
	public void setLoudnessValueChange(int value) {
		if(getView() != null) {
			getView().onLoudnessValueChange(value);
		}
		mTWUtil.write(0x0101, 0x25, value);
	}

	//音色
	public void setYINSEValueChange(int value) {
		if(getView() != null) {
			getView().onYINSE(value);
		}
		mTWUtil.write(0x0101, 0x37, value);
	}

	//低音增强增益 0-12 DB
	public void setBassBoostGain(int value) {
		if(getView() != null) {
			getView().onBassBoost(value);
		}
		mTWUtil.write(0x0101, 0x28, value);
	}

	//低音增强频率 0：PASS；1：50Hz；2:63Hz ；3:80Hz ；4:100Hz；5:125Hz；6:160Hz；7:200Hz
	public void setBassBoostFreq(int value) {
		if(getView() != null) {
			getView().onBassFreq(value);
		}
		mTWUtil.write(0x0101, 0x29, value);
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
