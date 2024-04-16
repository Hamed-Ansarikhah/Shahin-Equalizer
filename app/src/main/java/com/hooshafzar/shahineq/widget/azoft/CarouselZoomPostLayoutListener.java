package com.hooshafzar.shahineq.widget.azoft;


import android.view.View;
import android.widget.TextView;
import com.hooshafzar.shahineq.R;

/**
 * Implementation of {@link CarouselLayoutManager.PostLayoutListener} that makes interesting scaling of items. <br />
 * We are trying to make items scaling quicker for closer items for center and slower for when they are far away.<br />
 * Tis implementation uses atan function for this purpose.
 */
public class CarouselZoomPostLayoutListener implements CarouselLayoutManager.PostLayoutListener {

    @Override
    public ItemTransformation transformChild(final View child, final float itemPositionToCenterDiff, final int orientation) {
        float scale = (float) (2 * (2 * -StrictMath.atan(Math.abs(itemPositionToCenterDiff) + 1.0) / Math.PI + 1));

        //调整item缩小的比例  有点太小了
        if (scale != 1) {
            scale = scale * 1.4f;
            while (true) {
                if (scale < 0.6) {
                    scale = scale * 1.2f;
                }
                if (scale < 1) {
                    break;
                } else {
                    scale = scale * 0.9f;
                }
            }
        }

        TextView textView = (TextView) child.findViewById(R.id.tv_mode);
        // because scaling will make view smaller in its center, then we should move this item to the top or bottom to make it visible
        final float translateY;
        final float translateX;
        float scaleXF = 3f;

        if (CarouselLayoutManager.VERTICAL == orientation) {
            final float translateYGeneral = child.getMeasuredHeight() * (1 - scale) / scaleXF;
            translateY = Math.signum(itemPositionToCenterDiff) * translateYGeneral;
            translateX = 0;
        } else {
            final float translateXGeneral = child.getMeasuredWidth() * (1 - scale) / scaleXF;
            translateX = Math.signum(itemPositionToCenterDiff) * translateXGeneral;
            translateY = 0;
        }
        return new ItemTransformation(scale, scale, translateX, translateY);
    }
}