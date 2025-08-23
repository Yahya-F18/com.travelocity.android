package com.expedia.android.design.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.component.UDSCardView;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class UdsCardviewTestIconLeftBinding implements InterfaceC29070a {

    @NonNull
    private final UDSCardView rootView;

    private UdsCardviewTestIconLeftBinding(@NonNull UDSCardView uDSCardView) {
        this.rootView = uDSCardView;
    }

    @NonNull
    public static UdsCardviewTestIconLeftBinding bind(@NonNull View view) {
        if (view != null) {
            return new UdsCardviewTestIconLeftBinding((UDSCardView) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static UdsCardviewTestIconLeftBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static UdsCardviewTestIconLeftBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9671R.layout.uds_cardview_test_icon_left, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public UDSCardView getRoot() {
        return this.rootView;
    }
}
