package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.itin.common.ItinPricingAdditionalInfoView;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class ActivityItinAdditionalInfoBinding implements InterfaceC29070a {

    @NonNull
    public final ItinPricingAdditionalInfoView itinAddtionalInfoView;

    @NonNull
    private final ItinPricingAdditionalInfoView rootView;

    private ActivityItinAdditionalInfoBinding(@NonNull ItinPricingAdditionalInfoView itinPricingAdditionalInfoView, @NonNull ItinPricingAdditionalInfoView itinPricingAdditionalInfoView2) {
        this.rootView = itinPricingAdditionalInfoView;
        this.itinAddtionalInfoView = itinPricingAdditionalInfoView2;
    }

    @NonNull
    public static ActivityItinAdditionalInfoBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        ItinPricingAdditionalInfoView itinPricingAdditionalInfoView = (ItinPricingAdditionalInfoView) view;
        return new ActivityItinAdditionalInfoBinding(itinPricingAdditionalInfoView, itinPricingAdditionalInfoView);
    }

    @NonNull
    public static ActivityItinAdditionalInfoBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityItinAdditionalInfoBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9869R.layout.activity_itin_additional_info, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public ItinPricingAdditionalInfoView getRoot() {
        return this.rootView;
    }
}
