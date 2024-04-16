package com.hooshafzar.shahineq.theme;

import android.text.TextUtils;
import android.util.Log;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.StringReader;
import java.io.StringWriter;
import java.util.Locale;

import javax.xml.transform.OutputKeys;
import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;

public class DFLog {

    public static String TAG = "DFLog";

    public static boolean DEBUG = true;

    /**
     * {@link Class#getName()} uses reflection and calling it on a potentially hot code path may
     * have some cost. To minimize this cost we fetch class name once here and use it later.
     */
    private static final String CLASS_NAME = DFLog.class.getName();

    /**
     * Customize the log tag for your application, so that other apps
     * using Volley don't mix their logs with yours.
     * <br>
     * Enable the log property for your tag before starting your app:
     * <br>
     * {@code adb shell setprop log.tag.&lt;tag&gt;}
     */
    public static void setTag(String tag) {
        d(tag,"Changing log tag to %s", tag);
        TAG = tag;

        // Reinitialize the DEBUG "constant"
//        DEBUG = Log.isLoggable(TAG, Log.VERBOSE);
    }

    public static void v(String format, Object... args) {
        if (DEBUG) {
            v(TAG, format, args);
        }
    }

    public static void v(String tag, String format, Object... args) {
        if (DEBUG) {
            Log.v(tag, buildMessage(format, args));
        }
    }

    public static void d(Throwable e, String format, Object... args) {
        if (DEBUG) {
            d(TAG, e, format, args);
        }
    }

    public static void d(String format, Object... args) {
        if (DEBUG) {
            d(TAG, format, args);
        }
    }

    public static void d(String tag, String format, Object... args) {
        if (DEBUG) {
            Log.d(tag, buildMessage(format, args));
        }
    }

    public static void d(String tag, Throwable e, String format, Object... args) {
        if (DEBUG) {
            Log.d(tag, buildMessage(format, args), e);
        }
    }

    public static void e(String format, Object... args) {
        if (DEBUG) {
            e(TAG, format, args);
        }
    }

    public static void e(String tag, String format, Object... args) {
        if (DEBUG) {
            Log.e(tag, buildMessage(format, args));
        }
    }

    public static void e(Throwable tr, String format, Object... args) {
        if (DEBUG) {
            e(TAG, tr, format, args);
        }
    }

    public static void e(String tag, Throwable tr, String format, Object... args) {
        if (DEBUG) {
            Log.e(tag, buildMessage(format, args), tr);
        }
    }

    public static void wtf(String format, Object... args) {
        if (DEBUG) {
            Log.wtf(TAG, buildMessage(format, args));
        }
    }

    public static void wtf(Throwable tr, String format, Object... args) {
        if (DEBUG) {
            Log.wtf(TAG, buildMessage(format, args), tr);
        }
    }

    /**
     * It is used for json pretty print
     */
    private static final int JSON_INDENT = 2;

    public static void json(String json) {
        json(TAG, json);
    }

    public static void json(String tag, String json) {
        if (TextUtils.isEmpty(json)) {
            d("Empty/Null json content");
            return;
        }
        try {
            json = json.trim();
            if (json.startsWith("{")) {
                JSONObject jsonObject = new JSONObject(json);
                String message = jsonObject.toString(JSON_INDENT);
                d(message);
                return;
            }
            if (json.startsWith("[")) {
                JSONArray jsonArray = new JSONArray(json);
                String message = jsonArray.toString(JSON_INDENT);
                d(tag, message);
                return;
            }
            e(tag, "Invalid Json");
        } catch (JSONException e) {
            e(tag, "Invalid Json");
        }
    }

    public static void xml(String xml) {
        xml(TAG, xml);
    }

    public static void xml(String tag, String xml) {
        if (TextUtils.isEmpty(xml)) {
            d(tag,"Empty/Null xml content");
            return;
        }
        try {
            Source xmlInput = new StreamSource(new StringReader(xml));
            StreamResult xmlOutput = new StreamResult(new StringWriter());
            Transformer transformer = TransformerFactory.newInstance().newTransformer();
            transformer.setOutputProperty(OutputKeys.INDENT, "yes");
            transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");
            transformer.transform(xmlInput, xmlOutput);
            d(tag,xmlOutput.getWriter().toString().replaceFirst(">", ">\n"));
        } catch (TransformerException e) {
            e(tag, "Invalid xml");
        }
    }

    /**
     * Formats the caller's provided message and prepends useful info like
     * calling thread ID and method name.
     */
    private static String buildMessage(String format, Object... args) {
        String msg = (args == null) ? format : String.format(Locale.US, format, args);
        StackTraceElement[] trace = new Throwable().fillInStackTrace().getStackTrace();

        String caller = "<unknown>";
        // Walk up the stack looking for the first caller outside of VolleyLog.
        // It will be at least two frames up, so start there.
        for (int i = 2; i < trace.length; i++) {
            StackTraceElement stackTraceElement = trace[i];
            if (!stackTraceElement.getClassName().equals(CLASS_NAME)) {
//                String callingClass = stackTraceElement.getClassName();
//                callingClass = callingClass.substring(callingClass.lastIndexOf('.') + 1);
//                callingClass = callingClass.substring(callingClass.lastIndexOf('$') + 1);
//                caller = callingClass + "." + stackTraceElement.getMethodName() + ": (" + stackTraceElement.getFileName() + ":" + stackTraceElement.getLineNumber()+")";

                caller = "(" + stackTraceElement.getFileName() + ":" + stackTraceElement.getLineNumber() + ")";
                break;
            }
        }
        return String.format(Locale.US, "thread[%s, %d] %s: %s", Thread.currentThread().getName(), Thread.currentThread().getId(), caller, msg);
    }
}
