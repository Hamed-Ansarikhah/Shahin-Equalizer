package com.hooshafzar.shahineq.fragment.Rohm;

import java.util.ArrayList;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.VerticalSeekBar;

import com.hooshafzar.shahineq.R;
import com.hooshafzar.shahineq.Utils.ResourceUtils;
import com.hooshafzar.shahineq.plugin.RohmBassBoostFragementPlugin;
import com.hooshafzar.shahineq.presenter.Rohm.BassBoostPresenter;
import com.hooshafzar.shahineq.theme.ThemeSwitchInfo;
import com.hooshafzar.shahineq.view.BassBoostView;
import com.hooshafzar.shahineq.widget.PickerView;
import com.hooshafzar.shahineq.widget.PickerView.onSelectListener;
/**
 * 低音增强
 * @author HYH
 *
 */
public class BassBoostFragment extends
		BaseFragment<BassBoostView, BassBoostPresenter> implements
		BassBoostView, OnClickListener {

	private int[] popuValue = new int[] { R.string.low_digit_freq_0,
			R.string.low_digit_freq_1, R.string.low_digit_freq_2,
			R.string.low_digit_freq_3, R.string.low_digit_freq_4,
			R.string.low_digit_freq_5, R.string.low_digit_freq_6,
			R.string.low_digit_freq_7 };
	ArrayList<String> pickList = new ArrayList<String>();
	private Button baseeDefault;
	private ImageView centerCar;
	private View zuo_layout;
	private View you_layout;
	private TextView front_horn;
	private TextView rear_horn;

	@Override
	public void onCreate(Bundle savedInstanceState) {
		// TODO Auto-generated method stub
		super.onCreate(savedInstanceState);
	}
	@Override
	public void onResume() {
		// TODO Auto-generated method stub
		super.onResume();
	}
	@Override
	public View onCreateView(LayoutInflater inflater, ViewGroup container,
			Bundle savedInstanceState) {
		View v = inflater.inflate(R.layout.fragment_bass_boost, null);
		initView(v);
		return v;
	}

	@Override
	public void onViewCreated(View v, Bundle savedInstanceState) {
		super.onViewCreated(v, savedInstanceState);
		if (themeSwitchInfo!=null){
			setBassBoostResource(themeSwitchInfo);
		}
	}

	private void initView(View v) {
		baseeDefault = (Button) v.findViewById(R.id.bass_defaut);
		baseeDefault.setOnClickListener(this);
		seekbarLeft = (VerticalSeekBar) v.findViewById(R.id.seekbar_left);
		seekbarLeft.setOnSeekBarChangeListener(seekBarChangeListener);
		seekbarRight = (VerticalSeekBar) v.findViewById(R.id.seekbar_right);
		seekbarRight.setOnSeekBarChangeListener(seekBarChangeListener);
		bassFreqFront = (PickerView) v.findViewById(R.id.bass_freq_front);
		bassFreqRear = (PickerView) v.findViewById(R.id.bass_freq_rear);
		centerCar = (ImageView) v.findViewById(R.id.center_car);
		zuo_layout = v.findViewById(R.id.zuo_layout);
		you_layout = v.findViewById(R.id.you_layout);
		front_horn = (TextView) v.findViewById(R.id.front_horn);
		rear_horn = (TextView)v.findViewById(R.id.rear_horn);
		ResourceUtils.setLeftRightRudderDrawable(getActivity(),centerCar,R.drawable.bg_che,R.drawable.bg_che_right);
		initPickView();

		int sbW = getResources().getDimensionPixelSize(R.dimen.tw_dp_w38);
		int sbH = getResources().getDimensionPixelSize(R.dimen.tw_dp_w35);
		seekbarLeft.setThumb(ResourceUtils.zoomImage(getActivity(),R.drawable.seek,sbW,sbH));
		seekbarLeft.setThumbOffset(getResources().getDimensionPixelSize(R.dimen.tw_dp_w2));
		seekbarRight.setThumb(ResourceUtils.zoomImage(getActivity(),R.drawable.seek,sbW,sbH));
		seekbarRight.setThumbOffset(getResources().getDimensionPixelSize(R.dimen.tw_dp_w2));
	}

	private void initPickView() {

		for (int i = 0; i < popuValue.length; i++) {
			pickList.add(getResources().getString(popuValue[i]));
		}
		bassFreqFront.setOnSelectListener(new onSelectListener() {

			@Override
			public void onSelect(PickerView pickerView, String string,
					int mCurrentSelected) {
				// mCurrentSelected 不对
				for (int i = 0; i < popuValue.length; i++) {
					if (getActivity().getResources().getString(popuValue[i])
							.equals(string)) {
						getPresenter().setBassBoostFreqFront(i);
					}
				}
			}
		});


		bassFreqRear.setOnSelectListener(new onSelectListener() {

			@Override
			public void onSelect(PickerView pickerView, String string,
					int mCurrentSelected) {
				for (int i = 0; i < popuValue.length; i++) {
					if (getActivity().getResources().getString(popuValue[i])
							.equals(string)) {
						getPresenter().setBassBoostFreqRear(i);
					}
				}
			}
		});
		bassFreqFront.setData(pickList);
		bassFreqRear.setData(pickList);
	}

	@Override
	public BassBoostPresenter createPresenter() {
		// TODO Auto-generated method stub
		return new BassBoostPresenter(getActivity());
	}

	@Override
	public BassBoostView createView() {
		// TODO Auto-generated method stub
		return this;
	}

	private VerticalSeekBar.OnSeekBarChangeListener seekBarChangeListener = new VerticalSeekBar.OnSeekBarChangeListener() {

		@Override
		public void onStopTrackingTouch(VerticalSeekBar seekBar) {
			// TODO Auto-generated method stub
			switch (seekBar.getId()) {
			case R.id.seekbar_left:
				getPresenter().setBassBoostGainFront(seekBar.getProgress());
				break;
			case R.id.seekbar_right:
				getPresenter().setBassBoostGainRear(seekBar.getProgress());
				break;
			default:
				break;
			}
		}

		@Override
		public void onStartTrackingTouch(VerticalSeekBar seekBar) {
			// TODO Auto-generated method stub
		}

		@Override
		public void onProgressChanged(VerticalSeekBar arg0, int arg1,
				boolean arg2) {

		}
	};
	private VerticalSeekBar seekbarLeft;
	private VerticalSeekBar seekbarRight;
	private PickerView bassFreqFront;
	private PickerView bassFreqRear;

	@Override
	public void onClick(View view) {
		switch (view.getId()) {
		case R.id.bass_defaut:
			getPresenter().setBassBoostGainFront(0);
			getPresenter().setBassBoostFreqFront(0);
			getPresenter().setBassBoostGainRear(0);
			getPresenter().setBassBoostFreqRear(0);
			break;

		default:
			break;
		}
	}

	@Override
	public void onFrontBassBoost(int value) {
		if (seekbarLeft != null && value <= seekbarLeft.getMax()) {
			seekbarLeft.setProgress(value);
		}
	}

	@Override
	public void onRearBassBoost(int value) {
		if (seekbarRight != null && value <= seekbarRight.getMax()) {
			seekbarRight.setProgress(value);
		}
	}

	@Override
	public void onFrontBassFreq(int value) {
		if (value >= 0 && value < pickList.size()) {
			bassFreqFront.setSelected(pickList.get(value));
		}
	}

	@Override
	public void onRearBassFreq(int value) {
		// TODO Auto-generated method stub
		if (value >= 0 && value < pickList.size()) {
			bassFreqRear.setSelected(pickList.get(value));
		}
	}

	@Override
	public void switchTheme(ThemeSwitchInfo info){
		super.switchTheme(info);
		setBassBoostResource(info);
	}

	@SuppressLint("NewApi")
	private void setBassBoostResource(ThemeSwitchInfo info) {
		RohmBassBoostFragementPlugin plugin = info.getBassBoostFragmentPlugin();
		Context pluginContext = info.getPlugin().getPluginContext();
		if (baseeDefault!=null){
			baseeDefault.setBackground(plugin.getBoost_default_bg());
			ResourceUtils.setTextColor(pluginContext,info.getEqPlugin().getText_color_select(),baseeDefault);
		}

		if (centerCar!=null){
			centerCar.setImageDrawable(plugin.getBoost_car_bg());
		}

		if (zuo_layout!=null){
			zuo_layout.setBackground(plugin.getBoost_bg_zuo());
		}

		if (you_layout!=null){
			you_layout.setBackground(plugin.getBoost_bg_you());
		}

		if (seekbarLeft!=null){
			seekbarLeft.setThumb(plugin.getBoost_seekbar_thumb_zuo());
			seekbarLeft.setProgressDrawableTiled(plugin.getBoost_seekbar_drawable_zuo());
			seekbarLeft.setThumbOffset(plugin.getEq_seekbar_thumbOffset());
		}

		if (seekbarRight!=null){
			seekbarRight.setThumb(plugin.getBoost_seekbar_thumb_you());
			seekbarRight.setProgressDrawableTiled(plugin.getBoost_seekbar_drawable_you());
			seekbarRight.setThumbOffset(plugin.getEq_seekbar_thumbOffset());
		}

		int text_color = info.getEqPlugin().getText_color();
		if (front_horn!=null){
			front_horn.setTextColor(text_color);
		}

		if (rear_horn!=null){
			rear_horn.setTextColor(text_color);
		}

		ColorStateList textColorStateList = ResourceUtils.getTextColorStateList(pluginContext, info.getEqPlugin().getText_color_select());
		if (bassFreqFront!=null){
			bassFreqFront.setTexitColor(text_color,textColorStateList.getChangingConfigurations());
		}

		if (bassFreqRear!=null){
			bassFreqRear.setTexitColor(text_color,textColorStateList.getChangingConfigurations());
		}
	}
}
