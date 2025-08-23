package com.expedia.p125lx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.infosite.activityinfo.view.LXActivityInfoWidget;
import p264g8.InterfaceC29070a;

/* loaded from: classes2.dex */
public final class LxActivityInfoViewStubBinding implements InterfaceC29070a {

    @NonNull
    private final LXActivityInfoWidget rootView;

    private LxActivityInfoViewStubBinding(@NonNull LXActivityInfoWidget lXActivityInfoWidget) {
        this.rootView = lXActivityInfoWidget;
    }

    @NonNull
    public static LxActivityInfoViewStubBinding bind(@NonNull View view) {
        if (view != null) {
            return new LxActivityInfoViewStubBinding((LXActivityInfoWidget) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static LxActivityInfoViewStubBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LxActivityInfoViewStubBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C16007R.layout.lx_activity_info_view_stub, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public LXActivityInfoWidget getRoot() {
        return this.rootView;
    }
}
