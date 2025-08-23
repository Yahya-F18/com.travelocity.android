package com.expedia.android.trips.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import com.expedia.android.trips.C9867R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class TripFolderReservationCancelledWidgetBinding implements InterfaceC29070a {

    @NonNull
    public final TextView cancelledReservationText;

    @NonNull
    public final CardView cardView;

    @NonNull
    private final CardView rootView;

    private TripFolderReservationCancelledWidgetBinding(@NonNull CardView cardView, @NonNull TextView textView, @NonNull CardView cardView2) {
        this.rootView = cardView;
        this.cancelledReservationText = textView;
        this.cardView = cardView2;
    }

    @NonNull
    public static TripFolderReservationCancelledWidgetBinding bind(@NonNull View view) {
        int i14 = C9867R.id.cancelled_reservation_text;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
        }
        CardView cardView = (CardView) view;
        return new TripFolderReservationCancelledWidgetBinding(cardView, textView, cardView);
    }

    @NonNull
    public static TripFolderReservationCancelledWidgetBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static TripFolderReservationCancelledWidgetBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9867R.layout.trip_folder_reservation_cancelled_widget, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public CardView getRoot() {
        return this.rootView;
    }
}
