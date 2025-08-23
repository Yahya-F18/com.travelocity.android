package com.expedia.flights.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.flights.C14424R;
import com.expedia.legacy.search.view.FlightCabinClassWidget;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class FlightCabinClassWidgetBinding implements InterfaceC29070a {

    @NonNull
    public final FlightCabinClassWidget flightCabinClassWidget;

    @NonNull
    private final FlightCabinClassWidget rootView;

    private FlightCabinClassWidgetBinding(@NonNull FlightCabinClassWidget flightCabinClassWidget, @NonNull FlightCabinClassWidget flightCabinClassWidget2) {
        this.rootView = flightCabinClassWidget;
        this.flightCabinClassWidget = flightCabinClassWidget2;
    }

    @NonNull
    public static FlightCabinClassWidgetBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        FlightCabinClassWidget flightCabinClassWidget = (FlightCabinClassWidget) view;
        return new FlightCabinClassWidgetBinding(flightCabinClassWidget, flightCabinClassWidget);
    }

    @NonNull
    public static FlightCabinClassWidgetBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FlightCabinClassWidgetBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C14424R.layout.flight_cabin_class_widget, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public FlightCabinClassWidget getRoot() {
        return this.rootView;
    }
}
