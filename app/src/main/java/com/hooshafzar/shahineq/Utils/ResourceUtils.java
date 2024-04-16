package com.hooshafzar.shahineq.Utils;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.provider.Settings;
import android.view.TouchDelegate;
import android.graphics.Rect;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.hooshafzar.shahineq.theme.ThemeHelper;

public class ResourceUtils {
	public static Drawable CompoundDrawable(Drawable drawable){
		drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
		return drawable;
	}

	public static void setTextColor(Context pluginContext , String color_select, TextView view){
		ColorStateList colorStateList = ThemeHelper.getColorStateList(pluginContext, color_select);
		if (colorStateList!=null){
			view.setTextColor(colorStateList);
		}
	}

	public static ColorStateList getTextColorStateList(Context pluginContext , String color_select){
		ColorStateList colorStateList = ThemeHelper.getColorStateList(pluginContext, color_select);
		return colorStateList;
	}

    /**
     * 控件根据左右舵判断设置对应图片
     * @param context
     * @param imageView
     * @param left
     * @param right
     */
	public static void setLeftRightRudderDrawable(Context context, ImageView imageView, int left, int right){
        if(Settings.System.getInt(context.getContentResolver(), "LEFT_RIGHT_SEAT", 0)==1){
            imageView.setImageDrawable(context.getResources().getDrawable(right));
        }else{
            imageView.setImageDrawable(context.getResources().getDrawable(left));
        }
    }

    /**
     * 控件根据左右舵判断设置对应图片
     * @param context
     * @param view
     * @param left
     * @param right
     */
    public static void setLeftRightRudderBackground(Context context, View view, int left, int right){
        if(Settings.System.getInt(context.getContentResolver(), "LEFT_RIGHT_SEAT", 0)==1){
            view.setBackgroundResource(right);
        }else{
            view.setBackgroundResource(left);
        }
    }

    //扩大view的点击区域
    public static void expandTouchArea(final View view, final int size) {
        final View parentView = (View) view.getParent();
        parentView.post(new Runnable() {
            @Override
            public void run() {
                Rect rect1 = new Rect();
                view.getHitRect(rect1);
                rect1.left -= size;
                rect1.top -= size;
                rect1.right += size;
                rect1.bottom += size;
                parentView.setTouchDelegate(new TouchDelegate(rect1, view));
            }
        });
    }

    //改变图标大小
    public static Drawable zoomImage(Context mContext,int resId, int w, int h){
        Resources res = mContext.getResources();
        Bitmap oldBmp = BitmapFactory.decodeResource(res, resId);
        Bitmap newBmp = Bitmap.createScaledBitmap(oldBmp,w, h, true);
        Drawable drawable = new BitmapDrawable(res, newBmp);
        return drawable;
    }
}
