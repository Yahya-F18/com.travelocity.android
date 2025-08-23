package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.search.travelerpicker.NewTravelerPickerErrorView;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class TestNewTravelerPickerErrorViewBinding implements InterfaceC29070a {

    @NonNull
    private final NewTravelerPickerErrorView rootView;

    private TestNewTravelerPickerErrorViewBinding(@NonNull NewTravelerPickerErrorView newTravelerPickerErrorView) {
        this.rootView = newTravelerPickerErrorView;
    }

    @NonNull
    public static TestNewTravelerPickerErrorViewBinding bind(@NonNull View view) {
        if (view != null) {
            return new TestNewTravelerPickerErrorViewBinding((NewTravelerPickerErrorView) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static TestNewTravelerPickerErrorViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static TestNewTravelerPickerErrorViewBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.test_new_traveler_picker_error_view, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public NewTravelerPickerErrorView getRoot() {
        return this.rootView;
    }
}
