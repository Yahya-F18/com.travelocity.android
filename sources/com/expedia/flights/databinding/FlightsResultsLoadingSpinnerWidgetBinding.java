package com.expedia.flights.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.flights.C14424R;
import com.expediagroup.egds.components.core.views.EGDSLoadingSpinner;
import com.expediagroup.egds.components.core.views.EGDSTextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class FlightsResultsLoadingSpinnerWidgetBinding implements InterfaceC29070a {

    @NonNull
    public final EGDSLoadingSpinner flightsResultsLoadingSpinner;

    @NonNull
    public final EGDSTextView flightsResultsLoadingSpinnerText;

    @NonNull
    private final ConstraintLayout rootView;

    private FlightsResultsLoadingSpinnerWidgetBinding(@NonNull ConstraintLayout constraintLayout, @NonNull EGDSLoadingSpinner eGDSLoadingSpinner, @NonNull EGDSTextView eGDSTextView) {
        this.rootView = constraintLayout;
        this.flightsResultsLoadingSpinner = eGDSLoadingSpinner;
        this.flightsResultsLoadingSpinnerText = eGDSTextView;
    }

    @NonNull
    public static FlightsResultsLoadingSpinnerWidgetBinding bind(@NonNull View view) {
        int i14 = C14424R.id.flights_results_loading_spinner;
        EGDSLoadingSpinner eGDSLoadingSpinner = (EGDSLoadingSpinner) C29071b.m86554a(view, i14);
        if (eGDSLoadingSpinner != null) {
            i14 = C14424R.id.flights_results_loading_spinner_text;
            EGDSTextView eGDSTextView = (EGDSTextView) C29071b.m86554a(view, i14);
            if (eGDSTextView != null) {
                return new FlightsResultsLoadingSpinnerWidgetBinding((ConstraintLayout) view, eGDSLoadingSpinner, eGDSTextView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static FlightsResultsLoadingSpinnerWidgetBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FlightsResultsLoadingSpinnerWidgetBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C14424R.layout.flights_results_loading_spinner_widget, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
