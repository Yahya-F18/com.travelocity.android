package com.expedia.android.trips.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.itin.confirmation.coupon.ItinConfirmationCouponInfoView;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class ItinConfirmationCouponInfoViewBinding implements InterfaceC29070a {

    @NonNull
    private final ItinConfirmationCouponInfoView rootView;

    private ItinConfirmationCouponInfoViewBinding(@NonNull ItinConfirmationCouponInfoView itinConfirmationCouponInfoView) {
        this.rootView = itinConfirmationCouponInfoView;
    }

    @NonNull
    public static ItinConfirmationCouponInfoViewBinding bind(@NonNull View view) {
        if (view != null) {
            return new ItinConfirmationCouponInfoViewBinding((ItinConfirmationCouponInfoView) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static ItinConfirmationCouponInfoViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItinConfirmationCouponInfoViewBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9867R.layout.itin_confirmation_coupon_info_view, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public ItinConfirmationCouponInfoView getRoot() {
        return this.rootView;
    }
}
