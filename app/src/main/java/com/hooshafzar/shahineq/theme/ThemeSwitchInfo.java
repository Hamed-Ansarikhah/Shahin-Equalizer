package com.hooshafzar.shahineq.theme;

import android.annotation.TargetApi;
import android.os.Build;

import com.hooshafzar.shahineq.plugin.RohmActivityPlugin;
import com.hooshafzar.shahineq.plugin.RohmBassBoostFragementPlugin;
import com.hooshafzar.shahineq.plugin.RohmBassFilterFragementPlugin;
import com.hooshafzar.shahineq.plugin.RohmEQFragmentPlugin;
import com.hooshafzar.shahineq.plugin.RohmSurroundSoundFragmentPlugin;
import com.hooshafzar.shahineq.plugin.RohmZoneFragementPlugin;

@TargetApi(Build.VERSION_CODES.KITKAT)
public class ThemeSwitchInfo {

    private String themeId;
    private String themeTitle;

    private ThemePlugin mPlugin;

    private RohmActivityPlugin eqPlugin;
    private RohmEQFragmentPlugin rohmEQFragmentPlugin;
    private RohmSurroundSoundFragmentPlugin surroundSoundFragmentPlugin;
    private RohmBassBoostFragementPlugin bassBoostFragmentPlugin;
    private RohmZoneFragementPlugin rohmZoneFragmentPlugin;
    private RohmBassFilterFragementPlugin bassFilterFragmentPlugin;

    public String tag;

    public ThemeSwitchInfo() {
    }

    public String getThemeId() {
        return themeId;
    }

    public void setThemeId(String themeId) {
        this.themeId = themeId;
    }

    public String getThemeTitle() {
        return themeTitle;
    }

    public void setThemeTitle(String themeTitle) {
        this.themeTitle = themeTitle;
    }

    public void setPlugin(ThemePlugin plugin) {
        mPlugin = plugin;
    }

    public ThemePlugin getPlugin() {
        return mPlugin;
    }

    public RohmActivityPlugin getEqPlugin() {
        return eqPlugin;
    }

    public void setEqPlugin(RohmActivityPlugin eqPlugin) {
        this.eqPlugin = eqPlugin;
    }

    public RohmEQFragmentPlugin getRohmEQFragmentPlugin() {
        return rohmEQFragmentPlugin;
    }

    public void setRohmEQFragmentPlugin(RohmEQFragmentPlugin rohmEQFragmentPlugin) {
        this.rohmEQFragmentPlugin = rohmEQFragmentPlugin;
    }

    public RohmSurroundSoundFragmentPlugin getSurroundSoundFragmentPlugin() {
        return surroundSoundFragmentPlugin;
    }

    public void setSurroundSoundFragmentPlugin(RohmSurroundSoundFragmentPlugin surroundSoundFragmentPlugin) {
        this.surroundSoundFragmentPlugin = surroundSoundFragmentPlugin;
    }


    public RohmBassBoostFragementPlugin getBassBoostFragmentPlugin() {
        return bassBoostFragmentPlugin;
    }

    public void setBassBoostFragmentPlugin(RohmBassBoostFragementPlugin bassBoostFragmentPlugin) {
        this.bassBoostFragmentPlugin = bassBoostFragmentPlugin;
    }

    public RohmZoneFragementPlugin getRohmZoneFragmentPlugin() {
        return rohmZoneFragmentPlugin;
    }

    public void setRohmZoneFragmentPlugin(RohmZoneFragementPlugin rohmZoneFragmentPlugin) {
        this.rohmZoneFragmentPlugin = rohmZoneFragmentPlugin;
    }

    public RohmBassFilterFragementPlugin getBassFilterFragmentPlugin() {
        return bassFilterFragmentPlugin;
    }

    public void setBassFilterFragmentPlugin(RohmBassFilterFragementPlugin bassFilterFragmentPlugin) {
        this.bassFilterFragmentPlugin = bassFilterFragmentPlugin;
    }
}
