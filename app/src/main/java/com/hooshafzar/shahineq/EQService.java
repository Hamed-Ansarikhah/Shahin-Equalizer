package com.hooshafzar.shahineq;

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;

import com.hooshafzar.shahineq.Utils.Constant;
import com.hooshafzar.shahineq.Utils.SharedPreferencesUtils;
import com.hooshafzar.shahineq.Utils.TWEQ;

import java.io.File;
import java.util.Arrays;

import static com.hooshafzar.shahineq.presenter.Rohm.EQPresenter.calc_biquad_coeffs;
import static java.lang.Math.max;
import static java.lang.Math.min;
import static java.lang.Math.pow;


public class EQService extends Service {
	private TWEQ mTWUtil = null;
	private static final String TAG = "EQService";
    private int mMode;

	private int[] mEQMode;
	private Handler mHandler = new Handler() {
		@Override
		public void handleMessage(Message msg) {
			try {
				switch(msg.what) {
					case 0x0101: {
						try {
							byte[] obj = (byte[])msg.obj;
							if(ISExport) {
								doExport(obj);
							}
							if(firstOpen){
								mMode = obj[0] - 1;
								firstOpen = false;
								return;
							}
							if (Constant.eqType==Constant.EQ_ROHM){
								if(mMode != (obj[0] - 1)) {
									mMode = obj[0]-1;
								//	ToastUtils.make(getApplicationContext()).Text(getString(mEQMode[obj[0]>=6?mMode-4:mMode])).show();
								}
							}else if (Constant.eqType==Constant.EQ_AK7602 || Constant.eqType==Constant.EQ_AK7604){
								if(mMode != (obj[0] - 1)) {
									mMode = obj[0]-1;
								//	ToastUtils.make(getApplicationContext()).Text(getString(mEQMode[obj[0]>=6?mMode-4:mMode])).show();
								}
							}else {
								if(mMode != (obj[0] - 1)) {
									mMode = obj[0]-1;
								//	ToastUtils.make(getApplicationContext()).Text(getString(mEQMode[obj[0]>=0?mMode:0])).show();
								}
							}
						} catch (Exception e) {
						}
						break;
					}
					case 0x010a: {
						if (msg.arg1 == 0) {
							String[] n = ((String) msg.obj).split("-");
							try {
								String n3 = n[3];
								int eqType = Integer.parseInt(n3.substring(3, 4), 16);
								Constant.eqType=eqType;
								if(ISImport) {
									doImport();
								}
								if (eqType==Constant.EQ_ROHM || eqType==Constant.EQ_AK7602 || eqType==Constant.EQ_AK7604){
									mEQMode = Arrays.copyOf(Constant.mEQMode_rohm,Constant.mEQMode_rohm.length);
								}else {
									mEQMode = Arrays.copyOf(Constant.mEQMode_normal,Constant.mEQMode_normal.length);
								}
							} catch (Exception e) {
								e.printStackTrace();
							}
						}
						mTWUtil.write(0x0101, 0xff);
						break;
					}
				}
			} catch (Exception e) {
				Log.e(TAG, Log.getStackTraceString(e));
			}
		}
	};

	@Override
	public IBinder onBind(Intent intent) {
		return null;
	}
	private boolean firstOpen = true;
	@Override
	public void onCreate() {
		super.onCreate();
		mTWUtil = TWEQ.open();
		mTWUtil.addHandler(TAG, mHandler);
		mTWUtil.write(0x010a, 0xff);
	//	ToastUtils.TextSize((int)getResources().getDimension(R.dimen.tw_dp_h25));
	}

	private static boolean ISImport;
	private static boolean ISExport;
	private static String path;

	@Override
	public int onStartCommand(Intent intent, int flags, int startId) {
		if(intent!=null){
			if(!ISImport){
				ISImport = intent.getBooleanExtra("ISImport", false);
			}
			if(!ISExport){
				ISExport = intent.getBooleanExtra("ISExport", false);
			}
			if(TextUtils.isEmpty(path)){
				path = intent.getStringExtra("path");
			}
//			path = "/sdcard";
//			ISImport = true;
			mTWUtil.write(0x010a, 0xff);
		}
		return super.onStartCommand(intent, flags, startId);
	}

	private void doImport(){
		Log.e("tssdebug","doImport");
		/**
		 * 导入其它EQ文件
		 */
		mTWUtil.write(0x9f1a, 3, 0, "rm -rf /data/data/com.hooshafzar.shahineq/*");
		mTWUtil.write(0x9f1a, 3, 0, "cp -rf " + path + "/com.hooshafzar.shahineq/* " + "/data/data/com.hooshafzar.shahineq/");
		mTWUtil.write(0x9f1a, 1, 0, "chown -R system.system /data/data/com.hooshafzar.shahineq/");
		mTWUtil.write(0x9f1a, 1, 0, "chmod 777 -R /data/data/com.hooshafzar.shahineq/");
		mTWUtil.write(0x9f1a, 3, 0, "sync");

		try {
			Thread.sleep(300);
		} catch (Exception e) {
		}

		try {
			byte[] mImportByte = Constant.hexToByteArray(SharedPreferencesUtils.getStringPref(getApplication(),Constant.SPExport));
			switch (Constant.eqType){
				case Constant.EQ_2313: {
					dealEQ_2313(mImportByte);
					break;
				}
				case Constant.EQ_ROHM: {
					dealEQ_ROHM(mImportByte);
					break;
				}
				case Constant.EQ_AK7602: {
					dealEQ_AK7604(mImportByte);
					break;
				}
				case Constant.EQ_AK7604: {
					dealEQ_AK7604(mImportByte);
					break;
				}
				case Constant.EQ_PHDSP460: {
					break;
				}
				case Constant.EQ_PHDSP810: {
					break;
				}
				default: {
					dealEQ_Normal(mImportByte);
					break;
				}
			}
			sendBroadcast(new Intent("com.hooshafzar.shahineq.finishImport"));
		}catch (Exception e){
			Log.e("tssdebug","doImport fall" + e);
		}
		ISImport = false;
	}

	private void doExport(byte[] obj){
		Log.e("tssdebug","doExport");
		SharedPreferencesUtils.setStringPref(getApplication(),Constant.SPExport,Constant.bytesToHexString(obj));
		/**
		 * 导出EQ文件
		 */
		mTWUtil.write(0x9f1a, 3, 0, "rm -rf " + path + "/com.hooshafzar.shahineq/*");
		if(!new File(path + "/com.hooshafzar.shahineq/").exists()){
			mTWUtil.write(0x9f1a, 3, 0, "mkdir " + path + "/com.hooshafzar.shahineq");
		}
		mTWUtil.write(0x9f1a, 3, 0, "cp -rf /data/data/com.hooshafzar.shahineq/* " + path + "/com.hooshafzar.shahineq/");
		mTWUtil.write(0x9f1a, 3, 0, "sync");

		ISExport = false;
	}

	private void dealEQ_2313(byte[] obj){
		mTWUtil.write(0x0101, 0x00,SharedPreferencesUtils.getIntPref(getApplication(), Constant.EQ_MODE_NAME, 1));//EQ模式
		for (int i = 0; i < 12; i++) { // 自定义模式的值
			mTWUtil.write(0x0101,i + 0x0b, obj[i + 0x0b]);
		}
		mTWUtil.write(0x0101, 0x05, obj[0x05]);
		mTWUtil.write(0x0101, 0x06, obj[0x06]);//X
		mTWUtil.write(0x0101, 0x07, obj[0x07]);//Y
	}

	private void dealEQ_ROHM(byte[] obj){
		mTWUtil.write(0x0101, 0x00,obj[0]);//EQ模式
		if(obj[0] < 6 ){ // 自定义模式的值
			int fs = obj[0x21];
			int[] modeValue = {14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14,
					14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14,
					14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14};
			int[] userValues = SharedPreferencesUtils.getIntArrPref(getApplication(),  Constant.ROHMcustomValues);
			if (userValues.length==modeValue.length){
				modeValue=userValues;
			}
			for (int i=0;i<modeValue.length;i++) {
				mTWUtil.write(0x0101,i/3 + 1,obj[i + 1],
						calc_biquad_coeffs(fs == 0 ? 44100 : 48000, obj[i + 1] - 14, ((double) 22 / 10), Constant.eqTitles_48_hz[i]));
			}
		}
		mTWUtil.write(0x0101, 0x22,obj[0x22]);
		mTWUtil.write(0x0101, 0x23,obj[0x23]);
		mTWUtil.write(0x0101, 0x24,obj[0x24]);
		mTWUtil.write(0x0101, 0x25,obj[0x25]);
		mTWUtil.write(0x0101, 0x26,obj[0x26]);
		mTWUtil.write(0x0101, 0x27,obj[0x27]);
		mTWUtil.write(0x0101, 0x28,obj[0x28]);
		mTWUtil.write(0x0101, 0x29,obj[0x29]);
		mTWUtil.write(0x0101, 0x2a,obj[0x2a]);
		mTWUtil.write(0x0101, 0x2b,obj[0x2b]);
		mTWUtil.write(0x0101, 0x2c,obj[0x2c]);
		mTWUtil.write(0x0101, 0x2d,obj[0x2d]);
		mTWUtil.write(0x0101, 0x2e,obj[0x2e]);
		mTWUtil.write(0x0101, 0x2f,obj[0x2f]);
		mTWUtil.write(0x0101, 0x30,obj[0x30]);
		mTWUtil.write(0x0101, 0x31,obj[0x31]);
		mTWUtil.write(0x0101, 0x32,obj[0x32]);
		mTWUtil.write(0x0101, 0x33,obj[0x33]);
	}

	private void dealEQ_AK7604(byte[] obj){



		mTWUtil.write(0x0101, 0x00,obj[0]);//EQ模式
		if(obj[0] < 6 ){ // 自定义模式的值
			int[] modeValue = {120,120,120,120,120,120,120,120,120,120,120,120,
					120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,
					120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120,120};
			int custom_mode_selector = SharedPreferencesUtils.getIntPref(getApplication(),Constant.AK7604CurrentSelector,0);
			int[] userValues = SharedPreferencesUtils.getIntArrPref(getApplication(),
					custom_mode_selector == 1 ? Constant.AK7604customValues : Constant.AK7604customValues2);
			if (userValues.length==modeValue.length){
				modeValue=userValues;
			}
			for (int i=0;i<modeValue.length;i++) {
				mTWUtil.write(0x0101,i/3 + 1,modeValue[i],
						GEQ_Filter_Process(48000, (modeValue[i] - 120)/10, ((double) 22 / 10), Constant.eqTitles_48_hz[i],i/3 + 1));
			}
		}
		/**
		 * 没有FS，mcu规定错开一位
		 */
		mTWUtil.write(0x0101, 0x22,obj[0x21]);
		mTWUtil.write(0x0101, 0x23,obj[0x22]);
		mTWUtil.write(0x0101, 0x24,obj[0x23]);
		mTWUtil.write(0x0101, 0x25,obj[0x24]);
		mTWUtil.write(0x0101, 0x26,obj[0x25]);
		mTWUtil.write(0x0101, 0x27,obj[0x26]);
		mTWUtil.write(0x0101, 0x28,obj[0x27]);
		mTWUtil.write(0x0101, 0x29,obj[0x28]);
		mTWUtil.write(0x0101, 0x2a,obj[0x29]);
		mTWUtil.write(0x0101, 0x2b,obj[0x2a]);
		mTWUtil.write(0x0101, 0x2c,obj[0x2b]);
		mTWUtil.write(0x0101, 0x2d,obj[0x2c]);
		mTWUtil.write(0x0101, 0x2e,obj[0x2d]);
		mTWUtil.write(0x0101, 0x2f,obj[0x2e]);
		mTWUtil.write(0x0101, 0x30,obj[0x2f]);
		mTWUtil.write(0x0101, 0x31,obj[0x30]);
		mTWUtil.write(0x0101, 0x32,obj[0x31]);
		mTWUtil.write(0x0101, 0x33,obj[0x32]);
		mTWUtil.write(0x0101, 0x34,obj[0x33]);
		mTWUtil.write(0x0101, 0x35,obj[0x34]);
		mTWUtil.write(0x0101, 0x36,obj[0x35]);
		mTWUtil.write(0x0101, 0x37,obj[0x36]);
	}

	private void dealEQ_Normal(byte[] obj){
		mTWUtil.write(0x0101, 0x00,obj[0]);//EQ模式
		int[] modeValue = SharedPreferencesUtils.getIntArrPref(getApplication(),Constant.NormalEQValues);
		for (int i = 0; i < modeValue.length; i++) { // 每个模式的值
			int freqType;
			int index;
			if (Constant.eqNum==Constant.EQ_TYPE_12){
				 freqType = i / 4 + 1;
				 index = i%4;
				mTWUtil.write(0x0101, 0x07 + freqType, index);
			}else {
				freqType = i / 12 + 1;
				index = i%12;
				mTWUtil.write(0x0101, 0x07 + freqType, index/4);
			}
			mTWUtil.write(0x0101, freqType, modeValue[i]);
		}
		mTWUtil.write(0x0101, 0x04, obj[0x04]);
		mTWUtil.write(0x0101, 0x05, obj[0x05]);
		mTWUtil.write(0x0101, 0x06, obj[0x06]);//X
		mTWUtil.write(0x0101, 0x07, obj[0x07]);//Y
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
