package com.expedia.android.design.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.component.UDSPill;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class UdsPillViewHolderBinding implements InterfaceC29070a {

    @NonNull
    private final UDSPill rootView;

    private UdsPillViewHolderBinding(@NonNull UDSPill uDSPill) {
        this.rootView = uDSPill;
    }

    @NonNull
    public static UdsPillViewHolderBinding bind(@NonNull View view) {
        if (view != null) {
            return new UdsPillViewHolderBinding((UDSPill) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static UdsPillViewHolderBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static UdsPillViewHolderBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9671R.layout.uds_pill_view_holder, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public UDSPill getRoot() {
        return this.rootView;
    }
}
