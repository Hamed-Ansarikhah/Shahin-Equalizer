package com.hooshafzar.shahineq.presenter.ak7604;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Message;
import android.util.Log;

import com.hooshafzar.shahineq.Utils.Constant;
import com.hooshafzar.shahineq.Utils.SharedPreferencesUtils;
import com.hooshafzar.shahineq.modle.EqModel;
import com.hooshafzar.shahineq.presenter.BasePresenter;
import com.hooshafzar.shahineq.view.EQView;

import static java.lang.Math.max;
import static java.lang.Math.min;
import static java.lang.Math.pow;

public class EQPresenter extends BasePresenter<EQView, EqModel> {
	private static final String TAG = "EQPresenter";
	protected static int mEqMode;
	public int[] eq_QValues_48 = {22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22,
			22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22,
			22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22,};
	public int[] modeValues_eq_48_user_def = {12, 12, 12, 12, 12, 12,12, 12, 12, 12, 12, 12,
			12, 12, 12, 12, 12, 12,12, 12, 12, 12, 12, 12,12, 12, 12, 12, 12, 12,
			12, 12, 12, 12, 12, 12,12, 12, 12, 12, 12, 12,12, 12, 12, 12, 12, 12};// 自定义
	public static int[][] modeValues_eq_48 = {
			{120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120},// 自定义
			{120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120},// 普通
			{180,170,165,160,150,145,140,145,150,160,140,130,120,119,118,117,105,104,103,110,115,120,120,120,120,120,120,120,120,120,120,130,135,140,139,138,137,136,130,140,150,155,160,170,171,170,160,150},// 爵士
			{120,130,135,141,142,143,144,145,146,147,151,152,160,155,150,140,135,130,125,124,123,122,110,100,110,120,110,109,108,107,106,115,114,120,130,135,140,141,142,143,150,155,160,170,171,170,160,150},// pop
			{150,140,139,138,137,136,135,134,133,132,131,130,129,128,127,126,125,124,123,122,121,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,130,131,140,150,155,160,161,162,165,150,140},// classical
			{180,175,170,165,164,163,162,170,180,185,170,150,140,120,100,80,90,95,100,111,112,120,130,131,132,140,141,142,135,130,120,130,135,140,141,142,143,150,155,160,170,180,200,170,140,110,100,90},// rock
			{70,71,72,80,100,120,140,135,130,125,124,123,122,115,110,100,110,115,120,120,120,120,120,120,120,120,120,120,120,120,120,115,110,100,110,115,120,130,135,140,141,142,143,144,145,146,150,160},// soft
			{60,70,75,80,85,90,100,110,115,120,121,122,123,130,135,140,150,155,160,165,167,160,159,158,157,156,155,140,150,155,160,161,162,163,140,130,125,124,123,120,110,100,89,87,86,85,70,60},// vocal
			{200,190,189,187,186,179,178,177,176,169,168,167,160,140,130,129,128,127,126,125,124,120,115,110,109,108,107,106,105,104,100,110,115,120,121,122,123,130,135,140,160,170,180,190,195,200,190,180},
	};
	private boolean AK7604isFirst = true;

	private static int mMode = 0;
	public EQPresenter(Context context) {
		super(context);
		getUserModeValue();
	}

	@Override
	public EqModel bindModel() {
		return new EqModel(mContext);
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
			if (mEqMode != obj[0]) {
				mEqMode = obj[0];
				if(AK7604isFirst)getView().onEqMode(mEqMode);
			}
			int mode = mEqMode < 6 ? 0 : mEqMode - 5;
			mMode = mode;
			if (mode != 0) {
				for (int i = 0; i < 16; i++) {
//					modeValues_eq_48[mode][i * 3] = obj[i + 1] + 120;
				}
				//Q值
//				for (int i = 0; i < eq_QValues_48.length; i++) {
//					Log.e("tssdebug","obj[i / 3 + 15] = " + (obj[i / 3 + 15]));
//					if(obj[i / 3 + 15] != 22)  eq_QValues_48[i] = 22;
//					else eq_QValues_48[i] = obj[i/3 + 15];
//				}
			}
            getUserModeValue();
			if(AK7604isFirst) {
				getView().onEqValueChange(modeValues_eq_48[mode], eq_QValues_48);
				AK7604isFirst = false;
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
		getUserModeValue();
		if(getView() != null) {
			getView().onEqMode(mModePosi);
		}
		if(getView() != null) {
			getView().onEqValueChange(modeValues_eq_48[mModePosi < 6 ? 0 : mModePosi - 5], eq_QValues_48);
		}
		mTWUtil.write(0x0101, 0x00, mModePosi);
	}

	/**
	 * @param freqType
	 * @param gainValue
	 * @param q
	 * @param fc
	 */
	public void setEqChange(int freqType, int gainValue, int index,int q, int fc,boolean isScroll) {
		MyTaskParams params = new MyTaskParams(freqType, gainValue, index,q,fc);
		new TW_Write_Task().execute(params);
	}

	private static class MyTaskParams {
		int freqType;
		int gainValue;
		int index;
		int q;
		int fc;
		MyTaskParams(int foo, int bar,int index, int arple,int fc) {
			this.freqType = foo;
			this.gainValue = bar;
			this.index = index;
			this.q = arple;
			this.fc = fc;
		}
	}

	/**
     * 新建线程发送给MCU
    */
	private class TW_Write_Task extends AsyncTask<MyTaskParams, String, String> {
		protected String doInBackground(MyTaskParams... params) {
			int arrayIndex = params[0].freqType * 3 - (3 - params[0].index);
			if(arrayIndex<0 || arrayIndex>48) return null;
			modeValues_eq_48[0][arrayIndex] = params[0].gainValue;
			eq_QValues_48[params[0].freqType*3-(3-params[0].index)] = params[0].q;
			mTWUtil.write(
					0x0101,
					params[0].freqType,
					params[0].gainValue,
					GEQ_Filter_Process(48000, (params[0].gainValue - 120)/10, ((double) params[0].q / 10), params[0].fc , params[0].freqType));
			mTWUtil.write(0x0101, params[0].freqType + 16, params[0].q);
			return null;
		}
	}

	/**
	 * 默认值
	 */
	public void setEQDefaut() {
		for (int i=0;i<modeValues_eq_48_user_def.length;i++){
			modeValues_eq_48[0][i]=modeValues_eq_48_user_def[i] * 10;
			eq_QValues_48[i] = 22;
		}
		int custom_mode_selector = SharedPreferencesUtils.getIntPref(mContext,Constant.AK7604CurrentSelector,0);
		SharedPreferencesUtils.setIntArrPref(mContext,  custom_mode_selector == 1 ? Constant.AK7604customValues :Constant.AK7604customValues2, modeValues_eq_48[0]);
        SharedPreferencesUtils.setIntArrPref(mContext,  custom_mode_selector == 1 ? Constant.AK7604customQValues:Constant.AK7604customQValues2, eq_QValues_48);
		if(getView() != null) {
			getView().onEqValueChange(modeValues_eq_48[0], eq_QValues_48);
		}
        mTWUtil.write(0x0101, 0x21);
	}

	/**
	 * 默认值
	 */
	public void setEQDefaut2() {
		for (int i=0;i<modeValues_eq_48_user_def.length;i++){
			modeValues_eq_48[1][i]=modeValues_eq_48_user_def[i] * 10;
			eq_QValues_48[i] = 22;
		}
        setEQMode(6);
	}

	private void getUserModeValue() {
		int custom_mode_selector = SharedPreferencesUtils.getIntPref(mContext,Constant.AK7604CurrentSelector,0);

		int[] userValues = SharedPreferencesUtils.getIntArrPref(mContext,custom_mode_selector == 1 ? Constant.AK7604customValues : Constant.AK7604customValues2);

		int[] userQValues = SharedPreferencesUtils.getIntArrPref(mContext,custom_mode_selector == 1 ? Constant.AK7604customQValues :Constant.AK7604customQValues2);
		if(mMode == 0) {
			if (userValues.length == modeValues_eq_48[0].length) {
				modeValues_eq_48[0] = userValues;
			}
			if (eq_QValues_48.length == userQValues.length) {
				eq_QValues_48 = userQValues;
			}
		}else {
			modeValues_eq_48[0] = modeValues_eq_48[mMode];
		}
	}

	/**
	 * 自定义模式1,2
	 */
	public void notifyCustomMode(int custom_mode){
		SharedPreferencesUtils.setIntPref(mContext,Constant.AK7604CurrentSelector,custom_mode);
		mMode = 0;
		getUserModeValue();
        setEQMode(1);
		mNotifyHandler.removeMessages(NOTIFY_CUSTOM_MODE);
		mNotifyHandler.sendEmptyMessageDelayed(NOTIFY_CUSTOM_MODE,500);
	}

	/**
	 * 防止切换自定义1,2过快
	 */
	private static final int NOTIFY_CUSTOM_MODE = 0xff233;
	Handler mNotifyHandler = new Handler(){
		@Override
		public void handleMessage(Message msg) {
			super.handleMessage(msg);
			switch (msg.what) {
				case NOTIFY_CUSTOM_MODE:
					mNotifyValues = modeValues_eq_48[0];
					new MyNotifyTask().execute("");
					break;
			}
		}
	};

    /**
     * 同步MCU自定义1,2
     */
	public int[] mNotifyValues = {120,120,120,120,120,120,120,120,120,120,120,120,
			120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,
			120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120};
	private class MyNotifyTask extends AsyncTask<String, String, String> {
		protected String doInBackground(String... params) {
			try {
				for (int i=0;i<mNotifyValues.length;i++) {
                    if(i % 3 == 1) {
						setEqChange(i / 3 + 1, mNotifyValues[i], i % 3, eq_QValues_48[i], Constant.eqTitles_48_hz[i], false);
					}
				}
			}catch (Exception e){}
			return null;
		}
	}

	double a2;
	double a1;
	double b2;
	double b1;
	double a0;
	long Precision;
	private static final int shift = 1;

	long fix24(double x,int shift)
	{
		x = x*pow(2,23 - shift);
		x = min(8388607, x);
		x = max(-8388608, x);
		if(x<0)
			x += 16777216;
		return	(int)max(min(x+ 0.5,16777215),0);
	}

	private long fix24H(double x,long shift)	// MSB 16bit when Double Precision
	{
		x = x*pow(2,15-shift);
		x = min(32767.99998474, x);
		x = max(-32768, x);

		if (x < 0)	x += 65536;

		x = (int)max(min(x,65535),0);
		return	(int)x * 256;
	}
	long fix24L(double x,long shift)	// LSB 23bit when Double Precision
	{
		x = x*pow(2,15-shift);
		x = min(32767.99998474, x);
		x = max(-32768, x);
		if (x < 0)	x += 65536;
		x = (x - (long)x) * 8388608;
		return	(long)max(min(x+ 0.5,8388607),0);
	}

	public byte[] GEQ_Filter_Process(int Sample_Rate, int Gain , double Q, int Frequency ,int freqType)
	{
		if(freqType <= 8){
			Precision = 2;
		}else{
			Precision = 1;
		}
		double PAI = 3.141592653589793238462643383279502884197;
		Double w,sn,cs,alpha,A;
		Double p0;
		long temp;
		byte[] cmd_buff = new byte[30];

		w = 2*PAI*Frequency/Sample_Rate;
		sn = Math.sin(w);
		cs = Math.cos(w);
		alpha = sn/(2*Q);
		A = pow(10, (double)Gain/40);

		p0 = 1+alpha/A;
		a2 = (1-alpha*A)/p0;
		a1 = (-2)*cs/p0;
		b2 = -(1-alpha/A)/p0;
		b1 = 2*cs/p0;
		a0 = (1+alpha*A)/p0;

		if(Precision == 1){
			temp = fix24(a2,shift);
			cmd_buff[0] = (byte)(temp >> 16);
			cmd_buff[1] = (byte)(temp >> 8);
			cmd_buff[2] = (byte)(temp);

			temp = fix24(a1,shift);
			cmd_buff[3] = (byte)(temp >> 16);
			cmd_buff[4] = (byte)(temp >> 8);
			cmd_buff[5] = (byte)(temp);
			temp = fix24(b2,shift);
			cmd_buff[6] = (byte)(temp >> 16);
			cmd_buff[7] = (byte)(temp >> 8);
			cmd_buff[8] = (byte)(temp);
			temp = fix24(b1,shift);
			cmd_buff[9] = (byte)(temp >> 16);
			cmd_buff[10] = (byte)(temp >> 8);
			cmd_buff[11] = (byte)(temp);
			temp = fix24(a0,shift);
			cmd_buff[12] = (byte)(temp >> 16);
			cmd_buff[13] = (byte)(temp >> 8);
			cmd_buff[14] = (byte)(temp);
		}

		if(Precision == 2){
			temp = fix24H(a2,shift);
			cmd_buff[0] = (byte)(temp >> 16);
			cmd_buff[1] = (byte)(temp >> 8);
			cmd_buff[2] = (byte)(temp);
			temp = fix24L(a2,shift);
			cmd_buff[3]= (byte)(temp >> 16);
			cmd_buff[4] = (byte)(temp >> 8);
			cmd_buff[5] = (byte)(temp);

			temp = fix24H(a1,shift);
			cmd_buff[6] = (byte)(temp >> 16);
			cmd_buff[7] = (byte)(temp >> 8);
			cmd_buff[8] = (byte)(temp);
			temp = fix24L(a1,shift);
			cmd_buff[9] = (byte)(temp >> 16);
			cmd_buff[10] = (byte)(temp >> 8);
			cmd_buff[11] = (byte)(temp);

			temp = fix24H(b2,shift);
			cmd_buff[12] = (byte)(temp >> 16);
			cmd_buff[13] = (byte)(temp >> 8);
			cmd_buff[14] = (byte)(temp);
			temp = fix24L(b2,shift);
			cmd_buff[15] = (byte)(temp >> 16);
			cmd_buff[16] = (byte)(temp >> 8);
			cmd_buff[17] = (byte)(temp);

			temp = fix24H(b1,shift);
			cmd_buff[18] = (byte)(temp >> 16);
			cmd_buff[19] = (byte)(temp >> 8);
			cmd_buff[20] = (byte)(temp);
			temp = fix24L(b1,(char)shift);
			cmd_buff[21] = (byte)(temp >> 16);
			cmd_buff[22] = (byte)(temp >> 8);
			cmd_buff[23] = (byte)(temp);

			temp = fix24H(a0,shift);
			cmd_buff[24] = (byte)(temp >> 16);
			cmd_buff[25] = (byte)(temp >> 8);
			cmd_buff[26] = (byte)(temp);
			temp = fix24L(a0,shift);
			cmd_buff[27] = (byte)(temp >> 16);
			cmd_buff[28] = (byte)(temp >> 8);
			cmd_buff[29] = (byte)(temp);
		}
		return cmd_buff;
 	}
}
