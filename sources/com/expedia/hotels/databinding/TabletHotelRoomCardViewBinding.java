package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.infosite.details.roomoffers.HotelRoomCardView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class TabletHotelRoomCardViewBinding implements InterfaceC29070a {

    @NonNull
    public final LinearLayout hotelRoomInfoContainer;

    @NonNull
    private final HotelRoomCardView rootView;

    @NonNull
    public final LinearLayout tabletHotelRoomDetailContainer;

    private TabletHotelRoomCardViewBinding(@NonNull HotelRoomCardView hotelRoomCardView, @NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2) {
        this.rootView = hotelRoomCardView;
        this.hotelRoomInfoContainer = linearLayout;
        this.tabletHotelRoomDetailContainer = linearLayout2;
    }

    @NonNull
    public static TabletHotelRoomCardViewBinding bind(@NonNull View view) {
        int i14 = C15181R.id.hotel_room_info_container;
        LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
        if (linearLayout != null) {
            i14 = C15181R.id.tablet_hotel_room_detail_container;
            LinearLayout linearLayout2 = (LinearLayout) C29071b.m86554a(view, i14);
            if (linearLayout2 != null) {
                return new TabletHotelRoomCardViewBinding((HotelRoomCardView) view, linearLayout, linearLayout2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static TabletHotelRoomCardViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static TabletHotelRoomCardViewBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C15181R.layout.tablet_hotel_room_card_view, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public HotelRoomCardView getRoot() {
        return this.rootView;
    }
}
