package com.hooshafzar.shahineq;


import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import android.util.Log;

import com.hooshafzar.shahineq.Utils.Constant;
import com.hooshafzar.shahineq.Utils.TWEQ;
import com.hooshafzar.shahineq.activity.AK7602Activity;
import com.hooshafzar.shahineq.activity.AK7604Activity;
import com.hooshafzar.shahineq.activity.NormalActivity;
import com.hooshafzar.shahineq.activity.PT2313Activity;
import com.hooshafzar.shahineq.activity.RohmActivity;

/**
 * Created by HYH on 2021/03/18.
 * 此类与EQActivity一样，目的是解决activity别名切换后导致以往其他应用调用不到EQ
 *
 * @param
 */
public class EQChoiceActivity extends Activity {

	private static final String TAG = "EQActivity";
	private TWEQ mTWUtil;
	private Handler mHandler = new Handler() {

		public void handleMessage(android.os.Message msg) {
			switch (msg.what) {
				case 0x010a: {
					if (msg.arg1 == 0) {
						String[] n = ((String) msg.obj).split("-");
						try {
							String n3 = n[3];
							int eqType = Integer.parseInt(n3.substring(3, 4), 16);
							Constant.eqType=eqType;
							showEQActivity(eqType);
						} catch (Exception e) {
							e.printStackTrace();
						}
					}
					break;
				}

				default:
					break;
			}
		}

	};
	private PackageManager packageManager;

	private void showEQActivity(int eqType) {
		Log.d(TAG,"eqType:"+eqType);
		Intent intent = new Intent();
		switch (eqType) {
			case Constant.EQ_2313: {
				intent.setClass(this, PT2313Activity.class);
				break;
			}
			case Constant.EQ_ROHM: {
				intent.setClass(this, RohmActivity.class);
				break;
			}
			case Constant.EQ_AK7602: {
				intent.setClass(this, AK7602Activity.class);
				break;
			}
			case Constant.EQ_AK7604: {
				intent.setClass(this, AK7604Activity.class);
				break;
			}
			case Constant.EQ_PHDSP460: {
				if (packageManager != null){
					intent = packageManager.getLaunchIntentForPackage("com.chs.mt.hh_dbs460_carplay");
				}
				break;
			}
			case Constant.EQ_PHDSP810: {
				if (packageManager != null){
					intent = packageManager.getLaunchIntentForPackage("com.chs.mthh.hh_dbp810_carplay_usb");
				}
				break;
			}
			default: {
				intent.setClass(this, NormalActivity.class);
				break;
			}
		}
		if (intent != null){
			intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
			try{
				startActivity(intent);
			}catch (Exception e){
				e.printStackTrace();
			}
			finish();
		}

	}

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
//		showEQActivity(SystemProperties.getInt("persist.tw.eqtype",0));
		packageManager = getPackageManager();
		packageManager =  getApplicationContext().getPackageManager();
	}

	@Override
	protected void onResume() {
		super.onResume();
		int phEQSetting = Settings.System.getInt(getContentResolver(), "EQ_SETTINGS", 0);
		mTWUtil = TWEQ.open();
		boolean isPHDSP = false;
		if (mTWUtil != null && mTWUtil.write(0xfff1) == 0x0023){
			if (phEQSetting == 1){
				isPHDSP = true;
				showEQActivity(Constant.EQ_PHDSP460);
			}else if (phEQSetting == 2){
				isPHDSP = true;
				showEQActivity(Constant.EQ_PHDSP810);
			}
		}
		if (!isPHDSP){
			if (mTWUtil != null) {
				mTWUtil.addHandler(TAG, mHandler);
				mTWUtil.write(0x010a, 0xff);
			}
		}
//		showEQActivity(SystemProperties.getInt("persist.tw.eqtype",0));
	}

	@Override
	protected void onPause() {
		super.onPause();
		if (mTWUtil!=null){
			mTWUtil.removeHandler(TAG);
			mTWUtil=null;
		}
	}
}
