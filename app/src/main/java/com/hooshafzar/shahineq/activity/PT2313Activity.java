package com.hooshafzar.shahineq.activity;

import android.app.Fragment;
import android.app.FragmentManager;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.widget.RadioButton;
import android.widget.RadioGroup;

import com.hooshafzar.shahineq.R;
import com.hooshafzar.shahineq.fragment.pt2313.PT2313EQFragment;
import com.hooshafzar.shahineq.fragment.pt2313.PT2313ZoneFragment;
import com.hooshafzar.shahineq.presenter.BasePresenter;
import com.hooshafzar.shahineq.view.BaseView;

import java.util.ArrayList;


public class PT2313Activity extends BaseActivity {

	private static final String TAG = "NormalActivity";
	private RadioButton rbEQ;
	private RadioButton rbZone;
	private int mEqMode;
	private ArrayList<Fragment> fragments = new ArrayList<>();
	private PT2313EQFragment pt2313EQFragment;
	private PT2313ZoneFragment pt2313ZoneFragment;
	private RadioGroup rbEqMode;
	private FragmentManager fm;
	private Handler mHandler = new Handler() {

		public void handleMessage(android.os.Message msg) {
			switch (msg.what) {
				case 0x0101:
					byte[] obj = (byte[]) msg.obj;
					mEqMode = obj[0];
					break;
				default:
					break;
			}
		};
	};
	private Fragment mCurrentFragment;

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_pt2313);
		fm = getFragmentManager();
		initView();
		if (mTWUtil != null) {
			mTWUtil.addHandler(TAG, mHandler);
			mTWUtil.write(0x0101, 0xff);
			mTWUtil.write(0x010a, 0xff);
		}
	}

	@Override
	protected void onResume() {
		super.onResume();
		mHandler.postDelayed(new Runnable() {

			@Override
			public void run() {
				if (rbEqMode != null) {
					if (mEqMode>=0 && mEqMode<rbEqMode.getChildCount()) {
						((RadioButton) rbEqMode.getChildAt(mEqMode))
								.setChecked(true);
					}
				}
			}
		}, 500);
	}

	@Override
	protected void onSaveInstanceState(Bundle outState) {
//		super.onSaveInstanceState(outState);
	}

	private void initView() {
		rbEQ = (RadioButton) findViewById(R.id.rb_eq);
		rbZone = (RadioButton) findViewById(R.id.rb_zone);
		((RadioGroup) findViewById(R.id.rg_setting_item))
				.setOnCheckedChangeListener(listener);
		rbEQ.setChecked(true);
		rbEqMode = (RadioGroup) findViewById(R.id.mode_group);
		rbEqMode.setOnCheckedChangeListener(listener);
	}

	private RadioGroup.OnCheckedChangeListener listener = new RadioGroup.OnCheckedChangeListener() {

		@Override
		public void onCheckedChanged(RadioGroup group, int checkedId) {
			Log.d("HYH","OnCheckedChangeListener");
			switch (checkedId) {
				case R.id.rb_eq:
					if (pt2313EQFragment ==null) {
						pt2313EQFragment = new PT2313EQFragment();
					}
					addFragment(pt2313EQFragment);
					showFragment(pt2313EQFragment);
					break;
				case R.id.rb_zone:
					if (pt2313ZoneFragment ==null) {
						pt2313ZoneFragment = new PT2313ZoneFragment();
					}
					addFragment(pt2313ZoneFragment);
					showFragment(pt2313ZoneFragment);
					break;
				case R.id.mode0:
					setEQMode(0);
					break;
				case R.id.mode1:
					setEQMode(1);
					break;
				case R.id.mode2:
					setEQMode(2);
					break;
				case R.id.mode3:
					setEQMode(3);
					break;
				case R.id.mode4:
					setEQMode(4);
					break;
				case R.id.mode5:
					setEQMode(5);
					break;
				case R.id.mode6:
					setEQMode(6);
					break;
				case R.id.mode7:
					setEQMode(7);
					break;
				case R.id.mode8:
					setEQMode(8);
					break;
				default:
					break;
			}
		}
	};

	/**
	 * EQ模式下发
	 *
	 * @param mModePosi
	 */
	public void setEQMode(int mModePosi) {
		mTWUtil.write(0x0101, 0x00, mModePosi);
	}

	@Override
	public BasePresenter createPresenter() {
		return null;
	}

	@Override
	public BaseView createView() {
		return null;
	}

	private void addToList(Fragment fragment) {
		if (fragment != null) {
			fragments.add(fragment);
		}
	}

	private void initFragment() {
		if (pt2313EQFragment ==null) {
			pt2313EQFragment = new PT2313EQFragment();
		}
		addFragment(pt2313EQFragment);
		showFragment(pt2313EQFragment);
	}

	/*添加fragment*/
	private void addFragment(Fragment fragment) {

		/*判断该fragment是否已经被添加过  如果没有被添加  则添加*/
		if (!fragment.isAdded()) {
			fm.beginTransaction().add(R.id.main_frame_layout, fragment).commit();
			/*添加到 fragmentList*/
			fragments.add(fragment);
		}
	}

	/*显示fragment*/
	private void showFragment(Fragment fragment) {
		if(fragment != null){
			for (Fragment frag : fragments) {
				if (frag != fragment) {
					/*先隐藏其他fragment*/
					fm.beginTransaction().hide(frag).commit();
				}
			}
			fm.beginTransaction().show(fragment).commit();
			mCurrentFragment = fragment;
		}else{
			initFragment();
		}
	}
}
