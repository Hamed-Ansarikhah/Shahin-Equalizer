package com.hooshafzar.shahineq.fragment.ak7604;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.VerticalSeekBar;

import com.hooshafzar.shahineq.R;
import com.hooshafzar.shahineq.Utils.Constant;
import com.hooshafzar.shahineq.Utils.ResourceUtils;
import com.hooshafzar.shahineq.Utils.SharedPreferencesUtils;
import com.hooshafzar.shahineq.Utils.TWEQ;
import com.hooshafzar.shahineq.presenter.ak7604.ZonePresenter;
import com.hooshafzar.shahineq.theme.ThemeSwitchInfo;
import com.hooshafzar.shahineq.view.AK7604ZoneSoundView;
import com.hooshafzar.shahineq.widget.AK7604EqZoneView;
import com.hooshafzar.shahineq.widget.PickerView2;

import java.util.ArrayList;

/*
 * @Date 2020/8/12 --15:01
 * @Package: com.hooshafzar.shahineq.widget
 * @Author: xuexb
 */

public class Ak7604ZoneFragment extends BaseFragment<AK7604ZoneSoundView, ZonePresenter>
        implements AK7604ZoneSoundView, OnClickListener {

    private boolean isFirst = true;
    //ak7604
    private VerticalSeekBar seekbar_pl; //双向进度条，调节低音炮频率的
    private TextView  btn_balance_zoneR;
    protected static final String TAG = "Ak7604ZoneFragment";
    private AK7604EqZoneView mEqZoneView;
    private TextView tv_volume1, tv_volume2, tv_volume3, tv_volume4, tv_volume5;
    private ImageView iv_volume1_zf, iv_volume2_zf, iv_volume3_zf, iv_volume4_zf, iv_volume5_zf;
    private ImageView  iv_volume5_up;
    private ImageView  iv_volume5_down;
    private TextView tv_zone_zy;
    private static final int volumeMax = 9;
    private static final int volumeMin = 0;
    private static final int volumeDefault = 9;
    private static final int volumeDelayMax = 15;
    private static final int volumeDelayMin = 0;
    private int volume1,volume2,volume3,volume4,volume5;//增益
    private byte config;

    private boolean isFromUser; //是否是用户手动操作
    private VerticalSeekBar seekbar_zy; //低音炮输出增益  0-14
    private Drawable mThumb; //滑块
    private int thumbH,thumbW;

    private PickerView2 pv_sub_gain;
    private int[] popuValue = new int[]{R.string.low_digit_freq_1_7604,
            R.string.low_digit_freq_2_7604, R.string.low_digit_freq_3_7604,
            R.string.low_digit_freq_4_7604, R.string.low_digit_freq_5_7604,
            R.string.low_digit_freq_6_7604, R.string.low_digit_freq_7_7604,
            R.string.low_digit_freq_8_7604, R.string.low_digit_freq_9_7604,
            R.string.low_digit_freq_10_7604,R.string.low_digit_freq_11_7604};
    ArrayList<String> pickList = new ArrayList<String>();
    private void initPickView() {
        for (int i = 0; i < popuValue.length; i++) {
            pickList.add(getResources().getString(popuValue[i]).replaceAll("Hz",""));
        }
        pv_sub_gain.setOnSelectListener(new PickerView2.onSelectListener() {
            @Override
            public void onSelect(PickerView2 pickerView, String string,
                                 int mCurrentSelected) {
                // mCurrentSelected 不对
                for (int i = 0; i < popuValue.length; i++) {
                    if (pickList.get(i).equals(string)) {
                        getPresenter().setSubFreq(i);
                    }
                }
            }
        });
        pv_sub_gain.setData(pickList);
    }

    private void ininView2(View v) {
        pv_sub_gain = (PickerView2)v.findViewById(R.id.pv_sub_gain);
        initPickView();
        seekbar_zy = (VerticalSeekBar) v.findViewById(R.id.seekbar_zy);
        thumbW = getActivity().getResources().getDimensionPixelSize(R.dimen.tw_dp_w32);
        thumbH = getActivity().getResources().getDimensionPixelSize(R.dimen.tw_dp_w42);
        mThumb = ResourceUtils.zoomImage(getActivity(),R.drawable.seek,thumbW,thumbH);
        seekbar_zy.setThumb(mThumb);
        seekbar_zy.setThumbOffset(0);
        seekbar_pl = (VerticalSeekBar) v.findViewById(R.id.seekbar_pl);
        btn_balance_zoneR = (TextView) v.findViewById(R.id.btn_balance_zoneR);
        mEqZoneView = (AK7604EqZoneView) v.findViewById(R.id.center_car);
        mEqZoneView.setValues(50,50,false);
        tv_volume1 = (TextView) v.findViewById(R.id.tv_volume1);
        tv_volume2 = (TextView) v.findViewById(R.id.tv_volume2);
        tv_volume3 = (TextView) v.findViewById(R.id.tv_volume3);
        tv_volume4 = (TextView) v.findViewById(R.id.tv_volume4);
        tv_volume5 = (TextView) v.findViewById(R.id.tv_volume5);
        iv_volume1_zf = (ImageView) v.findViewById(R.id.iv_volume1_zf);
        iv_volume2_zf = (ImageView) v.findViewById(R.id.iv_volume2_zf);
        iv_volume3_zf = (ImageView) v.findViewById(R.id.iv_volume3_zf);
        iv_volume4_zf = (ImageView) v.findViewById(R.id.iv_volume4_zf);
        iv_volume5_zf = (ImageView) v.findViewById(R.id.iv_volume5_zf);
        iv_volume5_up = (ImageView) v.findViewById(R.id.iv_volume5_up);
        iv_volume5_down = (ImageView) v.findViewById(R.id.iv_volume5_down);
        tv_zone_zy = (TextView) v.findViewById(R.id.tv_zone_zy);

        int sbW = getResources().getDimensionPixelSize(R.dimen.tw_dp_w38);
        int sbH = getResources().getDimensionPixelSize(R.dimen.tw_dp_w35);
        seekbar_pl.setThumb(ResourceUtils.zoomImage(getActivity(),R.drawable.seek,sbW,sbH));
        seekbar_pl.setThumbOffset(getResources().getDimensionPixelSize(R.dimen.tw_dp_w2));
        setClickListener();
    }

    //注册监听
    private void setClickListener() {
        btn_balance_zoneR.setOnClickListener(this);
        iv_volume1_zf.setOnClickListener(this);
        iv_volume2_zf.setOnClickListener(this);
        iv_volume3_zf.setOnClickListener(this);
        iv_volume4_zf.setOnClickListener(this);
        iv_volume5_zf.setOnClickListener(this);
        iv_volume5_up.setOnClickListener(this);
        iv_volume5_down.setOnClickListener(this);
//        seekbar_zy.setOnSeekBarChangeListener(valueChangeListener);

        seekbar_pl.setOnSeekBarChangeListener(valueChangeListener);

        mEqZoneView.setOnFadingValueChangeListener(new AK7604EqZoneView.OnValueChangeListener() {
            boolean first=true;
            @Override
            public void onValueChanged(int xValue, int yValue, boolean fromUser) {
                // TODO Auto-generated method stub
                if (first){
                    first=false;
                }else {
                    SharedPreferencesUtils.setIntPref(getActivity(), Constant.AK7604ZoneX, xValue);
                    SharedPreferencesUtils.setIntPref(getActivity(), Constant.AK7604ZoneY, yValue);
                }
            }
            boolean first2 = true;
            @Override
            public void onHornDelayChanged(int fl, int fr, int rl, int rr,
                                           boolean fromUser) {
                if (!first2 && fromUser) {
                    volume1 = fl;
                    volume2 = fr;
                    volume3 = rl;
                    volume4 = rr;
                    getChar();
                }else{
                    first2 = false;
                }
            }
        });
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        // TODO Auto-generated method stub
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_zone_7604, null);
        initView(v);
        return v;
    }

    @Override
    public void onViewCreated(View v, Bundle savedInstanceState) {
        super.onViewCreated(v, savedInstanceState);
        if (themeSwitchInfo != null) {
        }
    }

    @Override
    public void onResume() {
        // TODO Auto-generated method stub
        super.onResume();
        mEqZoneView.setSpeakerDrawable(null);
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                mEqZoneView.setSpeakerDrawable(getResources().getDrawable(R.drawable.zone));
                mEqZoneView.setValues(SharedPreferencesUtils.getIntPref(getActivity(),Constant.AK7604ZoneX,50),
                        SharedPreferencesUtils.getIntPref(getActivity(),Constant.AK7604ZoneY,50), false);
            }
        },100);
        ResourceUtils.setLeftRightRudderBackground(getActivity(),mEqZoneView,R.drawable.zone_bg_left_ak7604,R.drawable.zone_bg_right_ak7604);
    }

    //初始化
    private void initView(View v) {
        ininView2(v);
    }

    @Override
    public ZonePresenter createPresenter() {
        // TODO Auto-generated method stub
        return new ZonePresenter(getActivity());
    }

    @Override
    public AK7604ZoneSoundView createView() {
        // TODO Auto-generated method stub
        return this;
    }

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btn_balance_zoneR:
                volume1 = 9;
                volume2 = 9;
                volume3 = 9;
                volume4 = 9;
                volume5 = 9;
                mEqZoneView.setValues(mEqZoneView.getZoneMax()/2, mEqZoneView.getZoneMax()/2, false);
                getPresenter().setCenterLabaValue(volume5);
                getPresenter().setSubGain(0);
                getPresenter().setSubFreq(0);
                break;
            case R.id.iv_volume5_down:
                volume5--;
                if (volume5 < volumeMin) {
                    volume5 = volumeMin;
                }
                getPresenter().setCenterLabaValue(volume5);
                break;
            case R.id.iv_volume5_up:
                volume5++;
                if (volume5 > volumeMax) {
                    volume5 = volumeMax;
                }
                getPresenter().setCenterLabaValue(volume5);
                break;
            case R.id.iv_volume1_zf:
                getPresenter().setZF(0,config);
                break;
            case R.id.iv_volume2_zf:
                getPresenter().setZF(1,config);
                break;
            case R.id.iv_volume3_zf:
                getPresenter().setZF(2,config);
                break;
            case R.id.iv_volume4_zf:
                getPresenter().setZF(3,config);
                break;
            case R.id.iv_volume5_zf:
                getPresenter().setZF(5,config);
                break;
            default:
                break;
        }
        getChar();
    }

    private VerticalSeekBar.OnSeekBarChangeListener valueChangeListener = new VerticalSeekBar.OnSeekBarChangeListener() {

        @Override
        public void onProgressChanged(VerticalSeekBar verticalSeekBar, int i, boolean b) {
        }

        @Override
        public void onStartTrackingTouch(VerticalSeekBar verticalSeekBar) {
//            tv_zone_zy.setText(verticalSeekBar.getProgress()+"");
        }

        @Override
        public void onStopTrackingTouch(VerticalSeekBar verticalSeekBar) {
            switch (verticalSeekBar.getId()) {
                case R.id.seekbar_pl:
                    isFromUser = true;
                    getPresenter().setSubGain(verticalSeekBar.getProgress());
                    break;
            }
        }
    };

    //前左喇叭
    @Override
    public void onFrontLLabaValueChange(int value) {
        volume1 = value;
        if(tv_volume1!= null) {
            tv_volume1.setText(Html.fromHtml("<font color=\"#01AAE9\"> <big>" + volume1 + "</big></font>"));
        }
        mEqZoneView.setLabaDrawable(getResources().getDrawable(labaIcans[volume1]),getResources().getDrawable(labaIcans[volume2]),
                getResources().getDrawable(labaIcans[volume3]),getResources().getDrawable(labaIcans[volume4]),getResources().getDrawable(labaIcans[volume5]));
    }

    //前左喇叭延时
    @Override
    public void onFrontLDelayValueChange(int value) {
        if(tv_volume1 != null) {
        }
    }

    //前右喇叭
    @Override
    public void onFrontRLabaValueChange(int value) {
        volume2 = value;
        if(tv_volume2 != null) {
            tv_volume2.setText(Html.fromHtml("<font color=\"#01AAE9\"> <big>" + volume2 + "</big></font>"));
        }
        mEqZoneView.setLabaDrawable(getResources().getDrawable(labaIcans[volume1]),getResources().getDrawable(labaIcans[volume2]),
                getResources().getDrawable(labaIcans[volume3]),getResources().getDrawable(labaIcans[volume4]),getResources().getDrawable(labaIcans[volume5]));
    }

    @Override
    public void onFrontRDelayValueChange(int value) {
        if(tv_volume2 != null) {
        }
    }

    //后左喇叭
    @Override
    public void onLaterLLabaValueChange(int value) {
        volume3 = value;
        if(tv_volume3 != null) {
            tv_volume3.setText(Html.fromHtml("<font color=\"#01AAE9\"> <big>" + volume3 + "</big></font>"));
        }
        mEqZoneView.setLabaDrawable(getResources().getDrawable(labaIcans[volume1]),getResources().getDrawable(labaIcans[volume2]),
                getResources().getDrawable(labaIcans[volume3]),getResources().getDrawable(labaIcans[volume4]),getResources().getDrawable(labaIcans[volume5]));
    }

    @Override
    public void onLaterLDelayValueChange(int value) {
        if(tv_volume3 != null) {
        }
    }

    //后右喇叭
    @Override
    public void onLaterRLabaValueChange(int value) {
        volume4 = value;
        if(tv_volume4 != null) {
            tv_volume4.setText(Html.fromHtml("<font color=\"#01AAE9\"> <big>" + volume4 + "</big></font>"));
        }
        mEqZoneView.setLabaDrawable(getResources().getDrawable(labaIcans[volume1]),getResources().getDrawable(labaIcans[volume2]),
                getResources().getDrawable(labaIcans[volume3]),getResources().getDrawable(labaIcans[volume4]),getResources().getDrawable(labaIcans[volume5]));
    }

    @Override
    public void onLaterRDelayValueChange(int value) {
        if(tv_volume4 != null) {
        }
    }

    //中間喇叭
    @Override
    public void onCenterLabaValueChange(int value) {
        volume5 = value;
        if(tv_volume5 != null) {
            tv_volume5.setText(Html.fromHtml("<font color=\"#01AAE9\"> <big>" + volume5 + "</big></font>"));
        }
        mEqZoneView.setLabaDrawable(getResources().getDrawable(labaIcans[volume1]),getResources().getDrawable(labaIcans[volume2]),
                getResources().getDrawable(labaIcans[volume3]),getResources().getDrawable(labaIcans[volume4]),getResources().getDrawable(labaIcans[volume5]));
    }

    @Override
    public void onCenterDelayValueChange(int value) {
        if(tv_volume5 != null) {
        }
    }

    //低音炮输出增益
    @Override
    public void onSubGainValueChange(int value) {
        if (seekbar_pl != null) {
            if(!isFromUser) {
                TWEQ.updateScaleProgress(value,seekbar_pl);
//                seekbar_pl.setProgress(value);
            }
            new Handler().postDelayed(new Runnable() {
                @Override
                public void run() {
                    isFromUser = false;
                }
            },100);
        }
    }

    //低音炮频率
    @Override
    public void onSubFreqValueChange(int freq) {  //up -上限   down-下限
        if (freq >= 0 && freq < pickList.size()) {
            pv_sub_gain.setSelected(pickList.get(freq));
        }
    }

    //低音炮频率
    @Override
    public void onZFValueChange(byte config) {
        this.config = config;
        iv_volume1_zf.setImageLevel(getPresenter().getBit(config, 0) ? 1 : 0);
        iv_volume2_zf.setImageLevel(getPresenter().getBit(config, 1) ? 1 : 0);
        iv_volume3_zf.setImageLevel(getPresenter().getBit(config, 2) ? 1 : 0);
        iv_volume4_zf.setImageLevel(getPresenter().getBit(config, 3) ? 1 : 0);
        iv_volume5_zf.setImageLevel(getPresenter().getBit(config, 5) ? 1 : 0);
    }

    @Override
    public void switchTheme(ThemeSwitchInfo info) {
        super.switchTheme(info);
    }

    private static final int SEND_TO_MCU = 0xff233;
    Handler mCharHandler = new Handler(){
        @Override
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case SEND_TO_MCU:
                    tv_volume1.setText(Html.fromHtml("<font color=\"#01AAE9\"> <big>" + volume1 + "</big></font>"));
                    tv_volume2.setText(Html.fromHtml("<font color=\"#01AAE9\"> <big>" + volume2 + "</big></font>"));
                    tv_volume3.setText(Html.fromHtml("<font color=\"#01AAE9\"> <big>" + volume3 + "</big></font>"));
                    tv_volume4.setText(Html.fromHtml("<font color=\"#01AAE9\"> <big>" + volume4 + "</big></font>"));
                    mEqZoneView.setLabaDrawable(getResources().getDrawable(labaIcans[volume1]), getResources().getDrawable(labaIcans[volume2]),
                            getResources().getDrawable(labaIcans[volume3]), getResources().getDrawable(labaIcans[volume4]), getResources().getDrawable(labaIcans[volume5]));
                    getPresenter().setFrontLLabaValue(volume1);
                    getPresenter().setFrontRLabaValue(volume2);
                    getPresenter().setLaterLLabaValue(volume3);
                    getPresenter().setLaterRLabaValue(volume4);
                break;
            }
            super.handleMessage(msg);
        }
    };

    private void getChar(){
        mCharHandler.removeMessages(SEND_TO_MCU);
        mCharHandler.sendEmptyMessageDelayed(SEND_TO_MCU,300);
    }

    private int[] labaIcans = {R.drawable.laba_0,R.drawable.laba_1,R.drawable.laba_2,R.drawable.laba_3,
            R.drawable.laba_4,R.drawable.laba_5,R.drawable.laba_6,R.drawable.laba_7,
            R.drawable.laba_8,R.drawable.laba_9};

}
