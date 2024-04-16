package com.hooshafzar.shahineq.Utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;

/**
 * SharedPreferences数据持久化
 * Created by Administrator on 2016/5/24.
 */
public class SharedPreferencesUtils {
    public static String SPFILENAME = Constant.SPFile + Constant.eqType;
    /**
     * 保存String数据
     */
    public static void setStringPref(Context context, String name, String value) {
        SharedPreferences preferences = context.getSharedPreferences(SPFILENAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = preferences.edit();
        editor.putString(name , value);
        editor.commit();
    }
    /**
     * 获取String
     */
    public static String getStringPref(Context context, String name) {
        SharedPreferences preferences = context.getSharedPreferences(SPFILENAME, Context.MODE_PRIVATE);
        String result = preferences.getString(name , null);
        return result;
    }

    /**
     * 保存boolean数据，主要是开关状态
     */
    public static void setBooleanPref(Context context, String name, boolean value) {
        SharedPreferences preferences = context.getSharedPreferences(SPFILENAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = preferences.edit();
        editor.putBoolean(name , value);
        editor.commit();
    }
    /**
     * 获取boolean
     */
    public static boolean getBooleanPref(Context context, String name) {
        SharedPreferences preferences = context.getSharedPreferences(SPFILENAME, Context.MODE_PRIVATE);
        boolean result = preferences.getBoolean(name , false);
        return result;
    }

    /**
     * 保存Int数据
     */
    public static void setIntPref(Context context, String name, int value) {
        SharedPreferences preferences = context.getSharedPreferences(SPFILENAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = preferences.edit();
        editor.putInt(name , value);
        editor.commit();
    }
    /**
     * 获取Int
     */
    public static int getIntPref(Context context, String name,int def) {
        SharedPreferences preferences = context.getSharedPreferences(SPFILENAME, Context.MODE_PRIVATE);
        int result = preferences.getInt(name , def);
        return result;
    }

    /**
     * 保存Int数据
     */
    public static void setLongPref(Context context, String name, long value) {
        SharedPreferences preferences = context.getSharedPreferences(SPFILENAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = preferences.edit();
        editor.putLong(name , value);
        editor.commit();
    }
    /**
     * 获取Int
     */
    public static Long getLongPref(Context context, String name) {
        SharedPreferences preferences = context.getSharedPreferences(SPFILENAME, Context.MODE_PRIVATE);
        long result = preferences.getLong(name , 0);
        return result;
    }

    /**
     * 保存Int数据
     */
    public static void setIntArrPref(Context context,
                                     String name, int[] value) {
        SharedPreferences preferences = context.getSharedPreferences(SPFILENAME,
                Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = preferences.edit();
        StringBuffer buffer = new StringBuffer();
        for (int i = 0; i < value.length; i++) {
            buffer.append(value[i]);
            buffer.append(",");
        }
        editor.putString(name, buffer.toString());
        editor.commit();
    }

    /**
     * 获取Int
     */
    public static int[] getIntArrPref(Context context, String name) {
        SharedPreferences preferences = context.getSharedPreferences(SPFILENAME,
                Context.MODE_PRIVATE);
        String result = preferences.getString(name, "");
        String[] split = result.split(",");
        int[] value = new int[split.length];
        if (TextUtils.isEmpty(result) || "".equals(result)) {
            return value;
        }
        StringBuffer buffer = new StringBuffer();
        for (int i = 0; i < split.length; i++) {
            value[i] = Integer.valueOf(split[i]);
            buffer.append(value[i]);
        }
        return value;
    }
}
