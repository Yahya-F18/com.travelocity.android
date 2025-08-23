package com.expedia.p125lx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSLink;
import com.expedia.p125lx.C16007R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes2.dex */
public final class LxCleanlinessSummaryLayoutBinding implements InterfaceC29070a {

    @NonNull
    public final LinearLayout cleaningMeasures;

    @NonNull
    public final LinearLayout cleaningMeasuresContainer;

    @NonNull
    public final TextView cleaningMeasuresHeading;

    @NonNull
    public final UDSLink cleanlinessDetailRef;

    @NonNull
    private final LinearLayout rootView;

    private LxCleanlinessSummaryLayoutBinding(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull LinearLayout linearLayout3, @NonNull TextView textView, @NonNull UDSLink uDSLink) {
        this.rootView = linearLayout;
        this.cleaningMeasures = linearLayout2;
        this.cleaningMeasuresContainer = linearLayout3;
        this.cleaningMeasuresHeading = textView;
        this.cleanlinessDetailRef = uDSLink;
    }

    @NonNull
    public static LxCleanlinessSummaryLayoutBinding bind(@NonNull View view) {
        int i14 = C16007R.id.cleaning_measures;
        LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
        if (linearLayout != null) {
            LinearLayout linearLayout2 = (LinearLayout) view;
            i14 = C16007R.id.cleaning_measures_heading;
            TextView textView = (TextView) C29071b.m86554a(view, i14);
            if (textView != null) {
                i14 = C16007R.id.cleanliness_detail_ref;
                UDSLink uDSLink = (UDSLink) C29071b.m86554a(view, i14);
                if (uDSLink != null) {
                    return new LxCleanlinessSummaryLayoutBinding(linearLayout2, linearLayout, linearLayout2, textView, uDSLink);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static LxCleanlinessSummaryLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LxCleanlinessSummaryLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C16007R.layout.lx_cleanliness_summary_layout, viewGroup, false);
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
