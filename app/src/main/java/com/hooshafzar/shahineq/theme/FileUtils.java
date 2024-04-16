package com.hooshafzar.shahineq.theme;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.os.Environment;
import android.text.TextUtils;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;

/**
 * Description :  Author : chendalin Email : chendalin@cardoor.cn
 *
 * @version Creation time: 2016/06/06
 */
public class FileUtils {

    private String SDCardRoot;

    public FileUtils() {
        SDCardRoot = Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator;
    }

    /**
     * @param filename
     * @param dir
     * @return
     */
    public File createFileInSDCard(String filename, String dir) throws IOException {
        File file = new File(SDCardRoot + dir + File.separator + filename);
        file.createNewFile();
        return file;
    }

    /**
     * @param dir
     * @return
     */
    public File createDirInSDCard(String dir) {
        File dirFile = new File(SDCardRoot + dir + File.separator);
        dirFile.mkdir();
        return dirFile;
    }

    /**
     * @param filename
     * @param path
     * @return
     */
    public boolean isFileExist(String filename, String path) {
        File file = new File(SDCardRoot + path + File.separator + filename);
        return file.exists();
    }

    /**
     * @param path
     * @param filename
     * @param inStream
     * @return
     */
    public File writeToSDCardInput(String path, String filename, InputStream inStream) {
        File file = null;
        OutputStream outStrem = null;
        try {
            createDirInSDCard(path);
            file = createFileInSDCard(filename, path);
            outStrem = new FileOutputStream(file);
            byte[] buffer = new byte[4 * 1024];
            int len;
            while ((len = inStream.read(buffer)) != -1) {
                outStrem.write(buffer, 0, len);
            }
            outStrem.flush();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                outStrem.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return file;
    }

    /**
     * @param f
     */
    public static void deleteAllDirOrFile(File f) {
        if (f.exists()) {
            if (f.isDirectory()) {
                File[] files = f.listFiles();
                if (files != null && files.length > 0) {
                    for (File file : files) {
                        deleteAllDirOrFile(file);
                    }
                }
                f.delete();
            } else if (f.isFile()) {
                f.delete();
            }
        }
    }


    /**
     * @param filePath
     * @return
     */
    public static double getFileSize(String filePath) {
        double size = 0.0;
        File file = new File(filePath);
        if (isFile(file)) {
            try {
                FileInputStream fis = new FileInputStream(file);
                long s = (long) fis.available();
                size = s / (1024 * 1024d);
                fis.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return size;
    }

    /**
     * @param file
     * @return
     */
    public static boolean isFile(File file) {
        return file != null && file.exists() && file.isFile() ? true : false;
    }

    /**
     * @param filePath
     * @return
     */
    public static boolean deleteFile(String filePath) {
        File file = new File(filePath);
        if (file.exists()) {
            return file.delete();
        }
        return false;
    }

    /**
     * @param path
     * @param data
     */
    public static void writeDataToFile(String path, String data, boolean append) {
        try {
            File file = createFile(path);
            FileOutputStream fos = new FileOutputStream(file, append);
            OutputStreamWriter osw = new OutputStreamWriter(fos);
            osw.write(data + "\n");
            osw.flush();
            osw.close();
            fos.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * @param path
     * @return
     */
    public static String readFileByPath(String path) {
        return readFile(new File(path));
    }

    public static String readFile(File file) {
        StringBuffer sb = null;
        String result = "";
        if (file != null && file.exists()) {
            try {
                FileInputStream fis = new FileInputStream(file);
                BufferedReader br = new BufferedReader(new InputStreamReader(fis));
                sb = new StringBuffer();
                while ((result = br.readLine()) != null) {
                    sb.append(result + "\n");
                }
                br.close();
                fis.close();
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return TextUtils.isEmpty(sb) ? "" : sb.toString();
    }

    /**
     * @param filePath
     * @return
     * @throws IOException
     */
    public static File createFile(String filePath) throws IOException {
        File file = new File(filePath);
        if (!file.exists()) {
            File parent = file.getParentFile();
            if (!parent.exists()) {
                parent.mkdirs();
            }
            file.createNewFile();
        }
        return file;
    }


    /**
     * @param src
     * @param file
     * @param format:[Bitmap.CompressFormat.PNG,Bitmap.CompressFormat.JPEG]
     * @return
     */
    public static boolean saveImage(Bitmap src, File file, Bitmap.CompressFormat format) {
        boolean rs = false;
        try {
            FileOutputStream out = new FileOutputStream(file);
            if (src.compress(format, 100, out)) {
                out.flush();
            }
            out.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return rs;
    }

    public static String getDiskCacheDir(Context context) {
        String cachePath;
        if (Environment.MEDIA_MOUNTED.equals(Environment.getExternalStorageState())
                || !Environment.isExternalStorageRemovable()) {
            cachePath = context.getExternalCacheDir().getAbsolutePath();
        } else {
            cachePath = context.getCacheDir().getPath();
        }
        return cachePath;
    }

    public static File getDiskCacheDir(Context context, String uniqueName) {
        return new File(getDiskCacheDir(context) + File.separator + uniqueName);
    }

    public static String getStringFromAssets(Context context, String fileName) {
        StringBuilder stringBuilder = new StringBuilder();
        //获得assets资源管理器
        AssetManager assetManager = context.getAssets();
        //使用IO流读取json文件内容
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(
                    assetManager.open(fileName),"utf-8"));
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                stringBuilder.append(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return stringBuilder.toString();
    }

    public static List<String> getStringListFromAssets(Context ctx, String fileName) {
        AssetManager assetManager = ctx.getAssets();
        List<String> l = new ArrayList<>();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(assetManager.open(fileName), "utf-8"));
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                l.add(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return l;
    }


    /**
     *  拷贝 Assets 到指定目录
     *
     */
    public static boolean copyFile2SDCardFromAssets(Context ctx, String assetFileName, File destinationFile) {
        InputStream source;
        try {
            source = ctx.getAssets().open(new File(assetFileName).getPath());
            destinationFile.getParentFile().mkdirs();
            OutputStream destination = new FileOutputStream(destinationFile);
            byte[] buffer = new byte[8192];
            int nread;
            while ((nread = source.read(buffer)) != -1) {
                if (nread == 0) {
                    nread = source.read();
                    if (nread < 0) break;
                    destination.write(nread);
                    continue;
                }
                destination.write(buffer, 0, nread);
            }
            destination.close();
            return true;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }
}
