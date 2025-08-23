package com.expedia.flights.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.flights.C14424R;
import com.expedia.flights.rateDetails.messagingcard.ComposeStateRetentionWrapper;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class FlightsRateDetailsComposePlaceholderBinding implements InterfaceC29070a {

    @NonNull
    public final ComposeStateRetentionWrapper fisComposeWrapper;

    @NonNull
    private final ComposeStateRetentionWrapper rootView;

    private FlightsRateDetailsComposePlaceholderBinding(@NonNull ComposeStateRetentionWrapper composeStateRetentionWrapper, @NonNull ComposeStateRetentionWrapper composeStateRetentionWrapper2) {
        this.rootView = composeStateRetentionWrapper;
        this.fisComposeWrapper = composeStateRetentionWrapper2;
    }

    @NonNull
    public static FlightsRateDetailsComposePlaceholderBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        ComposeStateRetentionWrapper composeStateRetentionWrapper = (ComposeStateRetentionWrapper) view;
        return new FlightsRateDetailsComposePlaceholderBinding(composeStateRetentionWrapper, composeStateRetentionWrapper);
    }

    @NonNull
    public static FlightsRateDetailsComposePlaceholderBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FlightsRateDetailsComposePlaceholderBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C14424R.layout.flights_rate_details_compose_placeholder, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public ComposeStateRetentionWrapper getRoot() {
        return this.rootView;
    }
}
