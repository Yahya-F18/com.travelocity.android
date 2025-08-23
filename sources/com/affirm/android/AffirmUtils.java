package com.affirm.android;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import android.view.View;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.util.Map;

/* loaded from: classes12.dex */
public final class AffirmUtils {
    private AffirmUtils() {
    }

    public static void closeInputStream(InputStream inputStream) throws IOException {
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e14) {
                AffirmLog.m34693e("Failed to close InputStream!", e14);
            }
        }
    }

    public static SpannableString createSpannableForText(@NonNull String str, float f14, @NonNull AffirmLogoType affirmLogoType, @NonNull AffirmColor affirmColor, @NonNull Context context) {
        Resources resources = context.getResources();
        return getSpannable(str, f14, affirmLogoType != AffirmLogoType.AFFIRM_DISPLAY_TYPE_TEXT ? resources.getDrawable(affirmLogoType.getDrawableRes(affirmColor)).mutate() : null, affirmColor, resources);
    }

    public static void debuggableWebView(@NonNull Context context) {
        if ((context.getApplicationInfo().flags & 2) != 0) {
            WebView.setWebContentsDebuggingEnabled(true);
        }
    }

    public static int decimalDollarsToIntegerCents(BigDecimal bigDecimal) {
        return bigDecimal.movePointRight(2).intValue();
    }

    public static Activity getActivityFromView(View view) {
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }

    private static ImageSpan getLogoSpan(float f14, @NonNull Drawable drawable, @NonNull AffirmColor affirmColor, @NonNull Resources resources) {
        float f15 = f14 * 1.0f;
        float intrinsicWidth = drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight();
        if (affirmColor != AffirmColor.AFFIRM_COLOR_TYPE_BLUE_BLACK && affirmColor != AffirmColor.AFFIRM_COLOR_TYPE_BLUE) {
            drawable.setColorFilter(resources.getColor(affirmColor.getColorRes()), PorterDuff.Mode.SRC_ATOP);
        }
        drawable.setBounds(0, 0, Math.round(intrinsicWidth * f15), Math.round(f15));
        return new ImageSpan(drawable, 1);
    }

    private static SpannableString getSpannable(@NonNull String str, float f14, Drawable drawable, @NonNull AffirmColor affirmColor, @NonNull Resources resources) {
        int iIndexOf = str.indexOf("{affirm_logo}");
        if (drawable == null || iIndexOf == -1) {
            return new SpannableString(str.replace("{affirm_logo}", ""));
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(getLogoSpan(f14, drawable, affirmColor, resources), iIndexOf, iIndexOf + 13, 17);
        return spannableString;
    }

    public static String readInputStream(@NonNull InputStream inputStream) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, Charset.forName("UTF-8")));
        StringBuilder sb4 = new StringBuilder();
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                inputStream.close();
                bufferedReader.close();
                return sb4.toString();
            }
            sb4.append(line);
            sb4.append('\n');
        }
    }

    public static String replacePlaceholders(@NonNull String str, @NonNull Map<String, String> map) {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            str = str.replace("{{" + ((Object) entry.getKey()) + "}}", entry.getValue());
        }
        return str;
    }

    public static <T> void requireNonNull(T t14) {
        t14.getClass();
    }

    public static <T> void requireNonNull(T t14, String str) {
        if (t14 == null) {
            throw new NullPointerException(str);
        }
    }
}
