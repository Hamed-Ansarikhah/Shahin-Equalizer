package com.hooshafzar.shahineq.fragment.Rohm;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import com.hooshafzar.shahineq.R;
import com.hooshafzar.shahineq.Utils.ResourceUtils;
import com.hooshafzar.shahineq.Utils.TWEQ;
import com.hooshafzar.shahineq.plugin.RohmZoneFragementPlugin;
import com.hooshafzar.shahineq.presenter.Rohm.ZonePresenter;
import com.hooshafzar.shahineq.theme.ThemeHelper;
import com.hooshafzar.shahineq.theme.ThemeSwitchInfo;
import com.hooshafzar.shahineq.view.ZoneSoundView;
import com.hooshafzar.shahineq.widget.DounbleThumbSeekbar;
import com.hooshafzar.shahineq.widget.DounbleThumbSeekbar.OnSeekBarChangeListener;
import com.hooshafzar.shahineq.widget.EqScaleView;
import com.hooshafzar.shahineq.widget.EqScaleView.OnValueChangeListener;
import com.hooshafzar.shahineq.widget.ZoneView;

/**
 * 声场设置
 * @author HYH
 *
 */
public class RohmZoneFragment extends BaseFragment<ZoneSoundView, ZonePresenter>
		implements ZoneSoundView, OnClickListener {

	protected static final String TAG = "RohmZoneFragment";

	private ZoneView zoneView;
	private int mRRZoneX, mRRZoneY;
	private EqScaleView spdif;
	private EqScaleView center;
	private EqScaleView subGain;
	private DounbleThumbSeekbar subFreq;
	private boolean isFirst=true;
	private View zone_l;
	private View zone_r;
	private View zone_u;
	private View zone_d;
	private Button balance;
	private Button zone_defaut;
	private TextView subFreqTitle;
	private ImageView zone_seekbar_lines;

	@Override
	public void onCreate(Bundle savedInstanceState) {
		// TODO Auto-generated method stub
		super.onCreate(savedInstanceState);
	}

	@Override
	public View onCreateView(LayoutInflater inflater, ViewGroup container,
			Bundle savedInstanceState) {
		View v = inflater.inflate(R.layout.fragment_zone_rohm, null);
		initView(v);
		return v;
	}

	@Override
	public void onViewCreated(View v, Bundle savedInstanceState) {
		super.onViewCreated(v, savedInstanceState);
		if (themeSwitchInfo!=null){
			setZoneResource(themeSwitchInfo);
		}
	}

	@Override
	public void onResume() {
		// TODO Auto-generated method stub
		super.onResume();
		getPresenter().onResume();
        ResourceUtils.setLeftRightRudderBackground(getActivity(),zoneView,R.drawable.zone_bg,R.drawable.zone_bg_right);
	}

	private void initView(View v) {
		zone_seekbar_lines = (ImageView) v.findViewById(R.id.zone_seekbar_lines);
		spdif = (EqScaleView) v.findViewById(R.id.spdif);
		spdif.setValueChangeListener(valueChangeListener);
		center = (EqScaleView) v.findViewById(R.id.center);
		center.setValueChangeListener(valueChangeListener);
		subGain = (EqScaleView) v.findViewById(R.id.sub_gain);
		subGain.setValueChangeListener(valueChangeListener);
		subFreq = (DounbleThumbSeekbar) v.findViewById(R.id.sub_freq);
		subFreqTitle = (TextView) v.findViewById(R.id.sub_freq_title);
		subFreq.setOnSeekBarChangeListener(new OnSeekBarChangeListener() {
			
			@Override
			public void onProgressChanged(DounbleThumbSeekbar seekBar,
					double progressLow, double progressHigh,boolean fromUser) {
				if (fromUser) {
					getPresenter().setSubFreq((int) (11-progressLow),(int) (11-progressHigh));
				}
			}
		});
		zone_l = v.findViewById(R.id.zone_l);
		zone_l.setOnClickListener(this);
		zone_r = v.findViewById(R.id.zone_r);
		zone_r.setOnClickListener(this);
		zone_u = v.findViewById(R.id.zone_u);
		zone_u.setOnClickListener(this);
		zone_d = v.findViewById(R.id.zone_d);
		zone_d.setOnClickListener(this);
		balance = (Button) v.findViewById(R.id.balance);
		balance.setOnClickListener(this);
		zone_defaut = (Button) v.findViewById(R.id.sub_defaut);
		if (zone_defaut !=null) {
			zone_defaut.setOnClickListener(this);
		}
		zoneView = (ZoneView) v.findViewById(R.id.zone);

		zoneView.setOnZoneChangeListener(new ZoneView.OnZoneChangeListener() {
			@Override
			public void onStartTrackingTouch(ZoneView zone) { }

			@Override
			public void onStopTrackingTouch(ZoneView zone,boolean fromUser) {
				if(fromUser) {
					mRRZoneX = zone.getx();
					mRRZoneY = zone.gety();
					getPresenter().setZoneXY(mRRZoneX, mRRZoneY);
				}
			}
		});
		//后续如有客户需求根据版本号打开这个
		if(TWEQ.getSystemVersion().contains("ACX28")){
			spdif.setVisibility(View.INVISIBLE);
		} else {
			spdif.setVisibility(View.VISIBLE);
//			center.setVisibility(View.VISIBLE);
		}
		center.setVisibility(View.GONE);
		subGain.setTitle(getResources().getString(R.string.sub_gain1));

	}

	@Override
	public ZonePresenter createPresenter() {
		// TODO Auto-generated method stub
		return new ZonePresenter(getActivity());
	}

	@Override
	public ZoneSoundView createView() {
		// TODO Auto-generated method stub
		return this;
	}

	@Override
	public void onClick(View view) {
		switch (view.getId()) {
		case R.id.zone_l: {
			mRRZoneX -= 1;
			if (mRRZoneX < 0) {
				mRRZoneX = 0;
			}
			zoneView.setValues(mRRZoneX, mRRZoneY,false);
			getPresenter().setZoneXY(mRRZoneX, mRRZoneY);
		}
			break;
		case R.id.zone_r:
			mRRZoneX += 1;
			if (mRRZoneX > 18) {
				mRRZoneX = 18;
			}
			zoneView.setValues(mRRZoneX, mRRZoneY,false);
			getPresenter().setZoneXY(mRRZoneX, mRRZoneY);
			break;
		case R.id.zone_u: {
			mRRZoneY -= 1;
			if (mRRZoneY < 0) {
				mRRZoneY = 0;
			}
			zoneView.setValues(mRRZoneX, mRRZoneY,false);
			getPresenter().setZoneXY(mRRZoneX, mRRZoneY);
		}
			break;
		case R.id.zone_d: {
			mRRZoneY += 1;
			if (mRRZoneY > 18) {
				mRRZoneY = 18;
			}
			zoneView.setValues(mRRZoneX, mRRZoneY,false);
			getPresenter().setZoneXY(mRRZoneX, mRRZoneY);
		}
			break;
		case R.id.balance: {
			mRRZoneY = 9;
			mRRZoneX = 9;
			zoneView.setValues(mRRZoneX, mRRZoneY,false);
			getPresenter().setZoneXY(mRRZoneX, mRRZoneY);
		}
			break;
		case R.id.sub_defaut: {
			getPresenter().setSpidf(0);
			getPresenter().setCenter(7);
			getPresenter().setSubGain(7);
			getPresenter().setSubFreq(0x0a,0);
		}
			break;

		default:
			break;
		}
	}

	private OnValueChangeListener valueChangeListener = new OnValueChangeListener() {

		@Override
		public void onValueChanged(EqScaleView eqScaleView, int frequencyType,
				int value, int index, int mQPosi, int freq_HZ, boolean fromUser) {
			if (fromUser) {
				switch (eqScaleView.getId()) {
				case R.id.spdif:
					getPresenter().setSpidf(value);
					break;
				case R.id.center:
					getPresenter().setCenter(value);
					break;
				case R.id.sub_gain:
					getPresenter().setSubGain(value);
					break;
				default:
					break;
				}
			}
		}
	};

	@Override
	public void onZoneXY(int x, int y) {
		mRRZoneX=x;
		mRRZoneY = y;
		if(isFirst){
			isFirst=false;
			if (zoneView != null) {
				zoneView.setValues(mRRZoneX, mRRZoneY,false);
			}
		}
	}

	@Override
	public void onSpdifValueChange(int value) {
		// TODO Auto-generated method stub
		Log.d(TAG,"onSpdifValueChange: "+value);
		if (spdif != null && value <= spdif.getMax()) {
//			if (!spdif.fromUser) {
				spdif.setValue(value, 0, false);
//			}
		}
	}

	@Override
	public void onCenterValueChange(int value) {
		// TODO Auto-generated method stub
		Log.d(TAG,"onCenterValueChange: "+value);
		if (center != null && value <= center.getMax()) {
//			if (!center.fromUser) {
				center.setValue(value, 0, false);
//			}
		}
	}

	@Override
	public void onSubGainValueChange(int value) {
		// TODO Auto-generated method stub
		Log.d(TAG,"onSubGainValueChange: "+value);
		if (subGain != null && value <= subGain.getMax()) {
//			if (!subGain.fromUser) {
				subGain.setValue(value, 0, false);
//			}
		}
	}


	@Override
	public void onSubFreqValueChange(int up, int down) {
		if (subFreq!=null) {
//			if (!subFreq.fromUser){
				subFreq.setProgressLow(11-up);
				subFreq.setProgressHigh(11-down);
//			}
		}
	}

	@Override
	public void switchTheme(ThemeSwitchInfo info){
		super.switchTheme(info);
		setZoneResource(info);
	}

	@SuppressLint("NewApi")
	private void setZoneResource(ThemeSwitchInfo info) {
		RohmZoneFragementPlugin plugin = info.getRohmZoneFragmentPlugin();
		Context pluginContext = info.getPlugin().getPluginContext();
		if (balance!=null){
			balance.setBackground(plugin.getZone_balance_bg());
			ResourceUtils.setTextColor(pluginContext,info.getEqPlugin().getText_color_select(),balance);
		}

		if (zone_defaut!=null){
			zone_defaut.setBackground(plugin.getZone_default_bg());
			ResourceUtils.setTextColor(pluginContext,info.getEqPlugin().getText_color_select(),zone_defaut);
		}

		if (zone_l!=null){
			zone_l.setBackground(plugin.getZone_left_bg());
		}

		if (zone_r!=null){
			zone_r.setBackground(plugin.getZone_right_bg());
		}

		if (zone_u!=null){
			zone_u.setBackground(plugin.getZone_up_bg());
		}

		if (zone_d!=null){
			zone_d.setBackground(plugin.getZone_down_bg());
		}

		if (zoneView!=null){
			zoneView.setBackground(plugin.getZone_bg());
			zoneView.setSpeakerDrawable(plugin.getZone_speakerDrawable());
		}

		int text_color = info.getEqPlugin().getText_color();
		if (spdif!=null){
			spdif.getSeekBar().setThumb(ThemeHelper.getDrawable(pluginContext,plugin.getZone_seekbar_thumb()));
			spdif.getSeekBar().setProgressDrawableTiled(ThemeHelper.getDrawable(pluginContext,plugin.getZone_seekbar_bg()));
			spdif.getSeekBar().setThumbOffset(plugin.getZone_seekbar_thumbOffset());
			spdif.getFCView().setTextColor(text_color);
			spdif.getValueView().setTextColor(text_color);

		}

		if (center!=null){
			center.getSeekBar().setThumb(ThemeHelper.getDrawable(pluginContext,plugin.getZone_seekbar_thumb()));
			center.getSeekBar().setProgressDrawableTiled(ThemeHelper.getDrawable(pluginContext,plugin.getZone_seekbar_bg()));
			center.getSeekBar().setThumbOffset(plugin.getZone_seekbar_thumbOffset());
			center.getFCView().setTextColor(text_color);
			center.getValueView().setTextColor(text_color);
		}

		if (subGain!=null){
			subGain.getSeekBar().setThumb(ThemeHelper.getDrawable(pluginContext,plugin.getZone_seekbar_thumb()));
			subGain.getSeekBar().setProgressDrawableTiled(ThemeHelper.getDrawable(pluginContext,plugin.getZone_seekbar_bg()));
			subGain.getSeekBar().setThumbOffset(plugin.getZone_seekbar_thumbOffset());
			subGain.getFCView().setTextColor(text_color);
			subGain.getValueView().setTextColor(text_color);
		}

		if (subFreq!=null){
			subFreq.setThumb(ThemeHelper.getDrawable(pluginContext,plugin.getZone_seekbar_thumb()),ThemeHelper.getDrawable(pluginContext,plugin.getZone_seekbar_thumb()));
			subFreq.setProgressDrawable(plugin.getZone_seekbar_double_thumb_0(), plugin.getZone_seekbar_double_thumb_1());
			subFreq.setTextColor(text_color);
			subFreqTitle.setTextColor(text_color);
		}

		if (zone_seekbar_lines !=null){
			zone_seekbar_lines.setImageDrawable(plugin.getZone_line_bg());
		}
	}
}
