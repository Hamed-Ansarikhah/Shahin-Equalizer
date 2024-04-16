package com.hooshafzar.shahineq.fragment.Rohm;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.provider.Settings;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import android.widget.PopupWindow;
import android.widget.PopupWindow.OnDismissListener;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RadioGroup.OnCheckedChangeListener;
import android.widget.TextView;

import com.hooshafzar.shahineq.R;
import com.hooshafzar.shahineq.Utils.Constant;
import com.hooshafzar.shahineq.Utils.ResourceUtils;
import com.hooshafzar.shahineq.Utils.SharedPreferencesUtils;
import com.hooshafzar.shahineq.plugin.RohmSurroundSoundFragmentPlugin;
import com.hooshafzar.shahineq.presenter.Rohm.SurroundSoundPresenter;
import com.hooshafzar.shahineq.theme.ThemeHelper;
import com.hooshafzar.shahineq.theme.ThemeSwitchInfo;
import com.hooshafzar.shahineq.view.SurroundSoundView;
import com.hooshafzar.shahineq.widget.EqSurroundView;
import com.hooshafzar.shahineq.widget.EqSurroundView.OnValueChangeListener;
/**
 * 环绕空间
 * @author HYH
 *
 */
public class SurroundSoundFragment extends
		BaseFragment<SurroundSoundView, SurroundSoundPresenter> implements
		SurroundSoundView, OnClickListener {
	protected static final String TAG = "SurroundSoundFragment";
	private boolean isFirst=true;
	private TextView spaceMode;
	private PopupWindow popEQMode;
	private View pView;
	private int[] mSpaceModes = new int[] { R.string.space_mode_nomal,
			R.string.space_mode_recital, R.string.space_mode_concert,
			R.string.space_mode_background, R.string.space_mode_theater,
			R.string.space_mode_drama, };
	private ImageView btnPlusBottom;
	private ImageView btnMinusBottom;
	private View expertModeView;
	private Button expert_fl;
	private Button expert_fr;
	private Button expert_rl;
	private Button expert_rc;
	private Button expert_rr;
	private Button expert_balance;
	private RadioGroup mode_group;

	@Override
	public void onCreate(Bundle savedInstanceState) {
		// TODO Auto-generated method stub
		super.onCreate(savedInstanceState);
	}

	@Override
	public View onCreateView(LayoutInflater inflater, ViewGroup container,
			Bundle savedInstanceState) {
		View v = inflater.inflate(R.layout.fragment_surround_sound, null);
		return v;
	}
	@Override
	public void onViewCreated(View v, Bundle savedInstanceState) {
		// TODO Auto-generated method stub
		super.onViewCreated(v, savedInstanceState);
		Log.d("HYH","SurroundSoundFragment onViewCreated");
		initView(v);
		if (themeSwitchInfo!=null){
			setSurroundSoundResouce(themeSwitchInfo);
		}
	}
	@Override
	public void onResume() {
		// TODO Auto-generated method stub
		super.onResume();
		surroundView.setSpeakerDrawable(null);
		new Handler().postDelayed(new Runnable() {
			@Override
			public void run() {
				surroundView.setSpeakerDrawable(getResources().getDrawable(R.drawable.zone));
				surroundView.setValues(SharedPreferencesUtils.getIntPref(getActivity(),Constant.ROHMSurrondX,50),
						SharedPreferencesUtils.getIntPref(getActivity(), Constant.ROHMSurrondY,50), false);
			}
		},100);
        ResourceUtils.setLeftRightRudderBackground(getActivity(),surroundView,R.drawable.ic_car,R.drawable.ic_car_right);
	}
	
	private TextView mTv_LT_time;
	private TextView mTv_LT_distance;
	private TextView mTv_RT_time;
	private TextView mTv_RT_distance;
	private TextView mTv_LB_time;
	private TextView mTv_LB_distance;
	private TextView mTv_RB_time;
	private TextView mTv_RB_distance;
	private TextView mTv_BSub_time;
	private TextView mTv_BSub_distance;
	private Drawable eq_mode_bg_0;
	private Drawable eq_mode_bg_1;
	private void initView(View v) {
		mTv_LT_time= (TextView) v.findViewById(R.id.tv_LT_time);
		mTv_LT_distance= (TextView) v.findViewById(R.id.tv_LT_distance);
	    mTv_RT_time= (TextView) v.findViewById(R.id.tv_RT_time);
	    mTv_RT_distance= (TextView) v.findViewById(R.id.tv_RT_distance);
	    mTv_LB_time= (TextView) v.findViewById(R.id.tv_LB_time);
	    mTv_LB_distance= (TextView) v.findViewById(R.id.tv_LB_distance);
	    mTv_RB_time= (TextView) v.findViewById(R.id.tv_RB_time);
	    mTv_RB_distance= (TextView) v.findViewById(R.id.tv_RB_distance);
	    mTv_BSub_time= (TextView) v.findViewById(R.id.tv_Bottom_time);
	    mTv_BSub_distance= (TextView) v.findViewById(R.id.tv_Bottom_distance);
		btnPlusBottom = (ImageView) v.findViewById(R.id.img_plus_Bottom);
		btnPlusBottom.setOnClickListener(this);
		btnMinusBottom = (ImageView) v.findViewById(R.id.img_minus_Bottom);
		btnMinusBottom.setOnClickListener(this);
		expertModeView = v.findViewById(R.id.expert_mode);
		expert_fl = (Button) v.findViewById(R.id.expert_fl);
		expert_fl.setOnClickListener(this);
		expert_fr = (Button) v.findViewById(R.id.expert_fr);
		expert_fr.setOnClickListener(this);
		expert_rl = (Button) v.findViewById(R.id.expert_rl);
		expert_rl.setOnClickListener(this);
		expert_rc = (Button) v.findViewById(R.id.expert_rc);
		expert_rc.setOnClickListener(this);
		expert_rr = (Button) v.findViewById(R.id.expert_rr);
		expert_rr.setOnClickListener(this);
		expert_balance = (Button) v.findViewById(R.id.expert_balance);
		expert_balance.setOnClickListener(this);
		surroundView = (EqSurroundView) v.findViewById(R.id.center_car);
		surroundView.setOnFadingValueChangeListener(new OnValueChangeListener() {
			boolean first=true;
			@Override
			public void onValueChanged(int xValue, int yValue, boolean fromUser) {
				// TODO Auto-generated method stub
				if (first){
					first=false;
				}else {
					SharedPreferencesUtils.setIntPref(getActivity(), Constant.ROHMSurrondX, xValue);
					SharedPreferencesUtils.setIntPref(getActivity(), Constant.ROHMSurrondY, yValue);
				}
			}
			
			@Override
			public void onHornDelayChanged(int fl, int fr, int rl, int rr,
					boolean fromUser) {
				if (fromUser) {
					mLeftTop = fl;
					mRightTop = fr;
					mLeftBottom = rl;
					mRightBottom = rr;
					getChar();
				}
			}
		});
		spaceMode = (TextView) v.findViewById(R.id.space_mode);
		spaceMode.setOnClickListener(this);
		pView = LayoutInflater.from(getActivity()).inflate(
				R.layout.popup_space_mode_layout, null, false);
		eq_mode_bg_0 = ResourceUtils.zoomImage(getActivity(),R.drawable.xia,
				(int)getResources().getDimension(R.dimen.tw_dp_w32),(int)getResources().getDimension(R.dimen.tw_dp_h30));
		eq_mode_bg_1 = ResourceUtils.zoomImage(getActivity(),R.drawable.shang,
				(int)getResources().getDimension(R.dimen.tw_dp_w32),(int)getResources().getDimension(R.dimen.tw_dp_h30));
		spaceMode.setCompoundDrawables(null,null,eq_mode_bg_0,null);
		mode_group = (RadioGroup) pView.findViewById(R.id.mode_group);
//		initSurroundMode(v);
	}

	private void initSurroundMode(View v) {
		RadioGroup rg = (RadioGroup) v.findViewById(R.id.mode_group);
		((RadioButton)rg.getChildAt(getPresenter().getSpaceMode())).setChecked(true);
		// 再设置监听
		rg.setOnCheckedChangeListener(new OnCheckedChangeListener() {
			@Override
			public void onCheckedChanged(RadioGroup group, int id) {
				int mModePosi = 0;
				switch (id) {
				case R.id.mode0:
					mModePosi = 0;
					break;
				case R.id.mode1:
					mModePosi = 1;
					break;
				case R.id.mode2:
					mModePosi = 2;
					break;
				case R.id.mode3:
					mModePosi = 3;
					break;
				case R.id.mode4:
					mModePosi = 4;
					break;
				case R.id.mode5:
					mModePosi = 5;
					break;
				default:
					break;
				}
				getPresenter().setSpaceMode(mModePosi);
			}
		});
	}

	@Override
	public SurroundSoundPresenter createPresenter() {
		// TODO Auto-generated method stub
		return new SurroundSoundPresenter(getActivity());
	}

	@Override
	public SurroundSoundView createView() {
		// TODO Auto-generated method stub
		return this;
	}

	private int mLeftTop;
	private int mRightTop;
	private int mLeftBottom;
	private int mRightBottom;
	private int mBSub;
	private EqSurroundView surroundView;
	@Override
	public void onClick(View view) {
		switch (view.getId()) {
		case R.id.space_mode: {
			if (pView.getParent() == null) {
				if (spaceMode!=null) {
					spaceMode.setCompoundDrawables(null,null,eq_mode_bg_1,null);
				}
				popQValue(view);
			} 
		}
			break;
    	case R.id.img_plus_Bottom:
				if (mBSub < 40) {
					mBSub++;
				}else {
					mBSub = 40;
				}
    		getChar();
    		break;
    	case R.id.img_minus_Bottom:
			if (mBSub > 0) {
				mBSub--;
			}else {
				mBSub = 0;
			}
    		getChar();
    		break;
		case R.id.expert_fl:
		case R.id.expert_fr:
		case R.id.expert_rl:
		case R.id.expert_rc:
		case R.id.expert_rr:
		case R.id.expert_balance:
			Message message = new Message();
			message.what = 10088;
			message.obj = view.getId();
			if (System.currentTimeMillis() - timelong > 500){
				mHandler.removeMessages(message.what);
				mHandler.sendMessage(message);
			}else {
				mHandler.removeMessages(message.what);
				mHandler.sendMessageDelayed(message,500);
			}
			timelong = System.currentTimeMillis();
		default:
			break;
		}
	}

	private long timelong = 0;
	private Handler mHandler = new Handler(){
		@Override
		public void handleMessage(Message msg) {
			super.handleMessage(msg);
			switch (msg.what){
				case 10088:
					doClick((int)msg.obj);
					break;
			}
		}
	};
	private void doClick(int id){
		switch (id){
			case R.id.expert_fl: {
				//判断左右肽 1是右肽，默认0
				if(Settings.System.getInt(getActivity().getContentResolver(), "LEFT_RIGHT_SEAT", 0)==1){
					mLeftTop = 1;
					mRightTop = 4;
					mLeftBottom = 0;
					mRightBottom = 3;
					surroundView.setValues(3*surroundView.getZoneMax()/4, surroundView.getZoneMax()/4, true);
				}else{
					mLeftTop = 4;
					mRightTop = 1;
					mLeftBottom = 3;
					mRightBottom = 0;
					surroundView.setValues(surroundView.getZoneMax()/4, surroundView.getZoneMax()/4, true);
				}
				mBSub = 0;
				getChar();
			}
			break;
			case R.id.expert_fr: {
				//判断左右肽 1是右肽，默认0
				if(Settings.System.getInt(getActivity().getContentResolver(), "LEFT_RIGHT_SEAT", 0)==1){
					mLeftTop = 4;
					mRightTop = 1;
					mLeftBottom = 3;
					mRightBottom = 0;
					surroundView.setValues(surroundView.getZoneMax()/4, surroundView.getZoneMax()/4, true);
				}else{
					mLeftTop = 1;
					mRightTop = 4;
					mLeftBottom = 0;
					mRightBottom = 3;
					surroundView.setValues(3*surroundView.getZoneMax()/4, surroundView.getZoneMax()/4, true);
				}
				mBSub = 0;
				getChar();
			}
			break;
			case R.id.expert_rl: {
				mLeftTop = 2;
				mRightTop = 0;
				mLeftBottom = 9;
				mRightBottom = 3;
				mBSub = 0;
				surroundView.setValues(surroundView.getZoneMax()/4, 3*surroundView.getZoneMax()/4, true);
				getChar();
			}
			break;
			case R.id.expert_rc: {
				mLeftTop = 0;
				mRightTop = 0;
				mLeftBottom = 4;
				mRightBottom = 4;
				mBSub = 0;
				surroundView.setValues(surroundView.getZoneMax()/2, 3*surroundView.getZoneMax()/4, true);
				getChar();
			}
			break;
			case R.id.expert_rr: {
				mLeftTop = 0;
				mRightTop = 2;
				mLeftBottom = 3;
				mRightBottom = 9;
				mBSub = 0;
				surroundView.setValues( 3*surroundView.getZoneMax()/4,  3*surroundView.getZoneMax()/4, true);
				getChar();
			}
			break;
			case R.id.expert_balance: {
				mLeftTop = 0;
				mRightTop = 0;
				mLeftBottom = 0;
				mRightBottom = 0;
				mBSub = 0;
				surroundView.setValues(surroundView.getZoneMax()/2, surroundView.getZoneMax()/2, true);
				getChar();
			}
			break;
		}
	}

	@Override
	public void onSurroundSpaceValue(int fl, int fr, int rl, int rr, int sub) {
		// TODO 显示五个转盘
		if (isFirst) {
			isFirst = false;
			mLeftTop = fl;
			mRightTop = fr;
			mLeftBottom = rl;
			mRightBottom = rr;
			mBSub = sub;
			getChar();
		}
		
	}

	@Override
	public void onSurroundSpaceMode(int mode) {
		if (mode < mSpaceModes.length) {
			if (spaceMode!=null) {
				spaceMode.setText(mSpaceModes[mode]);
			}
		}
	}
	
	private void getChar(){
		setMsDistance(mTv_LT_time, mTv_LT_distance, mLeftTop);
		setMsDistance(mTv_RT_time, mTv_RT_distance, mRightTop);
		setMsDistance(mTv_LB_time, mTv_LB_distance, mLeftBottom);
		setMsDistance(mTv_RB_time, mTv_RB_distance, mRightBottom);
		setMsDistance(mTv_BSub_time, mTv_BSub_distance, mBSub);
		getPresenter().SetSurroundSpaceFL(mLeftTop);
		getPresenter().SetSurroundSpaceFR(mRightTop);
		getPresenter().SetSurroundSpaceRL(mLeftBottom);
		getPresenter().SetSurroundSpaceRR(mRightBottom);
		getPresenter().SetSurroundSpaceSub(mBSub);
		
	}

	private void setMsDistance(TextView v,TextView v1, int a){
		int s = a * 17;
		v.setText((float)(a * 10 / 20.0)+ " MS");
		v1.setText((String.valueOf(s))+ " CM");
	}
	
	private void popQValue(View view) {
		if (popEQMode == null) {
			popEQMode = new PopupWindow(pView, LayoutParams.WRAP_CONTENT,
					LayoutParams.WRAP_CONTENT);
		}
		// 要让该PopupWindow点击四周消失，首先设置背景透明
		if (themeSwitchInfo!=null){
			popEQMode.setBackgroundDrawable(themeSwitchInfo.getSurroundSoundFragmentPlugin().getSurround_space_mode_pop_bg());
		}else{
			popEQMode.setBackgroundDrawable(getResources().getDrawable(R.drawable.drop_bg));
		}
		// 设置其四周可点击
		popEQMode.setOutsideTouchable(true);
		// 3.监听
		// 首先要找到被监听的控件，
		// 注意：监听的控件要从pView里面找
		popEQMode.setOnDismissListener(new OnDismissListener() {
			
			@Override
			public void onDismiss() {
				// TODO Auto-generated method stub
				spaceMode.setCompoundDrawables(null,null,eq_mode_bg_0,null);
			}
		});
		if(mode_group != null) {
			((RadioButton) mode_group.getChildAt(getPresenter().getSpaceMode())).setChecked(true);
			// 再设置监听
			mode_group.setOnCheckedChangeListener(new OnCheckedChangeListener() {
				@Override
				public void onCheckedChanged(RadioGroup group, int id) {
					int mModePosi = 0;
					switch (id) {
						case R.id.mode0:
							mModePosi = 0;
							break;
						case R.id.mode1:
							mModePosi = 1;
							break;
						case R.id.mode2:
							mModePosi = 2;
							break;
						case R.id.mode3:
							mModePosi = 3;
							break;
						case R.id.mode4:
							mModePosi = 4;
							break;
						case R.id.mode5:
							mModePosi = 5;
							break;
						default:
							break;
					}
					getPresenter().setSpaceMode(mModePosi);
					popEQMode.dismiss();
					spaceMode.setCompoundDrawables(null, null, eq_mode_bg_0, null);
				}
			});
		}
		// 4.显示
		popEQMode.setHeight(popEQMode.getBackground().getIntrinsicHeight());
		popEQMode.setWidth(popEQMode.getBackground().getIntrinsicWidth());
		if (themeSwitchInfo!=null){
			popEQMode.showAsDropDown(view, themeSwitchInfo.getSurroundSoundFragmentPlugin().getSurround_space_mode_pop_xoff(), themeSwitchInfo.getSurroundSoundFragmentPlugin().getSurround_space_mode_pop_yoff());// 显示在view的下方，有两个相应的参数为偏移量
		}else {
			popEQMode.showAsDropDown(view, 0, 0);// 显示在view的下方，有两个相应的参数为偏移量
		}
	}

	@Override
	public void switchTheme(ThemeSwitchInfo info) {
		super.switchTheme(info);
		setSurroundSoundResouce(info);
	}


	@Override
	public void onPause() {
		super.onPause();
	}

	private void setSurroundSoundResouce(ThemeSwitchInfo info) {
		RohmSurroundSoundFragmentPlugin plugin = info.getSurroundSoundFragmentPlugin();
		Context pluginContext = info.getPlugin().getPluginContext();
		if (expertModeView!=null){
			expertModeView.setBackground(plugin.getSurround_area_mode_bg());
		}

		if (expert_fl!=null){
			expert_fl.setBackground(ThemeHelper.getDrawable(pluginContext,plugin.getSurround_area_item_mode_bg()));
			ResourceUtils.setTextColor(pluginContext,info.getEqPlugin().getText_color_select(),expert_fl);
		}
		if (expert_fr!=null){
			expert_fr.setBackground(ThemeHelper.getDrawable(pluginContext,plugin.getSurround_area_item_mode_bg()));
			ResourceUtils.setTextColor(pluginContext,info.getEqPlugin().getText_color_select(),expert_fr);
		}
		if (expert_rl!=null){
			expert_rl.setBackground(ThemeHelper.getDrawable(pluginContext,plugin.getSurround_area_item_mode_bg()));
			ResourceUtils.setTextColor(pluginContext,info.getEqPlugin().getText_color_select(),expert_rl);
		}
		if (expert_rc!=null){
			expert_rc.setBackground(ThemeHelper.getDrawable(pluginContext,plugin.getSurround_area_item_mode_bg()));
			ResourceUtils.setTextColor(pluginContext,info.getEqPlugin().getText_color_select(),expert_rc);
		}
		if (expert_rr!=null){
			expert_rr.setBackground(ThemeHelper.getDrawable(pluginContext,plugin.getSurround_area_item_mode_bg()));
			ResourceUtils.setTextColor(pluginContext,info.getEqPlugin().getText_color_select(),expert_rr);
		}
		if (expert_balance!=null){
			expert_balance.setBackground(ThemeHelper.getDrawable(pluginContext,plugin.getSurround_area_item_mode_bg()));
			ResourceUtils.setTextColor(pluginContext,info.getEqPlugin().getText_color_select(),expert_balance);
		}

		if (surroundView!=null){
			surroundView.setBackground(plugin.getSurround_car_bg());
			surroundView.setSpeakerDrawable(plugin.getSurround_car_speakerDrawable());
			surroundView.setLabaDrawable(plugin.getSurround_laba_fl(), plugin.getSurround_laba_fr(), plugin.getSurround_laba_rl(), plugin.getSurround_laba_buttom(), plugin.getSurround_laba_rr());
		}

		int text_color = info.getEqPlugin().getText_color();
		if (mTv_LT_time!=null){
			((LinearLayout)mTv_LT_time.getParent().getParent()).setBackground(plugin.getSurround_plus_minu_bg_2());
			((LinearLayout)mTv_RT_time.getParent().getParent()).setBackground(plugin.getSurround_plus_minu_bg_2());
			((LinearLayout)mTv_LB_time.getParent().getParent()).setBackground(plugin.getSurround_plus_minu_bg_2());
			((LinearLayout)mTv_RB_time.getParent().getParent()).setBackground(plugin.getSurround_plus_minu_bg_2());
			((LinearLayout)mTv_BSub_time.getParent().getParent()).setBackground(plugin.getSurround_plus_minu_bg());
			if (text_color!=0){
				mTv_LT_time.setTextColor(text_color);
				mTv_LT_distance.setTextColor(text_color);
				mTv_LB_time.setTextColor(text_color);
				mTv_LB_distance.setTextColor(text_color);
				mTv_RT_time.setTextColor(text_color);
				mTv_RT_distance.setTextColor(text_color);
				mTv_RB_time.setTextColor(text_color);
				mTv_RB_distance.setTextColor(text_color);
				mTv_BSub_time.setTextColor(text_color);
				mTv_BSub_distance.setTextColor(text_color);

			}
		}

		if (btnPlusBottom!=null){
			btnPlusBottom.setImageDrawable(plugin.getSurround_laba_buttom_plus());
		}

		if (btnMinusBottom!=null){
			btnMinusBottom.setImageDrawable(plugin.getSurround_laba_buttom_minu());
		}

		if (spaceMode!=null){
			Drawable surround_space_mode_bg = plugin.getSurround_space_mode_bg();
			spaceMode.setBackground(surround_space_mode_bg);
			spaceMode.setCompoundDrawables(null, null, ResourceUtils.CompoundDrawable(plugin.getSurround_space_mode_shang_xia_bg()),null);
			ResourceUtils.setTextColor(pluginContext,info.getEqPlugin().getText_color_select(),spaceMode);
			ViewGroup.LayoutParams layoutParams = spaceMode.getLayoutParams();
			if (surround_space_mode_bg!=null){
				layoutParams.width= surround_space_mode_bg.getIntrinsicWidth();
			}
			spaceMode.setLayoutParams(layoutParams);
		}

		if (popEQMode!=null){
			popEQMode.setBackgroundDrawable(plugin.getSurround_space_mode_pop_bg());
		}

		if (mode_group!=null){
			for (int i = 0; i <mode_group.getChildCount() ; i++) {
				RadioButton view = (RadioButton) mode_group.getChildAt(i);
				view.setBackground(ThemeHelper.getDrawable(pluginContext,plugin.getSurround_space_mode_pop_item_bg()));
				ResourceUtils.setTextColor(pluginContext,info.getEqPlugin().getText_color_select(),view);
			}
		}
	}
}
