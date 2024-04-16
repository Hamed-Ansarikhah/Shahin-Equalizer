package com.hooshafzar.shahineq.fragment.ak7604;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;

import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Scroller;
import android.widget.TextView;

import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;

import com.hooshafzar.shahineq.R;
import com.hooshafzar.shahineq.Utils.Constant;
import com.hooshafzar.shahineq.Utils.ResourceUtils;
import com.hooshafzar.shahineq.Utils.SharedPreferencesUtils;
import com.hooshafzar.shahineq.adapter.AK7604EqAdapter;
import com.hooshafzar.shahineq.adapter.AK7604ModePagerAdapter;
import com.hooshafzar.shahineq.presenter.ak7604.EQPresenter;
import com.hooshafzar.shahineq.theme.ThemeSwitchInfo;
import com.hooshafzar.shahineq.view.EQView;
import com.hooshafzar.shahineq.widget.AK7604EQGraphView;
import com.hooshafzar.shahineq.widget.AutoScrollViewPager;
import com.hooshafzar.shahineq.widget.CustomHorizontalScrollView;
import com.hooshafzar.shahineq.widget.AK7604QValueDialog;
import com.hooshafzar.shahineq.widget.EqScaleView;
import com.hooshafzar.shahineq.widget.ScaleInTransformer;
import com.hooshafzar.shahineq.widget.SparkView;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

/**
 * 均衡器、EQ
 *
 * @author HYH
 */
@SuppressLint("InflateParams")
public class Ak7604EQFragment extends BaseFragment<EQView, EQPresenter> implements
        EQView, OnClickListener, AK7604EqAdapter.onEqAdapterItemListener {

    private View mView;
    private ThemeSwitchInfo themeSwitchInfo;
//    public ModeDialog mModeDialog; //模式选择窗口界面
    private AK7604QValueDialog mAK7604QValueDialog;  //Q值窗口
    private TextView tv_mode; //点击选择EQ模式
    private TextView tv_default;
    private TextView tv_custom_mode;  //自定义模式TextView
    private AK7604EQGraphView mAK7604EQGraphView;  //自定义View顶部曲线
//    private AK7604EqAdapter mEqAdapter;
//    private RecyclerView recyclerview;
    private int current_mode;  //当前的模式
    private int mFirst_position = 0;  //默认RecyclerView的第一个可见位置
    private int eqValus[]; //EQ值
    private int qValus[];  //Q值
    private float mH_points[] = new float[250]; //eq进度的范围 0-24 总25个点坐标
    private float[] xValues; //顶部曲线上的点  X坐标   50=48+2  1-48跟是进度条 0和49是左右边界
    private float[] yValues; //顶部曲线上的点  Y坐标
	private boolean isQValueChanged;
	private int mEQGraphViewH;  //顶部曲线的高度
	private float space;  //进度条之间的间隔
    private ImageView iv_page_next,iv_page_prev;
    private CustomHorizontalScrollView scrollView; //顶部曲线
    private static final int mRVMaxSpeed = 500; //mRecyclerView最大滑动速度
    private ImageView iv_def,iv_def_mode1,iv_def_mode2,tv_def_ok,tv_def_no;
    private LinearLayout ll_custom_mode1,ll_custom_mode2,ll_custom_reset;
    private TextView tv_curstom_reset,tv_custom_mode1,tv_custom_mode2;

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
        mView = inflater.inflate(R.layout.fragment_eq_ak7604, null, false);
        return mView;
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
                View view2 = LayoutInflater.from(getActivity()).inflate(R.layout.eq_ak7604_16, null, false);
                ((LinearLayout) getView()).addView(view2);
                initView(v);
                getPresenter().onResume();
                if (themeSwitchInfo != null) {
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
         dismissCustomode();
        // TODO Auto-generated method stub
        super.onPause();
    }

    private void initView(View v) {
        tv_mode = (TextView) v.findViewById(R.id.tv_mode);
        tv_default = (TextView) v.findViewById(R.id.tv_default);
        tv_custom_mode = (TextView) v.findViewById(R.id.tv_custom_mode);
        iv_page_next = (ImageView) v.findViewById(R.id.iv_page_next);
        ResourceUtils.expandTouchArea(iv_page_next,10);
        iv_page_prev = (ImageView) v.findViewById(R.id.iv_page_prev);
        scrollView = (CustomHorizontalScrollView) v.findViewById(R.id.scrollView);
        xValues = new float[Constant.EQ_NUMBER_AK7602+2];
        yValues = new float[Constant.EQ_NUMBER_AK7602+2];
        iv_def = (ImageView) v.findViewById(R.id.iv_def);
        tv_def_ok = (ImageView) v.findViewById(R.id.tv_def_ok);
        tv_def_no = (ImageView) v.findViewById(R.id.tv_def_no);
        tv_curstom_reset = (TextView) v.findViewById(R.id.tv_curstom_reset);
        iv_def_mode1 = (ImageView) v.findViewById(R.id.iv_custom_mode1);
        iv_def_mode2 = (ImageView) v.findViewById(R.id.iv_custom_mode2);
        tv_custom_mode1 = (TextView) v.findViewById(R.id.tv_custom_mode1);
        tv_custom_mode2 = (TextView) v.findViewById(R.id.tv_custom_mode2);
        ll_custom_mode1 = (LinearLayout) v.findViewById(R.id.ll_custom_mode1);
        ll_custom_mode2 = (LinearLayout) v.findViewById(R.id.ll_custom_mode2);
        ll_custom_reset = (LinearLayout) v.findViewById(R.id.ll_custom_reset);
        setOnClickListener();
        initRecyclerview(v);
        initEQGraphView(v);
        initVpmodeView(v);
        initCanVas(v);
    }
    SparkView sparkView;
    //初始化顶部曲线以及Y坐标点
    private void initEQGraphView(View v) {
        mAK7604EQGraphView = (AK7604EQGraphView) v.findViewById(R.id.eq_graph);
        sparkView = (SparkView)v.findViewById(R.id.sv_scroll);
        sparkView.setTouchView(mAK7604EQGraphView);
		mEQGraphViewH = getActivity().getResources().getDimensionPixelSize(R.dimen.ak7604_mEQGraphViewH);
		space = getActivity().getResources().getDimensionPixelSize(R.dimen.tw_dp_w50);

		//初始化mH_points  0-24进度条的值 转化成曲线区域的Y坐标
        for (int i = 0; i < mH_points.length; i++) {
            mH_points[i] = (float) (i * mEQGraphViewH/(mH_points.length-10));
        }

        //监听recyclerview的滑动  滑动后曲线随之变化
//        if (recyclerview != null) {
//            recyclerview.addOnScrollListener(new RecyclerView.OnScrollListener() {
//                @Override
//                public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
//                    LinearLayoutManager layoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
//                    mFirst_position = layoutManager.findFirstVisibleItemPosition();
//                    final int offset = layoutManager.findViewByPosition(mFirst_position).getLeft();
//                    int x = (int) (mFirst_position*space-offset); //recyclerview滑动的距离
//                    scrollView.smoothScrollTo(x,0);
//                    scrollviewX = x;
//                    if(scrollviewX == recyclerView.getWidth()) {
//                        iv_page_prev.setVisibility(View.VISIBLE);
//                        iv_page_next.setVisibility(View.GONE);
//                    }else{
//                        iv_page_prev.setVisibility(View.GONE);
//                        iv_page_next.setVisibility(View.VISIBLE);
//                    }
//                    super.onScrolled(recyclerView, dx, dy);
//                }
//
//                @Override
//                public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
//                    super.onScrollStateChanged(recyclerView, newState);
//                }
//            });
//        }
    }

    /**
     * 初始化Recyclerview和适配器
     * Recyclerview占用内存过高，先屏蔽掉换成Rohm的
     * @param v
     */
    private void initRecyclerview(View v) {
//        recyclerview = (RecyclerView) v.findViewById(R.id.recyclerview);
//        mEqAdapter = new AK7604EqAdapter(getActivity(),recyclerview);
//        recyclerview.setItemViewCacheSize(10);
//        recyclerview.setVisibility(View.GONE);
//        LinearLayoutManager layoutManager = new LinearLayoutManager(getActivity());
//        layoutManager.setOrientation(LinearLayoutManager.HORIZONTAL);
//        layoutManager.setRecycleChildrenOnDetach(true);
//        recyclerview.setLayoutManager(layoutManager);
//        recyclerview.setAdapter(mEqAdapter);
//        setMaxFlingVelocity(recyclerview, mRVMaxSpeed);
//        mEqAdapter.setSeekBarProgressChanged(this);
//        ((DefaultItemAnimator) recyclerview.getItemAnimator()).setSupportsChangeAnimations(false);

        eq48Layout1 = (LinearLayout) v.findViewById(R.id.ak7604_48_group);
//        eq48Layout1.setVisibility(View.GONE);
        for (int i = 0; i < eq48Layout1.getChildCount(); i++) {
            final View child = eq48Layout1.getChildAt(i);
            if (child instanceof EqScaleView) {
                ((EqScaleView) child).setMaxValue(240);
                ((EqScaleView) child)
                        .setValueChangeListener(new EqScaleView.OnValueChangeListener() {
                            @Override
                            public void onValueChanged(EqScaleView scaleView,int frequencyType, int value, int index,
                                                       int mQPosi, int freq_HZ, boolean fromUser) {
                                if(current_mode != 0) return;
                                if (fromUser) {
                                    getPresenter().setEqChange(frequencyType,value+2,index, mQPosi, freq_HZ,false);
                                    //动手调节一个点的时候让左右的两个点也记录成拐点,并本地保存自定义值
                                    if((frequencyType - 1)*3 + index  >= 0) {
                                        SharedPreferencesUtils.setBooleanPref(getActivity(), Constant.AK7604TOUCHINDEX+ ((frequencyType - 1) * 3 + index) + "", true);
                                    }
                                    SharedPreferencesUtils.setBooleanPref(getActivity(),Constant.AK7604TOUCHINDEX+ ((frequencyType - 1)*3 + index + 1)  + "",true);
                                    if((frequencyType - 1)*3 + index +2 < 48) {
                                        SharedPreferencesUtils.setBooleanPref(getActivity(),Constant.AK7604TOUCHINDEX+ ((frequencyType - 1)*3 + index + 2)  + "",true);
                                    }
                                    int custom_mode_selector = SharedPreferencesUtils.getIntPref(getActivity(),Constant.AK7604CurrentSelector,0);
                                    eqValus[(frequencyType - 1)*3 + index] = value+2;
                                    qValus[(frequencyType - 1)*3 + index] = mQPosi;
                                    onEqValueChange(eqValus,qValus);
//                                    mAK7604EQGraphView.notifyGraphChanged(xValues,  yValues);//更新曲线
                                    if(current_mode == 0) {
                                        SharedPreferencesUtils.setIntArrPref(getActivity(),
                                                custom_mode_selector == 1 ? Constant.AK7604customValues : Constant.AK7604customValues2, eqValus);
                                        SharedPreferencesUtils.setIntArrPref(getActivity(),  custom_mode_selector == 1 ? Constant.AK7604customQValues:Constant.AK7604customQValues2 , qValus);
                                    }
                                }
                            }
                        });
                EqScaleView eqScaleView = (EqScaleView)child;
                eqScaleView.setTitle(Constant.eqTitles_48[i],Constant.eqTitles_48_hz[i]);
            }
        }
        scrollView2 = (CustomHorizontalScrollView) v.findViewById(R.id.scrollView2);
        scrollView2.setScrollViewListener(new CustomHorizontalScrollView.ScrollViewListener() {
            @Override
            public void onScrollChanged(int offset, boolean fromUser) {
                scrollView.smoothScrollTo(offset,0);
                scrollviewX = offset;
                if(scrollviewX >= (scrollView2.getWidth() - getResources().getDimension(R.dimen.tw_dp_w40)*2)) {
                    iv_page_prev.setVisibility(View.VISIBLE);
                    iv_page_next.setVisibility(View.GONE);
                }else{
                    iv_page_prev.setVisibility(View.GONE);
                    iv_page_next.setVisibility(View.VISIBLE);
                }
            }
        });

    }
    LinearLayout eq48Layout1;
    CustomHorizontalScrollView scrollView2;

    //注册点击事件
    private void setOnClickListener() {
        tv_mode.setOnClickListener(this);
        tv_default.setOnClickListener(this);
        tv_custom_mode.setOnClickListener(this);
        iv_page_prev.setOnClickListener(this);
        iv_page_next.setOnClickListener(this);
        tv_def_ok.setOnClickListener(this);
        tv_def_no.setOnClickListener(this);
        iv_def_mode1.setOnClickListener(this);
        iv_def_mode2.setOnClickListener(this);
        ll_custom_mode1.setOnClickListener(this);
        ll_custom_mode2.setOnClickListener(this);
        //顶部曲线禁止滑动
        scrollView.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return mAK7604EQGraphView.dispatchTouchEvent(motionEvent);
            }
        });
    }

    //控制recyclerview滑动速度
    private void setMaxFlingVelocity(RecyclerView recycleview, int velocity) {
        try {
            Field field = recycleview.getClass().getDeclaredField("mMaxFlingVelocity");
            field.setAccessible(true);
            field.set(recycleview, velocity);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //返回EQ模式
    @Override
    public void onEqMode(int mode) {
        // TODO Auto-generated method stub
        if (mode >= 6) {
            mode -= 5;
        } else {
            mode -= 1;
            mode = mode < 6 ? 0 : mode;
        }
        current_mode = mode;
        if(sparkView != null) sparkView.setCurrentMode(current_mode);
        SharedPreferencesUtils.setIntPref(getActivity(),Constant.AK7604Currentmode,current_mode);
    }

    @Override
    public void onEqValueChange(byte[] obj) {
    }

    @Override
    public void onEqValueChange(int[] obj) {
    }

    //场景模式和自定义模式 选中光标切换
    public void ChangedModeUI(int mode) {
        if (mode != 0) {
            tv_mode.setText(getString(R.string.scene_mode_drama) + ":" + getString(Constant.mEQMode_7602[mode - 1]));
            tv_mode.setTextColor(getActivity().getColor(R.color.selecte_color));
            tv_custom_mode.setTextColor(getActivity().getColor(R.color.noselecte_color));
        }else{
            tv_mode.setText(getString(R.string.scene_mode_drama));
            tv_mode.setTextColor(getActivity().getColor(R.color.noselecte_color));
            tv_custom_mode.setTextColor(getActivity().getColor(R.color.selecte_color));
            int custom_mode_selector = SharedPreferencesUtils.getIntPref(getActivity(),Constant.AK7604CurrentSelector,0);
            tv_custom_mode.setText(custom_mode_selector == 1 ? getResources().getString(R.string.custom_mode2) : getResources().getString(R.string.custom_mode1));
            tv_custom_mode1.setTextColor(custom_mode_selector == 1 ? getActivity().getColor(R.color.noselecte_color) : getActivity().getColor(R.color.selecte_color));
            tv_custom_mode2.setTextColor(custom_mode_selector == 1 ? getActivity().getColor(R.color.selecte_color) : getActivity().getColor(R.color.noselecte_color) );
        }
    }

    //EQ进度值改变
    @RequiresApi(api = Build.VERSION_CODES.M)
    @Override
    public void onEqValueChange(int[] obj, int[] qValues) {
        ChangedModeUI(current_mode);
        eqValus = obj;
        qValus = qValues;
		xValues = getValuesX(0);//获取曲线的X坐标
		yValues = getValuesY();//获取曲线的Y坐标

        mAK7604EQGraphView.notifyGraphChanged(xValues,  yValues);//更新曲线

//        if (!isQValueChanged) { //滑动Q值的时候 不需要整体刷新
//            mEqAdapter.notifyDataSetChanged(eqValus, qValus, mAK7604EQGraphView, current_mode);
//            mEqAdapter.setFromUser(false);
//        }
        isQValueChanged = false;

        if(current_mode != 0){
            for (int i = 0; i < xValues.length; i++) {
                SharedPreferencesUtils.setBooleanPref(getActivity(),Constant.AK7604TOUCHINDEX+i,false);
            }
        }

        for (int i=0;i<eqValus.length;i++){
            EqScaleView eqScaleView = (EqScaleView)eq48Layout1.getChildAt(i);
            eqScaleView.setValue(eqValus[i]-2, qValues[i],false);
        }
    }

    //获取曲线上的x坐标
	private float[] getValuesX(int offset) {
		for (int i = 0; i < xValues.length; i++) {
			xValues[i] = space*i+offset-4;
		}
		return xValues;
	}

	//获取曲线上的Y坐标
	private float[] getValuesY() {
		for (int i = 1; i < yValues.length-1; i++) {//获取1-48跟进度条Y的值   0和49固定的
			yValues[i] = getY(eqValus[i-1]);
		}
        yValues[0] = yValues[1]; //默认12
        yValues[yValues.length-1] =  yValues[yValues.length-2];
        return yValues;
	}

	//mH_points已经存储了25个Y的坐标   对应0-24进度   进度值为0时Y值最大  进度值24时  Y值为0
	private float getY(int i) {
        try {
            return mH_points[mH_points.length - 10 - i];
        }catch (Exception e){
            return 0;
        }
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void switchTheme(ThemeSwitchInfo info) {
        super.switchTheme(info);
        themeSwitchInfo = info;
        setEQResouce(info);
    }

    //暂时不支持主题切换
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void setEQResouce(ThemeSwitchInfo info) {
    }

    //点击事件
    @RequiresApi(api = Build.VERSION_CODES.M)
    @SuppressLint("ResourceAsColor")
    @Override
    public void onClick(View view) {
        mModeHandler.removeMessages(NOTIFY_MODE_VIEW);
        switch (view.getId()) {
            case R.id.iv_custom_mode1:
                SharedPreferencesUtils.setIntPref(getActivity(),Constant.AK7604CurrentSelector,0);
                ChangedModeUI(0);
                tv_curstom_reset.setText(getString(R.string.ak7604_isdef1));
                ll_custom_reset.setVisibility(View.VISIBLE);
                getPresenter().notifyCustomMode(0);
                break;
            case R.id.iv_custom_mode2:
                SharedPreferencesUtils.setIntPref(getActivity(),Constant.AK7604CurrentSelector,1);
                ChangedModeUI(0);
                tv_curstom_reset.setText(getString(R.string.ak7604_isdef2));
                ll_custom_reset.setVisibility(View.VISIBLE);
                getPresenter().notifyCustomMode(1);
                break;
            case R.id.ll_custom_mode1:
                SharedPreferencesUtils.setIntPref(getActivity(),Constant.AK7604CurrentSelector,0);
                ChangedModeUI(0);
                getPresenter().notifyCustomMode(0);
                break;
            case R.id.ll_custom_mode2:
                SharedPreferencesUtils.setIntPref(getActivity(),Constant.AK7604CurrentSelector,1);
                ChangedModeUI(0);
                getPresenter().notifyCustomMode(1);
                break;
            case R.id.tv_def_ok:
                ChangedModeUI(0);
                getPresenter().setEQDefaut();
                dismissCustomode();
                break;
            case R.id.tv_def_no:
                 dismissCustomode();
                break;
            case R.id.ll_custom_selector:
                 dismissCustomode();
                break;
            case R.id.tv_custom_mode:
                getPresenter().setEQMode(1);
                tv_mode.setText(getString(R.string.scene_mode_drama));
                tv_mode.setTextColor(getActivity().getColor(R.color.noselecte_color));
                tv_custom_mode.setTextColor(getActivity().getColor(R.color.selecte_color));
                ll_custom_selector.setVisibility(ll_custom_selector.getVisibility() == View.VISIBLE ? View.GONE : View.VISIBLE);
                iv_def.getDrawable().setLevel(ll_custom_selector.getVisibility() == View.VISIBLE ? 1 : 0);
                break;
            case R.id.tv_default:
                getPresenter().setEQDefaut2();
                dismissCustomode();
                break;
            case R.id.iv_page_next:
//                recyclerview.smoothScrollToPosition(eqValus.length - 1);
                scrollView2.smoothScrollTo(scrollView2.getWidth(),0);
                break;
            case R.id.iv_page_prev:
//                recyclerview.smoothScrollToPosition(0);
                scrollView2.smoothScrollTo(0,0);
                break;
            case R.id.tv_mode:
                ll_custom_selector.setVisibility(View.GONE);
                ll_mode.setVisibility(ll_mode.getVisibility() == View.VISIBLE ? View.GONE : View.VISIBLE);
                if(ll_mode.getVisibility() == View.VISIBLE ) {
                    if(vp_mode.getCurrentItem() == 0) {
                        vp_mode.setCurrentItem(799 + current_mode);
                    }else{
                        mModeHandler.removeMessages(NOTIFY_MODE_VIEW);
                        mModeHandler.sendEmptyMessageDelayed(NOTIFY_MODE_VIEW,500);
                    }
                    showMode(true);
                }
                break;
            case R.id.ll_mode:
                 dismissCustomode();
                break;
        }
    }

    //滑动进度条时 回调
    @Override
    public void onSeekBarStopTrackingTouch(int frequencyType, int value, int mQPosi, int index, int freq_HZ, boolean fromUser) {
        if (fromUser) {
            if(mQPosi == 0) mQPosi = 22;
            getPresenter().setEqChange(frequencyType, value, index, mQPosi, freq_HZ,false);
            //动手调节一个点的时候让左右的两个点也记录成拐点
            if((frequencyType - 1)*3 + index  >= 0) {
                SharedPreferencesUtils.setBooleanPref(getActivity(), Constant.AK7604TOUCHINDEX+ ((frequencyType - 1) * 3 + index) + "", true);
            }
            SharedPreferencesUtils.setBooleanPref(getActivity(),Constant.AK7604TOUCHINDEX+ ((frequencyType - 1)*3 + index + 1)  + "",true);
            if((frequencyType - 1)*3 + index +2 < 48) {
                SharedPreferencesUtils.setBooleanPref(getActivity(), Constant.AK7604TOUCHINDEX+ ((frequencyType - 1) * 3 + index + 2) + "", true);
            }
        }
    }

    //单纯的更新曲线  不发eq增益值
    @Override
    public void onSeekBarProgressChanged(int position,int i) {
        if(current_mode != 0) {//不是自定义模式的时候滑动直接切换到自定义模式并记录当前模式的值
            SharedPreferencesUtils.setIntArrPref(getActivity(), Constant.AK7604customValues, EQPresenter.modeValues_eq_48[current_mode]);
            getPresenter().setEQMode(1);
        }
        xValues = getValuesX(0);
        yValues = getValuesY();
        yValues[position+1] = getY(i);
        mAK7604EQGraphView.notifyGraphChanged(xValues, yValues);
    }

    //滑动Q
    // 值窗口  回调
    @Override
    public void onClickQValue(final int frequencyType, final int value, int mQPosi, final int index, final int freq_HZ, boolean fromUser, final int position) {
        mAK7604QValueDialog = AK7604QValueDialog.make(getActivity(), new AK7604QValueDialog.onQValueListener() {
            @Override
            public void setQValue(int qValue) {
                isQValueChanged = true;
                getPresenter().setEqChange(frequencyType, value, index, qValue, freq_HZ,false);
//                mEqAdapter.notifyDataSetChanged(qValue, position);
            }
        }, position - mFirst_position, mQPosi);
        mAK7604QValueDialog.show();
    }

    public LinearLayout ll_mode;
    public RelativeLayout ll_custom_selector;
    private AutoScrollViewPager vp_mode;
    private AK7604ModePagerAdapter modeAdapter;
    private LinearLayout ll_vp_left, ll_vp_right, ll_vp_left_left, ll_vp_right_right;
    private void initVpmodeView(View view) {
        vp_mode = (AutoScrollViewPager) view.findViewById((R.id.vp_mode));
        ll_mode = (LinearLayout) view.findViewById(R.id.ll_mode);
        ll_vp_left = (LinearLayout) view.findViewById(R.id.ll_vp_left);
        ll_vp_right = (LinearLayout) view.findViewById(R.id.ll_vp_right);
        ll_vp_left_left = (LinearLayout) view.findViewById(R.id.ll_vp_left_left);
        ll_vp_right_right = (LinearLayout) view.findViewById(R.id.ll_vp_right_right);
        ll_custom_selector =  (RelativeLayout) view.findViewById(R.id.ll_custom_selector);
        ll_custom_selector.setOnClickListener(this);
        int pageWidth = (int)getResources().getDimension(R.dimen.tw_dp_w250);
        final LinearLayout.LayoutParams viewPagerPara = new LinearLayout.LayoutParams(pageWidth, pageWidth);
        vp_mode.setInterval(3000);
        vp_mode.setPageMargin(-20);
        vp_mode.setLayoutParams(viewPagerPara);
        vp_mode.setOffscreenPageLimit(8);
        vp_mode.addOnPageChangeListener(onPageChangeListener);
        vp_mode.setPageTransformer(true, new ScaleInTransformer());
        ll_mode.setOnTouchListener(new View.OnTouchListener() {
            float x;
            float StartX;
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                x = event.getRawX();
                switch (event.getAction()) {
                    case MotionEvent.ACTION_DOWN:
                        StartX = x;
                        // 获取相对View的坐标，即以此View左上角为原点
                        break;
                    case MotionEvent.ACTION_MOVE:
                        break;
                    case MotionEvent.ACTION_UP:
                        //关键部分：移动距离较小，视为onclick点击行为
                        if (Math.abs(x - StartX) < 1.5) {
                            ll_mode.setVisibility(View.GONE);
                            return true;
                        }
                        break;
                }
                return vp_mode.dispatchTouchEvent(event);
            }
        });
        modeAdapter = new AK7604ModePagerAdapter(this.getActivity());
        vp_mode.setAdapter(modeAdapter);
        int mode = SharedPreferencesUtils.getIntPref(getActivity(),Constant.AK7604Currentmode,0);
        if(mode != 0) {
            vp_mode.setCurrentItem(799 + mode);
        }
        try {
            Field field = ViewPager.class.getDeclaredField("mScroller");
            field.setAccessible(true);
            FixedSpeedScroller scroller = new FixedSpeedScroller(vp_mode.getContext(),
                    new AccelerateInterpolator());
            field.set(vp_mode, scroller);
            scroller.setmDuration(100);
        } catch (Exception e) {}
    }

    private void showMode(boolean isShow){//3秒后自动消失
        if(isShow) {
            ll_mode.setVisibility(View.VISIBLE);
        }
        mModeHandler.removeMessages(DISMISS_MODE_VIEW);
        mModeHandler.sendEmptyMessageDelayed(DISMISS_MODE_VIEW,3000);
    }

    private static final int DISMISS_MODE_VIEW = 0xff233;
    private static final int NOTIFY_MODE_VIEW = 0xff234;
    Handler mModeHandler = new Handler(){
        @Override
        public void handleMessage(Message msg) {
            super.handleMessage(msg);
            switch (msg.what) {
                case DISMISS_MODE_VIEW:
                    ll_mode.setVisibility(View.GONE);
                    break;
                case NOTIFY_MODE_VIEW://同步MODE滑动操作
                    getPresenter().setEQMode(mCurrentposition % 8 + 6);
                    tv_mode.setTextColor(getActivity().getResources().getColor(R.color.selecte_color));
                    tv_custom_mode.setTextColor(getActivity().getResources().getColor(R.color.noselecte_color));
                    modeAdapter.setCurrentPostion(mCurrentposition);
                    break;
            }
        }
    };

    public class FixedSpeedScroller extends Scroller {
        private int mDuration = 1500;
        public FixedSpeedScroller(Context context) {
            super(context);
        }
        public FixedSpeedScroller(Context context, Interpolator interpolator) {
            super(context, interpolator);
        }
        @Override
        public void startScroll(int startX, int startY, int dx, int dy, int duration) {
            // Ignore received duration, use fixed one instead
            super.startScroll(startX, startY, dx, dy, mDuration);
        }
        @Override
        public void startScroll(int startX, int startY, int dx, int dy) {
            // Ignore received duration, use fixed one instead
            super.startScroll(startX, startY, dx, dy, mDuration);
        }
        public void setmDuration(int time) {
            mDuration = time;
        }
        public int getmDuration() {
            return mDuration;
        }
    }

    private int mCurrentposition = 0;
    /**
     * MODE viewpager翻页监听
     */
    ViewPager.OnPageChangeListener onPageChangeListener = new ViewPager.OnPageChangeListener() {
        float x;
        float StartX;
        @Override
        public void onPageSelected(final int position) {
            ll_mode.invalidate();
            ll_vp_right.setOnTouchListener(new View.OnTouchListener() {
                @Override
                public boolean onTouch(View v, MotionEvent event) {
                    x = event.getRawX();
                    switch (event.getAction()) {
                        case MotionEvent.ACTION_DOWN:
                            StartX = x;
                            // 获取相对View的坐标，即以此View左上角为原点
                            break;
                        case MotionEvent.ACTION_UP:
                            //关键部分：移动距离较小，视为onclick点击行为
                            if (Math.abs(x - StartX) < 1.5) {
                                vp_mode.setCurrentItem(vp_mode.getCurrentItem() + 1);
                                return true;
                            }
                            break;
                    }
                    return vp_mode.dispatchTouchEvent(event);
                }
            });
            ll_vp_left.setOnTouchListener(new View.OnTouchListener() {
                @Override
                public boolean onTouch(View v, MotionEvent event) {
                    x = event.getRawX();
                    switch (event.getAction()) {
                        case MotionEvent.ACTION_DOWN:
                            StartX = x;
                            // 获取相对View的坐标，即以此View左上角为原点
                            break;
                        case MotionEvent.ACTION_UP:
                            //关键部分：移动距离较小，视为onclick点击行为
                            if (Math.abs(x - StartX) < 1.5) {
                                vp_mode.setCurrentItem(vp_mode.getCurrentItem() - 1);
                                return true;
                            }
                            break;
                    }
                    return vp_mode.dispatchTouchEvent(event);
                }
            });

            ll_vp_left_left.setOnTouchListener(new View.OnTouchListener() {
                @Override
                public boolean onTouch(View v, MotionEvent event) {
                    x = event.getRawX();
                    switch (event.getAction()) {
                        case MotionEvent.ACTION_DOWN:
                            StartX = x;
                            // 获取相对View的坐标，即以此View左上角为原点
                            break;
                        case MotionEvent.ACTION_UP:
                            //关键部分：移动距离较小，视为onclick点击行为
                            if (Math.abs(x - StartX) < 1.5) {
                                vp_mode.setCurrentItem(vp_mode.getCurrentItem() - 2);
                                return true;
                            }
                            break;
                    }
                    return vp_mode.dispatchTouchEvent(event);
                }
            });

            ll_vp_right_right.setOnTouchListener(new View.OnTouchListener() {
                @Override
                public boolean onTouch(View v, MotionEvent event) {
                    x = event.getRawX();
                    switch (event.getAction()) {
                        case MotionEvent.ACTION_DOWN:
                            StartX = x;
                            // 获取相对View的坐标，即以此View左上角为原点
                            break;
                        case MotionEvent.ACTION_UP:
                            //关键部分：移动距离较小，视为onclick点击行为
                            if (Math.abs(x - StartX) < 1.5) {
                                vp_mode.setCurrentItem(vp_mode.getCurrentItem() + 2);
                                return true;
                            }
                            break;
                    }
                    return vp_mode.dispatchTouchEvent(event);
                }
            });
            mCurrentposition = position;
            mModeHandler.removeMessages(NOTIFY_MODE_VIEW);
            mModeHandler.sendEmptyMessageDelayed(NOTIFY_MODE_VIEW,300);
            showMode(false);
        }

        @Override
        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            showMode(false);
        }

        @Override
        public void onPageScrollStateChanged(int arg0) {
            showMode(false);
        }
    };

    float startx = 0f;
    float starty = 0f;
    float endx = 0f;
    float endy = 0f;
    Map<Integer, Integer> changeMap = new HashMap<Integer,Integer>();//记录滑动EQ改变值

    /**
     * 想
     */
    private class Send_To_MCU_Task extends AsyncTask<Map<Integer, Integer>, String, String> {
        protected String doInBackground(Map<Integer, Integer>... params) {
            try {
                for (Map.Entry<Integer, Integer> entry : params[0].entrySet()) {
                    int i = entry.getKey();
                    Integer value = entry.getValue();
                    SharedPreferencesUtils.setBooleanPref(getActivity(),Constant.AK7604TOUCHINDEX+i,false);//去掉手动记录的锚点
                    getPresenter().setEqChange(i / 3 + 1, value, i % 3, getPresenter().eq_QValues_48[i], Constant.eqTitles_48_hz[i], false);
                    int custom_mode_selector = SharedPreferencesUtils.getIntPref(getActivity(),Constant.AK7604CurrentSelector,0);
                    SharedPreferencesUtils.setIntArrPref(getActivity(), custom_mode_selector ==1 ? Constant.AK7604customValues :Constant.AK7604customValues2, eqValus);
                }
            }catch (Exception e){}
            return null;
        }
    }

    private void initCanVas(View v){
        mAK7604EQGraphView.setOnTouchListener(new View.OnTouchListener() {
            public boolean onTouch(View view, MotionEvent motionEvent) {
                try{
                    if(current_mode != 0) {//不是自定义模式的时候滑动直接切换到自定义模式并记录当前模式的值
                        current_mode = 0;
                        ChangedModeUI(0);
                        int custom_mode_selector = SharedPreferencesUtils.getIntPref(getActivity(),Constant.AK7604CurrentSelector,0);
                        SharedPreferencesUtils.setIntArrPref(getActivity(), custom_mode_selector ==1 ? Constant.AK7604customValues :Constant.AK7604customValues2, eqValus);
                        getPresenter().notifyCustomMode(1);
                    }
                switch(motionEvent.getAction()) {
                    case MotionEvent.ACTION_DOWN:
                        changeMap.clear();
                        startx = motionEvent.getX();
                        starty = motionEvent.getY();
                        break;
                    case MotionEvent.ACTION_UP:
                        time = 0;
                        onEqValueChange(eqValus,qValus);
                        new Send_To_MCU_Task().execute(changeMap);
                    case MotionEvent.ACTION_MOVE:
                        endx = motionEvent.getX();
                        endy = motionEvent.getY();
                        startx = endx;
                        starty = endy;
                        if(endx < 1500) endx = endx + scrollviewX;
                        int i = (int)endx / (int)space;
                        if(i > 47 || i < 0) return true;
                        eqValus[i] = 250 - (int)endy*250/(int)getResources().getDimension(R.dimen.ak7604_mEQGraphViewH);
                        if(eqValus[i] > 240) eqValus[i] = 240;
                        if(eqValus[i] < 0) eqValus[i] = 0;
                            if (System.currentTimeMillis() - time <= 500) {//丢失数据增添
                                if (i - oldI <= -2) {//左滑丢失数据增添
                                    for (int q = 0; q < oldI - i - 1; q++) {
                                        eqValus[oldI - q - 1] = eqValus[oldI] + ((eqValus[i] - eqValus[oldI])/(oldI - i)*(q+1));
                                            changeMap.put((oldI - q - 1),eqValus[oldI - q - 1]);
                                    }
                                } else if (i - oldI >= 2) {//右滑丢失数据增添
                                    for (int q = 0; q < i - oldI - 1; q++) {
                                        eqValus[oldI + q + 1] = eqValus[oldI] + ((eqValus[i] - eqValus[oldI])/(i - oldI)*(q+1));
                                            changeMap.put((oldI + q + 1), eqValus[oldI + q + 1]);
                                    }
                                }
                            }
                        xValues = getValuesX(0);
                        yValues = getValuesY();
                        oldI = i;
                        changeMap.put(i, eqValus[i]);
                        time =  motionEvent.getAction() == MotionEvent.ACTION_UP ? 0 : System.currentTimeMillis();
                        break;
                    case MotionEvent.ACTION_CANCEL:
                        break;
                    default:
                        break;
                }
                }catch (Exception e){
                }
                return true;
            }
        });
    }
    private int scrollviewX = 0;

    private long time = 0;
    private int oldI = 0;

    private void  dismissCustomode() {
        try {
            ll_mode.setVisibility(View.GONE);
            ll_custom_reset.setVisibility(View.GONE);
            ll_custom_selector.setVisibility(View.GONE);
            iv_def.getDrawable().setLevel(0);
        }catch (Exception e){}
    }
}
