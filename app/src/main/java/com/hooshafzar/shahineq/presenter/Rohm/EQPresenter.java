package com.hooshafzar.shahineq.presenter.Rohm;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.Log;

import com.hooshafzar.shahineq.Utils.Constant;
import com.hooshafzar.shahineq.Utils.SharedPreferencesUtils;
import com.hooshafzar.shahineq.modle.EqModel;
import com.hooshafzar.shahineq.presenter.BasePresenter;
import com.hooshafzar.shahineq.view.EQView;

public class EQPresenter extends BasePresenter<EQView, EqModel> {
	private static final String TAG = "EQPresenter";
	protected byte mEqMode;
	private byte fs = 0;//采样率
	public int[] eq_QValues_48 = {22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22,
			22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22,
			22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22,};
	public int[] modeValues_eq_48_user_def = {14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14,
			14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14,
			14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14};// 自定义
	public int[][] modeValues_eq_48 = {
			{14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14},// 自定义
			{14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14},// 普通
			{20, 19, 19, 18, 17, 17, 16, 17, 17, 18, 16, 15, 14, 14, 14, 14, 13, 13, 12, 13, 13, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 15, 15, 16, 15, 15, 14, 15, 15, 16, 17, 17, 18, 19, 18, 19, 18, 17},// 爵士
			{14, 15, 15, 16, 16, 16, 16, 16, 16, 16, 17, 17, 18, 17, 17, 16, 15, 15, 14, 14, 14, 14, 13, 12, 13, 14, 13, 12, 12, 12, 12, 13, 13, 14, 15, 15, 16, 16, 16, 16, 17, 17, 18, 19, 18, 19, 18, 17},// pop
			{17, 16, 15, 16, 15, 15, 14, 15, 15, 16, 15, 15, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 15, 15, 16, 17, 17, 18, 18, 18, 18, 17, 16},// classical
			{20, 19, 19, 18, 18, 18, 18, 19, 19, 20, 19, 17, 16, 14, 12, 10, 11, 11, 12, 13, 13, 14, 15, 14, 15, 16, 15, 16, 15, 15, 14, 15, 15, 16, 16, 16, 16, 17, 17, 18, 19, 20, 22, 19, 16, 13, 12, 11},// rock
			{9, 10, 9, 10, 12, 14, 16, 15, 15, 14, 14, 14, 14, 13, 13, 12, 13, 13, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 13, 13, 12, 13, 13, 14, 15, 15, 16, 16, 16, 16, 16, 16, 16, 17, 18},// soft
			{8, 9, 9, 10, 11, 11, 12, 13, 13, 14, 14, 14, 14, 15, 15, 16, 17, 17, 18, 18, 18, 18, 17, 16, 17, 18, 17, 16, 17, 17, 18, 18, 18, 18, 16, 15, 14, 14, 14, 14, 13, 12, 10, 10, 10, 10, 9, 8},// vocal
			{22, 21, 21, 20, 19, 18, 19, 20, 19, 18, 18, 18, 18, 16, 15, 14, 14, 14, 14, 14, 14, 14, 13, 13, 12, 12, 12, 12, 12, 12, 12, 13, 13, 14, 14, 14, 14, 15, 15, 16, 18, 19, 20, 21, 21, 22, 21, 20},// vocal
	};

	public EQPresenter(Context context) {
		super(context);
		getUserModeValue();
	}

	@Override
	public EqModel bindModel() {
		return new EqModel(mContext);
	}

	public void onDestory() {
		getModel().setModeValue(getEqMode());
	}

	/**
	 * recive data
	 *
	 * @param obj
	 */
	@Override
	public void onHandleMessage(byte[] obj) {
		try {

			if (Debug) {
				StringBuffer buffer = new StringBuffer();
				buffer.append("obj:");
				for (int i = 0; i < 0x22; i++) {
					buffer.append(obj[i] + ",");
				}
				Log.d(TAG, buffer.toString());
			}
			if (getView() == null) {
				Log.d(TAG, "getView() == null");
				return;
			}
			fs = obj[0x21];
			if (mEqMode != obj[0]) {
				mEqMode = obj[0];
				getView().onEqMode(mEqMode);
			}
			int mode = mEqMode < 6 ? 0 : mEqMode - 5;
			//Q值
			for (int i = 0; i < eq_QValues_48.length; i++) {
				eq_QValues_48[i] = obj[i / 3 + 1 + 16];
			}
			if (mode != 0) {
				for (int i = 0; i < 16; i++) {
					modeValues_eq_48[mode][i * 3] = obj[i + 1];
				}
			}
			getView().onEqValueChange(modeValues_eq_48[mode], eq_QValues_48);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * send date
	 */
	private Handler handler = new Handler() {
		@Override
		public void handleMessage(Message msg) {
			super.handleMessage(msg);
			switch (msg.what) {
				case Constant.EQ_VALUE_SEND_DATE: {
					int[] obj= (int[]) msg.obj;
					int freqType=obj[0];
					int gainValue=obj[1];
					int q=obj[2];
					int fc=obj[3];
					int index = obj[4];

					int arrayIndex = freqType * 3 - (3 - index);
					modeValues_eq_48[0][arrayIndex] = gainValue;
					SharedPreferencesUtils.setIntArrPref(mContext, Constant.ROHMcustomValues, modeValues_eq_48[0]);
					mTWUtil.write(
							0x0101,
							freqType,
							gainValue,
							calc_biquad_coeffs(fs == 0 ? 44100 : 48000, gainValue - 14, ((double) q / 10), fc));
					mTWUtil.write(0x0101, freqType + 16, q);
					break;
				}
			}
		}
	};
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
		int  eqMode = mEqMode >= 6 ? mEqMode - 5 : mEqMode - 1;
		return eqMode;
	}

	/**
	 * @param freqType
	 * @param gainValue
	 * @param q
	 * @param fc
	 */
	public void setEqChange(int freqType, int gainValue, int index,int q, int fc) {
//		 Log.d("EQPresenter", "gainValue:"+gainValue+",q:"+q);
		handler.removeMessages(0xff11);
		Message message = Message.obtain();
		message.what = Constant.EQ_VALUE_SEND_DATE;
		message.obj = new int[]{freqType, gainValue, q, fc,index};
		handler.sendMessageDelayed(message, 100);
	}


	/**
	 * 默认值
	 */
	public void setEQDefaut() {
		for (int i=0;i<modeValues_eq_48_user_def.length;i++){
			modeValues_eq_48[0][i]=modeValues_eq_48_user_def[i];
		}
		SharedPreferencesUtils.setIntArrPref(mContext, Constant.ROHMcustomValues, modeValues_eq_48[0]);
		mTWUtil.write(0x0101, 0x21);
	}

	/**
	 * @param fs      采样率
	 * @param dBgain  增益
	 * @param fQValue Q值
	 * @param fc      频率
	 * @return
	 */
	public static byte[] calc_biquad_coeffs(int fs, double dBgain, double fQValue,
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

	private void getUserModeValue() {
		int[] userValues = SharedPreferencesUtils.getIntArrPref(mContext, Constant.ROHMcustomValues);
		if (userValues.length==modeValues_eq_48[0].length){
			modeValues_eq_48[0]=userValues;
		}
	}

}
