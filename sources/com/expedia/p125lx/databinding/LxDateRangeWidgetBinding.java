package com.expedia.p125lx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.p125lx.C16007R;
import p264g8.InterfaceC29070a;

/* loaded from: classes2.dex */
public final class LxDateRangeWidgetBinding implements InterfaceC29070a {

    @NonNull
    public final LinearLayout dateContainer;

    @NonNull
    private final LinearLayout rootView;

    private LxDateRangeWidgetBinding(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.dateContainer = linearLayout2;
    }

    @NonNull
    public static LxDateRangeWidgetBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        LinearLayout linearLayout = (LinearLayout) view;
        return new LxDateRangeWidgetBinding(linearLayout, linearLayout);
    }

    @NonNull
    public static LxDateRangeWidgetBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LxDateRangeWidgetBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C16007R.layout.lx_date_range_widget, viewGroup, false);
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
