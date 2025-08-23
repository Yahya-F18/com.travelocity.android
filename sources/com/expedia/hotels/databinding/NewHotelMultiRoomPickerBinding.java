package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSButton;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.search.multiroom.roompicker.NewHotelMultiRoomPicker;
import com.expedia.hotels.search.travelerpicker.NewHotelTravelerPickerWidget;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class NewHotelMultiRoomPickerBinding implements InterfaceC29070a {

    @NonNull
    public final NewHotelTravelerPickerWidget guestPickerView;

    @NonNull
    public final TextView roomCountLabel;

    @NonNull
    public final UDSButton roomRemoveLabel;

    @NonNull
    private final NewHotelMultiRoomPicker rootView;

    private NewHotelMultiRoomPickerBinding(@NonNull NewHotelMultiRoomPicker newHotelMultiRoomPicker, @NonNull NewHotelTravelerPickerWidget newHotelTravelerPickerWidget, @NonNull TextView textView, @NonNull UDSButton uDSButton) {
        this.rootView = newHotelMultiRoomPicker;
        this.guestPickerView = newHotelTravelerPickerWidget;
        this.roomCountLabel = textView;
        this.roomRemoveLabel = uDSButton;
    }

    @NonNull
    public static NewHotelMultiRoomPickerBinding bind(@NonNull View view) {
        int i14 = C15181R.id.guest_picker_view;
        NewHotelTravelerPickerWidget newHotelTravelerPickerWidget = (NewHotelTravelerPickerWidget) C29071b.m86554a(view, i14);
        if (newHotelTravelerPickerWidget != null) {
            i14 = C15181R.id.room_count_label;
            TextView textView = (TextView) C29071b.m86554a(view, i14);
            if (textView != null) {
                i14 = C15181R.id.room_remove_label;
                UDSButton uDSButton = (UDSButton) C29071b.m86554a(view, i14);
                if (uDSButton != null) {
                    return new NewHotelMultiRoomPickerBinding((NewHotelMultiRoomPicker) view, newHotelTravelerPickerWidget, textView, uDSButton);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static NewHotelMultiRoomPickerBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static NewHotelMultiRoomPickerBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C15181R.layout.new_hotel_multi_room_picker, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public NewHotelMultiRoomPicker getRoot() {
        return this.rootView;
    }
}
