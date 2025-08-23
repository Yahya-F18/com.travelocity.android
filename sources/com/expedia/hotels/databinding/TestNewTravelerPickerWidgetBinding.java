package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.search.travelerpicker.NewHotelTravelerPickerWidget;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class TestNewTravelerPickerWidgetBinding implements InterfaceC29070a {

    @NonNull
    private final NewHotelTravelerPickerWidget rootView;

    private TestNewTravelerPickerWidgetBinding(@NonNull NewHotelTravelerPickerWidget newHotelTravelerPickerWidget) {
        this.rootView = newHotelTravelerPickerWidget;
    }

    @NonNull
    public static TestNewTravelerPickerWidgetBinding bind(@NonNull View view) {
        if (view != null) {
            return new TestNewTravelerPickerWidgetBinding((NewHotelTravelerPickerWidget) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static TestNewTravelerPickerWidgetBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static TestNewTravelerPickerWidgetBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C15181R.layout.test_new_traveler_picker_widget, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public NewHotelTravelerPickerWidget getRoot() {
        return this.rootView;
    }
}
