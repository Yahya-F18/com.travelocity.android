package com.expedia.p125lx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.infosite.cleanliness.LXCleanlinessSummaryWidget;
import p264g8.InterfaceC29070a;

/* loaded from: classes2.dex */
public final class LxCleanlinessSummaryViewStubBinding implements InterfaceC29070a {

    @NonNull
    private final LXCleanlinessSummaryWidget rootView;

    private LxCleanlinessSummaryViewStubBinding(@NonNull LXCleanlinessSummaryWidget lXCleanlinessSummaryWidget) {
        this.rootView = lXCleanlinessSummaryWidget;
    }

    @NonNull
    public static LxCleanlinessSummaryViewStubBinding bind(@NonNull View view) {
        if (view != null) {
            return new LxCleanlinessSummaryViewStubBinding((LXCleanlinessSummaryWidget) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static LxCleanlinessSummaryViewStubBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LxCleanlinessSummaryViewStubBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C16007R.layout.lx_cleanliness_summary_view_stub, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public LXCleanlinessSummaryWidget getRoot() {
        return this.rootView;
    }
}
