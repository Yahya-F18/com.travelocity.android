package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.travelerselector.errorview.TravelerSelectorErrorView;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class TestTravelerSelectorErrorViewBinding implements InterfaceC29070a {

    @NonNull
    public final TravelerSelectorErrorView errorPickerView;

    @NonNull
    private final TravelerSelectorErrorView rootView;

    private TestTravelerSelectorErrorViewBinding(@NonNull TravelerSelectorErrorView travelerSelectorErrorView, @NonNull TravelerSelectorErrorView travelerSelectorErrorView2) {
        this.rootView = travelerSelectorErrorView;
        this.errorPickerView = travelerSelectorErrorView2;
    }

    @NonNull
    public static TestTravelerSelectorErrorViewBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        TravelerSelectorErrorView travelerSelectorErrorView = (TravelerSelectorErrorView) view;
        return new TestTravelerSelectorErrorViewBinding(travelerSelectorErrorView, travelerSelectorErrorView);
    }

    @NonNull
    public static TestTravelerSelectorErrorViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static TestTravelerSelectorErrorViewBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.test_traveler_selector_error_view, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public TravelerSelectorErrorView getRoot() {
        return this.rootView;
    }
}
