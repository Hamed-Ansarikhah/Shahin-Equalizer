package com.hooshafzar.shahineq.view;

/**
 * 
 * date 19/3/30 auth HYH
 */

public interface BassBoostView extends BaseView {
	/**
	 * 前喇叭低音增强增益 0-12
	 * @param value
	 */
	void onFrontBassBoost(int value);
	/**
	 * 后喇叭低音增强增益 0-12
	 * @param value
	 */
	void onRearBassBoost(int value);
	
	/**
	 * 前喇叭低音增强频率
	 * 0：PASS；1：50Hz；2:63Hz ；3:80Hz ；4:100Hz；5:125Hz；6:160Hz；7:200Hz
	 * @param value
	 */
	void onFrontBassFreq(int value);
	/**
	 * 后喇叭低音增强频率
	 * 0：PASS；1：50Hz；2:63Hz ；3:80Hz ；4:100Hz；5:125Hz；6:160Hz；7:200Hz
	 * @param value
	 */
	void onRearBassFreq(int value);
}
