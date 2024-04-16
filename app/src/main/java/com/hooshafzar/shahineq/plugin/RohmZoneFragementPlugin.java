package com.hooshafzar.shahineq.plugin;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.Log;

import com.hooshafzar.shahineq.theme.ThemeHelper;
import com.hooshafzar.shahineq.theme.ThemeManager;

import org.json.JSONObject;

public class RohmZoneFragementPlugin {

    private static final String TAG = "EQPlugin";

    private Drawable zone_bg;
    private Drawable zone_speakerDrawable;
    private Drawable zone_balance_bg;
    private Drawable zone_default_bg;
    private Drawable zone_left_bg;
    private Drawable zone_right_bg;
    private Drawable zone_up_bg;
    private Drawable zone_down_bg;
    private String zone_seekbar_bg;
    private String zone_seekbar_thumb;
    private int zone_seekbar_thumbOffset;
    private Drawable zone_seekbar_double_thumb;
    private Drawable zone_seekbar_double_thumb_0;
    private Drawable zone_seekbar_double_thumb_1;
    private Drawable zone_line_bg;

    /**
     *   "zone_bg": "zone_bg",
     *   "zone_speakerDrawable": "zone",
     *   "zone_balance_bg": "btn_balance_bg",
     *   "zone_default_bg": "btn_balance_bg",
     *   "zone_left_bg": "zone_left_bg",
     *   "zone_right_bg": "zone_right_bg",
     *   "zone_up_bg": "zone_up_bg",
     *   "zone_down_bg": "zone_down_bg",
     *   "zone_seekbar_bg": "eq_progress",
     *   "zone_seekbar_thumb": "thumb",
     *   "zone_seekbar_double_thumb": "thumb",
     *   "zone_seekbar_thumbOffset": -5,
     *   "zone_seekbar_double_thumb_0": "progress0",
     *   "zone_seekbar_double_thumb_1": "progress1",
     *   "zone_line_bg": "shengyang_line"
     */

    public static RohmZoneFragementPlugin parsingViewsConfig(String viewsConfig){
        Log.e(TAG,"parsingViewsConfig: " + viewsConfig);
        RohmZoneFragementPlugin eqPlugin = new RohmZoneFragementPlugin();
        try{
            Context themeContext = ThemeManager.get().getThemeContext();
            Resources resources    = themeContext.getResources();
            JSONObject rootObject = new JSONObject(viewsConfig);

            String zone_bg = rootObject.optString("zone_bg");
            eqPlugin.setZone_bg(ThemeHelper.getDrawable(themeContext,zone_bg));

            String zone_speakerDrawable = rootObject.optString("zone_speakerDrawable");
            eqPlugin.setZone_speakerDrawable(ThemeHelper.getDrawable(themeContext,zone_speakerDrawable));

            String zone_balance_bg = rootObject.optString("zone_balance_bg");
            eqPlugin.setZone_balance_bg(ThemeHelper.getDrawable(themeContext,zone_balance_bg));

            String zone_default_bg = rootObject.optString("zone_default_bg");
            eqPlugin.setZone_default_bg(ThemeHelper.getDrawable(themeContext,zone_default_bg));

            String zone_left_bg = rootObject.optString("zone_left_bg");
            eqPlugin.setZone_left_bg(ThemeHelper.getDrawable(themeContext,zone_left_bg));

            String zone_right_bg = rootObject.optString("zone_right_bg");
            eqPlugin.setZone_right_bg(ThemeHelper.getDrawable(themeContext,zone_right_bg));

            String zone_up_bg = rootObject.optString("zone_up_bg");
            eqPlugin.setZone_up_bg(ThemeHelper.getDrawable(themeContext,zone_up_bg));

            String zone_down_bg = rootObject.optString("zone_down_bg");
            eqPlugin.setZone_down_bg(ThemeHelper.getDrawable(themeContext,zone_down_bg));

            String zone_seekbar_double_thumb = rootObject.optString("zone_seekbar_double_thumb");
            eqPlugin.setZone_seekbar_double_thumb(ThemeHelper.getDrawable(themeContext,zone_seekbar_double_thumb));

            String zone_seekbar_double_thumb_0 = rootObject.optString("zone_seekbar_double_thumb_0");
            eqPlugin.setZone_seekbar_double_thumb_0(ThemeHelper.getDrawable(themeContext,zone_seekbar_double_thumb_0));

            String zone_seekbar_double_thumb_1 = rootObject.optString("zone_seekbar_double_thumb_1");
            eqPlugin.setZone_seekbar_double_thumb_1(ThemeHelper.getDrawable(themeContext,zone_seekbar_double_thumb_1));

            String zone_line_bg = rootObject.optString("zone_line_bg");
            eqPlugin.setZone_line_bg(ThemeHelper.getDrawable(themeContext,zone_line_bg));

            eqPlugin.setZone_seekbar_bg(rootObject.optString("zone_seekbar_bg"));
            eqPlugin.setZone_seekbar_thumb(rootObject.optString("zone_seekbar_thumb"));
            eqPlugin.setZone_seekbar_thumbOffset(rootObject.optInt("zone_seekbar_thumbOffset"));



        }catch(Exception e){
            Log.e(TAG,"parsingViewsConfig: " + e.getLocalizedMessage());
            e.printStackTrace();
        }
        return eqPlugin;
    }


    public Drawable getZone_bg() {
        return zone_bg;
    }

    public void setZone_bg(Drawable zone_bg) {
        this.zone_bg = zone_bg;
    }

    public Drawable getZone_balance_bg() {
        return zone_balance_bg;
    }

    public void setZone_balance_bg(Drawable zone_balance_bg) {
        this.zone_balance_bg = zone_balance_bg;
    }

    public Drawable getZone_default_bg() {
        return zone_default_bg;
    }

    public void setZone_default_bg(Drawable zone_default_bg) {
        this.zone_default_bg = zone_default_bg;
    }

    public Drawable getZone_left_bg() {
        return zone_left_bg;
    }

    public void setZone_left_bg(Drawable zone_left_bg) {
        this.zone_left_bg = zone_left_bg;
    }

    public Drawable getZone_right_bg() {
        return zone_right_bg;
    }

    public void setZone_right_bg(Drawable zone_right_bg) {
        this.zone_right_bg = zone_right_bg;
    }

    public Drawable getZone_up_bg() {
        return zone_up_bg;
    }

    public void setZone_up_bg(Drawable zone_up_bg) {
        this.zone_up_bg = zone_up_bg;
    }

    public Drawable getZone_down_bg() {
        return zone_down_bg;
    }

    public void setZone_down_bg(Drawable zone_down_bg) {
        this.zone_down_bg = zone_down_bg;
    }

    public String getZone_seekbar_bg() {
        return zone_seekbar_bg;
    }

    public void setZone_seekbar_bg(String zone_seekbar_bg) {
        this.zone_seekbar_bg = zone_seekbar_bg;
    }

    public String getZone_seekbar_thumb() {
        return zone_seekbar_thumb;
    }

    public void setZone_seekbar_thumb(String zone_seekbar_thumb) {
        this.zone_seekbar_thumb = zone_seekbar_thumb;
    }

    public Drawable getZone_seekbar_double_thumb() {
        return zone_seekbar_double_thumb;
    }

    public void setZone_seekbar_double_thumb(Drawable zone_seekbar_double_thumb) {
        this.zone_seekbar_double_thumb = zone_seekbar_double_thumb;
    }

    public Drawable getZone_seekbar_double_thumb_0() {
        return zone_seekbar_double_thumb_0;
    }

    public void setZone_seekbar_double_thumb_0(Drawable zone_seekbar_double_thumb_0) {
        this.zone_seekbar_double_thumb_0 = zone_seekbar_double_thumb_0;
    }

    public Drawable getZone_seekbar_double_thumb_1() {
        return zone_seekbar_double_thumb_1;
    }

    public void setZone_seekbar_double_thumb_1(Drawable zone_seekbar_double_thumb_1) {
        this.zone_seekbar_double_thumb_1 = zone_seekbar_double_thumb_1;
    }

    public Drawable getZone_line_bg() {
        return zone_line_bg;
    }

    public void setZone_line_bg(Drawable zone_line_bg) {
        this.zone_line_bg = zone_line_bg;
    }

    public Drawable getZone_speakerDrawable() {
        return zone_speakerDrawable;
    }

    public void setZone_speakerDrawable(Drawable zone_speakerDrawable) {
        this.zone_speakerDrawable = zone_speakerDrawable;
    }

    public int getZone_seekbar_thumbOffset() {
        return zone_seekbar_thumbOffset;
    }

    public void setZone_seekbar_thumbOffset(int zone_seekbar_thumbOffset) {
        this.zone_seekbar_thumbOffset = zone_seekbar_thumbOffset;
    }
}
