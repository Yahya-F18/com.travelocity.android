package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.search.multiroom.HotelMultiRoomGuestWidget;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class HotelMultiRoomTravelerStubBinding implements InterfaceC29070a {

    @NonNull
    private final HotelMultiRoomGuestWidget rootView;

    private HotelMultiRoomTravelerStubBinding(@NonNull HotelMultiRoomGuestWidget hotelMultiRoomGuestWidget) {
        this.rootView = hotelMultiRoomGuestWidget;
    }

    @NonNull
    public static HotelMultiRoomTravelerStubBinding bind(@NonNull View view) {
        if (view != null) {
            return new HotelMultiRoomTravelerStubBinding((HotelMultiRoomGuestWidget) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static HotelMultiRoomTravelerStubBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static HotelMultiRoomTravelerStubBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C15181R.layout.hotel_multi_room_traveler_stub, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public HotelMultiRoomGuestWidget getRoot() {
        return this.rootView;
    }
}
