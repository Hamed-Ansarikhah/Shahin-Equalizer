package com.hooshafzar.shahineq.fragment.Rohm;

import java.util.ArrayList;
import java.util.List;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import android.widget.PopupWindow;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RadioGroup.OnCheckedChangeListener;
import android.widget.TextView;
import android.widget.VerticalSeekBar;

import androidx.annotation.RequiresApi;

import com.hooshafzar.shahineq.R;
import com.hooshafzar.shahineq.Utils.Constant;
import com.hooshafzar.shahineq.Utils.ResourceUtils;
import com.hooshafzar.shahineq.plugin.RohmEQFragmentPlugin;
import com.hooshafzar.shahineq.presenter.Rohm.EQPresenter;
import com.hooshafzar.shahineq.theme.ThemeHelper;
import com.hooshafzar.shahineq.theme.ThemeSwitchInfo;
import com.hooshafzar.shahineq.view.EQView;
import com.hooshafzar.shahineq.widget.EqScaleView;
import com.hooshafzar.shahineq.widget.EqScaleView.OnValueChangeListener;
import com.hooshafzar.shahineq.widget.LineGraphicView;
import com.hooshafzar.shahineq.widget.Workspace;


/**
 * 均衡器、EQ
 * @author HYH
 *
 */
@SuppressLint("InflateParams") 
public class RohmEQFragment extends BaseFragment<EQView, EQPresenter> implements
		EQView, OnClickListener {
	private int[] mEQMode = new int[] { R.string.user, R.string.normal,
			R.string.jazz, R.string.pop, R.string.classical, R.string.rock,
			R.string.soft, R.string.vocal,R.string.heavy_metal };
	private View pView;
	private PopupWindow popEQMode;
	private List<EqScaleView> mScaleViews_eq = new ArrayList<EqScaleView>();// 16断eq数据
	private View v;
	private TextView eqDefaut;
	private LineGraphicView lineGraphicView;
	private int screenWidth;
	private RadioGroup rgModeGroup;
	private boolean isFirst2;
	private Context pluginContext;
	private ThemeSwitchInfo themeSwitchInfo;
	private View mEQModeView;
	private ImageView[] mPages;

	@Override
	public EQPresenter createPresenter() {
		// TODO Auto-generated method stub
		return new EQPresenter(getActivity());
	}

	@Override
	public EQView createView() {
		// TODO Auto-generated method stub
		return this;
	}

	@Override
	public void onCreate(Bundle savedInstanceState) {
		// TODO Auto-generated method stub
		super.onCreate(savedInstanceState);
	}

	@Override
	public View onCreateView(LayoutInflater inflater, ViewGroup container,
			Bundle savedInstanceState) {
		screenWidth = getActivity().getResources().getDisplayMetrics().widthPixels;
		v = inflater.inflate(R.layout.fragment_eq_rohm, null,false);
//		initView(v);
		return v;
	}
	@Override
	public void onViewCreated(final View v, Bundle savedInstanceState) {
		// TODO Auto-generated method stub
		super.onViewCreated(v, savedInstanceState);
		//延时加载
		new Handler().postDelayed(new Runnable() {
			
			@SuppressLint("NewApi")
			@Override
			public void run() {
				View view2 = LayoutInflater.from(getActivity()).inflate(R.layout.eq_rohm_16, null, false);
				((LinearLayout)getView()).addView(view2);
				initView(v);
				getPresenter().onResume();
				if (themeSwitchInfo!=null){
					setEQResouce(themeSwitchInfo);
				}
			}
		}, 10);
	}
	@Override
	public void onResume() {
		// TODO Auto-generated method stub
		super.onResume();
	}
	@Override
	public void onPause() {
		// TODO Auto-generated method stub
		super.onPause();
	}
	private Workspace mWorkspace;
	private void initView(View v) {
		pView = LayoutInflater.from(getActivity()).inflate(
				R.layout.eq_mode_layout_rohm, null, false);
//		eqModeValue = (TextView) v.findViewById(R.id.eq_mode);
//		eqModeValue.setOnClickListener(this);
		eqDefaut = (TextView) v.findViewById(R.id.eq_defaut);
		eqDefaut.setOnClickListener(this);
		LinearLayout eq16Layout1 = (LinearLayout) v.findViewById(R.id.eq_16_group);
		LinearLayout eq16Layout2 = (LinearLayout) v.findViewById(R.id.eq_16_group1);
		LinearLayout eq16Layout3 = (LinearLayout) v.findViewById(R.id.eq_16_group2);
		setChilden(eq16Layout1, 0);
		setChilden(eq16Layout2, 0);
		setChilden(eq16Layout3, 0);
		for (int i = 0; i < mScaleViews_eq.size(); i++) {
			EqScaleView eqScaleView = mScaleViews_eq.get(i);
			eqScaleView.setTitle(Constant.eqTitles_48[i],Constant.eqTitles_48_hz[i]);
		}

		mWorkspace = (Workspace)v.findViewById(R.id.workspace);
		ImageView point0 = (ImageView) v.findViewById(R.id.page0);
		ImageView point1 = (ImageView) v.findViewById(R.id.page1);
		ImageView point2 = (ImageView) v.findViewById(R.id.page2);
		mPages = new ImageView[]{point0,point1,point2};
        mWorkspace.setScreenSwitchListener(new Workspace.ScreenSwitchListener() {
			@Override
			public void onScreenSwitch(View newScreen, int newScreenIndex) {
				if(mPages != null) {
					int count = mWorkspace.getChildCount();
					for(int i = 0; i < count; i++) {
						Drawable drawable = mPages[i].getDrawable();
						if (drawable!=null){
							drawable.setLevel((i == newScreenIndex) ? 1 : 0);
						}
					}
				}

			}
		});
		lineGraphicView = (LineGraphicView) v.findViewById(R.id.eq_line);
		int defValue = (int) getResources().getDimension(R.dimen.tw_dp_h20);
		lineGraphicView.initDate(50, (int)getResources().getDimension(R.dimen.tw_dp_w1070),Color.YELLOW, defValue);
		initEQMode(v);
		setQClickable(getPresenter().getEqMode() == 0 ? true : false);
	}

/**
	 * 非弹框时  弹框显示mode为popQValue()
	 * @param v
	 */
	private void initEQMode(View v) {
		mEQModeView =v.findViewById(R.id.eq_mode_layout);
		rgModeGroup = (RadioGroup) v.findViewById(R.id.mode_group);
		if (rgModeGroup.getBackground()!=null){
			ViewGroup.LayoutParams layoutParams = mEQModeView.getLayoutParams();
			layoutParams.width= rgModeGroup.getBackground().getIntrinsicWidth();
			mEQModeView.setLayoutParams(layoutParams);
		}
		if (rgModeGroup !=null) {
			int eqMode = getPresenter().getEqMode();
			if (eqMode>=0&&eqMode< rgModeGroup.getChildCount()) {
				((RadioButton) rgModeGroup.getChildAt(eqMode)).setChecked(true);
			}
			// 再设置监听
			rgModeGroup.setOnCheckedChangeListener(new OnCheckedChangeListener() {
				
				@Override
				public void onCheckedChanged(RadioGroup group, int id) {
					int mModePosi = 0;
					switch (id) {
					case R.id.mode0:
						mModePosi = 1;
						break;
					case R.id.mode1:
						mModePosi = 6;
						break;
					case R.id.mode2:
						mModePosi = 7;
						break;
					case R.id.mode3:
						mModePosi = 8;
						break;
					case R.id.mode4:
						mModePosi = 9;
						break;
					case R.id.mode5:
						mModePosi = 0x0a;
						break;
					case R.id.mode6:
						mModePosi = 0x0b;
						break;
					case R.id.mode7:
						mModePosi = 0x0c;
						break;
					case R.id.mode8:
						mModePosi = 0x0d;
						break;
					default:
						break;
					}
					Message message = new Message();
					message.what = 10086;
					message.obj = mModePosi;
					if (System.currentTimeMillis() - timelong > 500){
						mHandler.removeMessages(message.what);
						mHandler.sendMessage(message);
					}else {
						mHandler.removeMessages(message.what);
						mHandler.sendMessageDelayed(message,500);
					}
					timelong = System.currentTimeMillis();
				}
			});
		}
	}

	long timelong = 0;
	/**
	 * 初始化16根进度条
	 * 
	 * @param vg
	 * @param mode
	 */
	private void setChilden(ViewGroup vg, int mode) {
		for (int j = 0, c = vg.getChildCount(); j < c; j++) {
			final View child = vg.getChildAt(j);
			if (child instanceof EqScaleView) {
				mScaleViews_eq.add((EqScaleView) child);
				((EqScaleView) child)
						.setValueChangeListener(new OnValueChangeListener() {
							@Override
							public void onValueChanged(EqScaleView scaleView,int frequencyType, int value, int index,
									int mQPosi, int freq_HZ, boolean fromUser) {
								if (fromUser) {
									getPresenter().setEqChange(frequencyType,value+2,index, mQPosi, freq_HZ);
								}
							}
						});
				
//				(((EqScaleView) child).getSeekBar())
//						.setOnTouchListener(new OnTouchListener() {
//							@Override
//							public boolean onTouch(View v, MotionEvent arg1) {
//								((EqScaleView)child).fromUser = true;
//								switch (arg1.getAction()) {
//									case MotionEvent.ACTION_UP:
////										((EqScaleView)child).fromUser = false;
//										break;
//									default:
//										break;
//								}
//								if (getPresenter().getEqMode() != 0) {
//									return true;
//								}
//								v.getParent().requestDisallowInterceptTouchEvent(true);
//								return false;
//							}
//						});
			}
		}
	}

	 /**
     * 读取对应数据转换曲线高度
     *
     * @param value
     */
    public int addLine(int value) {
        int d = 0;
	    d=value*lineGraphicView.getHeight()/24;
        return d;
    }
    
	@Override
	public void onClick(View view) {
		switch (view.getId()) {
//		case R.id.eq_mode:
//			if (pView.getParent() == null) {
//				eqModeValue.getCompoundDrawables()[2].setLevel(1);
//				popQValue(view);
//			} else {
//				if (popEQMode != null) {
//					popEQMode.dismiss();
//					eqModeValue.getCompoundDrawables()[2].setLevel(0);
//				}
//			}
//			break;
		case R.id.eq_defaut:
			getPresenter().setEQDefaut();
			getPresenter().setEQMode(1);
			break;
		default:
			break;
		}
	}

	private void popQValue(View view) {
		popEQMode = new PopupWindow(pView, LayoutParams.WRAP_CONTENT,
				LayoutParams.WRAP_CONTENT);
		// 要让该PopupWindow点击四周消失，首先设置背景透明
		popEQMode.setBackgroundDrawable(new ColorDrawable(Color.BLACK));
		// 设置其四周可点击
		popEQMode.setOutsideTouchable(true);
		RadioGroup rg = (RadioGroup) pView.findViewById(R.id.mode_group);
		int eqMode = getPresenter().getEqMode();
		if (eqMode>=0&&eqMode<rg.getChildCount()) {
			((RadioButton)rg.getChildAt(eqMode)).setChecked(true);
		}
		// 再设置监听
		rg.setOnCheckedChangeListener(new OnCheckedChangeListener() {

			@Override
			public void onCheckedChanged(RadioGroup group, int id) {
				int mModePosi = 0;
				switch (id) {
				case R.id.mode0:
					mModePosi = 1;
					break;
				case R.id.mode1:
					mModePosi = 6;
					break;
				case R.id.mode2:
					mModePosi = 7;
					break;
				case R.id.mode3:
					mModePosi = 8;
					break;
				case R.id.mode4:
					mModePosi = 9;
					break;
				case R.id.mode5:
					mModePosi = 0x0a;
					break;
				case R.id.mode6:
					mModePosi = 0x0b;
					break;
				case R.id.mode7:
					mModePosi = 0x0c;
					break;
				case R.id.mode8:
					mModePosi = 0x0d;
					break;
				default:
					break;
				}
				getPresenter().setEQMode(mModePosi);
				popEQMode.dismiss();
//				eqModeValue.getCompoundDrawables()[2].setLevel(0);
			}
		});
		// 4.显示
		popEQMode.showAsDropDown(view, -50, -10);// 显示在view的下方，有两个相应的参数为偏移量
		// 显示在屏幕中间：后面两个参数为偏移量
		// pop.showAtLocation(view, Gravity.CENTER, 0, 50);
	}

	private void setQClickable(boolean clickable) {
		for (int i = 0; i < mScaleViews_eq.size(); i++) {
			mScaleViews_eq.get(i).getQView().setClickable(clickable);
		}
	}

	@Override
	public void onEqMode(int mode) {
		// TODO Auto-generated method stub
		if (mode >= 6) {
			mode -= 5;
		} else {
			mode -= 1;
			mode = mode < 6 ? 0 : mode;
		}
//			eqModeValue.setText(mEQMode[mode]);
		if (rgModeGroup!=null){
			if (mode>=0&&mode<rgModeGroup.getChildCount()){
				((RadioButton)rgModeGroup.getChildAt(mode)).setChecked(true);
			}
		}
		setQClickable(mode == 0 ? true : false);
	}

	@Override
	public void onEqValueChange(byte[] obj) {

	}

	@Override
	public void onEqValueChange(int[] obj) {

	}

	private Handler mHandler = new Handler(){
		@Override
		public void handleMessage(Message msg) {
			super.handleMessage(msg);
			switch (msg.what){
				case 10086:
					getPresenter().setEQMode((int)msg.obj);
					break;
			}
		}
	};

	@Override
	public void onEqValueChange(int[] obj,int[] qValues) {
		for (int i=0;i<obj.length;i++){
			EqScaleView eqScaleView = mScaleViews_eq.get(i);
			eqScaleView.setValue(obj[i]-2, qValues[i],false);
			if (lineGraphicView != null) {
				lineGraphicView.getDate().set(i+1, addLine(obj[i]-2));
			}
		}
		if (lineGraphicView!=null) {
			lineGraphicView.setItemChange(lineGraphicView.getDate());
		}

	}

	@RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
	@Override
	public void switchTheme(ThemeSwitchInfo info) {
		super.switchTheme(info);
		themeSwitchInfo =info;
		setEQResouce(info);
	}

	@RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
	private void setEQResouce(ThemeSwitchInfo info) {
		pluginContext = info.getPlugin().getPluginContext();
		RohmEQFragmentPlugin plugin = info.getRohmEQFragmentPlugin();
		if (mEQModeView!=null){
			mEQModeView.setBackground(plugin.getEq_mode_bg());
			if (plugin.getEq_mode_bg()!=null){
				ViewGroup.LayoutParams layoutParams = mEQModeView.getLayoutParams();
				layoutParams.width= plugin.getEq_mode_bg().getIntrinsicWidth();
				mEQModeView.setLayoutParams(layoutParams);
			}
		}

		if (rgModeGroup!=null){
			for (int i = 0; i < rgModeGroup.getChildCount(); i++) {
				RadioButton view = (RadioButton) rgModeGroup.getChildAt(i);
				view.setBackground(ThemeHelper.getDrawable(pluginContext,"btn_mode_item_bg"));
				ColorStateList text_color = ThemeHelper.getColorStateList(pluginContext,info.getEqPlugin().getText_color_select());
				if (text_color!=null){
					view.setTextColor(text_color);
				}
			}
		}
		if (eqDefaut!=null){
			eqDefaut.setCompoundDrawables(ResourceUtils.CompoundDrawable(plugin.getEq_default_bg()),null,null,null);
			eqDefaut.setBackground(plugin.getEq_mode_item_bg());
			ColorStateList text_color = ThemeHelper.getColorStateList(pluginContext,info.getEqPlugin().getText_color_select());
			if (text_color!=null){
				eqDefaut.setTextColor(text_color);
			}
		}
		if (lineGraphicView!=null){
			lineGraphicView.setBackground(plugin.getEq_curve_bg());
			lineGraphicView.setVisibility(plugin.getEq_curve_visibly()==1? View.VISIBLE:View.INVISIBLE);
		}

		for (int i = 0; i < mScaleViews_eq.size(); i++) {
			EqScaleView eqScaleView = mScaleViews_eq.get(i);
			VerticalSeekBar seekBar = eqScaleView.getSeekBar();
			Drawable thumbDrawable = ThemeHelper.getDrawable(pluginContext,"seek");
			seekBar.setThumb(thumbDrawable);
			seekBar.setThumbOffset(plugin.getEq_seekbar_thumbOffset());

			Drawable drawable = ThemeHelper.getDrawable(pluginContext,"seek");
			seekBar.setProgressDrawableTiled(drawable);
			seekBar.setBackground(plugin.getEq_seekbar_0());

			int text_color = info.getEqPlugin().getText_color();
			if (text_color!=0){
				eqScaleView.getQView().setTextColor(text_color);
				eqScaleView.getFCView().setTextColor(text_color);
			}
			eqScaleView.getQView().setBackground(plugin.getEq_fc_q_bg());
			eqScaleView.getFCView().setBackground(plugin.getEq_fc_q_bg());

			eqScaleView.setThemeSwitchInfo(info);

		}

		if (mWorkspace!=null){
			mWorkspace.setBackground(plugin.getEq_lines_bg());
		}

		if (mPages!=null){
			for (int i = 0; i < mPages.length; i++) {
				mPages[i].setImageDrawable(ThemeHelper.getDrawable(pluginContext,plugin.getEq_level_page()));
			}
			Drawable drawable = mPages[0].getDrawable();
			if (drawable!=null){
				drawable.setLevel(1);
			}
		}
	}


}
