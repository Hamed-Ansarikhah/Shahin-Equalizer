package com.hooshafzar.shahineq.fragment.ak7602;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSnapHelper;
import androidx.recyclerview.widget.RecyclerView;

import com.hooshafzar.shahineq.R;
import com.hooshafzar.shahineq.Utils.Constant;
import com.hooshafzar.shahineq.Utils.ResourceUtils;
import com.hooshafzar.shahineq.adapter.EqAdapter;
import com.hooshafzar.shahineq.presenter.ak7602.EQPresenter;
import com.hooshafzar.shahineq.theme.ThemeSwitchInfo;
import com.hooshafzar.shahineq.view.EQView;
import com.hooshafzar.shahineq.widget.AK7602EQGraphView;
import com.hooshafzar.shahineq.widget.CustomHorizontalScrollView;
import com.hooshafzar.shahineq.widget.ModeDialog;
import com.hooshafzar.shahineq.widget.QValueDialog;
import com.hooshafzar.shahineq.widget.Workspace;

import java.lang.reflect.Field;

/**
 * 均衡器、EQ
 *
 * @author HYH
 */
@SuppressLint("InflateParams")
public class Ak7602EQFragment extends BaseFragment<EQView, EQPresenter> implements
        EQView, OnClickListener, EqAdapter.onEqAdapterItemListener {

    private View mView;
    private ThemeSwitchInfo themeSwitchInfo;
    public ModeDialog mModeDialog; //模式选择窗口界面
    private QValueDialog mQValueDialog;  //Q值窗口
    private TextView tv_mode; //点击选择EQ模式
    private TextView tv_default;
    private TextView tv_custom_mode;  //自定义模式TextView
    private AK7602EQGraphView mAK7602EQGraphView;  //自定义View顶部曲线
    private EqAdapter mEqAdapter;
    private RecyclerView recyclerview;
    private int current_mode;  //当前的模式
    private int mFirst_position = 0;  //默认RecyclerView的第一个可见位置
    private int mLast_position = 15;    //默认RecyclerView的最后一个可见位置
    private int eqValus[]; //EQ值
    private int qValus[];  //Q值
    private float mH_points[] = new float[25]; //eq进度的范围 0-24 总25个点坐标
    private float[] xValues; //顶部曲线上的点  X坐标   50=48+2  1-48跟是进度条 0和49是左右边界
    private float[] yValues; //顶部曲线上的点  Y坐标
	private boolean isQValueChanged;
	private int mEQGraphViewH;  //顶部曲线的高度
	private float space;  //进度条之间的间隔
    private ImageView iv_page_next,iv_page_prev;
    private CustomHorizontalScrollView scrollView; //顶部曲线
    private static final int mRVMaxSpeed = 500; //mRecyclerView最大滑动速度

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
        mView = inflater.inflate(R.layout.fragment_eq_ak7602, null, false);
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
                View view2 = LayoutInflater.from(getActivity()).inflate(R.layout.eq_ak7602_16, null, false);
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
        // TODO Auto-generated method stub
        super.onPause();
    }

    private Workspace mWorkspace;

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
        mEqWidth = getResources().getDisplayMetrics().widthPixels;
        setOnClickListener();
        initRecyclerview(v);
        initEQGraphView(v);
    }
    private int mEqWidth;
    //初始化顶部曲线以及Y坐标点
    private void initEQGraphView(View v) {
        mAK7602EQGraphView = (AK7602EQGraphView) v.findViewById(R.id.eq_graph);
		mEQGraphViewH = getActivity().getResources().getDimensionPixelSize(R.dimen.tw_dp_w204);
		space = getActivity().getResources().getDimensionPixelSize(R.dimen.tw_dp_w80);

		//初始化mH_points  0-24进度条的值 转化成曲线区域的Y坐标
        for (int i = 0; i < mH_points.length; i++) {
            mH_points[i] = (float) (i * mEQGraphViewH/(mH_points.length-1));
        }

        //监听recyclerview的滑动  滑动后曲线随之变化
        if (recyclerview != null) {
            recyclerview.addOnScrollListener(new RecyclerView.OnScrollListener() {
                @Override
                public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                    LinearLayoutManager layoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
                    mFirst_position = layoutManager.findFirstVisibleItemPosition();
                    mLast_position = layoutManager.findLastVisibleItemPosition();
                    final int offset = layoutManager.findViewByPosition(mFirst_position).getLeft();
                    int x = (int) (mFirst_position*space-offset); //recyclerview滑动的距离
                    scrollView.smoothScrollTo(x,0);
                    super.onScrolled(recyclerView, dx, dy);
                }

                @Override
                public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
                    super.onScrollStateChanged(recyclerView, newState);
                }
            });
        }
    }

    //初始化Recyclerview和适配器
    private void initRecyclerview(View v) {
        recyclerview = (RecyclerView) v.findViewById(R.id.recyclerview);
        mEqAdapter = new EqAdapter(getActivity(),recyclerview);
        LinearLayoutManager layoutManager = new LinearLayoutManager(getActivity());
        layoutManager.setOrientation(LinearLayoutManager.HORIZONTAL);
        recyclerview.setLayoutManager(layoutManager);
        recyclerview.setAdapter(mEqAdapter);
        LinearSnapHelper helper = new LinearSnapHelper(); //可以让RecyclerView滚动停止时相应的Item停留中间位置
        helper.attachToRecyclerView(recyclerview);
        setMaxFlingVelocity(recyclerview, mRVMaxSpeed);
        mEqAdapter.setSeekBarProgressChanged(this);
        ((DefaultItemAnimator) recyclerview.getItemAnimator()).setSupportsChangeAnimations(false);
    }

    //注册点击事件
    private void setOnClickListener() {
        tv_mode.setOnClickListener(this);
        tv_default.setOnClickListener(this);
        tv_custom_mode.setOnClickListener(this);
        iv_page_prev.setOnClickListener(this);
        iv_page_next.setOnClickListener(this);

        //顶部曲线禁止滑动
        scrollView.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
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
    }

    @Override
    public void onEqValueChange(byte[] obj) {
    }

    @Override
    public void onEqValueChange(int[] obj) {
    }

    //场景模式和自定义模式 选中光标切换
    @RequiresApi(api = Build.VERSION_CODES.M)
    @SuppressLint("ResourceAsColor")
    public void ChangedModeUI() {
        if (current_mode != 0) {
            tv_mode.setText(getString(R.string.scene_mode_drama) + ":" + getString(Constant.mEQMode_7602[current_mode - 1]));
            tv_mode.setTextColor(getActivity().getColor(R.color.selecte_color));
            tv_custom_mode.setTextColor(getActivity().getColor(R.color.noselecte_color));
        }else{
            tv_mode.setText(getString(R.string.scene_mode_drama));
            tv_mode.setTextColor(getActivity().getColor(R.color.noselecte_color));
            tv_custom_mode.setTextColor(getActivity().getColor(R.color.selecte_color));
        }
    }

    //EQ进度值改变
    @RequiresApi(api = Build.VERSION_CODES.M)
    @Override
    public void onEqValueChange(int[] obj, int[] qValues) {
        ChangedModeUI();
        eqValus = obj;
        qValus = qValues;

		xValues = getValuesX(0);//获取曲线的X坐标
		yValues = getValuesY();//获取曲线的Y坐标
        mAK7602EQGraphView.notifyGraphChanged(xValues, yValues);//更新曲线

        if (!isQValueChanged) { //滑动Q值的时候 不需要整体刷新
            mEqAdapter.notifyDataSetChanged(eqValus, qValus, mAK7602EQGraphView, current_mode);
            mEqAdapter.setFromUser(false);
        }
        isQValueChanged = false;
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
		yValues[0] = getY(12); //默认12
        yValues[yValues.length-1] = getY(12);
		return yValues;
	}

	//mH_points已经存储了25个Y的坐标   对应0-24进度   进度值为0时Y值最大  进度值24时  Y值为0
	private float getY(int i) {
        return mH_points[mH_points.length - 1 - i];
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
        switch (view.getId()) {
            case R.id.tv_custom_mode:
                getPresenter().setEQMode(1);
                tv_mode.setText(getString(R.string.scene_mode_drama));
                tv_mode.setTextColor(getActivity().getColor(R.color.noselecte_color));
                tv_custom_mode.setTextColor(getActivity().getColor(R.color.selecte_color));
                break;
            case R.id.tv_default:
                getPresenter().setEQDefaut();
                getPresenter().setEQMode(1);
                break;
            case R.id.iv_page_next:
                recyclerview.smoothScrollToPosition(mLast_position+5);
                break;
            case R.id.iv_page_prev:
                recyclerview.scrollToPosition(mFirst_position-5);
                break;
            case R.id.tv_mode:
                mModeDialog = ModeDialog.make(getActivity(),
                        new ModeDialog.onEQModeListener() {
                            @SuppressLint("ResourceAsColor")
                            @Override
                            public void setEQMode(int mode) {
                                getPresenter().setEQMode(mode + 6);
                                tv_mode.setText(getString(R.string.scene_mode_drama) + ":" + getString(Constant.mEQMode_7602[mode]));
                                tv_mode.setTextColor(getActivity().getColor(R.color.selecte_color));
                                tv_custom_mode.setTextColor(getActivity().getColor(R.color.noselecte_color));
                            }
                        }, current_mode);
                mModeDialog.show();
                break;
        }
    }


    //滑动进度条时 回调
    @Override
    public void onSeekBarStopTrackingTouch(int frequencyType, int value, int mQPosi, int index, int freq_HZ, boolean fromUser) {
        if (fromUser) {
            if(mQPosi == 0) mQPosi = 22;
            getPresenter().setEqChange(frequencyType, value, index, mQPosi, freq_HZ);
        }
    }

    //单纯的更新曲线  不发eq增益值
    @Override
    public void onSeekBarProgressChanged(int position,int i) {
        xValues = getValuesX(0);
        yValues = getValuesY();
        yValues[position+1] = getY(i);
        mAK7602EQGraphView.notifyGraphChanged(xValues, yValues);
    }

    //滑动Q值窗口  回调
    @Override
    public void onClickQValue(final int frequencyType, final int value, int mQPosi, final int index, final int freq_HZ, boolean fromUser, final int position) {
        mQValueDialog = QValueDialog.make(getActivity(), new QValueDialog.onQValueListener() {
            @Override
            public void setQValue(int qValue) {
                isQValueChanged = true;
                getPresenter().setEqChange(frequencyType, value, index, qValue, freq_HZ);
                mEqAdapter.notifyDataSetChanged(qValue, position);
            }
        }, position - mFirst_position, mQPosi);
        mQValueDialog.show();
    }
}
