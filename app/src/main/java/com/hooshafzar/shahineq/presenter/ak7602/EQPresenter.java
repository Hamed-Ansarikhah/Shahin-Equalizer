package com.hooshafzar.shahineq.presenter.ak7602;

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
	public int[] modeValues_eq_48_user_def = {12, 12, 12, 12, 12, 12,12, 12, 12, 12, 12, 12,
			12, 12, 12, 12, 12, 12,12, 12, 12, 12, 12, 12,12, 12, 12, 12, 12, 12,
			12, 12, 12, 12, 12, 12,12, 12, 12, 12, 12, 12,12, 12, 12, 12, 12, 12};// 自定义
	public int[][] modeValues_eq_48 = {
			{12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12},// 自定义
			{12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12},// 普通
			{18, 17, 17, 16, 15, 15, 14, 15, 15, 16, 14, 13, 12, 12, 12, 12, 10, 10, 10, 11, 11, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 13, 13, 14, 13, 13, 12, 13, 13, 14, 15, 15, 16, 17, 16, 17, 16, 15},// 爵士
			{12, 13, 13, 14, 14, 14, 14, 14, 14, 14, 15, 15, 16, 15, 15, 14, 13, 13, 12, 12, 12, 12, 11, 10, 11, 12, 11, 10, 10, 10, 10, 11, 11, 12, 13, 13, 14, 14, 14, 14, 15, 15, 16, 17, 16, 17, 16, 15},// pop
			{15, 14, 13, 14, 13, 13, 12, 13, 13, 13, 13, 13, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 13, 13, 14, 15, 15, 16, 16, 16, 16, 15, 14},// classical
			{18, 17, 17, 16, 16, 16, 16, 17, 18, 18, 17, 15, 14, 12, 10, 8, 9, 9, 10, 11, 11, 12, 13, 12, 13, 14, 13, 14, 13, 13, 12, 13, 13, 14, 14, 14, 14, 15, 15, 16, 17, 18, 20, 17, 14, 11, 10, 9},// rock
			{7, 8, 7, 8, 10, 12, 14, 13, 13, 12, 12, 12, 12, 11, 11, 10, 11, 11, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 11, 11, 10, 11, 11, 12, 13, 13, 14, 14, 14, 14, 14, 14, 14, 15, 16},// soft
			{6, 7, 7, 8, 9, 9, 10, 11, 11, 12, 12, 12, 12, 13, 13, 14, 15, 15, 16, 16, 16, 16, 15, 14, 15, 16, 15, 14, 15, 15, 16, 16, 16, 16, 14, 13, 12, 12, 12, 12, 11, 10, 8, 8, 8, 8, 7, 6},// vocal
			{20, 19, 19, 18, 17, 16, 17, 18, 17, 16, 16, 16, 16, 14, 13, 12, 12, 12, 12, 12, 12, 12, 11, 11, 10, 10, 10, 10, 10, 10, 10, 11, 11, 12, 12, 12, 12, 13, 13, 14, 16, 17, 18, 19, 19, 20, 19, 18},// vocal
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

			if (mode != 0) {
				for (int i = 0; i < 16; i++) {
					modeValues_eq_48[mode][i * 3] = obj[i + 1];
				}
				//Q值
				for (int i = 0; i < eq_QValues_48.length; i++) {
					if(obj[i / 3 + 15] != 22)  eq_QValues_48[i] = 22;
					else eq_QValues_48[i] = obj[i / 3 + 15];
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
					eq_QValues_48[freqType*3-(3-index)] = q;
					int custom_mode = SharedPreferencesUtils.getIntPref(mContext,  Constant.AK7602custom_mode,1);
					if(custom_mode == 1) {
						SharedPreferencesUtils.setIntArrPref(mContext,  Constant.AK7602customValues, modeValues_eq_48[0]);
						SharedPreferencesUtils.setIntArrPref(mContext,  Constant.AK7602customQValues, eq_QValues_48);
					}else{
						SharedPreferencesUtils.setIntArrPref(mContext,  Constant.AK7602customValues2, modeValues_eq_48[0]);
						SharedPreferencesUtils.setIntArrPref(mContext,  Constant.AK7602customQValues2, eq_QValues_48);
					}

					//真实14段 每一段分3段 1段真 两段假。所以才分了42段而已  我们要做48段  所以这里后面的6段 我暂时都按第14段真实功能做
					if(freqType == 15 || freqType == 16){
						freqType = 14;
					}
					mTWUtil.write(
							0x0101,
							freqType,
							gainValue,
							Calc_Biquad(48000, gainValue - 12, ((double) q / 10), fc , freqType));
					mTWUtil.write(0x0101, freqType + 14, q);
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
		SharedPreferencesUtils.setIntArrPref(mContext,  Constant.AK7602customValues, modeValues_eq_48[0]);
		mTWUtil.write(0x0101, 0x1D);
	}


	private byte[] Calc_Biquad( int Sample_Rate, int Gain , double Q, int Frequency ,int freqType) {
		double PAI = 3.141592653589793238462643383279502884197;
		double a0, a1, a2, b0, b1, b2;
		long _DA0, _DA1, _DA2, _DB1, _DB2;		// double pecision

		double omega;
		double sn;
		double cs;
		double alpha;
		double beta;

		double DIPFA;
		double DK;
		double DA;
		double DB;
		double DC;
		double DD;
		double DE;
		double DF;
		double AA;
		double FC;

		double w_Gain;
		double w_Gain1;
		double w_Gain2;
		double w_Sample_Rate;
		double w_Frequency;

		w_Sample_Rate= (double)(Sample_Rate);
		w_Frequency  = (double)(Frequency);

		omega = 2.0 * PAI * w_Frequency / w_Sample_Rate;
		sn = Math.sin(omega);
		alpha = sn/(2.0 * Q);
		cs = Math.cos(omega);

		w_Gain1 =  (double)( Gain);
		w_Gain2 =  (double)(-Gain);
		if ( Gain > 0 ) {
			DK = Math.pow(10.0,(w_Gain1 / 20.0 )) -1.0;
		} else {
			DK = Math.pow(10.0,(w_Gain2 / 20.0 )) -1.0;
		}

		// EQ
		DIPFA = w_Sample_Rate /  PAI * Math.tan( PAI * w_Frequency / w_Sample_Rate );

		FC =  PAI * DIPFA / w_Sample_Rate;
		DA = 1.0 + FC/Q + Math.pow(FC,2.0);
		DB = -2.0 + 2.0*Math.pow(FC,2.0);
		DC = 1.0 - FC/Q + Math.pow(FC,2.0);
		DD = 1.0 + FC/Q*(1.0+DK) + Math.pow(FC,2.0);
		DE = DB;
		DF = 1.0 - FC/Q*(1.0+DK) + Math.pow(FC,2.0);

		if ( Gain<0 ) {
			a0 = DA/DD;
			a1 = DB/DD;
			a2 = DC/DD;
			b1 = DE/DD;
			b2 = DF/DD;
		} else {
			a0 = DD/DA;
			a1 = DE/DA;
			a2 = DF/DA;
			b1 = DB/DA;
			b2 = DC/DA;
		}

		//16段第7，14默认_DA0改为2，
		_DA2 = ak7602_double2doublecoefficient(  a2, 1 );
		_DA1 = ak7602_double2doublecoefficient(  a1, 1 );
		_DB2 = ak7602_double2doublecoefficient( -b2, 1 );
		_DB1 = ak7602_double2doublecoefficient( -b1, 1 );
		_DA0 = ak7602_double2doublecoefficient(  a0, (freqType == 7 || freqType == 14) ? 2 :1 );

		long[] hex = new long[5];
		hex[0] = _DB2;
		hex[1] = _DB1;
		hex[2] = _DA2;
		hex[3] = _DA1;
		hex[4] = _DA0;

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

	private long ak7602_double2doublecoefficient(double value, int shift)
	{
		value = value * (long)(134217728) * Math.pow(2, (-shift) );
		value = Math.min( (long)( 134217727), value);
		value = Math.max( (long)(-134217728), value);
		if( value < 0 ) value += (long)(268435456);
		value = Math.max(Math.min(value, (long)268435456), 0);

		return Math.round(value);
	}
	/**
	 * @param fs      采样率
	 * @param dBgain  增益
	 * @param fQValue Q值
	 * @param fc      频率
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

	private void getUserModeValue() {
		int[] userValues = SharedPreferencesUtils.getIntArrPref(mContext,  Constant.AK7602customValues);
		int[] userValues2 = SharedPreferencesUtils.getIntArrPref(mContext,  Constant.AK7602customValues2);

		int[] userQValues = SharedPreferencesUtils.getIntArrPref(mContext,  Constant.AK7602customQValues);
		int[] userQValues2 = SharedPreferencesUtils.getIntArrPref(mContext,  Constant.AK7602customQValues2);

		int custom_mode = SharedPreferencesUtils.getIntPref(mContext,  Constant.AK7602custom_mode,1);
		if(custom_mode == 1) {
			if (userValues.length == modeValues_eq_48[0].length) {
				modeValues_eq_48[0] = userValues;
			}
			if (eq_QValues_48.length == userQValues.length) {
				eq_QValues_48 = userQValues;
			}
		}else {
			if (userValues2.length == modeValues_eq_48[0].length) {
				modeValues_eq_48[0] = userValues2;
			}
			if (eq_QValues_48.length == userQValues2.length) {
				eq_QValues_48 = userQValues2;
			}
		}
	}

//	public void notifyCustomModeChanged(int custom_mode){
//		for (int i=0;i<modeValues_eq_48_user_def.length;i++){
//			modeValues_eq_48[0][i]=modeValues_eq_48_user_def[i];
//		}
//		for (int i=0;i<eq_QValues_48.length;i++){
//			eq_QValues_48[i] = 22;
//		}
//		SharedPreferencesUtils.setIntPref(mContext,Constant.AK7602custom_mode,custom_mode);
//		getUserModeValue();
//		mTWUtil.write(0x0101, 0x1D);
//	}

}
