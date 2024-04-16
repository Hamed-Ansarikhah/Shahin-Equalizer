package com.hooshafzar.shahineq.fragment.ak7602;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.VerticalSeekBar;

import com.hooshafzar.shahineq.R;
import com.hooshafzar.shahineq.Utils.ResourceUtils;
import com.hooshafzar.shahineq.presenter.ak7602.ZonePresenter;
import com.hooshafzar.shahineq.theme.ThemeSwitchInfo;
import com.hooshafzar.shahineq.view.AK7602ZoneSoundView;
import com.hooshafzar.shahineq.widget.DoubleThumbVerticalSeekBar;
import com.hooshafzar.shahineq.widget.EqZoneView;

/*
 * @Date 2020/8/12 --15:01
 * @Package: com.hooshafzar.shahineq.widget
 * @Author: xuexb
 */

public class Ak7602ZoneFragment extends BaseFragment<AK7602ZoneSoundView, ZonePresenter>
        implements AK7602ZoneSoundView, OnClickListener {

    private boolean isFirst = true;
    //ak7602
    private DoubleThumbVerticalSeekBar seekbar_pl; //双向进度条，调节低音炮频率的
    private ImageView btn_balance_zoneL, btn_balance_zoneR;
    private EqZoneView mEqZoneView;
    private ImageView iv_plus1, iv_plus2, iv_plus3, iv_plus4;//音量减
    private ImageView iv_minus1, iv_minus2, iv_minus3, iv_minus4;
    private TextView tv_volume1, tv_volume2, tv_volume3, tv_volume4;
    private TextView tv_zone_zy;
    private static final int volumeMax = 9;
    private static final int volumeMin = 0;
    private static final int volumeDefault = 9;
    private int volume1;
    private int volume2;
    private int volume3;
    private int volume4;
    private boolean isFromUser; //是否是用户手动操作
    private VerticalSeekBar seekbar_zy; //低音炮输出增益  0-14
    private Drawable mThumb; //滑块
    private int thumbH,thumbW;

    private void ininView2(View v) {
        seekbar_zy = (VerticalSeekBar) v.findViewById(R.id.seekbar_zy);
        thumbW = getActivity().getResources().getDimensionPixelSize(R.dimen.tw_dp_w32);
        thumbH = getActivity().getResources().getDimensionPixelSize(R.dimen.tw_dp_h42);
        mThumb = ResourceUtils.zoomImage(getActivity(),R.drawable.seek,thumbW,thumbH);
        seekbar_zy.setThumb(mThumb);
        seekbar_zy.setThumbOffset(0);
        seekbar_pl = (DoubleThumbVerticalSeekBar) v.findViewById(R.id.seekbar_pl);
        btn_balance_zoneR = (ImageView) v.findViewById(R.id.btn_balance_zoneR);
        mEqZoneView = (EqZoneView) v.findViewById(R.id.EqZoneView);
        iv_plus1 = (ImageView) v.findViewById(R.id.iv_plus1);
        iv_plus2 = (ImageView) v.findViewById(R.id.iv_plus2);
        iv_plus3 = (ImageView) v.findViewById(R.id.iv_plus3);
        iv_plus4 = (ImageView) v.findViewById(R.id.iv_plus4);
        iv_minus1 = (ImageView) v.findViewById(R.id.iv_minus1);
        iv_minus2 = (ImageView) v.findViewById(R.id.iv_minus2);
        iv_minus3 = (ImageView) v.findViewById(R.id.iv_minus3);
        iv_minus4 = (ImageView) v.findViewById(R.id.iv_minus4);
        tv_volume1 = (TextView) v.findViewById(R.id.tv_volume1);
        tv_volume2 = (TextView) v.findViewById(R.id.tv_volume2);
        tv_volume3 = (TextView) v.findViewById(R.id.tv_volume3);
        tv_volume4 = (TextView) v.findViewById(R.id.tv_volume4);
        tv_zone_zy = (TextView) v.findViewById(R.id.tv_zone_zy);

        setClickListener();
    }

    //注册监听
    private void setClickListener() {
        btn_balance_zoneR.setOnClickListener(this);
        iv_plus1.setOnClickListener(this);
        iv_plus2.setOnClickListener(this);
        iv_plus3.setOnClickListener(this);
        iv_plus4.setOnClickListener(this);
        iv_minus1.setOnClickListener(this);
        iv_minus2.setOnClickListener(this);
        iv_minus3.setOnClickListener(this);
        iv_minus4.setOnClickListener(this);
        seekbar_zy.setOnSeekBarChangeListener(valueChangeListener);

        seekbar_pl.setOnSeekBarChangeListener(new DoubleThumbVerticalSeekBar.OnSeekBarChangeListener() {
            @Override
            public void onStopTrackingTouch(DoubleThumbVerticalSeekBar slideView, int progress1, int progress2, boolean fromUser) {
            }

            @Override
            public void onStopTrackingTouch(DoubleThumbVerticalSeekBar slideView, int progress1, boolean fromUser) {
                isFromUser = fromUser;
                if (fromUser) {
                    getPresenter().setSubFreq(progress1);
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
        View v = inflater.inflate(R.layout.fragment_zone_7602, null);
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
        getPresenter().onResume();
        ResourceUtils.setLeftRightRudderBackground(getActivity(), mEqZoneView, R.drawable.zone_bg_left, R.drawable.ak7602_zone_bg_right);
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
    public AK7602ZoneSoundView createView() {
        // TODO Auto-generated method stub
        return this;
    }

    @Override
    public void onClick(View view) {
        mEqZoneView.notifyLabaValueChanged(volume1,volume2,volume3,volume4);//刷新喇叭图标
        switch (view.getId()) {
            case R.id.btn_balance_zoneR:
                getPresenter().setSubGain(7);
                getPresenter().setSubFreq(0x0b);
                break;
            case R.id.iv_minus1:
                volume1--;
                if (volume1 < volumeMin) {
                    volume1 = volumeMin;
                }
                getPresenter().setFrontLLabaValue(volume1);
                break;
            case R.id.iv_minus2:
                volume2--;
                if (volume2 < volumeMin) {
                    volume2 = volumeMin;
                }
                getPresenter().setFrontRLabaValue(volume2);
                break;
            case R.id.iv_minus3:
                volume3--;
                if (volume3 < volumeMin) {
                    volume3 = volumeMin;
                }
                getPresenter().setLaterLLabaValue(volume3);
                break;
            case R.id.iv_minus4:
                volume4--;
                if (volume4 < volumeMin) {
                    volume4 = volumeMin;
                }
                getPresenter().setLaterRLabaValue(volume4);
                break;
            case R.id.iv_plus1:
                volume1++;
                if (volume1 > volumeMax) {
                    volume1 = volumeMax;
                }
                getPresenter().setFrontLLabaValue(volume1);
                break;
            case R.id.iv_plus2:
                volume2++;
                if (volume2 > volumeMax) {
                    volume2 = volumeMax;
                }
                getPresenter().setFrontRLabaValue(volume2);
                break;
            case R.id.iv_plus3:
                volume3++;
                if (volume3 > volumeMax) {
                    volume3 = volumeMax;
                }
                getPresenter().setLaterLLabaValue(volume3);
                break;
            case R.id.iv_plus4:
                volume4++;
                if (volume4 > volumeMax) {
                    volume4 = volumeMax;
                }
                getPresenter().setLaterRLabaValue(volume4);
                break;
            default:
                break;
        }
    }

    private VerticalSeekBar.OnSeekBarChangeListener valueChangeListener = new VerticalSeekBar.OnSeekBarChangeListener() {

        @Override
        public void onProgressChanged(VerticalSeekBar verticalSeekBar, int i, boolean b) {
        }

        @Override
        public void onStartTrackingTouch(VerticalSeekBar verticalSeekBar) {
            tv_zone_zy.setText(verticalSeekBar.getProgress()+"");
        }

        @Override
        public void onStopTrackingTouch(VerticalSeekBar verticalSeekBar) {
            switch (verticalSeekBar.getId()) {
                case R.id.seekbar_zy:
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
        if(tv_volume1 != null) {
            tv_volume1.setText(value + "");
            mEqZoneView.notifyLabaValueChanged(volume1,volume2,volume3,volume4);//刷新喇叭图标
        }
    }

    //前右喇叭
    @Override
    public void onFrontRLabaValueChange(int value) {
        volume2 = value;
        if(tv_volume2 != null) {
            tv_volume2.setText(value + "");
            mEqZoneView.notifyLabaValueChanged(volume1,volume2,volume3,volume4);//刷新喇叭图标
        }
    }

    //后左喇叭
    @Override
    public void onLaterLLabaValueChange(int value) {
        volume3 = value;
        if(tv_volume3 != null) {
            tv_volume3.setText(value + "");
            mEqZoneView.notifyLabaValueChanged(volume1,volume2,volume3,volume4);//刷新喇叭图标
        }
    }

    //后右喇叭
    @Override
    public void onLaterRLabaValueChange(int value) {
        volume4 = value;
        if(tv_volume4 != null) {
            tv_volume4.setText(value + "");
            mEqZoneView.notifyLabaValueChanged(volume1,volume2,volume3,volume4);//刷新喇叭图标
        }
    }

    //低音炮输出增益
    @Override
    public void onSubGainValueChange(int value) {
        if (seekbar_zy != null) {
            if(!isFromUser) {
                seekbar_zy.setProgress(value);
                tv_zone_zy.setText(value+"");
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
        if (seekbar_pl != null) {
            if(!isFromUser) {
                seekbar_pl.setThumbProgress(freq);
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
    }
}
