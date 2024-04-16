package com.hooshafzar.shahineq.presenter.Rohm;

import android.content.Context;
import android.util.Log;

import com.hooshafzar.shahineq.modle.BaseModel;
import com.hooshafzar.shahineq.presenter.BasePresenter;
import com.hooshafzar.shahineq.view.ZoneSoundView;

public  class ZonePresenter extends BasePresenter<ZoneSoundView, BaseModel> {

	private static final String TAG = "ZonePresenter";

	public ZonePresenter(Context context) {
		super(context);
	}

	@Override
	public BaseModel bindModel() {
		return null;
	}


	@Override
	public void onHandleMessage(byte[] obj) {
		// TODO Auto-generated method stub
		super.onHandleMessage(obj);
		try {
			if (Debug) {
				Log.d(TAG, "onZoneXY:" + obj[0x2a] + "," + obj[0x2b] + ","
						+ obj[0x32] + "," + obj[0x33] + "," + obj[0x22] + ","
						+ obj[0x23]);
			}
			if (getView()==null) {
				return;
			}
			getView().onSpdifValueChange(obj[0x32]);
			getView().onCenterValueChange(obj[0x33]);
			getView().onSubGainValueChange(obj[0x22]);
			getView().onSubFreqValueChange((obj[0x23]&0x0f),(obj[0x23]&0xf0)>>4);
			getView().onZoneXY(obj[0x2b], obj[0x2a]);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public void setZoneXY(int x, int y) {
		mTWUtil.write(0x0101, 0x2a, y);
		mTWUtil.write(0x0101, 0x2b, x);
	}

	/**
	 * SPDIF输出设置 0:24BITS 1:20BITS 2:16BITS 3:32BITS
	 * 
	 * @param value
	 */
	public void setSpidf(int value) {
		mTWUtil.write(0x0101, 0x32, value);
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
		mTWUtil.write(0x0101, 0x22, value);
	}

	/**
	 * 低音炮高低通频率sub频率
	 * 
	 * 高位表示下限，低位表示上限；例如0x3A表示40-200HZ 0：PASS；1：25Hz ；2：31.5Hz
	 * 3：40Hz；4：50Hz；5:63Hz ；6:80Hz ；7:100Hz；8:125Hz；9:160Hz；A:200Hz；B:250Hz；
	 * 
	 * @param value
	 */
	public void setSubFreq(int up,int down) {
		mTWUtil.write(0x0101, 0x23, (up&0xff)|((down&0xff)<<4));
	}

}
