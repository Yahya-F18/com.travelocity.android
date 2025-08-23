package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.bookings.C9869R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class CheckoutOverviewHeaderBinding implements InterfaceC29070a {

    @NonNull
    public final TextView checkInOutDates;

    @NonNull
    public final TextView destination;

    @NonNull
    private final View rootView;

    @NonNull
    public final TextView travelers;

    private CheckoutOverviewHeaderBinding(@NonNull View view, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.rootView = view;
        this.checkInOutDates = textView;
        this.destination = textView2;
        this.travelers = textView3;
    }

    @NonNull
    public static CheckoutOverviewHeaderBinding bind(@NonNull View view) {
        int i14 = C9869R.id.check_in_out_dates;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            i14 = C9869R.id.destination;
            TextView textView2 = (TextView) C29071b.m86554a(view, i14);
            if (textView2 != null) {
                i14 = C9869R.id.travelers;
                TextView textView3 = (TextView) C29071b.m86554a(view, i14);
                if (textView3 != null) {
                    return new CheckoutOverviewHeaderBinding(view, textView, textView2, textView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static CheckoutOverviewHeaderBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C9869R.layout.checkout_overview_header, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
