package com.hooshafzar.shahineq.theme;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.os.Process;
import android.util.Log;

import java.io.File;

public class ThemePlugin {

    public static final String TAG = "ThemePlugin";
    private String themeName;
    private String themeId;

    public static ThemePlugin create(ThemeManager pluginManager, Context host, File apk) {
        ThemePlugin themePlugin = null;
        try {
            themePlugin = new ThemePlugin(pluginManager, host, apk);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return themePlugin;
    }

    public static ThemePlugin createLocal(ThemeManager themeManager) {
        return new ThemePlugin(themeManager, themeManager.getHostContext());
    }

    private ThemePlugin(ThemeManager themeManager, Context hostContext) {
        mThemeManager = themeManager;
        mHostContext = hostContext;
        mLocation = hostContext.getApplicationInfo().publicSourceDir;
        mPluginContext = hostContext;
        mResources = hostContext.getResources();
        PackageManager pm = hostContext.getPackageManager();
        mPackageInfo = pm.getPackageArchiveInfo(hostContext.getApplicationInfo().publicSourceDir, PackageManager.GET_SIGNATURES);
    }

    private ThemePlugin(ThemeManager themeManager, Context context, File apk) throws Exception {
        this.mThemeManager = themeManager;
        this.mHostContext = context;
        this.mLocation = apk.getAbsolutePath();
        this.mPluginContext = new PluginContext(this);
        this.mResources = createResources(context, apk);
        mPackageInfo = context.getPackageManager().getPackageArchiveInfo(apk.getAbsolutePath(), PackageManager.GET_SIGNATURES);
        Log.d("HYH", "ThemePlugin: "+mPackageInfo+","+apk.getAbsolutePath());
    }

    private static AssetManager createAssetManager(Context context, File apk) throws Exception {
        AssetManager am = AssetManager.class.newInstance();
        ReflectUtil.invoke(AssetManager.class, am, "addAssetPath", apk.getAbsolutePath());
        return am;
    }

    private static Resources createResources(Context context, File apk) throws Exception {
        Resources hostResources = context.getResources();
        AssetManager assetManager = createAssetManager(context, apk);
        return new Resources(assetManager, hostResources.getDisplayMetrics(), hostResources.getConfiguration());
    }

    private final String mLocation;
    private ThemeManager mThemeManager;
    private Context mHostContext;
    private Context mPluginContext;
    private Resources mResources;
    private final PackageInfo mPackageInfo;

    public String getLocation() {
        return this.mLocation;
    }

    public String getPackageName() {
        return this.mPackageInfo.packageName;
    }

    public AssetManager getAssets() {
        return getResources().getAssets();
    }

    public Resources getResources() {
        return this.mResources;
    }

    public Context getHostContext() {
        return this.mHostContext;
    }

    public Context getPluginContext() {
        return this.mPluginContext;
    }

    public String getPackageResourcePath() {
        int myUid = Process.myUid();
        ApplicationInfo appInfo = this.mPackageInfo.applicationInfo;
        return appInfo.uid == myUid ? appInfo.sourceDir : appInfo.publicSourceDir;
    }

    public String getCodePath() {
        return this.mPackageInfo.applicationInfo.sourceDir;
    }

    public ApplicationInfo getApplicationInfo() {
        return this.mPackageInfo.applicationInfo;
    }

    public PackageInfo getPackageInfo() {
        return this.mPackageInfo;
    }

    public String getThemeName() {
        return themeName;
    }

    public void setThemeName(String themeName) {
        this.themeName = themeName;
    }

    public String getThemeId() {
        return themeId;
    }

    public void setThemeId(String themeId) {
        this.themeId = themeId;
    }
}
