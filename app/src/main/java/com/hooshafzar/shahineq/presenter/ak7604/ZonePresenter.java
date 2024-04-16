package com.hooshafzar.shahineq.presenter.ak7604;

import android.content.Context;
import android.util.Log;

import com.hooshafzar.shahineq.modle.BaseModel;
import com.hooshafzar.shahineq.presenter.BasePresenter;
import com.hooshafzar.shahineq.view.AK7604ZoneSoundView;

public  class ZonePresenter extends BasePresenter<AK7604ZoneSoundView, BaseModel> {

	private static final String TAG = "ZonePresenter";

	public ZonePresenter(Context context) {
		super(context);
	}

	@Override
	public BaseModel bindModel() {
		return null;
	}

	private boolean AK7604isFirst = true;

	@Override
	public void onHandleMessage(byte[] obj) {
		// TODO Auto-generated method stub
		super.onHandleMessage(obj);
		try {
			if (Debug) {
				Log.d(TAG, "onZoneXY:" + obj[0x25] + "," + obj[0x26] + ","
						+ obj[0x2F] + "," + obj[0x33] + "," + obj[0x22] + ","
						+ obj[0x23]);
			}
			if (getView()==null) {
				return;
			}

			getView().onZFValueChange((byte)(obj[0x2b] & 0xff));
			getView().onSubGainValueChange(obj[0x25]);
			getView().onSubFreqValueChange(obj[0x26]);

			if(!AK7604isFirst){
				return;
			}else{
				AK7604isFirst = false;
			}

			getView().onFrontLLabaValueChange(obj[0x2c]); //前左喇叭
			getView().onFrontRLabaValueChange(obj[0x2d]); //前右喇叭
			getView().onLaterLLabaValueChange(obj[0x2e]); //后左喇叭
			getView().onLaterRLabaValueChange(obj[0x2f]); //后右喇叭
			getView().onCenterLabaValueChange(obj[0x30]); //中间喇叭

		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public void setFrontLLabaValue(int value) {mTWUtil.write(0x0101, 0x2D, value);}
	public void setFrontRLabaValue(int value) {
		mTWUtil.write(0x0101, 0x2E, value);
	}
	public void setLaterLLabaValue(int value) {
		mTWUtil.write(0x0101, 0x2F, value);
	}
	public void setLaterRLabaValue(int value) {mTWUtil.write(0x0101, 0x30, value);}
	public void setCenterLabaValue(int value) {
		if(getView() != null) {
			getView().onCenterLabaValueChange(value);
		}
		mTWUtil.write(0x0101, 0x31, value);
	}

	public void setFrontLDelayValue(int value) {mTWUtil.write(0x0101, 0x32, value);}
	public void setFrontRDelayValue(int value) {
		mTWUtil.write(0x0101, 0x33, value);
	}
	public void setLaterLDelayValue(int value) {mTWUtil.write(0x0101, 0x34, value);}
	public void setLaterRDelayValue(int value) {mTWUtil.write(0x0101, 0x35, value);}
	public void setCenterDelayValue(int value) {mTWUtil.write(0x0101, 0x36, value);}
	int newConfig;
	public void setZF(int i,byte config){
		switch (i){
			case 0:
				newConfig =  (getBit(config, 5) ? 0x20 : 0x00)
						+ (getBit(config, 4) ? 0x10 : 0x00)
						+ (getBit(config, 3) ? 0x08 : 0x00)
						+ (getBit((byte)config, 2) ? 0x04 : 0x00)
						+ (getBit((byte)config, 1) ? 0x02 : 0x00)
						+ ((config & 0x01) != 0x01 ? 0x01 : 0x00);
				break;
			case 1:
				newConfig =  (getBit((byte)config, 5) ? 0x20 : 0x00)
						+ (getBit((byte)config, 4) ? 0x10 : 0x00)
						+ (getBit((byte)config, 3) ? 0x08 : 0x00)
						+ (getBit((byte)config, 2) ? 0x04 : 0x00)
						+ ((config & 0x02) != 0x02 ? 0x02 : 0x00)
						+ (getBit((byte)config, 0) ? 0x01 : 0x00);
				break;
			case 2:
				newConfig =  (getBit((byte)config, 5) ? 0x20 : 0x00)
						+ (getBit((byte)config, 4) ? 0x10 : 0x00)
						+ (getBit((byte)config, 3) ? 0x08 : 0x00)
						+ ((config & 0x04) != 0x04 ? 0x04 : 0x00)
						+ (getBit((byte)config, 1) ? 0x02 : 0x00)
						+ (getBit((byte)config, 0) ? 0x01 : 0x00);
				break;
			case 3:
				newConfig =  (getBit((byte)config, 5) ? 0x20 : 0x00)
						+ (getBit((byte)config, 4) ? 0x10 : 0x00)
						+ ((config & 0x08) != 0x08 ? 0x08 : 0x00)
						+ (getBit((byte)config, 2) ? 0x04 : 0x00)
						+ (getBit((byte)config, 1) ? 0x02 : 0x00)
						+ (getBit((byte)config, 0) ? 0x01 : 0x00);
				break;
			case 4:
				newConfig =  (getBit((byte)config, 5) ? 0x20 : 0x00)
						+ ((config & 0x10) != 0x10 ? 0x10 : 0x00)
						+ (getBit((byte)config, 3) ? 0x08 : 0x00)
						+ (getBit((byte)config, 2) ? 0x04 : 0x00)
						+ (getBit((byte)config, 1) ? 0x02 : 0x00)
						+ (getBit((byte)config, 0) ? 0x01 : 0x00);
				break;
			case 5:
				newConfig =  ((config & 0x20) != 0x20 ? 0x20 : 0x00)
						+ (getBit((byte)config, 4) ? 0x10 : 0x00)
						+ (getBit((byte)config, 3) ? 0x08 : 0x00)
						+ (getBit((byte)config, 2) ? 0x04 : 0x00)
						+ (getBit((byte)config, 1) ? 0x02 : 0x00)
						+ (getBit((byte)config, 0) ? 0x01 : 0x00);
				break;
		}
		mTWUtil.write(0x0101, 0x2C, (byte)(newConfig&0xff));
	}

	public boolean getBit(byte data,int index){
		return((data & 1<<(int)(index))==0? false:true);
	}
	/**
	 * 中置喇叭增益 0-14
	 * 
	 * @param value
	 */
	public void setCenter(int value) {
		mTWUtil.write(0x0101, 0x33, value);
	}

	/**
	 * 低音炮输出增益 sub增益
	 * 
	 * @param value
	 *            0-14
	 */
	public void setSubGain(int value) {
		mTWUtil.write(0x0101, 0x26, value);
	}

	/**
	 * 低音炮高低通频率sub频率
	 * 
	 * 高位表示下限，低位表示上限；例如0x3A表示40-200HZ 0：PASS；1：25Hz ；2：31.5Hz
	 * 3：40Hz；4：50Hz；5:63Hz ；6:80Hz ；7:100Hz；8:125Hz；9:160Hz；A:200Hz；B:250Hz；
	 * 
	 */
	public void setSubFreq(int Freq) {
		mTWUtil.write(0x0101, 0x27, Freq);
	}

}
