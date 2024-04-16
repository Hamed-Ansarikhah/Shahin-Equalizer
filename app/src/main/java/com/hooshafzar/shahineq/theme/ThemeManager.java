package com.hooshafzar.shahineq.theme;

import android.content.Context;
import android.util.Log;

import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class ThemeManager {

    public static final String TAG = "ThemeManager";

    private Context mHostContext;
    private Map<String, ThemePlugin> mPlugins = new ConcurrentHashMap<>();
    private List<IThemeDownloadStatus> mDownloadStatuses = new CopyOnWriteArrayList<>();
    private List<IThemeSwitchStatus> mThemeSwitchStatuses = new ArrayList<>();

    private volatile ThemePlugin mCurUseThemePlugin;

    public Context getHostContext() {
        return mHostContext;
    }

    public synchronized Context getThemeContext() {
        return mCurUseThemePlugin != null ? mCurUseThemePlugin.getPluginContext() : null;
    }

    public synchronized Context getAvailableContext() {
        return getThemeContext() == null ? getHostContext() : getThemeContext();
    }

    public synchronized ThemePlugin getThemePlugin() {
        return mCurUseThemePlugin;
    }

    private static class InstanceHolder {
        static ThemeManager INSTANCE = new ThemeManager();
    }

    private ThemeManager() {
    }

    public static ThemeManager get() {
        return InstanceHolder.INSTANCE;
    }

    public void init(Context host) {
        mHostContext = host;
    }

    public ThemePlugin loadThemePlugin(File plugin) {
        checkInit();
        DFLog.e(TAG, "loadThemePlugin : %s", plugin);
        if (null == plugin) {
            DFLog.e(TAG, "error : plugin is null.");
            return null;
        }
        if (!plugin.exists()) {
            DFLog.e(TAG, "plugin is not exists. path = %s", plugin.getAbsoluteFile());
            return null;
        }
        ThemePlugin themePlugin = getThemePlugin(plugin);
//        if (themePlugin == null) {
            themePlugin = ThemePlugin.create(this, mHostContext, plugin);
            if (themePlugin != null) {
                mPlugins.put(plugin.getAbsolutePath(), themePlugin);
            }
//        }
        DFLog.e(TAG, "load theme plugin : %s", plugin.getAbsoluteFile());
        return themePlugin;
    }

    private ThemePlugin getThemePlugin(File themePlugin) {
        return getThemePlugin(themePlugin.getAbsolutePath());
    }

    private ThemePlugin getThemePlugin(String key) {
        return mPlugins.get(key);
    }

    private void checkInit() {
        if (mHostContext == null) {
            throw new IllegalStateException("must be call init(Context ctx).");
        }
    }

    public synchronized void updateCurThemePlugin(ThemePlugin plugin) {
        mCurUseThemePlugin = plugin;
        Log.e(TAG, "updateCurThemePlugin: " + plugin);
    }

// ----------------------------------  主题下载状态发布 start -------------------------------------------

    public void registerThemeDownloadStatus(IThemeDownloadStatus itds) {
        if (!mDownloadStatuses.contains(itds)) {
            mDownloadStatuses.add(itds);
        }
    }

    public void unregisterThemeDownloadStatus(IThemeDownloadStatus itds) {
        mDownloadStatuses.remove(itds);
    }

    public void notifyThemeDownloadStart(final IThemeDownloadStatus.DownloadInfo i) {
        RunUtil.runOnUiThread(new Runnable() {
            @Override
            public void run() {
                for (IThemeDownloadStatus downloadStatus : mDownloadStatuses) {
                    downloadStatus.onDownloadStart(i);
                }
            }
        });
    }

    public void notifyThemeDownloading(final IThemeDownloadStatus.DownloadInfo i) {
        DFLog.e(TAG, "notifyThemeDownloading : progress = %s", i.progress);
        RunUtil.runOnUiThread(new Runnable() {
            @Override
            public void run() {
                for (IThemeDownloadStatus downloadStatus : mDownloadStatuses) {
                    downloadStatus.onDownloading(i);
                }
            }
        });
    }

    public void notifyThemeDownloadFinsh(final IThemeDownloadStatus.DownloadInfo i) {
        RunUtil.runOnUiThread(new Runnable() {
            @Override
            public void run() {
                for (IThemeDownloadStatus downloadStatus : mDownloadStatuses) {
                    downloadStatus.onDownloadFinish(i);
                }
            }
        });
    }
// ----------------------------------  主题下载状态发布 end -------------------------------------------


// ----------------------------------  主题切换状态发布 start -------------------------------------------

    public void registerThemeSwitchStatus(IThemeSwitchStatus itss) {
        if (!mThemeSwitchStatuses.contains(itss)) {
            mThemeSwitchStatuses.add(itss);
            DFLog.e(TAG, "registerThemeSwitchStatus : %s, size : %s", itss, mThemeSwitchStatuses.size());
        }
    }

    public void unregisterThemeSwitchStatus(IThemeSwitchStatus itss) {
        mThemeSwitchStatuses.remove(itss);
    }

    public void notifyThemeSwitchStart(final ThemeSwitchInfo info) {
        RunUtil.runOnUiThread(new Runnable() {
            @Override
            public void run() {
                DFLog.e(TAG, "theme switch start. size = %s", mThemeSwitchStatuses.size());

                List<IThemeSwitchStatus> iThemeSwitchStatuses = mThemeSwitchStatuses;
                Collections.sort(iThemeSwitchStatuses, new OnStartPriorityComparator());

                for (IThemeSwitchStatus themeSwitchStatus : iThemeSwitchStatuses) {
                    themeSwitchStatus.onThemeSwitchStart(info);
                }

                Collections.sort(iThemeSwitchStatuses, new OnSwitchingPriorityComparator());
                boolean result = notifyThemeSwitching(iThemeSwitchStatuses, info);

                Collections.sort(iThemeSwitchStatuses, new OnFinshPriorityComparator());
                notifyThemeSwitchFinsh(iThemeSwitchStatuses, info, !result);

                DFLog.e(TAG, "theme switch finshed. size = %s", mThemeSwitchStatuses.size());
            }
        });
    }

    private boolean notifyThemeSwitching(List<IThemeSwitchStatus> l, ThemeSwitchInfo i) {
        DFLog.e(TAG, "notifyThemeSwitching: start");
        boolean fail = false;
        try {
            for (IThemeSwitchStatus themeSwitchStatus : l) {
                DFLog.e(TAG, "notifyThemeSwitching: switch! %s", themeSwitchStatus);
                if (!themeSwitchStatus.onThemeSwitching(i)) {
                    DFLog.e(TAG, "notifyThemeSwitching: switch fail! %s", themeSwitchStatus);
                    fail = true;
                    break;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            fail = true;
        }
        DFLog.e(TAG, "notifyThemeSwitching: end");
        return fail;
    }

    private void notifyThemeSwitchFinsh(List<IThemeSwitchStatus> l, final ThemeSwitchInfo i, final boolean result) {
        for (IThemeSwitchStatus themeSwitchStatus : l) {
            themeSwitchStatus.onThemeSwitchFinish(i, result);
        }
    }

// ----------------------------------  主题切换状态发布 end -------------------------------------------

    class Option {
        private String mThemePath;

        public Option setThemePath(String path) {
            mThemePath = path;
            return this;
        }
    }

    private static class OnStartPriorityComparator implements Comparator<IThemeSwitchStatus> {

        @Override
        public int compare(IThemeSwitchStatus lhs, IThemeSwitchStatus rhs) {
            return rhs.getOnStartPriority() - lhs.getOnStartPriority();
        }
    }

    private static class OnSwitchingPriorityComparator implements Comparator<IThemeSwitchStatus> {

        @Override
        public int compare(IThemeSwitchStatus lhs, IThemeSwitchStatus rhs) {
            return rhs.getOnSwitchingPriority() - lhs.getOnSwitchingPriority();
        }
    }

    private static class OnFinshPriorityComparator implements Comparator<IThemeSwitchStatus> {

        @Override
        public int compare(IThemeSwitchStatus lhs, IThemeSwitchStatus rhs) {
            return rhs.getOnFinishPriority() - lhs.getOnFinishPriority();
        }
    }
}
