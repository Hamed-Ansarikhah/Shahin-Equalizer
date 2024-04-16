package com.hooshafzar.shahineq.plugin;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.Log;

import com.hooshafzar.shahineq.theme.ThemeHelper;
import com.hooshafzar.shahineq.theme.ThemeManager;

import org.json.JSONObject;

public class RohmBassFilterFragementPlugin {

    private static final String TAG = "EQPlugin";

    private Drawable filter_car_bg;
    private Drawable filter_default_drawableLeft;
    private Drawable filter_default_bg;
    private Drawable filter_seekbarView_bg;
    private Drawable filter_voice_bg;
    private Drawable filter_mute_bg;
    private String filter_seekbar_backgroud;
    private String filter_seekbar_drawable;
    private String filter_seekbar_thumb;
    private int filter_seekbar_thumbOffset;
    private int filter_front_rear_text_visibly;

    /**
     *   "filter_car_bg": "car",
     *   "filter_default_drawableLeft": "ic_reset",
     *   "filter_default_bg": "btn_mode_item_bg",
     *   "filter_seekbarView_bg": "diyinguolv_bg",
     *   "filter_voice_bg": "diyinguolv_voice",
     *   "filter_mute_bg": "diyinguolv_mute",
     *   "filter_seekbar_backgroud": "base_filter_progress",
     *   "filter_seekbar_drawable": "base_filter_progress",
     *   "filter_seekbar_thumb": "diyinguolv_thumb"
     *   "filter_seekbar_thumbOffset": -5,
     *   "filter_front_rear_text_visibly": 0
     */

    public static RohmBassFilterFragementPlugin parsingViewsConfig(String viewsConfig){
        Log.e(TAG,"parsingViewsConfig: " + viewsConfig);
        RohmBassFilterFragementPlugin eqPlugin = new RohmBassFilterFragementPlugin();
        try{
            Context themeContext = ThemeManager.get().getThemeContext();
            Resources resources    = themeContext.getResources();
            JSONObject rootObject = new JSONObject(viewsConfig);

            String filter_car_bg = rootObject.optString("filter_car_bg");
            eqPlugin.setFilter_car_bg(ThemeHelper.getDrawable(themeContext,filter_car_bg));

            String filter_default_drawableLeft = rootObject.optString("filter_default_drawableLeft");
            eqPlugin.setFilter_default_drawableLeft(ThemeHelper.getDrawable(themeContext,filter_default_drawableLeft));

            String filter_default_bg = rootObject.optString("filter_default_bg");
            eqPlugin.setFilter_default_bg(ThemeHelper.getDrawable(themeContext,filter_default_bg));

            String filter_seekbarView_bg = rootObject.optString("filter_seekbarView_bg");
            eqPlugin.setFilter_seekbarView_bg(ThemeHelper.getDrawable(themeContext,filter_seekbarView_bg));

            String filter_voice_bg = rootObject.optString("filter_voice_bg");
            eqPlugin.setFilter_voice_bg(ThemeHelper.getDrawable(themeContext,filter_voice_bg));

            String filter_mute_bg = rootObject.optString("filter_mute_bg");
            eqPlugin.setFilter_mute_bg(ThemeHelper.getDrawable(themeContext,filter_mute_bg));

            eqPlugin.setFilter_seekbar_backgroud(rootObject.optString("filter_seekbar_backgroud"));
            eqPlugin.setFilter_seekbar_drawable(rootObject.optString("filter_seekbar_drawable"));
            eqPlugin.setFilter_seekbar_thumb(rootObject.optString("filter_seekbar_thumb"));
            eqPlugin.setFilter_seekbar_thumbOffset(rootObject.optInt("filter_seekbar_thumbOffset"));
            eqPlugin.setFilter_front_rear_text_visibly(rootObject.optInt("filter_front_rear_text_visibly"));

        }catch(Exception e){
            Log.e(TAG,"parsingViewsConfig: " + e.getLocalizedMessage());
            e.printStackTrace();
        }
        return eqPlugin;
    }


    public Drawable getFilter_car_bg() {
        return filter_car_bg;
    }

    public void setFilter_car_bg(Drawable filter_car_bg) {
        this.filter_car_bg = filter_car_bg;
    }

    public Drawable getFilter_default_drawableLeft() {
        return filter_default_drawableLeft;
    }

    public void setFilter_default_drawableLeft(Drawable filter_default_drawableLeft) {
        this.filter_default_drawableLeft = filter_default_drawableLeft;
    }

    public Drawable getFilter_default_bg() {
        return filter_default_bg;
    }

    public void setFilter_default_bg(Drawable filter_default_bg) {
        this.filter_default_bg = filter_default_bg;
    }

    public Drawable getFilter_seekbarView_bg() {
        return filter_seekbarView_bg;
    }

    public void setFilter_seekbarView_bg(Drawable filter_seekbarView_bg) {
        this.filter_seekbarView_bg = filter_seekbarView_bg;
    }

    public Drawable getFilter_voice_bg() {
        return filter_voice_bg;
    }

    public void setFilter_voice_bg(Drawable filter_voice_bg) {
        this.filter_voice_bg = filter_voice_bg;
    }

    public Drawable getFilter_mute_bg() {
        return filter_mute_bg;
    }

    public void setFilter_mute_bg(Drawable filter_mute_bg) {
        this.filter_mute_bg = filter_mute_bg;
    }

    public String getFilter_seekbar_drawable() {
        return filter_seekbar_drawable;
    }

    public void setFilter_seekbar_drawable(String filter_seekbar_drawable) {
        this.filter_seekbar_drawable = filter_seekbar_drawable;
    }

    public String getFilter_seekbar_thumb() {
        return filter_seekbar_thumb;
    }

    public void setFilter_seekbar_thumb(String filter_seekbar_thumb) {
        this.filter_seekbar_thumb = filter_seekbar_thumb;
    }

    public String getFilter_seekbar_backgroud() {
        return filter_seekbar_backgroud;
    }

    public void setFilter_seekbar_backgroud(String filter_seekbar_backgroud) {
        this.filter_seekbar_backgroud = filter_seekbar_backgroud;
    }

    public int getFilter_front_rear_text_visibly() {
        return filter_front_rear_text_visibly;
    }

    public void setFilter_front_rear_text_visibly(int filter_front_rear_text_visibly) {
        this.filter_front_rear_text_visibly = filter_front_rear_text_visibly;
    }

    public int getFilter_seekbar_thumbOffset() {
        return filter_seekbar_thumbOffset;
    }

    public void setFilter_seekbar_thumbOffset(int filter_seekbar_thumbOffset) {
        this.filter_seekbar_thumbOffset = filter_seekbar_thumbOffset;
    }
}
