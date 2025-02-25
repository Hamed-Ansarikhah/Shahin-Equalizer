package com.hooshafzar.shahineq.Utils;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.PixelFormat;
import android.os.Build;
import android.os.Handler;
import android.view.Gravity;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.WindowManager;
import android.view.WindowManager.LayoutParams;
import android.widget.TextView;

/**
 * xiangy add by 12:48 2021/1/5
 */
public class ToastUtils {
//	private WindowManager mWindowManager;
//	private LayoutParams mLayoutParams;
//	private static TextView mView;
//	private static final int HIDE = 1;
//	private static ToastUtils mToastView;
//	private static String Text = "";
//	private static int TextColor = 0xFF000000;
//	private static int BackGroundColor = 0xDCDCDCDC;
//	private static float TextSize = 20.0F;
//	private static int Radius = 15;
//	private static int LayoutParamsX = 0;
//	private static int LayoutParamsY = 35;
//	private static int LayoutParamsGravity = Gravity.BOTTOM;
//	int DelayMillis_sh = 2000;
//	public static final int LENGTH_SHORTSHORT = 0;
//	public static final int LENGTH_SHORT = 1;
//	public static final int LENGTH_LONG = 2;
//	public static final int LENGTH_LONGLONG = 3;
//

//	private ToastUtils() {
//		throw new UnsupportedOperationException("u can't instantiate me...");
//	}
//
//	public static ToastUtils make(Context context) {
//		if (mToastView == null) {
//			mToastView = new ToastUtils(context);
//			return mToastView;
//		} else {
//			return mToastView;
//		}
//	}
//
//	public ToastUtils Text(String toastString) {
//		Text = toastString;
//		return mToastView;
//	}
//
//	public static ToastUtils TextSize(int size){
//		TextSize = size;
//		return mToastView;
//	}
//	public ToastUtils TextColor(int color){
//		TextColor = color;
//		return mToastView;
//	}
//	public ToastUtils TextColor(String color){
//		TextColor = string2color(color);
//		return mToastView;
//	}
//
//	public ToastUtils RoundedCorners(int radius){
//		Radius = radius;
//		return mToastView;
//	}
//	public ToastUtils BackGroundColor(int backgroundcolor){
//		BackGroundColor = backgroundcolor;
//		return mToastView;
//	}
//	public ToastUtils BackGroundColor(String backgroundcolor){
//		BackGroundColor = string2color(backgroundcolor);
//		return mToastView;
//	}
//
//	public ToastUtils LayoutParamsX(int x){
//		LayoutParamsX = x;
//		return mToastView;
//	}
//
//	public ToastUtils LayoutParamsY(int y){
//		LayoutParamsY = y;
//		return mToastView;
//	}
//
//	public ToastUtils Gravity(int gravity){
//		LayoutParamsGravity = gravity;
//		return mToastView;
//	}
//
//	public ToastUtils ShowTime(int i){
//		switch (i){
//			case LENGTH_SHORTSHORT:
//				DelayMillis_sh = 1500;
//				break;
//			case LENGTH_SHORT:
//				DelayMillis_sh = 2500;
//				break;
//			case LENGTH_LONG:
//				DelayMillis_sh = 3500;
//				break;
//			case LENGTH_LONGLONG:
//				DelayMillis_sh = 4500;
//				break;
//		}
//		return mToastView;
//	}
//
//	private Handler mHandler = new Handler() {
//		public void handleMessage(android.os.Message msg) {
//			if (msg.what == HIDE) {
//				hideView();
//			}
//		}
//	};
//
//	private ToastUtils(Context context) {
//		mView = new TextView(context);
//		// 设置窗体显示类型
//		mWindowManager = (WindowManager) context.getSystemService(context.WINDOW_SERVICE);
//		mLayoutParams = new LayoutParams(
//				LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT, 0, 0,
//				LayoutParams.TYPE_PHONE,
//				LayoutParams.FLAG_NOT_TOUCH_MODAL | LayoutParams.FLAG_NOT_FOCUSABLE | LayoutParams.FLAG_NOT_TOUCHABLE,
//				PixelFormat.RGBA_8888);
//		if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
//			mLayoutParams.type = LayoutParams.TYPE_APPLICATION_OVERLAY;
//		} else {
//			mLayoutParams.type = LayoutParams.TYPE_PHONE;
//		}
//	}
//
//	public void show(){
//		if (mView != null) {
//			mView.setText(Text);
//			mView.setTextColor(TextColor);
//			mView.setPadding(8, 8, 8, 8);
//			mView.setBackgroundColor(BackGroundColor);
//			setRoundedCorners(mView,Radius);
//			mView.setTextSize(TextSize);
//		}
//		mLayoutParams.gravity = LayoutParamsGravity;
//		mLayoutParams.x = LayoutParamsX;
//		mLayoutParams.y = LayoutParamsY;
//		showView();
//	}
//	private boolean isShow = false;
//	private void showView() {
//		try {
//			if (isShow) return;
//			if (mView.getParent() == null) {
//				mWindowManager.addView(mView, mLayoutParams);
//				isShow = true;
//			}
//			mHandler.removeMessages(HIDE);
//			mHandler.sendEmptyMessageDelayed(HIDE, DelayMillis_sh);
//		}catch (Exception e){}
//	}
//
//	private void hideView() {
//		try {
//			if (mView.getParent() != null) {
//				mWindowManager.removeView(mView);
//				isShow = false;
//			}
//		}catch (Exception e){}
//	}
//	/**
//	 * @param colorstring
//	 * @return Color
//	 */
//	public static int string2color(String colorstring){
//		return Color.parseColor(colorstring);
//	}
//
//	/**
//	 * 设置视图裁剪的圆角半径
//	 * @param radius 半径
//	 */
//	public static void setRoundedCorners(View view, final int radius) {
//		if (view == null) return;
//		if (radius <= 0) {
//			return;
//		}
//		if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
//			view.setOutlineProvider(new ViewOutlineProvider() {
//				@Override
//				public void getOutline(View view, Outline outline) {
//					outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), radius);
//				}
//			});
//			view.setClipToOutline(true);
//		}
//	}
}
