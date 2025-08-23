package com.expedia.p125lx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.infosite.expandableinfo.LXExpandableInfoWidget;
import p264g8.InterfaceC29070a;

/* loaded from: classes2.dex */
public final class LxExpandableInfoWidgetViewStubBinding implements InterfaceC29070a {

    @NonNull
    private final LXExpandableInfoWidget rootView;

    private LxExpandableInfoWidgetViewStubBinding(@NonNull LXExpandableInfoWidget lXExpandableInfoWidget) {
        this.rootView = lXExpandableInfoWidget;
    }

    @NonNull
    public static LxExpandableInfoWidgetViewStubBinding bind(@NonNull View view) {
        if (view != null) {
            return new LxExpandableInfoWidgetViewStubBinding((LXExpandableInfoWidget) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static LxExpandableInfoWidgetViewStubBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LxExpandableInfoWidgetViewStubBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C16007R.layout.lx_expandable_info_widget_view_stub, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public LXExpandableInfoWidget getRoot() {
        return this.rootView;
    }
}
