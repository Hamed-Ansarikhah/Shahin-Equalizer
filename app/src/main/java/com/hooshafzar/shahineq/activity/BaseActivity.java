package com.hooshafzar.shahineq.activity;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

import com.hooshafzar.shahineq.Utils.TWEQ;
import com.hooshafzar.shahineq.presenter.BasePresenter;
import com.hooshafzar.shahineq.theme.ThemeSwitchInfo;
import com.hooshafzar.shahineq.view.BaseView;

public abstract class BaseActivity<V extends BaseView, P extends  BasePresenter>  extends Activity {

	public ThemeSwitchInfo themeSwitchInfo;
	private P presenter;
    private V view;
    public static TWEQ mTWUtil = null;
	public static final int REQUEST_SERVICE = 0x9e00;
	public static final int ACTIVITY_RUSEME = 0x00;
	public static final int ACTIVITY_PAUSE = 0x80;

	public void requestService(int activity) {
		mTWUtil.write(REQUEST_SERVICE, activity);
	}
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (view == null) {
        	view = createView();
        }
        if (presenter == null) {
            presenter = createPresenter();
        }
        if (presenter != null && view != null) {
        	presenter.bindView(view);
        }
        mTWUtil = TWEQ.open();
        banSplitScreen();
    }
    @Override
    protected void onResume() {
    	// TODO Auto-generated method stub
    	super.onResume();
    	requestService(ACTIVITY_RUSEME);
    }
    
    @Override
    protected void onPause() {
    	super.onPause();
    	requestService(ACTIVITY_PAUSE);
    }

    private void initSystemFont() {
        Resources res = getResources();
        Configuration config = new Configuration();
        config.setToDefaults();
        res.updateConfiguration(config, res.getDisplayMetrics());
    }

    /**
     * 跳转UI页面
     * @param c 下一个UI类
     * @param extras 传递参数
     */
    public void goIntent(Class<?> c,Bundle extras){
        Intent intent = new Intent(this, c);
        if (extras != null) intent.putExtras(extras);
        startActivity(intent);
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (presenter != null && view != null) {
            presenter.detachView();
        }
        if (mTWUtil!=null){
        	mTWUtil.close();
        	mTWUtil=null;
        }
    }

    public P getPresenter() {
        return presenter;
    }

    public abstract P createPresenter();
    public abstract V createView();


    public void banSplitScreen(){
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            if (isInMultiWindowMode()){
                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {//因为RohmEQFragment延时1毫秒加载
//                        Intent intent = new Intent();
//                        intent.setAction("com.android.systemui.EXIT.SPLIT_SCREEN");
//                        intent.putExtra("package_name", "com.hooshafzar.shahineq");
//                        sendBroadcast(intent);
                 //       Toast.makeText(BaseActivity.this, getString(R.string.dock_forced_resizable), Toast.LENGTH_SHORT).show();
                        finish();
                    }
                }, 200);
            }
        }
    }
}
