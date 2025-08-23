package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSBanner;
import com.expedia.bookings.androidcommon.C10001R;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class BrandDeprecationBookingDeadlineBannerBinding implements InterfaceC29070a {

    @NonNull
    public final UDSBanner brandDeprecationBanner;

    @NonNull
    private final UDSBanner rootView;

    private BrandDeprecationBookingDeadlineBannerBinding(@NonNull UDSBanner uDSBanner, @NonNull UDSBanner uDSBanner2) {
        this.rootView = uDSBanner;
        this.brandDeprecationBanner = uDSBanner2;
    }

    @NonNull
    public static BrandDeprecationBookingDeadlineBannerBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        UDSBanner uDSBanner = (UDSBanner) view;
        return new BrandDeprecationBookingDeadlineBannerBinding(uDSBanner, uDSBanner);
    }

    @NonNull
    public static BrandDeprecationBookingDeadlineBannerBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static BrandDeprecationBookingDeadlineBannerBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.brand_deprecation_booking_deadline_banner, viewGroup, false);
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
