package com.hooshafzar.shahineq.view;

/**
 * 低音过滤
 * date 19/3/30 auth HYH
 */

public interface BassFilterView extends BaseView {
	/**
	 * 0：PASS；1：25Hz ；2：31.5Hz;3：40Hz；4：50Hz；5:63Hz ；6:80Hz ；7:100Hz；8:125Hz；9:160Hz；A:200Hz；B:250Hz；
	 * @param value
	 */
	void onBassFrontValueChange(int value);
	/**
	 * 0：PASS；1：25Hz ；2：31.5Hz;3：40Hz；4：50Hz；5:63Hz ；6:80Hz ；7:100Hz；8:125Hz；9:160Hz；A:200Hz；B:250Hz；
	 * @param value
	 */
	void onBassRearValueChange(int value);
}
