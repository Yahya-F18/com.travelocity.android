package com.expedia.flights.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSBanner;
import com.expedia.flights.C14424R;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class FrdBannerBinding implements InterfaceC29070a {

    @NonNull
    private final UDSBanner rootView;

    private FrdBannerBinding(@NonNull UDSBanner uDSBanner) {
        this.rootView = uDSBanner;
    }

    @NonNull
    public static FrdBannerBinding bind(@NonNull View view) {
        if (view != null) {
            return new FrdBannerBinding((UDSBanner) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static FrdBannerBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FrdBannerBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C14424R.layout.frd_banner, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public UDSBanner getRoot() {
        return this.rootView;
    }
}
