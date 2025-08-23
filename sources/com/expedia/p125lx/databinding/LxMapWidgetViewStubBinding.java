package com.expedia.p125lx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.infosite.map.view.LXMapContainer;
import p264g8.InterfaceC29070a;

/* loaded from: classes2.dex */
public final class LxMapWidgetViewStubBinding implements InterfaceC29070a {

    @NonNull
    private final LXMapContainer rootView;

    private LxMapWidgetViewStubBinding(@NonNull LXMapContainer lXMapContainer) {
        this.rootView = lXMapContainer;
    }

    @NonNull
    public static LxMapWidgetViewStubBinding bind(@NonNull View view) {
        if (view != null) {
            return new LxMapWidgetViewStubBinding((LXMapContainer) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static LxMapWidgetViewStubBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LxMapWidgetViewStubBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C16007R.layout.lx_map_widget_view_stub, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public LXMapContainer getRoot() {
        return this.rootView;
    }
}
