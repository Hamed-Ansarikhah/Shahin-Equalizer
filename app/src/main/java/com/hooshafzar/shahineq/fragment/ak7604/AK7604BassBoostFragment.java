package com.hooshafzar.shahineq.fragment.ak7604;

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
import com.hooshafzar.shahineq.Utils.TWEQ;
import com.hooshafzar.shahineq.presenter.ak7604.BassBoostPresenter;
import com.hooshafzar.shahineq.theme.ThemeSwitchInfo;
import com.hooshafzar.shahineq.view.Ak7604BassBoostView;
import com.hooshafzar.shahineq.widget.AK7604EqBassFilterView;
import com.hooshafzar.shahineq.widget.PickerView2;
import com.hooshafzar.shahineq.widget.PickerView2.onSelectListener;

import java.util.ArrayList;

/**
 * 低音增强
 *
 * @author HYH
 */
public class AK7604BassBoostFragment extends
        BaseFragment<Ak7604BassBoostView, BassBoostPresenter> implements
        Ak7604BassBoostView, OnClickListener {

    private int[] popuValue = new int[]{R.string.low_digit_freq_0,
            R.string.low_digit_freq_1, R.string.low_digit_freq_2,
            R.string.low_digit_freq_3, R.string.low_digit_freq_4,
            R.string.low_digit_freq_5, R.string.low_digit_freq_6,
            R.string.low_digit_freq_7};

    ArrayList<String> pickList = new ArrayList<String>();
    private AK7604EqBassFilterView centerCar;
    private VerticalSeekBar seekbarLeft;
    private PickerView2 bassFreqFront;

    //ak7604
    private TextView btn_balance_bass;
    private ImageView iv_plus1, iv_plus2, iv_plus3, iv_plus4,iv_plus5;//
    private ImageView iv_minus1, iv_minus2, iv_minus3, iv_minus4,iv_minus5;
    private TextView tv_GaoPin, tv_YaSuo, tv_HuanRao, tv_XiangDu,tv_Yinse;
    private int mGaoPin_index;
    private int mYaSuo_index;
    private int mHuanRao_index;
    private int mXiangDu_index;
    private int mYINSE_index;
    private static final int mGaoPin_indexMax = 3;
    private static final int mYaSuo_indexMax = 2;
    private static final int mHuanRao_indexMax = 3;
    private static final int mXiangDu_indexMax = 2;
    private static final int mYINSE_indexMax = 3;
    private static final int mIndexMin = 0;
    private int[] mValue_Gaopins = {R.string.pass,R.string.low,R.string.medium,R.string.high};
    private int[] mValue_YaSuos = {R.string.pass,R.string.low,R.string.high};
    private int[] mValue_HuanRaos = {R.string.pass,R.string.low,R.string.medium,R.string.high,R.string.veryhigh};
    private int[] mValue_XiangDus = {R.string.pass,R.string.low,R.string.high};
    private int[] yinseValue = new int[]{R.string.timbre0,R.string.timbre1, R.string.timbre2, R.string.timbre3};

    @Override
    public void onCreate(Bundle savedInstanceState) {
        // TODO Auto-generated method stub
        super.onCreate(savedInstanceState);
    }

    @Override
    public void onResume() {
        // TODO Auto-generated method stub
        super.onResume();
        ResourceUtils.setLeftRightRudderBackground(getActivity(),centerCar,R.drawable.zone_bg_left_ak7604,R.drawable.zone_bg_right_ak7604);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_bass_boost_7604, null);
        initView(v);
        return v;
    }

    @Override
    public void onViewCreated(View v, Bundle savedInstanceState) {
        super.onViewCreated(v, savedInstanceState);
        if (themeSwitchInfo != null) {
        }
    }

    private void initView(View v) {
        //ak7604
        btn_balance_bass = (TextView) v.findViewById(R.id.btn_balance_bass);
        btn_balance_bass.setOnClickListener(this);
        iv_plus1 = (ImageView) v.findViewById(R.id.iv_plus1);
        iv_plus2 = (ImageView) v.findViewById(R.id.iv_plus2);
        iv_plus3 = (ImageView) v.findViewById(R.id.iv_plus3);
        iv_plus4 = (ImageView) v.findViewById(R.id.iv_plus4);
        iv_plus5 = (ImageView) v.findViewById(R.id.iv_plus5);
        iv_minus1 = (ImageView) v.findViewById(R.id.iv_minus1);
        iv_minus2 = (ImageView) v.findViewById(R.id.iv_minus2);
        iv_minus3 = (ImageView) v.findViewById(R.id.iv_minus3);
        iv_minus4 = (ImageView) v.findViewById(R.id.iv_minus4);
        iv_minus5 = (ImageView) v.findViewById(R.id.iv_minus5);
        tv_GaoPin = (TextView) v.findViewById(R.id.tv_volume1);
        tv_YaSuo = (TextView) v.findViewById(R.id.tv_volume2);
        tv_HuanRao = (TextView) v.findViewById(R.id.tv_volume3);
        tv_XiangDu = (TextView) v.findViewById(R.id.tv_volume4);
        tv_Yinse = (TextView) v.findViewById(R.id.tv_volume5);
        setClickListener();

        seekbarLeft = (VerticalSeekBar) v.findViewById(R.id.seekbar_left);
        seekbarLeft.setOnSeekBarChangeListener(seekBarChangeListener);
        bassFreqFront = (PickerView2) v.findViewById(R.id.bass_freq_front);
        centerCar = (AK7604EqBassFilterView) v.findViewById(R.id.center_car);

        int sbW = getResources().getDimensionPixelSize(R.dimen.tw_dp_w38);
        int sbH = getResources().getDimensionPixelSize(R.dimen.tw_dp_w35);
        seekbarLeft.setThumb(ResourceUtils.zoomImage(getActivity(),R.drawable.seek,sbW,sbH));
        seekbarLeft.setThumbOffset(getResources().getDimensionPixelSize(R.dimen.tw_dp_w2));
        initPickView();
    }

    private void setClickListener() {
        iv_plus1.setOnClickListener(this);
        iv_plus2.setOnClickListener(this);
        iv_plus3.setOnClickListener(this);
        iv_plus4.setOnClickListener(this);
        iv_plus5.setOnClickListener(this);
        iv_minus1.setOnClickListener(this);
        iv_minus2.setOnClickListener(this);
        iv_minus3.setOnClickListener(this);
        iv_minus4.setOnClickListener(this);
        iv_minus5.setOnClickListener(this);
    }

    private void initPickView() {
        for (int i = 0; i < popuValue.length; i++) {
            pickList.add(getResources().getString(popuValue[i]).replaceAll("Hz",""));
        }
        bassFreqFront.setOnSelectListener(new onSelectListener() {
            @Override
            public void onSelect(PickerView2 pickerView, String string,
                                 int mCurrentSelected) {
                // mCurrentSelected 不对
                for (int i = 0; i < popuValue.length; i++) {
                    if (pickList.get(i)
                            .equals(string)) {
                        getPresenter().setBassBoostFreq(i);
                    }
                }
            }
        });
        bassFreqFront.setData(pickList);
    }

    @Override
    public BassBoostPresenter createPresenter() {
        // TODO Auto-generated method stub
        return new BassBoostPresenter(getActivity());
    }

    @Override
    public Ak7604BassBoostView createView() {
        // TODO Auto-generated method stub
        return this;
    }

    private VerticalSeekBar.OnSeekBarChangeListener seekBarChangeListener = new VerticalSeekBar.OnSeekBarChangeListener() {
        @Override
        public void onStopTrackingTouch(VerticalSeekBar seekBar) {
            // TODO Auto-generated method stub
            isFromUser = true;
            getPresenter().setBassBoostGain(seekBar.getProgress());
        }

        @Override
        public void onStartTrackingTouch(VerticalSeekBar seekBar) {
            // TODO Auto-generated method stub
        }

        @Override
        public void onProgressChanged(VerticalSeekBar arg0, int arg1,
                                      boolean arg2) {
            if (arg2) {
                int laba = arg1 / 10;
                if (laba >= 12) laba = 12;
                if (laba <= 0) laba = 0;
                centerCar.notifyLabaValueChanged(laba, laba, laba, laba, laba);
            }
        }
    };

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btn_balance_bass:
                getPresenter().setBassBoostGain(0);
                getPresenter().setBassBoostFreq(0);
                getPresenter().setHfExtendValue(0);
                getPresenter().setYseffectorValue(0);
                getPresenter().setSurroundSoundValue(0);
                getPresenter().setLoudnessValueChange(0);
                break;
            case R.id.iv_minus1:
                mGaoPin_index--;
                if (mGaoPin_index < mIndexMin) {
                    mGaoPin_index = mGaoPin_indexMax;
                }
                getPresenter().setHfExtendValue(mGaoPin_index);
                break;
            case R.id.iv_minus2:
                mYaSuo_index--;
                if (mYaSuo_index < mIndexMin) {
                    mYaSuo_index = 2;
                }
                getPresenter().setYseffectorValue(mYaSuo_index);
                break;
            case R.id.iv_minus3:
                mHuanRao_index--;
                if (mHuanRao_index < mIndexMin) {
                    mHuanRao_index = mGaoPin_indexMax;
                }
                getPresenter().setSurroundSoundValue(mHuanRao_index);
                break;
            case R.id.iv_minus4:
                mXiangDu_index--;
                if (mXiangDu_index < mIndexMin) {
                    mXiangDu_index = 2;
                }
                getPresenter().setLoudnessValueChange(mXiangDu_index);
                break;
            case R.id.iv_minus5:
                mYINSE_index--;
                if (mYINSE_index < mIndexMin) {
                    mYINSE_index = mGaoPin_indexMax;
                }
                getPresenter().setYINSEValueChange(mYINSE_index);
                break;
            case R.id.iv_plus1:
                mGaoPin_index++;
                if (mGaoPin_index > mGaoPin_indexMax) {
                    mGaoPin_index = mIndexMin;
                }
                getPresenter().setHfExtendValue(mGaoPin_index);
                break;
            case R.id.iv_plus2:
                mYaSuo_index++;
                if (mYaSuo_index > mYaSuo_indexMax) {
                    mYaSuo_index = mIndexMin;
                }
                getPresenter().setYseffectorValue(mYaSuo_index);
                break;
            case R.id.iv_plus3:
                mHuanRao_index++;
                if (mHuanRao_index > mHuanRao_indexMax) {
                    mHuanRao_index = mIndexMin;
                }
                getPresenter().setSurroundSoundValue(mHuanRao_index);
                break;
            case R.id.iv_plus4:
                mXiangDu_index++;
                if (mXiangDu_index > mXiangDu_indexMax) {
                    mXiangDu_index = mIndexMin;
                }
                getPresenter().setLoudnessValueChange(mXiangDu_index);
                break;
            case R.id.iv_plus5:
                mYINSE_index++;
                if (mYINSE_index > mYINSE_indexMax) {
                    mYINSE_index = mIndexMin;
                }
                getPresenter().setYINSEValueChange(mYINSE_index);
                break;
            default:
                break;
        }
    }

    @Override
    public void switchTheme(ThemeSwitchInfo info) {
        super.switchTheme(info);
    }

    //低音增强增益
    @Override
    public void onBassBoost(int value) {
        if (seekbarLeft != null && value <= seekbarLeft.getMax()) {
//            seekbarLeft.setProgress(value);
            TWEQ.updateScaleProgress(value,seekbarLeft);
            int laba = value/10;
            if(laba >= 12) laba = 12;
            if(laba <= 0) laba = 0;
            centerCar.notifyLabaValueChanged(laba,laba,laba,laba,laba);
        }
    }

    //低音增强频率
    @Override
    public void onBassFreq(int value) {
        if (value >= 0 && value < pickList.size()) {
            bassFreqFront.setSelected(pickList.get(value));
        }
    }

    boolean isFromUser;
    //高频扩展
    @Override
    public void onHfExtendValueChange(int value) {
        mGaoPin_index = value;
        if (tv_GaoPin != null) {
            if(!isFromUser) {
                tv_GaoPin.setText(mValue_Gaopins[value]);
            }
            new Handler().postDelayed(new Runnable() {
                @Override
                public void run() {
                    isFromUser = false;
                }
            },100);
        }
    }

    //压缩效果器
    @Override
    public void onYseffectorValueChange(int value) {
        mYaSuo_index = value;
        if (tv_YaSuo != null) {
            if(!isFromUser) {
                tv_YaSuo.setText(mValue_YaSuos[value]);
            }
            new Handler().postDelayed(new Runnable() {
                @Override
                public void run() {
                    isFromUser = false;
                }
            },100);
        }
    }

    //环绕音
    @Override
    public void onSurroundSoundValueChange(int value) {
        mHuanRao_index = value;
        if (tv_HuanRao != null) {
            if(!isFromUser) {
                tv_HuanRao.setText(mValue_Gaopins[value]);
            }
            new Handler().postDelayed(new Runnable() {
                @Override
                public void run() {
                    isFromUser = false;
                }
            },100);
        }
    }

    //响度
    @Override
    public void onLoudnessValueChange(int value) {
        mXiangDu_index = value;
        if (tv_XiangDu != null) {
            if(!isFromUser) {
                tv_XiangDu.setText(mValue_XiangDus[value]);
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
    public void onYINSE(int value) {
        mYINSE_index = value;
        tv_Yinse.setText(yinseValue[value]);
        tv_Yinse.setSelected(true);
    }
}
