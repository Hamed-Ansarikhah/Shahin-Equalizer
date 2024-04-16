package com.hooshafzar.shahineq.fragment.Rohm;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.SeekBar.OnSeekBarChangeListener;
import android.widget.TextView;

import com.hooshafzar.shahineq.R;
import com.hooshafzar.shahineq.Utils.ResourceUtils;
import com.hooshafzar.shahineq.plugin.RohmBassFilterFragementPlugin;
import com.hooshafzar.shahineq.presenter.Rohm.BassFilterPresenter;
import com.hooshafzar.shahineq.theme.ThemeHelper;
import com.hooshafzar.shahineq.theme.ThemeSwitchInfo;
import com.hooshafzar.shahineq.view.BassFilterView;
/**
 * 低音过滤
 * @author HYH
 *
 */
public class BassFilterFragment extends BaseFragment<BassFilterView,BassFilterPresenter> implements BassFilterView, OnClickListener{
	private String[] tvValues=new String[]{"PASS","25Hz","31.5Hz","40Hz","50Hz","63Hz","80Hz","100Hz","125Hz","160Hz","200Hz","250Hz"};
	private TextView rearValue;
	private Button bass_defaut;
	private ImageView centerCar;
	private View front_layout;
	private View rear_layout;
	private ImageView front_mute;
	private ImageView front_voice;
	private ImageView rear_mute;
	private ImageView rear_voice;
	private TextView front_horn;
	private TextView rear_horn;
	private TextView front_hz;
	private TextView rear_hz;

	@Override
	public void onCreate(Bundle savedInstanceState) {
		// TODO Auto-generated method stub
		super.onCreate(savedInstanceState);
	}
	@Override
	public View onCreateView(LayoutInflater inflater, ViewGroup container,
			Bundle savedInstanceState) {
		View v = inflater.inflate(R.layout.fragment_bass_fielter, null);
		initView(v);
        return v;
	}

	@Override
	public void onViewCreated(View v, Bundle savedInstanceState) {
		super.onViewCreated(v, savedInstanceState);
		if (themeSwitchInfo!=null){
			setFilterResource(themeSwitchInfo);
		}
	}

	@Override
	public void onResume() {
		// TODO Auto-generated method stub
		super.onResume();
	}
	private void initView(View v) {
		bass_defaut = (Button) v.findViewById(R.id.bass_defaut);
		bass_defaut.setOnClickListener(this);
		frontValue = (TextView) v.findViewById(R.id.front_value);
		rearValue = (TextView) v.findViewById(R.id.rear_value);
		seekbarFront = (SeekBar) v.findViewById(R.id.seekbar_front);
		seekbarFront.setOnSeekBarChangeListener(seekBarChangeListener);
		seekbarRear = (SeekBar) v.findViewById(R.id.seekbar_rear);
		seekbarRear.setOnSeekBarChangeListener(seekBarChangeListener);
		centerCar = (ImageView) v.findViewById(R.id.center_car);
		front_layout = v.findViewById(R.id.front_layout);
		rear_layout = v.findViewById(R.id.rear_layout);
		front_mute =(ImageView) v.findViewById(R.id.front_mute);
		front_voice = (ImageView)v.findViewById(R.id.front_voice);
		rear_mute = (ImageView)v.findViewById(R.id.rear_mute);
		rear_voice = (ImageView)v.findViewById(R.id.rear_voice);
		front_horn = (TextView)v.findViewById(R.id.front_horn);
		rear_horn = (TextView)v.findViewById(R.id.rear_horn);
		front_hz = (TextView)v.findViewById(R.id.front_hz);
		rear_hz = (TextView)v.findViewById(R.id.rear_hz);

        ResourceUtils.setLeftRightRudderDrawable(getActivity(),centerCar,R.drawable.bg_che,R.drawable.bg_che_right);

		int sbW = getResources().getDimensionPixelSize(R.dimen.tw_dp_w31);
		int sbH = getResources().getDimensionPixelSize(R.dimen.tw_dp_w80);
		seekbarFront.setThumb(ResourceUtils.zoomImage(getActivity(),R.drawable.thumd_eq_q,sbW,sbH));
		seekbarFront.setThumbOffset(getResources().getDimensionPixelSize(R.dimen.tw_dp_w2));
		seekbarRear.setThumb(ResourceUtils.zoomImage(getActivity(),R.drawable.thumd_eq_q,sbW,sbH));
		seekbarRear.setThumbOffset(getResources().getDimensionPixelSize(R.dimen.tw_dp_w2));
	}
	@Override
	public BassFilterPresenter createPresenter() {
		// TODO Auto-generated method stub
		return new BassFilterPresenter(getActivity());
	}

	@Override
	public BassFilterView createView() {
		// TODO Auto-generated method stub
		return this;
	}
	
	private OnSeekBarChangeListener seekBarChangeListener=new OnSeekBarChangeListener() {
		
		@Override
		public void onStopTrackingTouch(SeekBar arg0) {
			// TODO Auto-generated method stub
			
		}
		
		@Override
		public void onStartTrackingTouch(SeekBar arg0) {
			// TODO Auto-generated method stub
			
		}
		
		@Override
		public void onProgressChanged(SeekBar seekBar, int position, boolean fromUser) {
			if (fromUser) {
				switch (seekBar.getId()) {
				case R.id.seekbar_front:
					getPresenter().bassFilterFrontChange(position);
					break;
				case R.id.seekbar_rear:
					getPresenter().bassFilterRearChange(position);
					break;
					
				default:
					break;
				}
			}
		}
	};
	private SeekBar seekbarFront;
	private SeekBar seekbarRear;
	private TextView frontValue;

	@Override
	public void onClick(View view) {
		switch (view.getId()) {
		case R.id.bass_defaut:
			getPresenter().bassFilterFrontChange(0);
			getPresenter().bassFilterRearChange(0);
			break;

		default:
			break;
		}
	}
	@Override
	public void onBassFrontValueChange(int value) {
		if (value>=0&&value<=seekbarFront.getMax()) {
			seekbarFront.setProgress(value);
		}
		if (frontValue!=null) {
			frontValue.setText(tvValues[value]);
		}
	}
	@Override
	public void onBassRearValueChange(int value) {
		if (value>=0&&value<=seekbarRear.getMax()) {
			seekbarRear.setProgress(value);
		}
		if (rearValue!=null) {
			rearValue.setText(tvValues[value]);
		}
	}

	@Override
	public void switchTheme(ThemeSwitchInfo info) {
		super.switchTheme(info);
		setFilterResource(info);
	}

	@SuppressLint("NewApi")
	private void setFilterResource(ThemeSwitchInfo info) {
		RohmBassFilterFragementPlugin plugin = info.getBassFilterFragmentPlugin();
		Context pluginContext = info.getPlugin().getPluginContext();
		int text_color = info.getEqPlugin().getText_color();
		if (bass_defaut!=null){
			bass_defaut.setBackground(plugin.getFilter_default_bg());
			bass_defaut.setCompoundDrawables(ResourceUtils.CompoundDrawable(plugin.getFilter_default_drawableLeft()),null,null,null);
			ResourceUtils.setTextColor(pluginContext,info.getEqPlugin().getText_color_select(),bass_defaut);
		}

		if (centerCar!=null){
			centerCar.setImageDrawable(plugin.getFilter_car_bg());
		}

		if (front_layout!=null){
			front_layout.setBackground(plugin.getFilter_seekbarView_bg());
		}

		if (rear_layout!=null){
			rear_layout.setBackground(plugin.getFilter_seekbarView_bg());
		}

		if (seekbarFront!=null){
			seekbarFront.setThumb(ThemeHelper.getDrawable(pluginContext,plugin.getFilter_seekbar_thumb()));
			seekbarFront.setBackground(ThemeHelper.getDrawable(pluginContext, plugin.getFilter_seekbar_backgroud()));
			seekbarFront.setProgressDrawableTiled(ThemeHelper.getDrawable(pluginContext, plugin.getFilter_seekbar_drawable()));
			seekbarFront.setThumbOffset(plugin.getFilter_seekbar_thumbOffset());
		}

		if (seekbarRear!=null){
			seekbarRear.setThumb(ThemeHelper.getDrawable(pluginContext,plugin.getFilter_seekbar_thumb()));
			seekbarRear.setBackground(ThemeHelper.getDrawable(pluginContext, plugin.getFilter_seekbar_backgroud()));
			seekbarRear.setProgressDrawableTiled(ThemeHelper.getDrawable(pluginContext, plugin.getFilter_seekbar_drawable()));
			seekbarRear.setThumbOffset(plugin.getFilter_seekbar_thumbOffset());
		}

		if (front_mute!=null){
			front_mute.setImageDrawable(plugin.getFilter_mute_bg());
		}

		if (front_voice!=null){
			front_voice.setImageDrawable(plugin.getFilter_voice_bg());
		}

		if (rear_mute!=null){
			rear_mute.setImageDrawable(plugin.getFilter_mute_bg());
		}

		if (rear_voice!=null){
			rear_voice.setImageDrawable(plugin.getFilter_voice_bg());
		}

		if (front_horn!=null && rear_horn!=null){
			front_horn.setVisibility(plugin.getFilter_front_rear_text_visibly()==0 ? View.GONE : View.VISIBLE);
			front_horn.setTextColor(text_color);
			rear_horn.setVisibility(plugin.getFilter_front_rear_text_visibly()==0 ? View.GONE : View.VISIBLE);
			rear_horn.setTextColor(text_color);
		}

		if (front_hz!=null && rear_hz!=null){
			front_hz.setTextColor(text_color);
			rear_hz.setTextColor(text_color);
		}
	}
}
