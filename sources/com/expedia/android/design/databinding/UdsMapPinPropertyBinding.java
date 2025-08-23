package com.expedia.android.design.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.expedia.android.design.C9671R;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class UdsMapPinPropertyBinding implements InterfaceC29070a {

    @NonNull
    public final FrameLayout defaultStateContainer;

    @NonNull
    private final FrameLayout rootView;

    private UdsMapPinPropertyBinding(@NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2) {
        this.rootView = frameLayout;
        this.defaultStateContainer = frameLayout2;
    }

    @NonNull
    public static UdsMapPinPropertyBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        FrameLayout frameLayout = (FrameLayout) view;
        return new UdsMapPinPropertyBinding(frameLayout, frameLayout);
    }

    @NonNull
    public static UdsMapPinPropertyBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static UdsMapPinPropertyBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9671R.layout.uds_map_pin_property, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
