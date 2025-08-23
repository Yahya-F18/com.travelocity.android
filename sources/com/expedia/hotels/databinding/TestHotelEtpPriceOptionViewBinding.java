package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.infosite.etp.views.ETPPriceOptionView;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class TestHotelEtpPriceOptionViewBinding implements InterfaceC29070a {

    @NonNull
    private final ETPPriceOptionView rootView;

    private TestHotelEtpPriceOptionViewBinding(@NonNull ETPPriceOptionView eTPPriceOptionView) {
        this.rootView = eTPPriceOptionView;
    }

    @NonNull
    public static TestHotelEtpPriceOptionViewBinding bind(@NonNull View view) {
        if (view != null) {
            return new TestHotelEtpPriceOptionViewBinding((ETPPriceOptionView) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static TestHotelEtpPriceOptionViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static TestHotelEtpPriceOptionViewBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C15181R.layout.test_hotel_etp_price_option_view, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public ETPPriceOptionView getRoot() {
        return this.rootView;
    }
}
