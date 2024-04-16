package com.hooshafzar.shahineq.presenter.Rohm;

import android.content.Context;
import android.util.Log;

import com.hooshafzar.shahineq.modle.BaseModel;
import com.hooshafzar.shahineq.presenter.BasePresenter;
import com.hooshafzar.shahineq.view.SurroundSoundView;

public class SurroundSoundPresenter extends BasePresenter<SurroundSoundView,BaseModel> {

	private static final String TAG = "SurroundSoundPresenter";
	private byte spaceMode;
	public SurroundSoundPresenter(Context context) {
		super(context);
	}

	@Override
	public BaseModel bindModel() {
		return null;
	}

	@Override
	public void onHandleMessage(byte[] obj) {
		// TODO Auto-generated method stub
		super.onHandleMessage(obj);
		try {
			if (Debug) {
				Log.d(TAG,  "SurroundSound:"+ obj[0x2c]+","+obj[0x2d]+","+obj[0x2e]+","+obj[0x2f]+","+obj[0x30]+","+obj[0x31]);
			}
			spaceMode = obj[0x2c];
			if (getView()==null) {
				return;
			}
			getView().onSurroundSpaceMode(spaceMode);
			getView().onSurroundSpaceValue(obj[0x2d], obj[0x2e], obj[0x2f],obj[0x30], obj[0x31]);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public int getSpaceMode() {
		return spaceMode;
	}
	/**
	 * 环绕立体声模式 0:OFF（普通模式） 1:演奏会模式 2音乐会模式 3背景音乐模式 4影院模式 5戏剧模式
	 * 
	 * @param mModePosi
	 */
	public void setSpaceMode(int mModePosi) {
		mTWUtil.write(0x0101, 0x2c, mModePosi);
	}

	/**
	 * 0x0-0x14 空间调节 前左
	 * 
	 * @param value
	 */
	public void SetSurroundSpaceFL(int value) {
		mTWUtil.write(0x0101, 0x2d, value);
	}

	/**
	 * 0x0-0x14 空间调节 前右
	 * 
	 * @param value
	 */
	public void SetSurroundSpaceFR(int value) {
		mTWUtil.write(0x0101, 0x2e, value);
	}

	/**
	 * 0x0-0x14 空间调节 后左
	 * 
	 * @param value
	 */
	public void SetSurroundSpaceRL(int value) {
		mTWUtil.write(0x0101, 0x2f, value);
	}

	/**
	 * 0x0-0x14 空间调节 后右
	 * 
	 * @param value
	 */
	public void SetSurroundSpaceRR(int value) {
		mTWUtil.write(0x0101, 0x30, value);
	}

	/**
	 * 0x0-0x14 空间低音炮调节
	 * 
	 * @param value
	 */
	public void SetSurroundSpaceSub(int value) {
		mTWUtil.write(0x0101, 0x31, value);
	}
}
