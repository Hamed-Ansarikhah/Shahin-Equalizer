package com.hooshafzar.shahineq.fragment.ak7602;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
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
import com.hooshafzar.shahineq.presenter.ak7602.BassFilterPresenter;
import com.hooshafzar.shahineq.theme.ThemeSwitchInfo;
import com.hooshafzar.shahineq.view.BassFilterView;

/**
 * 低音过滤
 *
 * @author HYH
 */
public class Ak7602BassFilterFragment extends BaseFragment<BassFilterView, BassFilterPresenter> implements BassFilterView, OnClickListener {
    private String[] tvValues = new String[]{"PASS", "25Hz", "31.5Hz", "40Hz", "50Hz", "63Hz", "80Hz", "100Hz", "125Hz", "160Hz", "200Hz", "250Hz"};
    private Button bass_defaut;
    private ImageView centerCar;
    private SeekBar seekbarFront;
    private SeekBar seekbarRear;
    private TextView frontValue;

    //7602
    private ImageView btn_balance_fielter;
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
        View v = inflater.inflate(R.layout.fragment_bass_fielter_7602, null);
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
    }

    private void initView(View v) {
        //7602
        btn_balance_fielter = (ImageView) v.findViewById(R.id.btn_balance_fielter);
        front_hz = (TextView) v.findViewById(R.id.front_hz);
        rear_hz = (TextView) v.findViewById(R.id.rear_hz);
        btn_balance_fielter.setOnClickListener(this);

        seekbarFront = (SeekBar) v.findViewById(R.id.seekbar_front);
        seekbarFront.setOnSeekBarChangeListener(seekBarChangeListener);
        seekbarRear = (SeekBar) v.findViewById(R.id.seekbar_rear);
        seekbarRear.setOnSeekBarChangeListener(seekBarChangeListener);
        centerCar = (ImageView) v.findViewById(R.id.center_car);

        int sbW = getResources().getDimensionPixelSize(R.dimen.tw_dp_w31);
        int sbH = getResources().getDimensionPixelSize(R.dimen.tw_dp_w80);
        seekbarFront.setThumb(ResourceUtils.zoomImage(getActivity(),R.drawable.thumd_eq_q,sbW,sbH));
        seekbarFront.setThumbOffset(getResources().getDimensionPixelSize(R.dimen.tw_dp_w2));
        seekbarRear.setThumb(ResourceUtils.zoomImage(getActivity(),R.drawable.thumd_eq_q,sbW,sbH));
        seekbarRear.setThumbOffset(getResources().getDimensionPixelSize(R.dimen.tw_dp_w2));

        ResourceUtils.setLeftRightRudderDrawable(getActivity(), centerCar, R.drawable.car_front, R.drawable.car_rear);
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
                        break;
                    case R.id.seekbar_rear:
                        rear_hz.setText(tvValues[position / 10] + "");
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
                seekbarFront.setProgress(value);
                front_hz.setText(tvValues[value/10]+"");
            }
            new Handler().postDelayed(new Runnable() {
                @Override
                public void run() {
                    isFromUser = false;
                }
            },100);
        }
    }

    @Override
    public void onBassRearValueChange(int value) {
        if (value >= 0 && value <= seekbarRear.getMax()) {
            if(!isFromUser) {
                seekbarRear.setProgress(value);
                rear_hz.setText(tvValues[value/10]+"");
            }
            new Handler().postDelayed(new Runnable() {
                @Override
                public void run() {
                    isFromUser = false;
                }
            },100);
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
