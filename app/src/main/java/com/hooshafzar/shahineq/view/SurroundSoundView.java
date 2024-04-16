package com.hooshafzar.shahineq.view;


/**
 * 
 * date 19/3/30 auth HYH
 */

public interface SurroundSoundView extends BaseView {
	/**
	 * 0x0-0x14 空间调节
	 * 
	 * @param fl
	 * @param fr
	 * @param rl
	 * @param rr
	 * @param sub
	 *            空间低音炮调节
	 */
	void onSurroundSpaceValue(int fl, int fr, int rl, int rr, int sub);
	/**
	 * 环绕立体声模式
	 * 0:OFF（普通模式）  1:演奏会模式  2音乐会模式  3背景音乐模式  4影院模式   5戏剧模式
	 * @param mode
	 */
	void onSurroundSpaceMode(int mode);
}
