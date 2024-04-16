package com.hooshafzar.shahineq.view;

/**
 * 
 * date 19/3/30 auth HYH
 */

public interface EQView extends BaseView {
	void onEqMode(int mode);
	void onEqValueChange(byte[] obj);
	void onEqValueChange(int[] obj);
	void onEqValueChange(int[] obj,int[] qValues);
}
