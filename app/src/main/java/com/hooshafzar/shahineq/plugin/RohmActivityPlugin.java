package com.hooshafzar.shahineq.plugin;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.Log;

import com.hooshafzar.shahineq.theme.ThemeHelper;
import com.hooshafzar.shahineq.theme.ThemeManager;

import org.json.JSONObject;

public class RohmActivityPlugin {

    private static final String TAG = "EQPlugin";

    private Drawable rootBg;
    private Drawable eq_bg;
    private Drawable surround_sound_bg;
    private Drawable bass_boost_bg;
    private Drawable zone_bg;
    private Drawable bass_filter_bg;
    private Drawable tab_bg;
    private int tab_text_visibly;
    private int text_color;
    private  String text_color_select;

    /**
     *   "tab_text_visibly": 0,
     *   "eq_bg": "btn_eq_bg",
     *   "surround_sound_bg": "btn_surround_bg",
     *   "bass_boost_bg": "btn_bass_up_bg",
     *   "zone_bg": "btn_zone_bg",
     *   "bass_filter_bg": "btn_bass_down_bg"
     *   "text_color": "text_color_bg"
     */
    public Drawable getEq_bg() {
        return eq_bg;
    }

    public void setEq_bg(Drawable eq_bg) {
        this.eq_bg = eq_bg;
    }


    public static RohmActivityPlugin parsingViewsConfig(String viewsConfig){
        Log.e(TAG,"parsingViewsConfig: " + viewsConfig);
        RohmActivityPlugin eqPlugin = new RohmActivityPlugin();
        try{
            Context themeContext = ThemeManager.get().getThemeContext();
            Resources resources    = themeContext.getResources();
            JSONObject rootObject = new JSONObject(viewsConfig);

            String bg = rootObject.optString("bg");
            eqPlugin.setRootBg(ThemeHelper.getDrawable(themeContext,bg));

            String eq_bg = rootObject.optString("eq_bg");
            eqPlugin.setEq_bg(ThemeHelper.getDrawable(themeContext,eq_bg));

            String surround_sound_bg = rootObject.optString("surround_sound_bg");
            eqPlugin.setSurround_sound_bg(ThemeHelper.getDrawable(themeContext,surround_sound_bg));

            String bass_boost_bg = rootObject.optString("bass_boost_bg");
            eqPlugin.setBass_boost_bg(ThemeHelper.getDrawable(themeContext,bass_boost_bg));

            String zone_bg = rootObject.optString("zone_bg");
            eqPlugin.setZone_bg(ThemeHelper.getDrawable(themeContext,zone_bg));

            String bass_filter_bg = rootObject.optString("bass_filter_bg");
            eqPlugin.setBass_filter_bg(ThemeHelper.getDrawable(themeContext,bass_filter_bg));

            String tab_bg = rootObject.optString("tab_bg");
            eqPlugin.setTab_bg(ThemeHelper.getDrawable(themeContext,tab_bg));

            int tab_text_visibly = rootObject.optInt("tab_text_visibly");
            eqPlugin.setTab_text_visibly(tab_text_visibly);

            String text_color = rootObject.optString("text_color");
            eqPlugin.setText_color(ThemeHelper.getColor(themeContext,text_color));
            eqPlugin.setText_color_select(rootObject.optString("text_color_select"));



        }catch(Exception e){
            Log.e(TAG,"parsingViewsConfig: " + e.getLocalizedMessage());
            e.printStackTrace();
        }
        return eqPlugin;
    }

    public Drawable getSurround_sound_bg() {
        return surround_sound_bg;
    }

    public void setSurround_sound_bg(Drawable surround_sound_bg) {
        this.surround_sound_bg = surround_sound_bg;
    }

    public Drawable getBass_boost_bg() {
        return bass_boost_bg;
    }

    public void setBass_boost_bg(Drawable bass_boost_bg) {
        this.bass_boost_bg = bass_boost_bg;
    }

    public Drawable getZone_bg() {
        return zone_bg;
    }

    public void setZone_bg(Drawable zone_bg) {
        this.zone_bg = zone_bg;
    }

    public Drawable getBass_filter_bg() {
        return bass_filter_bg;
    }

    public void setBass_filter_bg(Drawable bass_filter_bg) {
        this.bass_filter_bg = bass_filter_bg;
    }

    public int getTab_text_visibly() {
        return tab_text_visibly;
    }

    public void setTab_text_visibly(int tab_text_visibly) {
        this.tab_text_visibly = tab_text_visibly;
    }

    public Drawable getRootBg() {
        return rootBg;
    }

    public void setRootBg(Drawable rootBg) {
        this.rootBg = rootBg;
    }

    public Drawable getTab_bg() {
        return tab_bg;
    }

    public void setTab_bg(Drawable tab_bg) {
        this.tab_bg = tab_bg;
    }

    public String getText_color_select() {
        return text_color_select;
    }

    public void setText_color_select(String text_color_select) {
        this.text_color_select = text_color_select;
    }

    public int getText_color() {
        return text_color;
    }

    public void setText_color(int text_color) {
        this.text_color = text_color;
    }
}
