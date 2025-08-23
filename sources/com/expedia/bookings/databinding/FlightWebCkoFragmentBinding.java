package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.checkout.WebCheckoutView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class FlightWebCkoFragmentBinding implements InterfaceC29070a {

    @NonNull
    public final WebCheckoutView flightWebCheckoutView;

    @NonNull
    private final LinearLayout rootView;

    private FlightWebCkoFragmentBinding(@NonNull LinearLayout linearLayout, @NonNull WebCheckoutView webCheckoutView) {
        this.rootView = linearLayout;
        this.flightWebCheckoutView = webCheckoutView;
    }

    @NonNull
    public static FlightWebCkoFragmentBinding bind(@NonNull View view) {
        int i14 = C9869R.id.flight_web_checkout_view;
        WebCheckoutView webCheckoutView = (WebCheckoutView) C29071b.m86554a(view, i14);
        if (webCheckoutView != null) {
            return new FlightWebCkoFragmentBinding((LinearLayout) view, webCheckoutView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static FlightWebCkoFragmentBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FlightWebCkoFragmentBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9869R.layout.flight_web_cko_fragment, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
