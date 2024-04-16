package com.hooshafzar.shahineq.theme;
public interface IThemeSwitchStatus {

    void onThemeSwitchStart(ThemeSwitchInfo info);

    /**
     * 切换主题的操作都需要在这里完成
     * @param info
     * @return 主题切换结果   用于当前切换主题操作失败后截断停止后面的切换
     */
    boolean onThemeSwitching(ThemeSwitchInfo info);

    void onThemeSwitchFinish(ThemeSwitchInfo info, boolean result);

    // 主题切换周期优先级调用
    int getOnStartPriority();
    int getOnSwitchingPriority();
    int getOnFinishPriority();
}
