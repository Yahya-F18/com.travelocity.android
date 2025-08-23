package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.infosite.etp.views.ETPContainer;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class TestHotelEtpPriceContainerViewBinding implements InterfaceC29070a {

    @NonNull
    private final ETPContainer rootView;

    private TestHotelEtpPriceContainerViewBinding(@NonNull ETPContainer eTPContainer) {
        this.rootView = eTPContainer;
    }

    @NonNull
    public static TestHotelEtpPriceContainerViewBinding bind(@NonNull View view) {
        if (view != null) {
            return new TestHotelEtpPriceContainerViewBinding((ETPContainer) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static TestHotelEtpPriceContainerViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static TestHotelEtpPriceContainerViewBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C15181R.layout.test_hotel_etp_price_container_view, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public ETPContainer getRoot() {
        return this.rootView;
    }
}
