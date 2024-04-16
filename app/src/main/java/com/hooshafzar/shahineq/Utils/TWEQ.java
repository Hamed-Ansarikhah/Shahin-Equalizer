package com.hooshafzar.shahineq.Utils;

import android.animation.ValueAnimator;
import android.os.Handler;
import android.text.TextUtils;
import android.tw.john.TWUtil;
import android.os.SystemProperties;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ProgressBar;
import android.widget.SeekBar;

import java.io.BufferedReader;
import java.io.FileReader;

public class TWEQ extends TWUtil {
	public TWEQ() {
	}
	
	public TWEQ(int clazz) {
		super(clazz);
	}
	private static TWEQ mTW = new TWEQ();
	private static int mCount = 0;
	private Handler activityHandler;
	private Handler serviceHandler;
	
	public static TWEQ open() {
		if(mCount++ == 0) {
	        if(mTW.open(new short[] {0x0101,0x010a}) != 0) {
	        	mCount--;
	        	return null;
	        }
	        mTW.start();
		}
		return mTW;
	}

	public void close() {
		if(mCount > 0) {
			if(--mCount == 0) {
				stop();
				super.close();
			}
		}
	}

	public static String getSystemVersion(){
		String systemVersion = "";
		try {
			String v1 = SystemProperties.get("ro.tw.version");
			if(v1 != null && v1.length() > 0) {
				systemVersion = v1;
			}
			BufferedReader br = null;
			try {
				br = new BufferedReader(new FileReader("/system/etc/version"));
				String v2 = br.readLine();
				if(v2 != null && v2.length() > 0) {
					systemVersion = v2;
				}
			} catch (Exception e) {
			} finally {
				if(br != null) {
					br.close();
					br = null;
				}
			}
		} catch (Exception e) {
		}
		if(TextUtils.isEmpty(systemVersion)){
			return systemVersion;
		}
		int index = systemVersion.lastIndexOf("_")+1;
		systemVersion = systemVersion.substring(index);
		return systemVersion;
	}

	public static void updateScaleBar(int progress,final SeekBar scaleBar) {
		if (scaleBar == null)
			return;
		// EQLogUtils.i(TAG, "updateScaleBar(),progress = " + progress);
		ValueAnimator animator = ValueAnimator.ofFloat(scaleBar.getProgress(), progress);
		animator.setDuration(1000);
		animator.setInterpolator(new AccelerateDecelerateInterpolator());
		animator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
			@Override
			public void onAnimationUpdate(ValueAnimator animation) {
				float animatedValue = (float) animation.getAnimatedValue();
				scaleBar.setProgress((int) (animatedValue*10/10));
			}
		});
		animator.start();
	}

	public static void updateScaleBar_adapter(int progress,final SeekBar scaleBar,int oldprogress) {
		if (scaleBar == null)
			return;
		// EQLogUtils.i(TAG, "updateScaleBar(),progress = " + progress);
		ValueAnimator animator = ValueAnimator.ofFloat(oldprogress, progress);
		animator.setDuration(1000);
		animator.setInterpolator(new AccelerateDecelerateInterpolator());
		animator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
			@Override
			public void onAnimationUpdate(ValueAnimator animation) {
				float animatedValue = (float) animation.getAnimatedValue();
				scaleBar.setProgress((int) (animatedValue*10/10));
			}
		});
		animator.start();
	}

	public static void updateScaleProgress(int progress,final ProgressBar scaleBar) {
		if (scaleBar == null)
			return;
		// EQLogUtils.i(TAG, "updateScaleBar(),progress = " + progress);
		ValueAnimator animator = ValueAnimator.ofFloat(scaleBar.getProgress(), progress);
		animator.setDuration(1000);
		animator.setInterpolator(new AccelerateDecelerateInterpolator());
		animator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
			@Override
			public void onAnimationUpdate(ValueAnimator animation) {
				float animatedValue = (float) animation.getAnimatedValue();
				scaleBar.setProgress((int) (animatedValue*10/10));
			}
		});
		animator.start();
	}

	public static boolean isT3P(){
		String version = SystemProperties.get("ro.tw.version");
		return !TextUtils.isEmpty(version) && version.contains("V8.1.");
	}

}
