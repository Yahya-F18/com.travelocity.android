package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSMessagingCard;
import com.expedia.bookings.C9869R;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class CouponsStorefrontCardViewBinding implements InterfaceC29070a {

    @NonNull
    private final UDSMessagingCard rootView;

    private CouponsStorefrontCardViewBinding(@NonNull UDSMessagingCard uDSMessagingCard) {
        this.rootView = uDSMessagingCard;
    }

    @NonNull
    public static CouponsStorefrontCardViewBinding bind(@NonNull View view) {
        if (view != null) {
            return new CouponsStorefrontCardViewBinding((UDSMessagingCard) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static CouponsStorefrontCardViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static CouponsStorefrontCardViewBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9869R.layout.coupons_storefront_card_view, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public UDSMessagingCard getRoot() {
        return this.rootView;
    }
}
