package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.bookings.androidcommon.C10001R;
import com.p063eg.android.p064ui.components.EGDSSlider;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class RangeFilterSectionBinding implements InterfaceC29070a {

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final EGDSSlider slider;

    @NonNull
    public final TextView sliderTitle;

    private RangeFilterSectionBinding(@NonNull LinearLayout linearLayout, @NonNull EGDSSlider eGDSSlider, @NonNull TextView textView) {
        this.rootView = linearLayout;
        this.slider = eGDSSlider;
        this.sliderTitle = textView;
    }

    @NonNull
    public static RangeFilterSectionBinding bind(@NonNull View view) {
        int i14 = C10001R.id.slider;
        EGDSSlider eGDSSlider = (EGDSSlider) C29071b.m86554a(view, i14);
        if (eGDSSlider != null) {
            i14 = C10001R.id.slider_title;
            TextView textView = (TextView) C29071b.m86554a(view, i14);
            if (textView != null) {
                return new RangeFilterSectionBinding((LinearLayout) view, eGDSSlider, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static RangeFilterSectionBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static RangeFilterSectionBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.range_filter_section, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
