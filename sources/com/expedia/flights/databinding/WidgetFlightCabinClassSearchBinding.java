package com.expedia.flights.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.flights.C14424R;
import com.expedia.legacy.search.view.FlightCabinClassPickerView;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class WidgetFlightCabinClassSearchBinding implements InterfaceC29070a {

    @NonNull
    public final FlightCabinClassPickerView flightClassView;

    @NonNull
    private final FlightCabinClassPickerView rootView;

    private WidgetFlightCabinClassSearchBinding(@NonNull FlightCabinClassPickerView flightCabinClassPickerView, @NonNull FlightCabinClassPickerView flightCabinClassPickerView2) {
        this.rootView = flightCabinClassPickerView;
        this.flightClassView = flightCabinClassPickerView2;
    }

    @NonNull
    public static WidgetFlightCabinClassSearchBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        FlightCabinClassPickerView flightCabinClassPickerView = (FlightCabinClassPickerView) view;
        return new WidgetFlightCabinClassSearchBinding(flightCabinClassPickerView, flightCabinClassPickerView);
    }

    @NonNull
    public static WidgetFlightCabinClassSearchBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static WidgetFlightCabinClassSearchBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C14424R.layout.widget_flight_cabin_class_search, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public FlightCabinClassPickerView getRoot() {
        return this.rootView;
    }
}
