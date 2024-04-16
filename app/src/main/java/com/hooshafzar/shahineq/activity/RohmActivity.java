package com.hooshafzar.shahineq.activity;

import android.app.Fragment;
import android.app.FragmentManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.PixelFormat;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Log;
import android.widget.RadioButton;
import android.widget.RadioGroup;

import com.hooshafzar.shahineq.R;
import com.hooshafzar.shahineq.fragment.Rohm.BassBoostFragment;
import com.hooshafzar.shahineq.fragment.Rohm.BassFilterFragment;
import com.hooshafzar.shahineq.fragment.Rohm.RohmEQFragment;
import com.hooshafzar.shahineq.fragment.Rohm.SurroundSoundFragment;
import com.hooshafzar.shahineq.fragment.Rohm.RohmZoneFragment;
import com.hooshafzar.shahineq.plugin.RohmActivityPlugin;
import com.hooshafzar.shahineq.presenter.BasePresenter;
import com.hooshafzar.shahineq.theme.IThemeSwitchStatus;
import com.hooshafzar.shahineq.theme.ThemeHelper;
import com.hooshafzar.shahineq.theme.ThemeManager;
import com.hooshafzar.shahineq.theme.ThemeSwitchInfo;
import com.hooshafzar.shahineq.view.BaseView;

import java.io.File;
import java.util.ArrayList;

/**
 * 罗姆DSP
 * Created by HYH on 2019/9/17.
 * @param
 */
public class RohmActivity extends BaseActivity {

    private static final String TAG = "RohmActivity";
    public static boolean isLand = true;

    private FragmentManager fm;
    private ArrayList<Fragment> fragments = new ArrayList<>();
	private RadioButton rbBassBoost;
	private RadioButton rbZone;
	private RadioButton rbBassFilter;
	private RadioButton rbEQ;
	private RadioButton rbSurroundSound;
	protected RohmEQFragment eqFragment;
	protected SurroundSoundFragment surroundSoundFragment;
	protected BassBoostFragment bassBoostFragment;
	protected RohmZoneFragment zoneFragment;
	protected BassFilterFragment bassFilterFragment;
	private Fragment mCurrentFragment;

	private String themePath = "/data/tw/theme/default/EQTheme.apk";//主题路径
	private final String NOTIFY_THEME_CHANGE = "notify_theme_change";//主题切换广播
	private RadioGroup rg_tab;

	@Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setFormat(PixelFormat.TRANSLUCENT);
        setContentView(R.layout.activity_rohm);
        fm = getFragmentManager();
        initView(savedInstanceState);
		initThemePlugin();
    }

    @Override
    public void onWindowFocusChanged(boolean hasFocus) {
        if (hasFocus)
            sendBroadcast(new Intent("com.notification"));
        super.onWindowFocusChanged(hasFocus);
    }

    @Override
    protected void onResume() {
        super.onResume();
        initCheckBox();
        showFragment(mCurrentFragment);
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
//        super.onSaveInstanceState(outState);
    }

    @Override
    public BasePresenter createPresenter() {
        return null;
    }

    @Override
    public BaseView createView() {
        return null;
    }

    private void initView(Bundle savedInstanceState) {
        rbEQ = (RadioButton) findViewById(R.id.rb_eq);
        rbSurroundSound = (RadioButton) findViewById(R.id.rb_surround_sound);
        rbBassBoost = (RadioButton) findViewById(R.id.rb_bass_boost);
        rbZone = (RadioButton) findViewById(R.id.rb_zone);
        rbBassFilter = (RadioButton) findViewById(R.id.rb_bass_filter);
	    rg_tab = (RadioGroup) findViewById(R.id.rg_setting_item);
	    rg_tab.setOnCheckedChangeListener(listener);
		int rbW = getResources().getDimensionPixelSize(R.dimen.tw_dp_h52);
		int rbH = getResources().getDimensionPixelSize(R.dimen.tw_dp_h52);
		Drawable mRbEQ = getResources().getDrawable(R.drawable.btn_eq_bg);
		mRbEQ.setBounds(0, 0, rbW, rbH);
		rbEQ.setCompoundDrawables(null,null,null,mRbEQ);
		Drawable mRbSS = getResources().getDrawable(R.drawable.btn_surround_bg);
		mRbSS.setBounds(0, 0, rbW, rbH);
		rbSurroundSound.setCompoundDrawables(null,null,null,mRbSS);
		Drawable mRbBB = getResources().getDrawable(R.drawable.btn_bass_up_bg);
		mRbBB.setBounds(0, 0, rbW, rbH);
		rbBassBoost.setCompoundDrawables(null,null,null,mRbBB);
		Drawable mRbZONE = getResources().getDrawable(R.drawable.btn_zone_bg);
		mRbZONE.setBounds(0, 0, rbW, rbH);
		rbZone.setCompoundDrawables(null,null,null,mRbZONE);
		Drawable mRbBF = getResources().getDrawable(R.drawable.btn_bass_down_bg);
		mRbBF.setBounds(0, 0, rbW, rbH);
		rbBassFilter.setCompoundDrawables(null,null,null,mRbBF);
	    rbEQ.setChecked(true);
    }

    private void initCheckBox() {
        if (eqFragment != null && eqFragment.isVisible()) {
            rbEQ.setChecked(true);
        } else if (surroundSoundFragment != null && surroundSoundFragment.isVisible()) {
            rbSurroundSound.setChecked(true);
        } else if (bassBoostFragment != null && bassBoostFragment.isVisible()) {
            rbBassBoost.setChecked(true);
        } else if (zoneFragment != null && zoneFragment.isVisible()) {
            rbZone.setChecked(true);
        } else if (bassFilterFragment != null && bassFilterFragment.isVisible()) {
            rbBassFilter.setChecked(true);
        }
    }

    private void addToList(Fragment fragment) {
        if (fragment != null) {
            fragments.add(fragment);
        }
    }

    private void initFragment() {
    	if (eqFragment ==null) {
    		eqFragment = new RohmEQFragment();
		}
        addFragment(eqFragment);
        showFragment(eqFragment);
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

    private RadioGroup.OnCheckedChangeListener listener = new RadioGroup.OnCheckedChangeListener() {

		@Override
        public void onCheckedChanged(RadioGroup group, int checkedId) {
            switch (checkedId) {
                case R.id.rb_eq:
                    if (eqFragment == null) {
                    	eqFragment = new RohmEQFragment();
                    }
                    addFragment(eqFragment);
                    showFragment(eqFragment);
                    break;
                case R.id.rb_surround_sound:
                	if (surroundSoundFragment == null) {
                		surroundSoundFragment = new SurroundSoundFragment();
                	}
                	addFragment(surroundSoundFragment);
                	showFragment(surroundSoundFragment);
                	break;
                case R.id.rb_bass_boost:
                	if (bassBoostFragment == null) {
                		bassBoostFragment = new BassBoostFragment();
                	}
                	addFragment(bassBoostFragment);
                	showFragment(bassBoostFragment);
                	break;
                case R.id.rb_zone:
                    if (zoneFragment == null) {
                        zoneFragment = new RohmZoneFragment();
                    }
                    addFragment(zoneFragment);
                    showFragment(zoneFragment);
                    break;
                case R.id.rb_bass_filter:
                    if (bassFilterFragment == null) {
                        bassFilterFragment = new BassFilterFragment();
                    }
                    addFragment(bassFilterFragment);
                    showFragment(bassFilterFragment);
                    break;
                default:
                    break;
            }
        }
    };

	@Override
	public void onDestroy() {
		super.onDestroy();
		unregisterReceiver(mThemeBroadcastReceiver);
		if (themeSwitchStatus!=null){
			ThemeManager.get().unregisterThemeSwitchStatus(themeSwitchStatus);
		}
	}

	private void initThemePlugin(){
		ThemeManager.get().registerThemeSwitchStatus(themeSwitchStatus);
		IntentFilter themeFilter = new IntentFilter();
		themeFilter.addAction(NOTIFY_THEME_CHANGE);
		registerReceiver(mThemeBroadcastReceiver,themeFilter);
		Log.d(TAG, "initThemePlugin: "+(new File(themePath).exists()));
		if(new File(themePath).exists()){
			ThemeSwitchInfo themeSwitchInfo = ThemeHelper.getThemeSwitchInfo(themePath);
			ThemeManager.get().notifyThemeSwitchStart(themeSwitchInfo);
		}
	}

	/**
	 * 主题包更新回调
	 */
	private IThemeSwitchStatus themeSwitchStatus=new IThemeSwitchStatus() {
		@Override
		public void onThemeSwitchStart(ThemeSwitchInfo info) {

		}

		@Override
		public boolean onThemeSwitching(ThemeSwitchInfo info) {
			switchTheme(info);
			return false;
		}

		@Override
		public void onThemeSwitchFinish(ThemeSwitchInfo info, boolean result) {
			switchFragmentTheme(info);
		}

		@Override
		public int getOnStartPriority() {
			return 0;
		}

		@Override
		public int getOnSwitchingPriority() {
			return 0;
		}

		@Override
		public int getOnFinishPriority() {
			return 0;
		}
	};

	private void switchFragmentTheme(ThemeSwitchInfo info) {
		if (eqFragment !=null){
			eqFragment.switchTheme(info);
		}
		if (surroundSoundFragment !=null){
			surroundSoundFragment.switchTheme(info);
		}
		if (bassBoostFragment !=null){
			bassBoostFragment.switchTheme(info);
		}
		if (zoneFragment !=null){
			zoneFragment.switchTheme(info);
		}

		if (bassFilterFragment!=null){
			bassFilterFragment.switchTheme(info);
		}

	}

	public void switchTheme(ThemeSwitchInfo info){
		this.themeSwitchInfo=info;
		RohmActivityPlugin eqPlugin = info.getEqPlugin();
		findViewById(R.id.rootView).setBackground(eqPlugin.getRootBg());
		rg_tab.setBackground(eqPlugin.getTab_bg());

		setTabButoonResouce(rbEQ, eqPlugin.getEq_bg(), eqPlugin.getTab_text_visibly());
		setTabButoonResouce(rbSurroundSound, eqPlugin.getSurround_sound_bg(), eqPlugin.getTab_text_visibly());
		setTabButoonResouce(rbBassBoost, eqPlugin.getBass_boost_bg(), eqPlugin.getTab_text_visibly());
		setTabButoonResouce(rbZone, eqPlugin.getZone_bg(), eqPlugin.getTab_text_visibly());
		setTabButoonResouce(rbBassFilter, eqPlugin.getBass_filter_bg(), eqPlugin.getTab_text_visibly());
	}

	/**
	 * 设置导航栏按钮资源
	 * @param radioButton
	 * @param drawable 图片
	 * @param textVisibly 文字是否可见
	 */
	private void setTabButoonResouce(RadioButton radioButton, Drawable drawable, int textVisibly){
		if (textVisibly==0){
			radioButton.setText("");
			radioButton.setCompoundDrawables(null,null,null, null);
			radioButton.setBackground(drawable);
		} else {
			radioButton.setCompoundDrawables(null,null,null, CompoundDrawable(drawable));
		}
	}

	private Drawable CompoundDrawable(Drawable drawable){
		drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
		return drawable;
	}

	public BroadcastReceiver mThemeBroadcastReceiver = new BroadcastReceiver(){
		@Override
		public void onReceive(Context context, Intent intent){
			String action = intent.getAction();
			if(NOTIFY_THEME_CHANGE.equals(action)){
				int themeType = intent.getIntExtra("type",0);

				Log.d(TAG,"onReceive: "+themeType);
				if(themeType == 0){//主界面的主题
					return;
				}
				if(new File(themePath).exists()){
					ThemeSwitchInfo themeSwitchInfo = ThemeHelper.getThemeSwitchInfo(themePath);
					ThemeManager.get().notifyThemeSwitchStart(themeSwitchInfo);
				}
				finish();//如果不重启APP，SeekBar会显示异常，暂时这么处理
			}
		}
	};

}
