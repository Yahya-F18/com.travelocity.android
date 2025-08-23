package com.expedia.android.design.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.component.UDSLoader;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class UdsFloatingLoaderBinding implements InterfaceC29070a {

    @NonNull
    public final FrameLayout loaderBackgroundFrame;

    @NonNull
    private final FrameLayout rootView;

    @NonNull
    public final UDSLoader udsLoader;

    private UdsFloatingLoaderBinding(@NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2, @NonNull UDSLoader uDSLoader) {
        this.rootView = frameLayout;
        this.loaderBackgroundFrame = frameLayout2;
        this.udsLoader = uDSLoader;
    }

    @NonNull
    public static UdsFloatingLoaderBinding bind(@NonNull View view) {
        FrameLayout frameLayout = (FrameLayout) view;
        int i14 = C9671R.id.uds_loader;
        UDSLoader uDSLoader = (UDSLoader) C29071b.m86554a(view, i14);
        if (uDSLoader != null) {
            return new UdsFloatingLoaderBinding(frameLayout, frameLayout, uDSLoader);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static UdsFloatingLoaderBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static UdsFloatingLoaderBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9671R.layout.uds_floating_loader, viewGroup, false);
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
