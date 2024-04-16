package com.hooshafzar.shahineq.plugin;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.Log;

import com.hooshafzar.shahineq.theme.ThemeHelper;
import com.hooshafzar.shahineq.theme.ThemeManager;

import org.json.JSONObject;

public class RohmEQFragmentPlugin {

    private static final String TAG = "EQPlugin";

    private Drawable eq_mode_bg;
    private Drawable eq_mode_item_bg;
    private Drawable eq_default_bg;
    private Drawable eq_lines_bg;
    private Drawable eq_curve_bg;
    private Drawable eq_seekbar_0;
    private Drawable eq_seekbar_1;
    private Drawable eq_fc_q_bg;
    private Drawable eq_seekbar_thumb;
    private Drawable num_box;
    private String eq_qValue_pop_bg;
    private String eq_qValue_pop_seekbar_drawable;
    private String eq_qValue_pop_seekbar_thumb;
    private String eq_qValue_pop_seekbar_backgroud;
    private int eq_seekbar_thumbOffset;
    private int eq_curve_visibly;
    private String eq_level_page;

    /**
     *   "eq_mode_bg": "",
     *   "eq_mode_item_bg": "btn_mode_item_bg",
     *   "eq_default_bg": "ic_reset",
     *   "eq_lines_bg":"eq_lines",
     *   "eq_curve_bg": "eq_curve_bg",
     *   "eq_curve_visibly": 0,
     *   "eq_seekbar_0": "progress0",
     *   "eq_seekbar_1": "eq_progress",
     *   "eq_seekbar_thumb": "thumb",
     *   "eq_seekbar_thumbOffset": -5,
     *   "eq_fc_q_bg": "num_box"
     *   "eq_qValue_pop_bg": "popup_bg",
     *   "eq_qValue_pop_seekbar_backgroud":"",
     *   "eq_qValue_pop_seekbar_drawable":"eq_q_pop_progress",
     *   "eq_qValue_pop_seekbar_thumb": "popup_progress_thumb"
     *   "eq_level_page": "level_page"
     */

    public static RohmEQFragmentPlugin parsingViewsConfig(String viewsConfig){
        Log.e(TAG,"parsingViewsConfig: " + viewsConfig);
        RohmEQFragmentPlugin eqPlugin = new RohmEQFragmentPlugin();
        try{
            Context themeContext = ThemeManager.get().getThemeContext();
            Resources resources    = themeContext.getResources();
            JSONObject rootObject = new JSONObject(viewsConfig);

            String eq_mode_bg = rootObject.optString("eq_mode_bg");
            eqPlugin.setEq_mode_bg(ThemeHelper.getDrawable(themeContext,eq_mode_bg));

            String eq_mode_item_bg = rootObject.optString("eq_mode_item_bg");
            eqPlugin.setEq_mode_item_bg(ThemeHelper.getDrawable(themeContext,eq_mode_item_bg));

            String eq_default_bg = rootObject.optString("eq_default_bg");
            eqPlugin.setEq_default_bg(ThemeHelper.getDrawable(themeContext,eq_default_bg));

            String eq_lines_bg = rootObject.optString("eq_lines_bg");
            eqPlugin.setEq_lines_bg(ThemeHelper.getDrawable(themeContext,eq_lines_bg));

            String eq_curve_bg = rootObject.optString("eq_curve_bg");
            eqPlugin.setEq_curve_bg(ThemeHelper.getDrawable(themeContext,eq_curve_bg));

            int eq_curve_visibly = rootObject.optInt("eq_curve_visibly");
            eqPlugin.setEq_curve_visibly(eq_curve_visibly);

            String eq_seekbar_0 = rootObject.optString("eq_seekbar_0");
            eqPlugin.setEq_seekbar_0(ThemeHelper.getDrawable(themeContext,eq_seekbar_0));

            String eq_seekbar_1 = rootObject.optString("eq_seekbar_drawable");
            eqPlugin.setEq_seekbar_1(ThemeHelper.getDrawable(themeContext,eq_seekbar_1));

            String eq_seekbar_thumb = rootObject.optString("eq_seekbar_thumb");
            eqPlugin.setEq_seekbar_thumb(ThemeHelper.getDrawable(themeContext,eq_seekbar_thumb));

            String eq_fc_q_bg = rootObject.optString("eq_fc_q_bg");
            eqPlugin.setEq_fc_q_bg(ThemeHelper.getDrawable(themeContext,eq_fc_q_bg));

            eqPlugin.setEq_qValue_pop_bg(rootObject.optString("eq_qValue_pop_bg"));
            eqPlugin.setEq_qValue_pop_seekbar_backgroud(rootObject.optString("eq_qValue_pop_seekbar_backgroud"));
            eqPlugin.setEq_qValue_pop_seekbar_drawable(rootObject.optString("eq_qValue_pop_seekbar_drawable"));
            eqPlugin.setEq_qValue_pop_seekbar_thumb(rootObject.optString("eq_qValue_pop_seekbar_thumb"));
            eqPlugin.setEq_seekbar_thumbOffset(rootObject.optInt("eq_seekbar_thumbOffset"));
            eqPlugin.setEq_level_page(rootObject.optString("eq_level_page"));

        }catch(Exception e){
            Log.e(TAG,"parsingViewsConfig: " + e.getLocalizedMessage());
            e.printStackTrace();
        }
        return eqPlugin;
    }

    public Drawable getEq_mode_bg() {
        return eq_mode_bg;
    }

    public void setEq_mode_bg(Drawable eq_mode_bg) {
        this.eq_mode_bg = eq_mode_bg;
    }

    public Drawable getEq_mode_item_bg() {
        return eq_mode_item_bg;
    }

    public void setEq_mode_item_bg(Drawable eq_mode_item_bg) {
        this.eq_mode_item_bg = eq_mode_item_bg;
    }

    public Drawable getEq_default_bg() {
        return eq_default_bg;
    }

    public void setEq_default_bg(Drawable eq_default_bg) {
        this.eq_default_bg = eq_default_bg;
    }

    public Drawable getEq_lines_bg() {
        return eq_lines_bg;
    }

    public void setEq_lines_bg(Drawable eq_lines_bg) {
        this.eq_lines_bg = eq_lines_bg;
    }

    public Drawable getEq_curve_bg() {
        return eq_curve_bg;
    }

    public void setEq_curve_bg(Drawable eq_curve_bg) {
        this.eq_curve_bg = eq_curve_bg;
    }

    public Drawable getEq_seekbar_0() {
        return eq_seekbar_0;
    }

    public void setEq_seekbar_0(Drawable eq_seekbar_0) {
        this.eq_seekbar_0 = eq_seekbar_0;
    }

    public Drawable getEq_seekbar_1() {
        return eq_seekbar_1;
    }

    public void setEq_seekbar_1(Drawable eq_seekbar_1) {
        this.eq_seekbar_1 = eq_seekbar_1;
    }

    public Drawable getEq_fc_q_bg() {
        return eq_fc_q_bg;
    }

    public void setEq_fc_q_bg(Drawable eq_fc_q_bg) {
        this.eq_fc_q_bg = eq_fc_q_bg;
    }

    public int getEq_curve_visibly() {
        return eq_curve_visibly;
    }

    public void setEq_curve_visibly(int eq_curve_visibly) {
        this.eq_curve_visibly = eq_curve_visibly;
    }

    public Drawable getEq_seekbar_thumb() {
        return eq_seekbar_thumb;
    }

    public void setEq_seekbar_thumb(Drawable eq_seekbar_thumb) {
        this.eq_seekbar_thumb = eq_seekbar_thumb;
    }

    public Drawable getNum_box() {
        return num_box;
    }

    public void setNum_box(Drawable num_box) {
        this.num_box = num_box;
    }

    public String getEq_qValue_pop_bg() {
        return eq_qValue_pop_bg;
    }

    public void setEq_qValue_pop_bg(String eq_qValue_pop_bg) {
        this.eq_qValue_pop_bg = eq_qValue_pop_bg;
    }

    public String getEq_qValue_pop_seekbar_drawable() {
        return eq_qValue_pop_seekbar_drawable;
    }

    public void setEq_qValue_pop_seekbar_drawable(String eq_qValue_pop_seekbar_drawable) {
        this.eq_qValue_pop_seekbar_drawable = eq_qValue_pop_seekbar_drawable;
    }

    public String getEq_qValue_pop_seekbar_thumb() {
        return eq_qValue_pop_seekbar_thumb;
    }

    public void setEq_qValue_pop_seekbar_thumb(String eq_qValue_pop_seekbar_thumb) {
        this.eq_qValue_pop_seekbar_thumb = eq_qValue_pop_seekbar_thumb;
    }

    public int getEq_seekbar_thumbOffset() {
        return eq_seekbar_thumbOffset;
    }

    public void setEq_seekbar_thumbOffset(int eq_seekbar_thumbOffset) {
        this.eq_seekbar_thumbOffset = eq_seekbar_thumbOffset;
    }

    public String getEq_level_page() {
        return eq_level_page;
    }

    public void setEq_level_page(String eq_level_page) {
        this.eq_level_page = eq_level_page;
    }

    public String getEq_qValue_pop_seekbar_backgroud() {
        return eq_qValue_pop_seekbar_backgroud;
    }

    public void setEq_qValue_pop_seekbar_backgroud(String eq_qValue_pop_seekbar_backgroud) {
        this.eq_qValue_pop_seekbar_backgroud = eq_qValue_pop_seekbar_backgroud;
    }
}
