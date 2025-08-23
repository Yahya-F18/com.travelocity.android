package com.expedia.packages.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSButton;
import com.expedia.hotels.search.travelerpicker.NewHotelTravelerPickerWidget;
import com.expedia.legacy.search.view.NewPackageMultiRoomPicker;
import com.expedia.packages.C16389R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes6.dex */
public final class NewPackageMultiRoomPickerBinding implements InterfaceC29070a {

    @NonNull
    public final NewHotelTravelerPickerWidget newTravelerPickerView;

    @NonNull
    public final TextView roomCountLabel;

    @NonNull
    public final UDSButton roomRemoveLabel;

    @NonNull
    private final NewPackageMultiRoomPicker rootView;

    private NewPackageMultiRoomPickerBinding(@NonNull NewPackageMultiRoomPicker newPackageMultiRoomPicker, @NonNull NewHotelTravelerPickerWidget newHotelTravelerPickerWidget, @NonNull TextView textView, @NonNull UDSButton uDSButton) {
        this.rootView = newPackageMultiRoomPicker;
        this.newTravelerPickerView = newHotelTravelerPickerWidget;
        this.roomCountLabel = textView;
        this.roomRemoveLabel = uDSButton;
    }

    @NonNull
    public static NewPackageMultiRoomPickerBinding bind(@NonNull View view) {
        int i14 = C16389R.id.new_traveler_picker_view;
        NewHotelTravelerPickerWidget newHotelTravelerPickerWidget = (NewHotelTravelerPickerWidget) C29071b.m86554a(view, i14);
        if (newHotelTravelerPickerWidget != null) {
            i14 = C16389R.id.room_count_label;
            TextView textView = (TextView) C29071b.m86554a(view, i14);
            if (textView != null) {
                i14 = C16389R.id.room_remove_label;
                UDSButton uDSButton = (UDSButton) C29071b.m86554a(view, i14);
                if (uDSButton != null) {
                    return new NewPackageMultiRoomPickerBinding((NewPackageMultiRoomPicker) view, newHotelTravelerPickerWidget, textView, uDSButton);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static NewPackageMultiRoomPickerBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static NewPackageMultiRoomPickerBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C16389R.layout.new_package_multi_room_picker, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public NewPackageMultiRoomPicker getRoot() {
        return this.rootView;
    }
}
