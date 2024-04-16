package com.hooshafzar.shahineq.plugin;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.Log;

import com.hooshafzar.shahineq.theme.ThemeHelper;
import com.hooshafzar.shahineq.theme.ThemeManager;

import org.json.JSONObject;

public class RohmSurroundSoundFragmentPlugin {

    private static final String TAG = "RohmSurroundSoundFragmentPlugin";

    private Drawable surround_area_mode_bg;
    private String surround_area_item_mode_bg;
    private Drawable surround_car_bg;
    private Drawable surround_laba_fl;
    private Drawable surround_laba_fr;
    private Drawable surround_laba_rl;
    private Drawable surround_laba_rr;
    private Drawable surround_laba_buttom;
    private Drawable surround_laba_buttom_plus;
    private Drawable surround_laba_buttom_minu;
    private Drawable surround_space_mode_bg;
    private Drawable surround_space_mode_shang_xia_bg;
    private Drawable surround_space_mode_pop_bg;
    private Drawable surround_car_speakerDrawable;
    private Drawable surround_plus_minu_bg;
    private Drawable surround_plus_minu_bg_2;
    private String surround_space_mode_pop_item_bg;
    private int surround_space_mode_pop_xoff;
    private int surround_space_mode_pop_yoff;

    /**
     *   "surround_area_mode_bg": "",
     *   "surround_area_item_mode_bg": "btn_mode_item_bg",
     *   "surround_car_bg": "huangraosheng_seat",
     *   "surround_plus_minu_bg": "plus_minu_bg",
     *   "surround_plus_minu_bg_2": "plus_minu_bg_2",
     *   "surround_laba_fl": "llaba_1",
     *   "surround_laba_fr": "llaba_2",
     *   "surround_laba_rl": "llaba_3",
     *   "surround_laba_rr": "llaba_4",
     *   "surround_laba_buttom": "llaba_5",
     *   "surround_laba_buttom_plus": "btn_plus",
     *   "surround_laba_buttom_minu": "btn_minus",
     *   "surround_space_mode_bg": "b_hb_bg",
     *   "surround_space_mode_shang_xia_bg": "surround_mode_shang_xia_bg",
     *   "surround_space_mode_pop_bg": "drop_bg",
     *   "surround_space_mode_pop_item_bg": "btn_space_mode_item_bg"
     */

    public static RohmSurroundSoundFragmentPlugin parsingViewsConfig(String viewsConfig){
        Log.e(TAG,"parsingViewsConfig: " + viewsConfig);
        RohmSurroundSoundFragmentPlugin eqPlugin = new RohmSurroundSoundFragmentPlugin();
        try{
            Context themeContext = ThemeManager.get().getThemeContext();
            Resources resources    = themeContext.getResources();
            JSONObject rootObject = new JSONObject(viewsConfig);

            String surround_area_mode_bg = rootObject.optString("surround_area_mode_bg");
            eqPlugin.setSurround_area_mode_bg(ThemeHelper.getDrawable(themeContext,surround_area_mode_bg));

            eqPlugin.setSurround_area_item_mode_bg(rootObject.optString("surround_area_item_mode_bg"));

            String surround_car_bg = rootObject.optString("surround_car_bg");
            eqPlugin.setSurround_car_bg(ThemeHelper.getDrawable(themeContext,surround_car_bg));

            String surround_plus_minu_bg = rootObject.optString("surround_plus_minu_bg");
            eqPlugin.setSurround_plus_minu_bg(ThemeHelper.getDrawable(themeContext,surround_plus_minu_bg));

            String surround_plus_minu_bg_2 = rootObject.optString("surround_plus_minu_bg_2");
            eqPlugin.setSurround_plus_minu_bg_2(ThemeHelper.getDrawable(themeContext,surround_plus_minu_bg_2));

            String surround_laba_fr = rootObject.optString("surround_laba_fr");
            eqPlugin.setSurround_laba_fr(ThemeHelper.getDrawable(themeContext,surround_laba_fr));

            String surround_laba_rl = rootObject.optString("surround_laba_rl");
            eqPlugin.setSurround_laba_rl(ThemeHelper.getDrawable(themeContext,surround_laba_rl));

            String surround_laba_fl = rootObject.optString("surround_laba_fl");
            eqPlugin.setSurround_laba_fl(ThemeHelper.getDrawable(themeContext,surround_laba_fl));

            String surround_laba_rr = rootObject.optString("surround_laba_rr");
            eqPlugin.setSurround_laba_rr(ThemeHelper.getDrawable(themeContext,surround_laba_rr));

            String surround_car_speakerDrawable = rootObject.optString("surround_car_speakerDrawable");
            eqPlugin.setSurround_car_speakerDrawable(ThemeHelper.getDrawable(themeContext,surround_car_speakerDrawable));

            String surround_laba_buttom = rootObject.optString("surround_laba_buttom");
            eqPlugin.setSurround_laba_buttom(ThemeHelper.getDrawable(themeContext,surround_laba_buttom));

            String surround_laba_buttom_plus = rootObject.optString("surround_laba_buttom_plus");
            eqPlugin.setSurround_laba_buttom_plus(ThemeHelper.getDrawable(themeContext,surround_laba_buttom_plus));

            String surround_laba_buttom_minu = rootObject.optString("surround_laba_buttom_minu");
            eqPlugin.setSurround_laba_buttom_minu(ThemeHelper.getDrawable(themeContext,surround_laba_buttom_minu));

            String surround_space_mode_bg = rootObject.optString("surround_space_mode_bg");
            eqPlugin.setSurround_space_mode_bg(ThemeHelper.getDrawable(themeContext,surround_space_mode_bg));

            String surround_space_mode_shang_xia_bg = rootObject.optString("surround_space_mode_shang_xia_bg");
            eqPlugin.setSurround_space_mode_shang_xia_bg(ThemeHelper.getDrawable(themeContext,surround_space_mode_shang_xia_bg));

            String surround_space_mode_pop_bg = rootObject.optString("surround_space_mode_pop_bg");
            eqPlugin.setSurround_space_mode_pop_bg(ThemeHelper.getDrawable(themeContext,surround_space_mode_pop_bg));

            String surround_space_mode_pop_xoff = rootObject.optString("surround_space_mode_pop_xoff");
            eqPlugin.setSurround_space_mode_pop_bg(ThemeHelper.getDrawable(themeContext,surround_space_mode_pop_bg));

            eqPlugin.setSurround_space_mode_pop_item_bg(rootObject.optString("surround_space_mode_pop_item_bg"));
            eqPlugin.setSurround_space_mode_pop_xoff(rootObject.optInt("surround_space_mode_pop_xoff"));
            eqPlugin.setSurround_space_mode_pop_yoff(rootObject.optInt("surround_space_mode_pop_yoff"));

        }catch(Exception e){
            Log.e(TAG,"parsingViewsConfig: " + e.getLocalizedMessage());
            e.printStackTrace();
        }
        return eqPlugin;
    }



    public Drawable getSurround_area_mode_bg() {
        return surround_area_mode_bg;
    }

    public void setSurround_area_mode_bg(Drawable surround_area_mode_bg) {
        this.surround_area_mode_bg = surround_area_mode_bg;
    }

    public Drawable getSurround_car_bg() {
        return surround_car_bg;
    }

    public void setSurround_car_bg(Drawable surround_car_bg) {
        this.surround_car_bg = surround_car_bg;
    }

    public Drawable getSurround_laba_fl() {
        return surround_laba_fl;
    }

    public void setSurround_laba_fl(Drawable surround_laba_fl) {
        this.surround_laba_fl = surround_laba_fl;
    }

    public Drawable getSurround_laba_fr() {
        return surround_laba_fr;
    }

    public void setSurround_laba_fr(Drawable surround_laba_fr) {
        this.surround_laba_fr = surround_laba_fr;
    }

    public Drawable getSurround_laba_rl() {
        return surround_laba_rl;
    }

    public void setSurround_laba_rl(Drawable surround_laba_rl) {
        this.surround_laba_rl = surround_laba_rl;
    }

    public Drawable getSurround_laba_rr() {
        return surround_laba_rr;
    }

    public void setSurround_laba_rr(Drawable surround_laba_rr) {
        this.surround_laba_rr = surround_laba_rr;
    }

    public Drawable getSurround_laba_buttom() {
        return surround_laba_buttom;
    }

    public void setSurround_laba_buttom(Drawable surround_laba_buttom) {
        this.surround_laba_buttom = surround_laba_buttom;
    }

    public Drawable getSurround_laba_buttom_plus() {
        return surround_laba_buttom_plus;
    }

    public void setSurround_laba_buttom_plus(Drawable surround_laba_buttom_plus) {
        this.surround_laba_buttom_plus = surround_laba_buttom_plus;
    }

    public Drawable getSurround_laba_buttom_minu() {
        return surround_laba_buttom_minu;
    }

    public void setSurround_laba_buttom_minu(Drawable surround_laba_buttom_minu) {
        this.surround_laba_buttom_minu = surround_laba_buttom_minu;
    }

    public Drawable getSurround_space_mode_bg() {
        return surround_space_mode_bg;
    }

    public void setSurround_space_mode_bg(Drawable surround_space_mode_bg) {
        this.surround_space_mode_bg = surround_space_mode_bg;
    }

    public Drawable getSurround_space_mode_pop_bg() {
        return surround_space_mode_pop_bg;
    }

    public void setSurround_space_mode_pop_bg(Drawable surround_space_mode_pop_bg) {
        this.surround_space_mode_pop_bg = surround_space_mode_pop_bg;
    }

    public String getSurround_space_mode_pop_item_bg() {
        return surround_space_mode_pop_item_bg;
    }

    public void setSurround_space_mode_pop_item_bg(String surround_space_mode_pop_item_bg) {
        this.surround_space_mode_pop_item_bg = surround_space_mode_pop_item_bg;
    }

    public String getSurround_area_item_mode_bg() {
        return surround_area_item_mode_bg;
    }

    public void setSurround_area_item_mode_bg(String surround_area_item_mode_bg) {
        this.surround_area_item_mode_bg = surround_area_item_mode_bg;
    }

    public Drawable getSurround_car_speakerDrawable() {
        return surround_car_speakerDrawable;
    }

    public void setSurround_car_speakerDrawable(Drawable surround_car_speakerDrawable) {
        this.surround_car_speakerDrawable = surround_car_speakerDrawable;
    }

    public Drawable getSurround_plus_minu_bg() {
        return surround_plus_minu_bg;
    }

    public void setSurround_plus_minu_bg(Drawable surround_plus_minu_bg) {
        this.surround_plus_minu_bg = surround_plus_minu_bg;
    }

    public Drawable getSurround_plus_minu_bg_2() {
        return surround_plus_minu_bg_2;
    }

    public void setSurround_plus_minu_bg_2(Drawable surround_plus_minu_bg_2) {
        this.surround_plus_minu_bg_2 = surround_plus_minu_bg_2;
    }

    public Drawable getSurround_space_mode_shang_xia_bg() {
        return surround_space_mode_shang_xia_bg;
    }

    public void setSurround_space_mode_shang_xia_bg(Drawable surround_space_mode_shang_xia_bg) {
        this.surround_space_mode_shang_xia_bg = surround_space_mode_shang_xia_bg;
    }

    public int getSurround_space_mode_pop_xoff() {
        return surround_space_mode_pop_xoff;
    }

    public void setSurround_space_mode_pop_xoff(int surround_space_mode_pop_xoff) {
        this.surround_space_mode_pop_xoff = surround_space_mode_pop_xoff;
    }

    public int getSurround_space_mode_pop_yoff() {
        return surround_space_mode_pop_yoff;
    }

    public void setSurround_space_mode_pop_yoff(int surround_space_mode_pop_yoff) {
        this.surround_space_mode_pop_yoff = surround_space_mode_pop_yoff;
    }
}
