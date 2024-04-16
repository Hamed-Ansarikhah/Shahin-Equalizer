package com.hooshafzar.shahineq.fragment.ak7604;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.SeekBar.OnSeekBarChangeListener;
import android.widget.TextView;

import com.hooshafzar.shahineq.R;
import com.hooshafzar.shahineq.Utils.ResourceUtils;
import com.hooshafzar.shahineq.Utils.TWEQ;
import com.hooshafzar.shahineq.presenter.ak7604.BassFilterPresenter;
import com.hooshafzar.shahineq.theme.ThemeSwitchInfo;
import com.hooshafzar.shahineq.view.BassFilterView;
import com.hooshafzar.shahineq.widget.AK7604EqBassFilterView;

/**
 * 低音过滤
 *
 * @author HYH
 */
public class Ak7604BassFilterFragment extends BaseFragment<BassFilterView, BassFilterPresenter> implements BassFilterView, OnClickListener {
    private String[] tvValues = new String[]{"PASS", "25Hz", "31.5Hz", "40Hz", "50Hz", "63Hz", "80Hz", "100Hz", "125Hz", "160Hz", "200Hz", "250Hz"};
    private Button bass_defaut;
    private AK7604EqBassFilterView centerCar;
    private int volume1,volume2;
    private SeekBar seekbarFront;
    private SeekBar seekbarRear;
    private TextView frontValue;

    //7604
    private TextView btn_balance_fielter;
    private TextView rear_hz;
    private TextView front_hz;
    private boolean isFromUser; //是否是用户手动操作

    @Override
    public void onCreate(Bundle savedInstanceState) {
        // TODO Auto-generated method stub
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_bass_fielter_7604, null);
        initView(v);
        return v;
    }

    @Override
    public void onViewCreated(View v, Bundle savedInstanceState) {
        super.onViewCreated(v, savedInstanceState);
        if (themeSwitchInfo != null) {
            setFilterResource(themeSwitchInfo);
        }
    }

    @Override
    public void onResume() {
        // TODO Auto-generated method stub
        super.onResume();
        ResourceUtils.setLeftRightRudderBackground(getActivity(),centerCar,R.drawable.zone_bg_left_ak7604,R.drawable.zone_bg_right_ak7604);
    }

    private void initView(View v) {
        //7604
        btn_balance_fielter = (TextView) v.findViewById(R.id.btn_balance_fielter);
        front_hz = (TextView) v.findViewById(R.id.front_hz);
        rear_hz = (TextView) v.findViewById(R.id.rear_hz);
        btn_balance_fielter.setOnClickListener(this);

        seekbarFront = (SeekBar) v.findViewById(R.id.seekbar_front);
        seekbarFront.setOnSeekBarChangeListener(seekBarChangeListener);
        seekbarRear = (SeekBar) v.findViewById(R.id.seekbar_rear);
        seekbarRear.setOnSeekBarChangeListener(seekBarChangeListener);
        centerCar = (AK7604EqBassFilterView) v.findViewById(R.id.center_car);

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

    private OnSeekBarChangeListener seekBarChangeListener = new OnSeekBarChangeListener() {

        @Override
        public void onStopTrackingTouch(SeekBar arg0) {
            // TODO Auto-generated method stub
            int position = arg0.getProgress();
            switch (arg0.getId()) {
                case R.id.seekbar_front:
                    front_hz.setText(tvValues[position / 10] + "");
                    getPresenter().bassFilterFrontChange(position);
                    break;
                case R.id.seekbar_rear:
                    rear_hz.setText(tvValues[position / 10] + "");
                    getPresenter().bassFilterRearChange(position);
                    break;
            }
        }

        @Override
        public void onStartTrackingTouch(SeekBar arg0) {
            // TODO Auto-generated method stub
        }

        @Override
        public void onProgressChanged(SeekBar seekBar, int position, boolean fromUser) {
            if (fromUser) {
                isFromUser = true;
                switch (seekBar.getId()) {
                    case R.id.seekbar_front:
                        front_hz.setText(tvValues[position / 10] + "");
                        volume1 = 9 - position/10;
                        if(volume1 <= 0) volume1 = 0;
                        centerCar.notifyLabaValueChanged(volume1,volume1,volume1,volume1,volume2);
                        break;
                    case R.id.seekbar_rear:
                        rear_hz.setText(tvValues[position / 10] + "");
                        volume2 = 9 - position/10;
                        if(volume2 <= 0) volume2 = 0;
                        centerCar.notifyLabaValueChanged(volume1,volume1,volume1,volume1,volume2);
                        break;
                    default:
                        break;
                }
            }
        }
    };

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btn_balance_fielter:
                getPresenter().bassFilterFrontChange(0);
                getPresenter().bassFilterRearChange(0);
                break;
            default:
                break;
        }
    }

    @Override
    public void onBassFrontValueChange(int value) {
        if (value >= 0 && value <= seekbarFront.getMax()) {
            if(!isFromUser) {
//                seekbarFront.setProgress(value);
                TWEQ.updateScaleBar(value,seekbarFront);
                front_hz.setText(tvValues[value/10]+"");
            }
            new Handler().postDelayed(new Runnable() {
                @Override
                public void run() {
                    isFromUser = false;
                }
            },100);
            volume1 = 9 - value/10;
            if(volume1 <= 0) volume1 = 0;
            centerCar.notifyLabaValueChanged(volume1,volume1,volume1,volume1,volume2);
        }
    }

    @Override
    public void onBassRearValueChange(int value) {
        if (value >= 0 && value <= seekbarRear.getMax()) {
            if(!isFromUser) {
//                seekbarRear.setProgress(value);
                TWEQ.updateScaleBar(value,seekbarRear);
                rear_hz.setText(tvValues[value/10]+"");
            }
            new Handler().postDelayed(new Runnable() {
                @Override
                public void run() {
                    isFromUser = false;
                }
            },100);
            volume2 = 9 - value/10;
            if(volume2 <= 0) volume2 = 0;
            centerCar.notifyLabaValueChanged(volume1,volume1,volume1,volume1,volume2);
        }
    }

    @Override
    public void switchTheme(ThemeSwitchInfo info) {
        super.switchTheme(info);
        setFilterResource(info);
    }

    @SuppressLint("NewApi")
    private void setFilterResource(ThemeSwitchInfo info) {
    }
}
