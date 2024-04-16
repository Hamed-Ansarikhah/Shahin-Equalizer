package com.hooshafzar.shahineq.presenter.pt2313;

import android.content.Context;
import android.util.Log;

import com.hooshafzar.shahineq.modle.BaseModel;
import com.hooshafzar.shahineq.presenter.BasePresenter;
import com.hooshafzar.shahineq.view.PT2313ZoneSoundView;

public class PT2313ZonePresenter extends BasePresenter<PT2313ZoneSoundView,BaseModel> {

	private static final String TAG = "ZonePresenter";

	public PT2313ZonePresenter(Context context) {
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
				Log.d(TAG, "onZoneXY:" + obj[0x5] + "," + obj[0x6] + ","
						+ obj[0x7] );
			}
			if (getView()==null) {
				return;
			}




//			getView().onSpdifValueChange(obj[0x32]);
//			getView().onCenterValueChange(obj[0x33]);
//			getView().onSubGainValueChange(obj[0x22]);
			getView().onZoneXY(obj[0x07], obj[0x06]);
			getView().onLoundValueChange(obj[0x05]);
			getView().onSubWoofValueChange(obj[0x04]);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public void setZoneXY(int x, int y) {
		mTWUtil.write(0x0101, 0x06, y);
		mTWUtil.write(0x0101, 0x07, x);
	}

	/**
	 * 响度
	 * 
	 * @param value
	 */
	public void setLound(int value) {
		mTWUtil.write(0x0101, 0x05, value);
	}
	/**
	 * 低音炮（重低音）
	 * @param value
	 */
	public void setSubWoof(int value) {
		mTWUtil.write(0x0101, 0x04, value);
	}


}
