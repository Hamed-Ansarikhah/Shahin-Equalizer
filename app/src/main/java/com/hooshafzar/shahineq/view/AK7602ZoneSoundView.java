package com.hooshafzar.shahineq.view;

/*
 * @Date 2020/8/12 --15:01
 * @Package: com.hooshafzar.shahineq.widget
 * @Author: xuexb
 */

public interface AK7602ZoneSoundView extends BaseView {
	void onFrontLLabaValueChange(int value); //前左喇叭
	void onFrontRLabaValueChange(int value); //前右喇叭
	void onLaterLLabaValueChange(int value); //后左喇叭
	void onLaterRLabaValueChange(int value);   //后右喇叭
	void onSubGainValueChange(int value);  //增益  --低音炮输出增益
	void onSubFreqValueChange(int freq); //频率  --低音炮高低通频率
}
