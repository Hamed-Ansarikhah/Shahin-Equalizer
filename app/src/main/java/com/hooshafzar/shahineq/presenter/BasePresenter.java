package com.hooshafzar.shahineq.presenter;

import android.content.Context;
import android.os.Handler;

import com.hooshafzar.shahineq.Utils.Constant;
import com.hooshafzar.shahineq.Utils.TWEQ;
import com.hooshafzar.shahineq.modle.BaseModel;
import com.hooshafzar.shahineq.view.BaseView;

public abstract class BasePresenter<V extends BaseView,M extends BaseModel> {
	protected V baseView;
	protected M baseMode;
	protected Context mContext;

	private static final String TAG = "BasePresenter";
	public static TWEQ mTWUtil = null;
	public static final int REQUEST_SERVICE = 0x9e00;
	public static final int ACTIVITY_RUSEME = 0x00;
	public static final int ACTIVITY_PAUSE = 0x80;
	public static final int MEssageDelay = 0xff9999;
	public static final int CMD = 0x0101;
	public boolean Debug=false;
	private boolean isFirst = true;
	private static byte[] MSGBYTE;
	public void requestService(int activity) {
		mTWUtil.write(REQUEST_SERVICE, activity);
	}
	public Handler mHandler = new Handler() {
		public void handleMessage(android.os.Message msg) {
			switch (msg.what) {
				case 0x0101:
					if(msg.obj != null && ((byte[]) msg.obj).length > 0)MSGBYTE = (byte[]) msg.obj;
					if(Constant.eqType != Constant.EQ_AK7604  || isFirst) {
						onHandleMessage((byte[]) msg.obj);
						isFirst = false;
					}else{
						mHandler.removeMessages(MEssageDelay);
						mHandler.sendEmptyMessageDelayed(MEssageDelay,150);
					}
					break;
				case MEssageDelay:
					onHandleMessage(MSGBYTE);
					break;
			default:
				break;
			}
		};
	};

	public BasePresenter(Context context) {
		this.mContext = context;
		baseMode=bindModel();
		mTWUtil = TWEQ.open();
		try {
			Thread.sleep(10);
		} catch (InterruptedException e) {
		}
	}

	/**
	 * 获取 model，实现该抽象类的子类必须实现此方法，之后就可以使用 mModel
	 * @return
	 */
	public abstract M bindModel();

	public void onResume(){
		if (mTWUtil!=null) {
			mTWUtil.addHandler(TAG, mHandler);
			mTWUtil.write(0x0101, 0xff);
		}
	}
	public void onPause(){
		if (mTWUtil!=null) {
			mTWUtil.removeHandler(TAG);
		}
	}
	public  void onHandleMessage(byte[] obj){
		
	}
	
	public void bindView(V baseView) {
		this.baseView = baseView;
	}

	public void detachView() {
		baseView = null;
		mContext = null;
		if (mTWUtil!=null){
			mTWUtil.close();
			mTWUtil=null;
		}
	}

	public V getView() {
		return baseView;
	}

	public M getModel() {
		return baseMode;
	}

	protected Context getmContext() {
		return mContext;
	}

}
