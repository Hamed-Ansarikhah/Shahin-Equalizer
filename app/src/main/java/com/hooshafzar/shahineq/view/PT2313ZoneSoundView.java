package com.hooshafzar.shahineq.view;

/**
 * 
 * date 19/3/30 auth HYH
 */

public interface PT2313ZoneSoundView extends BaseView {
	void onZoneXY(int x, int y);
//	void onSpdifValueChange(int value);
//	void onCenterValueChange(int value);
//	void onSubGainValueChange(int value);
//	void onSubFreqValueChange(int up,int down);

	void onLoundValueChange(int value);

	void onSubWoofValueChange(int value);
}
