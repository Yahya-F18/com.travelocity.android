package com.expedia.flights.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.flights.C14424R;
import com.expedia.flights.error.FlightSearchFormErrorView;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class TestFlightsSearchFormErrorViewBinding implements InterfaceC29070a {

    @NonNull
    private final FlightSearchFormErrorView rootView;

    private TestFlightsSearchFormErrorViewBinding(@NonNull FlightSearchFormErrorView flightSearchFormErrorView) {
        this.rootView = flightSearchFormErrorView;
    }

    @NonNull
    public static TestFlightsSearchFormErrorViewBinding bind(@NonNull View view) {
        if (view != null) {
            return new TestFlightsSearchFormErrorViewBinding((FlightSearchFormErrorView) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static TestFlightsSearchFormErrorViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static TestFlightsSearchFormErrorViewBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C14424R.layout.test_flights_search_form_error_view, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public FlightSearchFormErrorView getRoot() {
        return this.rootView;
    }
}
