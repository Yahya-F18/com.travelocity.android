package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSMessagingCard;
import com.expedia.bookings.C9869R;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class TripPlanningHotelXSellViewBinding implements InterfaceC29070a {

    @NonNull
    private final UDSMessagingCard rootView;

    private TripPlanningHotelXSellViewBinding(@NonNull UDSMessagingCard uDSMessagingCard) {
        this.rootView = uDSMessagingCard;
    }

    @NonNull
    public static TripPlanningHotelXSellViewBinding bind(@NonNull View view) {
        if (view != null) {
            return new TripPlanningHotelXSellViewBinding((UDSMessagingCard) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static TripPlanningHotelXSellViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static TripPlanningHotelXSellViewBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9869R.layout.trip_planning_hotel_x_sell_view, viewGroup, false);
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
