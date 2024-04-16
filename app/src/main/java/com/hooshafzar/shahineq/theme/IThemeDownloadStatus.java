package com.hooshafzar.shahineq.theme;
public interface IThemeDownloadStatus {

    void onDownloadStart(DownloadInfo info);

    void onDownloading(DownloadInfo info);

    void onDownloadFinish(DownloadInfo info);

    class DownloadInfo {
        public String themeId;
        public String themeName;
        public int progress;
        public boolean result;
        public String address;
        public String tag;

        @Override
        public String toString() {
            return "DownloadInfo{" + "themeId='" + themeId + '\'' + ", themeName='" + themeName + '\'' + ", progress=" + progress + ", result=" + result + ", address='" + address + '\'' + '}';
        }
    }
}
