package com.hooshafzar.shahineq.modle;

import android.content.Context;

import com.hooshafzar.shahineq.Utils.Constant;
import com.hooshafzar.shahineq.Utils.SharedPreferencesUtils;

import java.util.Arrays;

public class EqModel extends BaseModel {

	private final Context mContext;

	public EqModel(Context context) {
		mContext = context;
	}

	public int[] modeValues_12 = {7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7}; // 自定义
	public int[] modeValues_36 = {7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7}; // 自定义
	public int[] modeValues;

	/**
	 * 获取自定义保存得值
	 */
	public void getModeValue(int mode) {
		for (int i = 0; i < modeValues.length; i++) {
			modeValues[i] = SharedPreferencesUtils.getIntPref(
					mContext,Constant.EQ_MODE_VALUE_NAME + i,
					modeValues[i]);
		}
	}

	/**
	 * 保存自定义的值
	 */
	public void setModeValue(int mode) {
		for (int i = 0; i < modeValues.length; i++) {
			SharedPreferencesUtils.setIntPref(mContext,Constant.EQ_MODE_VALUE_NAME + i, modeValues[i]);
		}
	}

	public int getSaveEqMode() {
		// TODO Auto-generated method stub
		return SharedPreferencesUtils.getIntPref(mContext, Constant.EQ_MODE_NAME, 1);
	}

	public void saveEQMode(int mMode) {
		SharedPreferencesUtils.setIntPref(mContext, Constant.EQ_MODE_NAME, mMode);
	}

	public void initModeValue(int eqType) {
		if (eqType == Constant.EQ_TYPE_12) {
			modeValues = Arrays.copyOf(modeValues_12, modeValues_12.length);
		} else {
			modeValues = Arrays.copyOf(modeValues_36, modeValues_36.length);
		}
	}

	public int[] getModeArray(int eqMode) {
		if (Constant.eqType == Constant.EQ_TYPE_12) {
			if (eqMode<modeValues_12.length&&eqMode>=0){
				return  Constant.modeValues_eq_12[eqMode];
			}
		} else {
			if (eqMode<modeValues_36.length&&eqMode>=0){
				return  Constant.modeValues_eq_36[eqMode];
			}
		}
		return modeValues;
	}
}
