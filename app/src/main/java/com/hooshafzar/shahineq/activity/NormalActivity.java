package com.hooshafzar.shahineq.activity;

import android.annotation.SuppressLint;
import android.app.Fragment;
import android.app.FragmentManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.WindowManager;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;

import com.hooshafzar.shahineq.R;
import com.hooshafzar.shahineq.fragment.NormalEQFragment;
import com.hooshafzar.shahineq.fragment.NormalZoneFragment;
import com.hooshafzar.shahineq.presenter.BasePresenter;
import com.hooshafzar.shahineq.view.BaseView;

import java.lang.ref.WeakReference;
import java.util.ArrayList;


public class NormalActivity extends BaseActivity implements View.OnClickListener ,SeekBar.OnSeekBarChangeListener  {
	public static WeakReference<NormalActivity> instance = null ;
	private static final String TAG = "NormalActivity";


	private RadioButton rbEQ;
	private RadioButton rbZone;
	FrameLayout frameLayout;
	RelativeLayout relativeMode , relativeReset;
	LinearLayout relativeVolume ;
	private int mEqMode;
	private ArrayList<Fragment> fragments = new ArrayList<>();
	private NormalEQFragment normalEQFragment;
	private NormalZoneFragment normalZoneFragment;
	private RadioGroup rbEqMode;
	private FragmentManager fm;
	LinearLayout linearBalance, linearFader, linearVolume;
	ImageView imgNext, imgPrev , imgMinusMaster ,imgPlusMaster,imgMinusBTTKVolume,imgPlusBTTKVolume,imgMinusBTRingtone,imgPlusBTRingtone,imgMinusReverse,
			imgPlusReverse,imgMinusNavigation,imgPlusNavigation;
	TextView txtMode ,txtValueMaster,txtValueBTTK,txtValueBTRingtone,txtValueReverse,txtValueNavigation , txtFader , txtBalance , txtVolume ;
	public SeekBar seekMaster ,seekBTTK ,seekBTRingtone,seekReverse,seekNavigation;

	String[] listMode;
	int position , masterPos , bttkPos , btRingtonePos , reversePos , navigationPos ;
	String modeName ;
	Switch switchLoud ;
	boolean switchState ;

	SharedPreferences.Editor editor;
	SharedPreferences sharedpreferences;
	private Handler mHandler = new Handler() {

		@SuppressLint("HandlerLeak")
		public void handleMessage(android.os.Message msg) {
			switch (msg.what) {
				case 0x0101:
					byte[] obj = (byte[]) msg.obj;
					mEqMode = obj[0] - 1;
					break;
				default:
					break;
			}
		}

		;
	};
	private Fragment mCurrentFragment;

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_normal);
		instance = new WeakReference<>(this) ;
//		getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
		sharedpreferences = getApplicationContext().getSharedPreferences("MyPREFERENCES", getApplicationContext().MODE_PRIVATE);
		editor = sharedpreferences.edit();
		fm = getFragmentManager();
		initView();
		listMode = new String[]{"Normal", "Jazz", "Pop", "Classical", "Rock", "News", "Urban", "Techno"};
		initValue();
		if (mTWUtil != null) {
			mTWUtil.addHandler(TAG, mHandler);
			mTWUtil.write(0x0101, 0xff);
			mTWUtil.write(0x010a, 0xff);
		}
		linearBalance.setSelected(true);
	}



	@SuppressLint("SetTextI18n")
	private void initValue() {

		masterPos = sharedpreferences.getInt("masterPos", 15);
		bttkPos = sharedpreferences.getInt("bttkPos", 15);
		btRingtonePos = sharedpreferences.getInt("btRingtonePos", 15);
		reversePos = sharedpreferences.getInt("reversePos", 100);
		navigationPos = sharedpreferences.getInt("navigationPos", 100);
		
		// Check if it's the first time running the app
		boolean isFirstRun = sharedpreferences.getBoolean("isFirstRun", true);
		
		switchState = sharedpreferences.getBoolean("switchState", true);
		
		// If it's the first run, explicitly initialize hardware state before setting UI
		if (isFirstRun) {
			// First initialize hardware state without affecting UI
			// Reset hardware state first (always send 0 command first)
			mTWUtil.write(0x0101, 0x05, 0);
			
			// Then set to desired value based on preferences
			if (switchState) {
				mTWUtil.write(0x0101, 0x05, 3);
			}
			
			// Mark as not first run anymore
			editor.putBoolean("isFirstRun", false).apply();
		}
		
		// Now set the UI state after hardware is initialized
		if (switchState) {
			switchLoud.setChecked(true);
		} else {
			switchLoud.setChecked(false);
		}
		
		switchLoud.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
			@Override
			public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
				if (isChecked){
					mTWUtil.write(0x0101, 0x05, 3);
					editor.putBoolean("switchState" , true).apply();
				}
				else {
					mTWUtil.write(0x0101, 0x05, 0);
					editor.putBoolean("switchState" , false).apply();
				}
			}
		});
		seekMaster.setProgress(masterPos);
		seekBTTK.setProgress(bttkPos);
		seekBTRingtone.setProgress(btRingtonePos);
		seekReverse.setProgress(reversePos);
		seekNavigation.setProgress(navigationPos);

		txtValueMaster.setText(masterPos + "");
		txtValueBTTK.setText(bttkPos + "");
		txtValueBTRingtone.setText(btRingtonePos + "");
		txtValueReverse.setText(reversePos + "");
		txtValueNavigation.setText(navigationPos + "");
	}

	@Override
	protected void onResume() {
		super.onResume();
		mHandler.postDelayed(new Runnable() {

			@Override
			public void run() {
				if (rbEqMode != null) {
					if (mEqMode >= 0 && mEqMode < rbEqMode.getChildCount()) {
						((RadioButton) rbEqMode.getChildAt(mEqMode))
								.setChecked(true);
					}
				}
			}
		}, 500);

		mTWUtil.write(0x8201,1 ,0x80);
	}

	@Override
	protected void onSaveInstanceState(Bundle outState) {
//		super.onSaveInstanceState(outState);
	}

	private void initView() {
		rbEQ = findViewById(R.id.rb_eq);
		linearBalance = findViewById(R.id.linearBalance);
		linearFader = findViewById(R.id.linearFader);
		linearVolume = findViewById(R.id.linearVolume);
		frameLayout = findViewById(R.id.frameLayout);
		relativeMode = findViewById(R.id.relativeMode);
		relativeVolume = findViewById(R.id.relativeVolume);
		imgNext = findViewById(R.id.imgNext);
		imgPrev = findViewById(R.id.imgPrev);
		txtMode = findViewById(R.id.txtMode);
		txtFader = findViewById(R.id.txtFader);
		txtBalance = findViewById(R.id.txtBalance);
		txtVolume = findViewById(R.id.txtVolume);

		txtValueMaster = findViewById(R.id.txtValueMaster);
		txtValueBTTK = findViewById(R.id.txtValueBTTK);
		txtValueBTRingtone = findViewById(R.id.txtValueBTRingtone);
		txtValueReverse = findViewById(R.id.txtValueReverse);
		txtValueNavigation = findViewById(R.id.txtValueNavigation);
		seekMaster = findViewById(R.id.seekMaster);
		seekBTTK = findViewById(R.id.seekBTTK);
		seekBTRingtone = findViewById(R.id.seekBTRingtone);
		seekReverse = findViewById(R.id.seekReverse);
		seekNavigation = findViewById(R.id.seekNavigation);
		imgMinusMaster = findViewById(R.id.imgMinusMaster);
		imgPlusMaster = findViewById(R.id.imgPlusMaster);
		imgMinusBTTKVolume = findViewById(R.id.imgMinusBTTKVolume);
		imgPlusBTTKVolume = findViewById(R.id.imgPlusBTTKVolume);
		imgMinusBTRingtone = findViewById(R.id.imgMinusBTRingtone);
		imgPlusBTRingtone = findViewById(R.id.imgPlusBTRingtone);
		imgMinusReverse = findViewById(R.id.imgMinusReverse);
		imgPlusReverse = findViewById(R.id.imgPlusReverse);
		imgMinusNavigation = findViewById(R.id.imgMinusNavigation);
		imgPlusNavigation = findViewById(R.id.imgPlusNavigation);
		relativeReset = findViewById(R.id.relativeReset);
		switchLoud = findViewById(R.id.switchLoud);
		imgMinusMaster.setOnClickListener(this);
		imgPlusMaster.setOnClickListener(this);
		imgMinusBTTKVolume.setOnClickListener(this);
		imgPlusBTTKVolume.setOnClickListener(this);
		imgMinusReverse.setOnClickListener(this);
		imgPlusReverse.setOnClickListener(this);
		imgMinusBTRingtone.setOnClickListener(this);
		imgPlusBTRingtone.setOnClickListener(this);
		imgMinusNavigation.setOnClickListener(this);
		imgPlusNavigation.setOnClickListener(this);
		linearBalance.setOnClickListener(this);
		linearFader.setOnClickListener(this);
		linearVolume.setOnClickListener(this);
		imgNext.setOnClickListener(this);
		imgPrev.setOnClickListener(this);
		relativeReset.setOnClickListener(this);
		switchLoud.setOnClickListener(this);



		rbZone = findViewById(R.id.rb_zone);

		((RadioGroup) findViewById(R.id.rg_setting_item))
				.setOnCheckedChangeListener(eqZoneListener);
		rbEQ.setChecked(true);
		rbEqMode = (RadioGroup) findViewById(R.id.mode_group);
		rbEqMode.setOnCheckedChangeListener(eqModeListener);
		modeName = sharedpreferences.getString("modeName" , "") ;
		if (modeName.isEmpty()){
			txtMode.setText("Normal");
		}
		else {

			txtMode.setText(modeName);

		}


		seekMaster.setOnSeekBarChangeListener(this);
		seekBTTK.setOnSeekBarChangeListener(this);
		seekBTRingtone.setOnSeekBarChangeListener(this);
		seekReverse.setOnSeekBarChangeListener(this);
		seekNavigation.setOnSeekBarChangeListener(this);

	}




	private RadioGroup.OnCheckedChangeListener eqZoneListener = new RadioGroup.OnCheckedChangeListener() {

		@Override
		public void onCheckedChanged(RadioGroup group, int checkedId) {
//			Log.d("HYH","eqZoneListener:");

			switch (checkedId) {
				case R.id.rb_eq:
					if (normalEQFragment == null) {
						normalEQFragment = new NormalEQFragment();
					}
					addFragment(normalEQFragment);
					showFragment(normalEQFragment);
					break;
				case R.id.rb_zone:
					if (normalZoneFragment == null) {
						normalZoneFragment = new NormalZoneFragment();
					}
					addFragment(normalZoneFragment);
					showFragment(normalZoneFragment);
					break;
			}
		}
	};

	private RadioGroup.OnCheckedChangeListener eqModeListener = new RadioGroup.OnCheckedChangeListener() {

		@Override
		public void onCheckedChanged(RadioGroup group, int checkedId) {
//			Log.d("HYH","eqModeListener: isPressed= "+findViewById(checkedId).isPressed() + " ,isFocused= "+findViewById(checkedId).isFocused());
			if (!(findViewById(checkedId).isPressed() || findViewById(checkedId).isFocused())) {
				return;
			}
			switch (checkedId) {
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
		if (normalEQFragment == null) {
			normalEQFragment = new NormalEQFragment();
		}
		addFragment(normalEQFragment);
		showFragment(normalEQFragment);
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
		if (fragment != null) {
			for (Fragment frag : fragments) {
				if (frag != fragment) {
					/*先隐藏其他fragment*/
					fm.beginTransaction().hide(frag).commit();
				}
			}
			fm.beginTransaction().show(fragment).commit();
			mCurrentFragment = fragment;
		} else {
			initFragment();
		}
	}

	@SuppressLint({"NonConstantResourceId", "SetTextI18n"})
	@Override
	public void onClick(View v) {
		switch (v.getId()){

			case R.id.linearBalance:
				relativeVolume.setVisibility(View.GONE);
				frameLayout.setVisibility(View.VISIBLE);
				relativeMode.setVisibility(View.VISIBLE);
				linearBalance.setSelected(true);
				linearFader.setSelected(false);
				linearVolume.setSelected(false);
				txtBalance.setTextColor(getResources().getColor(R.color.lightBlue));
				txtFader.setTextColor(getResources().getColor(R.color.white));
				txtVolume.setTextColor(getResources().getColor(R.color.white));
				if (normalEQFragment == null) {
					normalEQFragment = new NormalEQFragment();
				}
				addFragment(normalEQFragment);
				showFragment(normalEQFragment);
				break;

			case R.id.linearFader:

//                mTWUtil.write(0x8201,0 ,0x75);//hide volume dialog

				linearBalance.setSelected(false);
				linearFader.setSelected(true);
				linearVolume.setSelected(false);
				relativeVolume.setVisibility(View.GONE);
				relativeMode.setVisibility(View.GONE);
				frameLayout.setVisibility(View.VISIBLE);
				txtBalance.setTextColor(getResources().getColor(R.color.white));
				txtFader.setTextColor(getResources().getColor(R.color.lightBlue));
				txtVolume.setTextColor(getResources().getColor(R.color.white));
				if (normalZoneFragment == null) {
					normalZoneFragment = new NormalZoneFragment();
				}
				addFragment(normalZoneFragment);
				showFragment(normalZoneFragment);
				break;

			case R.id.linearVolume:
				linearBalance.setSelected(false);
				linearFader.setSelected(false);
				linearVolume.setSelected(true);
				frameLayout.setVisibility(View.GONE);
				relativeMode.setVisibility(View.GONE);
				relativeVolume.setVisibility(View.VISIBLE);
				txtBalance.setTextColor(getResources().getColor(R.color.white));
				txtFader.setTextColor(getResources().getColor(R.color.white));
				txtVolume.setTextColor(getResources().getColor(R.color.lightBlue));

				break;

			case R.id.imgNext:
				if (position >=7){
					position = 0 ;
				}
				else {
					position++ ;
				}
				editor.putInt("listModePosition" , position).apply();
				txtMode.setText(listMode[position]);
				editor.putString("modeName" , listMode[position]).apply();
				switch (listMode[position]){
					case "Normal":
						setEQMode(1);
						break;

					case "Jazz":
						setEQMode(2);
						break;

					case "Pop":
						setEQMode(3);
						break;
					case "Classical":
						setEQMode(4);
						break;

					case "Rock":
						setEQMode(5);
						break;

					case "News":
						setEQMode(6);
						break;
					case "Urban":
						setEQMode(7);
						break;

					case "Techno":
						setEQMode(8);
						break;

				}
				break;

			case R.id.imgPrev:
				if (position <=0){
					position = 7 ;
				}
				else {
					position-- ;
				}

				editor.putInt("listModePosition" , position).apply();
				txtMode.setText(listMode[position]);
				editor.putString("modeName" , listMode[position]).apply();
				switch (listMode[position]){
					case "Normal":
						setEQMode(1);
						break;

					case "Jazz":
						setEQMode(2);
						break;

					case "Pop":
						setEQMode(3);
						break;

					case "Classical":
						setEQMode(4);
						break;

					case "Rock":
						setEQMode(5);
						break;

					case "News":
						setEQMode(6);
						break;
					case "Urban":
						setEQMode(7);
						break;

					case "Techno":
						setEQMode(8);
						break;

				}
				break;





			case R.id.imgMinusMaster:
				masterPos -- ;
				seekMaster.setProgress(masterPos);
				editor.putInt("masterPos" , masterPos).apply();
				mTWUtil.write(0x0203, 0x01, masterPos);
				break;
			case R.id.imgPlusMaster:
				masterPos ++ ;
				seekMaster.setProgress(masterPos);
				editor.putInt("masterPos" , masterPos).apply();
				mTWUtil.write(0x0203, 0x01, masterPos);
				break;





			case R.id.imgMinusBTTKVolume:
				bttkPos -- ;
				seekBTTK.setProgress(bttkPos);
				editor.putInt("bttkPos" , bttkPos).apply();
				break;
			case R.id.imgPlusBTTKVolume:
				bttkPos ++ ;
				seekBTTK.setProgress(bttkPos);
				editor.putInt("bttkPos" , bttkPos).apply();

				break;









			case R.id.imgMinusBTRingtone:
				btRingtonePos -- ;
				seekBTRingtone.setProgress(btRingtonePos);
				editor.putInt("btRingtonePos" , btRingtonePos).apply();
				break;
			case R.id.imgPlusBTRingtone:
				btRingtonePos ++ ;
				seekBTRingtone.setProgress(btRingtonePos);
				editor.putInt("btRingtonePos" , btRingtonePos).apply();
				break;










			case R.id.imgMinusReverse:
				reversePos -- ;
				seekReverse.setProgress(reversePos);
				editor.putInt("reversePos" , reversePos).apply();
				break;
			case R.id.imgPlusReverse:
				reversePos ++ ;
				seekReverse.setProgress(reversePos);
				editor.putInt("reversePos" , reversePos).apply();

				break;






			case R.id.imgMinusNavigation:
				navigationPos -- ;
				seekNavigation.setProgress(navigationPos);
				editor.putInt("navigationPos" , navigationPos).apply();
				break;
			case R.id.imgPlusNavigation:
				navigationPos ++ ;
				seekNavigation.setProgress(navigationPos);
				editor.putInt("navigationPos" , navigationPos).apply();
				break;


			case R.id.relativeReset:
				seekMaster.setProgress(15);
				seekBTTK.setProgress(15);
				seekBTRingtone.setProgress(15);
				seekReverse.setProgress(100);
				seekNavigation.setProgress(100);

				mTWUtil.write(0x0203, 0x01, 15);



				txtValueMaster.setText(15 + "");
				txtValueBTTK.setText(15 + "");
				txtValueBTRingtone.setText(15 + "");
				txtValueReverse.setText(100 + "");
				txtValueNavigation.setText(100 + "");

				editor.putInt("masterPos" , 15).apply();
				editor.putInt("bttkPos" , 15).apply();
				editor.putInt("btRingtonePos" , 15).apply();
				editor.putInt("reversePos" , 100).apply();
				editor.putInt("navigationPos" , 100).apply();

				break;


		}
	}

	@SuppressLint("SetTextI18n")
	@Override
	public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
		switch (seekBar.getId()){
			case R.id.seekMaster :
				masterPos = progress ;
				txtValueMaster.setText(progress+ "");

				if(fromUser){
//                    mTWUtil.write(0x8201,progress ,0x75);
					mTWUtil.write(0x0203, 0x01, progress);
				}


				break;
			case R.id.seekBTTK:
				bttkPos = progress ;
				txtValueBTTK.setText(progress+ "");
				break;
			case R.id.seekBTRingtone:
				btRingtonePos = progress ;
				txtValueBTRingtone.setText(progress+ "");
				break;
			case R.id.seekReverse:
				txtValueReverse.setText(progress+ "");
				reversePos = progress ;
				break;
			case R.id.seekNavigation :
				txtValueNavigation.setText(progress+ "");
				navigationPos = progress ;
				break;
		}
	}

	@Override
	public void onStartTrackingTouch(SeekBar seekBar) {
		switch (seekBar.getId()){
			case R.id.seekMaster :

//                mTWUtil.write(0x8201,seekBar.getProgress() ,0x75);

				break;
			case R.id.seekBTTK:

				break;
			case R.id.seekBTRingtone:

				break;
			case R.id.seekReverse:

				break;
			case R.id.seekNavigation :

				break;
		}
	}

	@Override
	public void onStopTrackingTouch(SeekBar seekBar) {

		AudioManager mAudioManager = (AudioManager)getSystemService(AUDIO_SERVICE);

		switch (seekBar.getId()){
			case R.id.seekMaster :
				editor.putInt("masterPos" , masterPos).apply();
				break;
			case R.id.seekBTTK:
				editor.putInt("bttkPos" , bttkPos).apply();
//				sendVolumeLevelBroadcast(this,"BTTALKINGVOLUME",bttkPos,"com.tw.bt");
				mAudioManager.setStreamVolume(AudioManager.STREAM_VOICE_CALL, Math.round((float) bttkPos*15f/40f), 0);

				break;
			case R.id.seekBTRingtone:
				editor.putInt("btRingtonePos" , btRingtonePos).apply();
//				sendVolumeLevelBroadcast(this,"BTRINGVOLUME",btRingtonePos,"com.tw.bt");
				mAudioManager.setStreamVolume(AudioManager.STREAM_RING, Math.round((float) btRingtonePos*15f/40f), 0);
				break;
			case R.id.seekReverse:
				editor.putInt("reversePos" , reversePos).apply();
				sendVolumeLevelBroadcast(this,"REVERSEVOLUME",reversePos,"com.tw.service");
				break;
			case R.id.seekNavigation :
				editor.putInt("navigationPos" , navigationPos).apply();

				int backgroundVolume = Math.round(30f*((float)seekBar.getProgress()/100f));
				mTWUtil.write(0x0106, 0, 30);
				mTWUtil.write(0x0106, 1, backgroundVolume);
				break;
		}
	}

	public void sendVolumeLevelBroadcast(Context ctx, String key, int value, String packageName){
		final Intent intent=new Intent();
		intent.setAction(packageName);
		intent.putExtra(key,value);
		intent.addFlags(Intent.FLAG_INCLUDE_STOPPED_PACKAGES);
		intent.setComponent(
				new ComponentName(packageName,packageName+".receivers.VolumeSettingsReceiver"));
		ctx.sendBroadcast(intent);

	}

}
