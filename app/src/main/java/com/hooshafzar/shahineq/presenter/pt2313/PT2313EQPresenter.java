package com.hooshafzar.shahineq.presenter.pt2313;


import android.content.Context;
import android.util.Log;

import com.hooshafzar.shahineq.Utils.SharedPreferencesUtils;
import com.hooshafzar.shahineq.modle.BaseModel;
import com.hooshafzar.shahineq.presenter.BasePresenter;
import com.hooshafzar.shahineq.view.PT2313EQView;

public class PT2313EQPresenter extends BasePresenter<PT2313EQView,BaseModel> {
	private static final String TAG = "PT2313EQPresenter";
	private byte fs = 0;// 采样率
	private static final String EQ_MODE_TABLE = "EQ_MODE";
	private static final String EQ_MODE_NAME = "eqmode_item";
	private static final String EQ_MODE_VALUE_TABLE = "EQ_VALUE_USER";
	private static final String EQ_MODE_VALUE_NAME = "eqmode_value";
	public int[] modeValues_old = { 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7 // 自定义
	};
	public int[][] modeValues_old_def = {
			{ 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7 },// 自定义
			{ 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7 },// 普通
			{ 6, 8, 10, 13, 12, 10, 8, 4, 6, 8, 11, 10 },// 爵士
			{ 8, 11, 13, 11, 5, 7, 7, 8, 9, 6, 9, 13 },// 流行
			{ 6, 9, 11, 13, 9, 7, 6, 6, 9, 11, 9, 11 }, // 古典
			{ 10, 13, 9, 6, 7, 6, 9, 7, 9, 12, 13, 7 }, // 摇滚
			{ 5, 7, 12, 9, 7, 6, 9, 11, 9, 10, 8, 5 }, // 柔和
			{ 7, 9, 7, 13, 7, 9, 11, 10, 7, 9, 8, 7 }, // 人声
			{ 7, 9, 12, 8, 10, 11, 9, 7, 10, 13, 7, 4 } // 重金属
	};
	private int mEqMode;

	public PT2313EQPresenter(Context context) {
		super(context);
	}

	@Override
	public BaseModel bindModel() {
		return null;
	}

	@Override
	public void onResume() {
		// TODO Auto-generated method stub
		super.onResume();
		getModeValue(getEqMode());
	}

	public void onDestory() {
		// TODO Auto-generated method stub
		setModeValue(getEqMode());
	}

	@Override
	public void onHandleMessage(byte[] obj) {
		try {
			mEqMode = obj[0];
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
			getView().onEqValueChange(obj);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * 获取自定义保存得值
	 */
	public void getModeValue(int mode) {
		for (int i = 0; i < modeValues_old.length; i++) {
			modeValues_old[i] = SharedPreferencesUtils.getIntPref(mContext, EQ_MODE_VALUE_NAME + i,modeValues_old[i]);
		}
	}

	/**
	 * 保存自定义的值
	 */
	public void setModeValue(int mode) {
		for (int i = 0; i < modeValues_old.length; i++) {
			SharedPreferencesUtils.setIntPref(mContext,EQ_MODE_VALUE_NAME + i, modeValues_old[i]);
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

	public int getSaveEqMode() {
		// TODO Auto-generated method stub
		return SharedPreferencesUtils.getIntPref(mContext,EQ_MODE_NAME, 1);
	}

	public void saveEQMode(int mMode) {
		SharedPreferencesUtils.setIntPref(mContext,EQ_MODE_NAME, mMode);
	}

	/**
	 * pt2313协议
	 * 
	 * @param freqType
	 * @param gainValue
	 * @param q
	 * @param fc
	 */
	public void setEqChange(int freqType, int gainValue, int q, int fc) {
		// Log.d("EQPresenter", "gainValue:"+gainValue+",q:"+q);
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
		Log.d("EQPresenter", "gainValue:" + freqType + ",progress:" + progress);
		mTWUtil.write(0x0101, 0x07 + freqType, index);
		mTWUtil.write(0x0101, freqType, progress);
	}

	/**
	 * 默认值
	 */
	public void setEQDefaut() {
		mTWUtil.write(0x0101, 0x21);
	}

	/**
	 * 
	 * @param fs采样率
	 * @param dBgain增益
	 * @param fQValue
	 *            Q值
	 * @param fc频率
	 * @return
	 */
	private byte[] calc_biquad_coeffs(int fs, double dBgain, double fQValue,
			int fc) {
		double PI = 3.14159265358;

		double a1N, a2N, b0N, b1N, b2N;
		double A = Math.pow(10, dBgain / 40); // (for peaking and shelving EQ
												// filters only)
		double A2 = Math.pow(10, (Math.abs(dBgain)) / 40); // (for peaking and
															// shelving EQ
															// filters only)
		double omeg = 2 * PI * fc / fs;
		double fcos = Math.cos(omeg);
		double fsin = Math.sin(omeg);
		double alpha = fsin / (2 * fQValue / A2);

		// The relationship between bandwidth and Q is 1/Q =
		// 2*sinh(ln(2)/2*BW*omeg/sin(omeg)) (digital filter w BLT)
		double b0 = 1 + alpha * A;
		double b1 = -2 * fcos;
		double b2 = 1 - alpha * A;
		double a0 = 1 + alpha / A;
		double a1 = 2 * fcos;
		double a2 = -(1 - alpha / A);

		b0N = b0 / a0;
		b1N = b1 / a0;
		b2N = b2 / a0;
		a1N = a1 / a0;
		a2N = a2 / a0;

		long[] hex = new long[5];
		hex[0] = (long) (b0N * 0x8000000);
		hex[1] = (long) (b1N * 0x8000000);
		hex[2] = (long) (b2N * 0x8000000);
		hex[3] = (long) (a1N * 0x8000000);
		hex[4] = (long) (a2N * 0x8000000);

		byte[] cmd_buff = new byte[20];
		cmd_buff[0] = (byte) ((hex[0] >> 24) & 0xff);
		cmd_buff[1] = (byte) ((hex[0] >> 16) & 0xff);
		cmd_buff[2] = (byte) ((hex[0] >> 8) & 0xff);
		cmd_buff[3] = (byte) (hex[0] & 0xff);

		cmd_buff[4] = (byte) ((hex[1] >> 24) & 0xff);
		cmd_buff[5] = (byte) ((hex[1] >> 16) & 0xff);
		cmd_buff[6] = (byte) ((hex[1] >> 8) & 0xff);
		cmd_buff[7] = (byte) (hex[1] & 0xff);

		cmd_buff[8] = (byte) ((hex[2] >> 24) & 0xff);
		cmd_buff[9] = (byte) ((hex[2] >> 16) & 0xff);
		cmd_buff[10] = (byte) ((hex[2] >> 8) & 0xff);
		cmd_buff[11] = (byte) (hex[2] & 0xff);

		cmd_buff[12] = (byte) ((hex[3] >> 24) & 0xff);
		cmd_buff[13] = (byte) ((hex[3] >> 16) & 0xff);
		cmd_buff[14] = (byte) ((hex[3] >> 8) & 0xff);
		cmd_buff[15] = (byte) (hex[3] & 0xff);

		cmd_buff[16] = (byte) ((hex[4] >> 24) & 0xff);
		cmd_buff[17] = (byte) ((hex[4] >> 16) & 0xff);
		cmd_buff[18] = (byte) ((hex[4] >> 8) & 0xff);
		cmd_buff[19] = (byte) (hex[4] & 0xff);
		return cmd_buff;
	}

}
