package com.google.android.gms.common.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.Button;
import com.google.android.gms.base.C18794R;
import com.google.android.gms.common.util.DeviceProperties;
import p167d3.C21209a;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes10.dex */
public final class zaaa extends Button {
    public zaaa(Context context, AttributeSet attributeSet) {
        super(context, null, R.attr.buttonStyle);
    }

    private static final int zab(int i14, int i15, int i16, int i17) {
        if (i14 == 0) {
            return i15;
        }
        if (i14 == 1) {
            return i16;
        }
        if (i14 == 2) {
            return i17;
        }
        throw new IllegalStateException("Unknown color scheme: " + i14);
    }

    public final void zaa(Resources resources, int i14, int i15) {
        setTypeface(Typeface.DEFAULT_BOLD);
        setTextSize(14.0f);
        int i16 = (int) ((resources.getDisplayMetrics().density * 48.0f) + 0.5f);
        setMinHeight(i16);
        setMinWidth(i16);
        int i17 = C18794R.drawable.common_google_signin_btn_icon_dark;
        int i18 = C18794R.drawable.common_google_signin_btn_icon_light;
        int iZab = zab(i15, i17, i18, i18);
        int i19 = C18794R.drawable.common_google_signin_btn_text_dark;
        int i24 = C18794R.drawable.common_google_signin_btn_text_light;
        int iZab2 = zab(i15, i19, i24, i24);
        if (i14 == 0 || i14 == 1) {
            iZab = iZab2;
        } else if (i14 != 2) {
            throw new IllegalStateException("Unknown button size: " + i14);
        }
        Drawable drawableM62335r = C21209a.m62335r(resources.getDrawable(iZab));
        C21209a.m62332o(drawableM62335r, resources.getColorStateList(C18794R.color.common_google_signin_btn_tint));
        C21209a.m62333p(drawableM62335r, PorterDuff.Mode.SRC_ATOP);
        setBackgroundDrawable(drawableM62335r);
        int i25 = C18794R.color.common_google_signin_btn_text_dark;
        int i26 = C18794R.color.common_google_signin_btn_text_light;
        setTextColor((ColorStateList) Preconditions.checkNotNull(resources.getColorStateList(zab(i15, i25, i26, i26))));
        if (i14 == 0) {
            setText(resources.getString(C18794R.string.common_signin_button_text));
        } else if (i14 == 1) {
            setText(resources.getString(C18794R.string.common_signin_button_text_long));
        } else {
            if (i14 != 2) {
                throw new IllegalStateException("Unknown button size: " + i14);
            }
            setText((CharSequence) null);
        }
        setTransformationMethod(null);
        if (DeviceProperties.isWearable(getContext())) {
            setGravity(19);
        }
    }
}
