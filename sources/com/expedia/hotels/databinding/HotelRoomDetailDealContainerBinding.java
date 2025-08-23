package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.egcomponents.badge.BadgeWidget;
import com.expedia.hotels.C15181R;
import com.p063eg.android.p064ui.components.UDSBadge;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class HotelRoomDetailDealContainerBinding implements InterfaceC29070a {

    @NonNull
    public final LinearLayout dealContainer;

    @NonNull
    public final UDSBadge roomOfferDealBadge;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final BadgeWidget secondaryBadge;

    private HotelRoomDetailDealContainerBinding(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull UDSBadge uDSBadge, @NonNull BadgeWidget badgeWidget) {
        this.rootView = linearLayout;
        this.dealContainer = linearLayout2;
        this.roomOfferDealBadge = uDSBadge;
        this.secondaryBadge = badgeWidget;
    }

    @NonNull
    public static HotelRoomDetailDealContainerBinding bind(@NonNull View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i14 = C15181R.id.room_offer_deal_badge;
        UDSBadge uDSBadge = (UDSBadge) C29071b.m86554a(view, i14);
        if (uDSBadge != null) {
            i14 = C15181R.id.secondary_badge;
            BadgeWidget badgeWidget = (BadgeWidget) C29071b.m86554a(view, i14);
            if (badgeWidget != null) {
                return new HotelRoomDetailDealContainerBinding(linearLayout, linearLayout, uDSBadge, badgeWidget);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static HotelRoomDetailDealContainerBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static HotelRoomDetailDealContainerBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C15181R.layout.hotel_room_detail_deal_container, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
