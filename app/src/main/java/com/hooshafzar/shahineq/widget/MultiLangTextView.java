package com.hooshafzar.shahineq.widget;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.core.content.res.ResourcesCompat;

import com.hooshafzar.shahineq.R;

import java.util.Locale;

public class MultiLangTextView extends androidx.appcompat.widget.AppCompatTextView {

    public MultiLangTextView(Context context) {
        super(context);
        init(context); // Call the initialization method
    }

    // This constructor is used when the view is inflated from XML
    public MultiLangTextView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init(context); // Call the initialization method
    }

    // This constructor is used when the view is inflated from XML with a style
    public MultiLangTextView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context); // Call the initialization method
    }

    /**
     * Initializes the view, checks the current language, and sets the typeface accordingly.
     * @param context The context of the view.
     */
    private void init(Context context) {
        // Check if the current system language is Persian ("fa")
        if (!Locale.getDefault().getLanguage().equals("en")) {
            try {
                // Create a Typeface object from the font file in the assets folder

//                Typeface persianTypeface = Typeface.createFromAsset(context.getAssets(), "fonts/iran_sans_fa.ttf"); // Make sure the font name matches
                Typeface persianTypeface = ResourcesCompat.getFont(context, R.font.iran_sans_fa); // Make sure the font name matches

                // Apply the custom typeface to this TextView
                setTypeface(persianTypeface);
            } catch (Exception e) {
                // If the font file is not found or fails to load, log the error.
                // The TextView will fall back to the default system font.
                e.printStackTrace();
            }
        }
        // If the language is not Persian, no action is needed.
        // The TextView will automatically use the default system font.
    }
}