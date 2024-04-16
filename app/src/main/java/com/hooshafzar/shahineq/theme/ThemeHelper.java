package com.hooshafzar.shahineq.theme;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;

import com.hooshafzar.shahineq.plugin.RohmActivityPlugin;
import com.hooshafzar.shahineq.plugin.RohmBassBoostFragementPlugin;
import com.hooshafzar.shahineq.plugin.RohmBassFilterFragementPlugin;
import com.hooshafzar.shahineq.plugin.RohmEQFragmentPlugin;
import com.hooshafzar.shahineq.plugin.RohmSurroundSoundFragmentPlugin;
import com.hooshafzar.shahineq.plugin.RohmZoneFragementPlugin;

import java.io.File;


public class ThemeHelper{

    private static final String TAG = "ThemeHelper";

    private static ThemeHelper mThemeHelper;
    private Context mContext;

    public static ThemeSwitchInfo getThemeSwitchInfo(String themeId, String themeTitle,
                                                     String pluginPath){
        ThemeSwitchInfo info = new ThemeSwitchInfo();
        info.setThemeId(themeId);
        info.setThemeTitle(themeTitle);
        ThemePlugin themePlugin;
        themePlugin = ThemeManager.get().loadThemePlugin(new File(pluginPath));
        themePlugin.setThemeId(themeId);
        themePlugin.setThemeName(themeTitle);


        // 更新主题插件
        ThemeManager.get().updateCurThemePlugin(themePlugin);


        //可以在这里读取相应配置


        info.setPlugin(themePlugin);
        return info;
    }

    public static ThemeSwitchInfo getThemeSwitchInfo(String pluginPath){
        ThemeSwitchInfo info = new ThemeSwitchInfo();
        ThemePlugin themePlugin;
        themePlugin = ThemeManager.get().loadThemePlugin(new File(pluginPath));
        // 更新主题插件
        ThemeManager.get().updateCurThemePlugin(themePlugin);

        //可以在这里读取相应配置
        Context pluginContext = themePlugin.getPluginContext();

        String eq_view_config = FileUtils.getStringFromAssets(pluginContext,
                "eq/eq_act_config" + ".json");
        Log.e(TAG,"getThemeSwitchInfo: "+eq_view_config);
        RohmActivityPlugin eqPlugin = RohmActivityPlugin.parsingViewsConfig(eq_view_config);
        info.setEqPlugin(eqPlugin);

        String fragment_eq_config = FileUtils.getStringFromAssets(pluginContext,"eq/fragment_eq_config" + ".json");
        Log.e(TAG,"getThemeSwitchInfo: "+fragment_eq_config);
        RohmEQFragmentPlugin fragmentEqPlugin = RohmEQFragmentPlugin.parsingViewsConfig(fragment_eq_config);
        info.setRohmEQFragmentPlugin(fragmentEqPlugin);

        String fragment_sound_config = FileUtils.getStringFromAssets(pluginContext,"eq/fragment_sound_config" + ".json");
        Log.e(TAG,"getThemeSwitchInfo: "+fragment_sound_config);
        RohmSurroundSoundFragmentPlugin surroundSoundFragmentPlugin = RohmSurroundSoundFragmentPlugin.parsingViewsConfig(fragment_sound_config);
        info.setSurroundSoundFragmentPlugin(surroundSoundFragmentPlugin);

        String fragment_boost_config = FileUtils.getStringFromAssets(pluginContext,"eq/fragment_boost_config" + ".json");
        Log.e(TAG,"getThemeSwitchInfo: "+fragment_boost_config);
        RohmBassBoostFragementPlugin bassBoostFragementPlugin = RohmBassBoostFragementPlugin.parsingViewsConfig(fragment_boost_config);
        info.setBassBoostFragmentPlugin(bassBoostFragementPlugin);

        String fragment_zone_config = FileUtils.getStringFromAssets(pluginContext,"eq/fragment_zone_config" + ".json");
        Log.e(TAG,"getThemeSwitchInfo: "+fragment_zone_config);
        RohmZoneFragementPlugin rohmZoneFragementPlugin = RohmZoneFragementPlugin.parsingViewsConfig(fragment_zone_config);
        info.setRohmZoneFragmentPlugin(rohmZoneFragementPlugin);

        String fragment_filter_config = FileUtils.getStringFromAssets(pluginContext,"eq/fragment_filter_config" + ".json");
        Log.e(TAG,"getThemeSwitchInfo: "+fragment_filter_config);
        RohmBassFilterFragementPlugin filterFragementPlugin = RohmBassFilterFragementPlugin.parsingViewsConfig(fragment_filter_config);
        info.setBassFilterFragmentPlugin(filterFragementPlugin);

        info.setPlugin(themePlugin);
        return info;
    }

    public static void setTextColor(Context ctx, View v, String resName){
        int color = getColor(ctx,resName);
        if(color == 0){
            return;
        }
        if(v instanceof TextView){
            ((TextView) v).setTextColor(color);
        }
        if(v instanceof RadioButton){
            ((RadioButton) v).setTextColor(color);
        }
        if(v instanceof Button){
            ((Button) v).setTextColor(color);
        }
    }

    public static void setTextSize(Context ctx, View v, String resName){
        if(v instanceof TextView){
            ((TextView) v).setTextSize(TypedValue.COMPLEX_UNIT_PX,getDimension(ctx,resName));
        }
        if(v instanceof RadioButton){
            ((RadioButton) v).setTextSize(TypedValue.COMPLEX_UNIT_PX,getDimension(ctx,resName));
        }
        if(v instanceof Button){
            ((Button) v).setTextSize(TypedValue.COMPLEX_UNIT_PX,getDimension(ctx,resName));
        }
    }

    public static Drawable getDrawable(Context ctx, String resName){
        int drawable = getIdentifier(ctx,resName,"drawable");
        if(drawable == 0){
            return null;
        }
        return ctx.getResources().getDrawable(drawable);
    }


    public static void setBackground(Context ctx, View v, String resName){
        v.setBackground(getDrawable(ctx,resName));
    }

    public static void setImageDrawable(Context ctx, ImageView v, String resName){
        v.setImageDrawable(getDrawable(ctx,resName));
    }

    public static void setTextDrawable(Context ctx, TextView v, String resName){
        v.setCompoundDrawablesWithIntrinsicBounds(null,getDrawable(ctx,resName),null,null);
    }

    public static String getString(Context ctx, String strResName){
        return ctx.getResources().getString(getIdentifier(ctx,strResName,"string"));
    }

    public static int getInteger(Context ctx, String intResName){
        return ctx.getResources().getInteger(getIdentifier(ctx,intResName,"integer"));
    }

    public static int getColor(Context ctx, String colorResName){
        int color = getIdentifier(ctx,colorResName,"color");
        if(color == 0){
            return color;
        }
        return ctx.getResources().getColor(color);
    }

    public static ColorStateList getColorStateList(Context ctx, String colorResName){
        int color = getIdentifier(ctx,colorResName,"color");
        if(color == 0){
            return null;
        }
        return (ColorStateList)ctx.getResources().getColorStateList(color);
    }

    public static float getDimension(Context ctx, String dimenResName){
        return ctx.getResources().getDimension(getIdentifier(ctx,dimenResName,"dimen"));
    }

    public static String[] getStringArray(Context ctx, String strArrResName){
        return ctx.getResources().getStringArray(getIdentifier(ctx,strArrResName,"array"));
    }

    public static boolean getBoolean(Context ctx, String boolResName){
        return ctx.getResources().getBoolean(getIdentifier(ctx,boolResName,"bool"));
    }

    private static int getIdentifier(Context ctx, String resName, String type){
        try{
            int identifier = ctx.getResources().getIdentifier(resName,type,ctx.getPackageName());
            if(identifier == 0){
                Log.e(TAG,"getIdentifier: no such resource was found. resName = " + resName + ", "
                        + "type = " + type + ", pkgName = " + ctx.getPackageName());
            }
            return identifier;
        }catch(Exception ignore){
            Log.e(TAG,"getIdentifier error. resName = " + resName + ", type = " + type + ", " +
                    "pkgName = " + ctx.getPackageName());
            ignore.printStackTrace();
            return 0;
        }
    }
}
