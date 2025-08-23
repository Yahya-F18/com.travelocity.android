package com.expedia.p125lx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.infosite.date.view.LXDateRangeWidget;
import p264g8.InterfaceC29070a;

/* loaded from: classes2.dex */
public final class LxDateRangeWidgetViewStubBinding implements InterfaceC29070a {

    @NonNull
    private final LXDateRangeWidget rootView;

    private LxDateRangeWidgetViewStubBinding(@NonNull LXDateRangeWidget lXDateRangeWidget) {
        this.rootView = lXDateRangeWidget;
    }

    @NonNull
    public static LxDateRangeWidgetViewStubBinding bind(@NonNull View view) {
        if (view != null) {
            return new LxDateRangeWidgetViewStubBinding((LXDateRangeWidget) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static LxDateRangeWidgetViewStubBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LxDateRangeWidgetViewStubBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C16007R.layout.lx_date_range_widget_view_stub, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public LXDateRangeWidget getRoot() {
        return this.rootView;
    }
}
