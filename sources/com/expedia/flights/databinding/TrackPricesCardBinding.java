package com.expedia.flights.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Switch;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSCardView;
import com.expedia.flights.C14424R;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class TrackPricesCardBinding implements InterfaceC29070a {

    @NonNull
    private final UDSCardView rootView;

    @NonNull
    public final ImageView trackPriceIcon;

    @NonNull
    public final Switch trackPriceSwitch;

    private TrackPricesCardBinding(@NonNull UDSCardView uDSCardView, @NonNull ImageView imageView, @NonNull Switch r34) {
        this.rootView = uDSCardView;
        this.trackPriceIcon = imageView;
        this.trackPriceSwitch = r34;
    }

    @NonNull
    public static TrackPricesCardBinding bind(@NonNull View view) {
        int i14 = C14424R.id.track_price_icon;
        ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
        if (imageView != null) {
            i14 = C14424R.id.track_price_switch;
            Switch r24 = (Switch) C29071b.m86554a(view, i14);
            if (r24 != null) {
                return new TrackPricesCardBinding((UDSCardView) view, imageView, r24);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static TrackPricesCardBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static TrackPricesCardBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C14424R.layout.track_prices_card, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public UDSCardView getRoot() {
        return this.rootView;
    }
}
