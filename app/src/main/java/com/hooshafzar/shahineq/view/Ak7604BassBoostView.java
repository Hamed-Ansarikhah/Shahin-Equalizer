package com.hooshafzar.shahineq.view;

/*
 * @Date 2020/8/12 --15:01
 * @Package: com.hooshafzar.shahineq.widget
 * @Author: xuexb
 */

public interface Ak7604BassBoostView extends BaseView {
	void onBassBoost(int value); //低音增强增益 0-12
	void onBassFreq(int value); //低音增强频率
	void onHfExtendValueChange(int value); //高频扩展
	void onYseffectorValueChange(int value); //压缩效应器
	void onSurroundSoundValueChange(int value); //环绕音
	void onLoudnessValueChange(int value); //响度
	void onYINSE(int value);//音色
}
