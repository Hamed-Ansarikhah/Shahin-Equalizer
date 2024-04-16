package com.hooshafzar.shahineq.fragment.ak7602;

import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import com.hooshafzar.shahineq.activity.BaseActivity;
import com.hooshafzar.shahineq.presenter.BasePresenter;
import com.hooshafzar.shahineq.theme.ThemeSwitchInfo;
import com.hooshafzar.shahineq.view.BaseView;

public abstract class BaseFragment<V extends BaseView, P extends BasePresenter>
		extends Fragment {

	private P presenter;
	private V view;
	protected ThemeSwitchInfo themeSwitchInfo;

	@Override
	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
	}
	@Override
	public void onViewCreated(View v, Bundle savedInstanceState) {
		// TODO Auto-generated method stub
		super.onViewCreated(v, savedInstanceState);
		
		if (view == null) {
			view = createView();
		}
		if (presenter == null) {
			presenter = createPresenter();
		}
		if (presenter != null && view != null) {
			presenter.bindView(view);
		}
		if (getActivity() instanceof BaseActivity){
			themeSwitchInfo = ((BaseActivity) getActivity()).themeSwitchInfo;
			if (themeSwitchInfo !=null){
				switchTheme(themeSwitchInfo);
			}
		}
	}
	@Override
	public void onResume() {
		// TODO Auto-generated method stub
		super.onResume();
		presenter.onResume();
	}

	@Override
	public void onPause() {
		// TODO Auto-generated method stub
		super.onPause();
		presenter.onPause();
	}

	@Override
	public void onDestroy() {
		super.onDestroy();
		if (presenter != null && view != null) {
			presenter.detachView();
		}
	}

	public P getPresenter() {
		return presenter;
	}

	public abstract P createPresenter();

	public abstract V createView();

	/**
	 * 跳转UI页面
	 * 
	 * @param c
	 *            下一个UI类
	 * @param extras
	 *            传递参数
	 */
	public void goIntent(Class<?> c, Bundle extras) {
		Intent intent = new Intent(getActivity(), c);
		if (extras != null)
			intent.putExtras(extras);
		startActivity(intent);
	}

	/**
	 * 接收主题切换
	 * @param info
	 */
	public void switchTheme(ThemeSwitchInfo info){
	}

}
