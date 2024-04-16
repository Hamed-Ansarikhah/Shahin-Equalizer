package com.hooshafzar.shahineq.plugin;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.Log;

import com.hooshafzar.shahineq.theme.ThemeHelper;
import com.hooshafzar.shahineq.theme.ThemeManager;

import org.json.JSONObject;

public class RohmBassBoostFragementPlugin {

    private static final String TAG = "EQPlugin";

    private Drawable boost_car_bg;
    private Drawable boost_bg_zuo;
    private Drawable boost_bg_you;
    private Drawable boost_seekbar_drawable_zuo;
    private Drawable boost_seekbar_thumb_zuo;
    private Drawable boost_seekbar_drawable_you;
    private Drawable boost_seekbar_thumb_you;
    private Drawable boost_default_bg;
    private int eq_seekbar_thumbOffset;

    /**
     *   "boost_car_bg": "car",
     *   "boost_bg_zuo": "bg_zuo",
     *   "boost_bg_you": "bg_you",
     *   "boost_seekbar_drawable_zuo": "eq_progress",
     *   "boost_seekbar_thumb_zuo": "thumb",
     *   "boost_seekbar_drawable_you": "eq_progress",
     *   "boost_seekbar_thumb_you": "thumb"
     *   "eq_seekbar_thumbOffset":-3
     */

    public static RohmBassBoostFragementPlugin parsingViewsConfig(String viewsConfig){
        Log.e(TAG,"parsingViewsConfig: " + viewsConfig);
        RohmBassBoostFragementPlugin eqPlugin = new RohmBassBoostFragementPlugin();
        try{
            Context themeContext = ThemeManager.get().getThemeContext();
            Resources resources    = themeContext.getResources();
            JSONObject rootObject = new JSONObject(viewsConfig);

            String boost_car_bg = rootObject.optString("boost_car_bg");
            eqPlugin.setBoost_car_bg(ThemeHelper.getDrawable(themeContext,boost_car_bg));

            String boost_bg_zuo = rootObject.optString("boost_bg_zuo");
            eqPlugin.setBoost_bg_zuo(ThemeHelper.getDrawable(themeContext,boost_bg_zuo));

            String boost_bg_you = rootObject.optString("boost_bg_you");
            eqPlugin.setBoost_bg_you(ThemeHelper.getDrawable(themeContext,boost_bg_you));

            String boost_seekbar_drawable_zuo = rootObject.optString("boost_seekbar_drawable_zuo");
            eqPlugin.setBoost_seekbar_drawable_zuo(ThemeHelper.getDrawable(themeContext,boost_seekbar_drawable_zuo));

            String boost_seekbar_thumb_zuo = rootObject.optString("boost_seekbar_thumb_zuo");
            eqPlugin.setBoost_seekbar_thumb_zuo(ThemeHelper.getDrawable(themeContext,boost_seekbar_thumb_zuo));

            String boost_seekbar_drawable_you = rootObject.optString("boost_seekbar_drawable_you");
            eqPlugin.setBoost_seekbar_drawable_you(ThemeHelper.getDrawable(themeContext,boost_seekbar_drawable_you));

            String boost_seekbar_thumb_you = rootObject.optString("boost_seekbar_thumb_you");
            eqPlugin.setBoost_seekbar_thumb_you(ThemeHelper.getDrawable(themeContext,boost_seekbar_thumb_you));

            String boost_default_bg = rootObject.optString("boost_default_bg");
            eqPlugin.setBoost_default_bg(ThemeHelper.getDrawable(themeContext,boost_default_bg));

            eqPlugin.setEq_seekbar_thumbOffset(rootObject.optInt("eq_seekbar_thumbOffset"));

        }catch(Exception e){
            Log.e(TAG,"parsingViewsConfig: " + e.getLocalizedMessage());
            e.printStackTrace();
        }
        return eqPlugin;
    }


    public Drawable getBoost_car_bg() {
        return boost_car_bg;
    }

    public void setBoost_car_bg(Drawable boost_car_bg) {
        this.boost_car_bg = boost_car_bg;
    }

    public Drawable getBoost_bg_zuo() {
        return boost_bg_zuo;
    }

    public void setBoost_bg_zuo(Drawable boost_bg_zuo) {
        this.boost_bg_zuo = boost_bg_zuo;
    }

    public Drawable getBoost_bg_you() {
        return boost_bg_you;
    }

    public void setBoost_bg_you(Drawable boost_bg_you) {
        this.boost_bg_you = boost_bg_you;
    }

    public Drawable getBoost_seekbar_drawable_zuo() {
        return boost_seekbar_drawable_zuo;
    }

    public void setBoost_seekbar_drawable_zuo(Drawable boost_seekbar_drawable_zuo) {
        this.boost_seekbar_drawable_zuo = boost_seekbar_drawable_zuo;
    }

    public Drawable getBoost_seekbar_thumb_zuo() {
        return boost_seekbar_thumb_zuo;
    }

    public void setBoost_seekbar_thumb_zuo(Drawable boost_seekbar_thumb_zuo) {
        this.boost_seekbar_thumb_zuo = boost_seekbar_thumb_zuo;
    }

    public Drawable getBoost_seekbar_drawable_you() {
        return boost_seekbar_drawable_you;
    }

    public void setBoost_seekbar_drawable_you(Drawable boost_seekbar_drawable_you) {
        this.boost_seekbar_drawable_you = boost_seekbar_drawable_you;
    }

    public Drawable getBoost_seekbar_thumb_you() {
        return boost_seekbar_thumb_you;
    }

    public void setBoost_seekbar_thumb_you(Drawable boost_seekbar_thumb_you) {
        this.boost_seekbar_thumb_you = boost_seekbar_thumb_you;
    }

    public Drawable getBoost_default_bg() {
        return boost_default_bg;
    }

    public void setBoost_default_bg(Drawable boost_default_bg) {
        this.boost_default_bg = boost_default_bg;
    }

	public int getEq_seekbar_thumbOffset() {
		return eq_seekbar_thumbOffset;
	}

	public void setEq_seekbar_thumbOffset(int eq_seekbar_thumbOffset) {
		this.eq_seekbar_thumbOffset = eq_seekbar_thumbOffset;
	}
}
