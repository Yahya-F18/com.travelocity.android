package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.trips.TripsFavouriteIcon;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class TripsFavouriteIconBinding implements InterfaceC29070a {

    @NonNull
    private final TripsFavouriteIcon rootView;

    private TripsFavouriteIconBinding(@NonNull TripsFavouriteIcon tripsFavouriteIcon) {
        this.rootView = tripsFavouriteIcon;
    }

    @NonNull
    public static TripsFavouriteIconBinding bind(@NonNull View view) {
        if (view != null) {
            return new TripsFavouriteIconBinding((TripsFavouriteIcon) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static TripsFavouriteIconBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static TripsFavouriteIconBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.trips_favourite_icon, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public TripsFavouriteIcon getRoot() {
        return this.rootView;
    }
}
