package com.expedia.android.trips.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.android.trips.C9867R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class TripProductOverviewItemsBinding implements InterfaceC29070a {

    @NonNull
    public final TextView bookAgainHotelPastTrips;

    @NonNull
    public final LinearLayout bookAgainHotelPastTripsButton;

    @NonNull
    public final TextView rateYourHotelPastTrips;

    @NonNull
    public final LinearLayout rateYourHotelPastTripsButton;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final View tripFolderOverviewBookAgainDivider;

    @NonNull
    public final View tripFolderOverviewRateHotelDivider;

    @NonNull
    public final View tripFolderOverviewViewReceiptDivider;

    @NonNull
    public final TextView viewReceiptPastTrips;

    @NonNull
    public final LinearLayout viewReceiptPastTripsButton;

    private TripProductOverviewItemsBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull LinearLayout linearLayout2, @NonNull TextView textView2, @NonNull LinearLayout linearLayout3, @NonNull View view, @NonNull View view2, @NonNull View view3, @NonNull TextView textView3, @NonNull LinearLayout linearLayout4) {
        this.rootView = linearLayout;
        this.bookAgainHotelPastTrips = textView;
        this.bookAgainHotelPastTripsButton = linearLayout2;
        this.rateYourHotelPastTrips = textView2;
        this.rateYourHotelPastTripsButton = linearLayout3;
        this.tripFolderOverviewBookAgainDivider = view;
        this.tripFolderOverviewRateHotelDivider = view2;
        this.tripFolderOverviewViewReceiptDivider = view3;
        this.viewReceiptPastTrips = textView3;
        this.viewReceiptPastTripsButton = linearLayout4;
    }

    @NonNull
    public static TripProductOverviewItemsBinding bind(@NonNull View view) {
        View viewM86554a;
        View viewM86554a2;
        View viewM86554a3;
        int i14 = C9867R.id.book_again_hotel_past_trips;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            i14 = C9867R.id.book_again_hotel_past_trips_button;
            LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
            if (linearLayout != null) {
                i14 = C9867R.id.rate_your_hotel_past_trips;
                TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                if (textView2 != null) {
                    i14 = C9867R.id.rate_your_hotel_past_trips_button;
                    LinearLayout linearLayout2 = (LinearLayout) C29071b.m86554a(view, i14);
                    if (linearLayout2 != null && (viewM86554a = C29071b.m86554a(view, (i14 = C9867R.id.trip_folder_overview_book_again_divider))) != null && (viewM86554a2 = C29071b.m86554a(view, (i14 = C9867R.id.trip_folder_overview_rate_hotel_divider))) != null && (viewM86554a3 = C29071b.m86554a(view, (i14 = C9867R.id.trip_folder_overview_view_receipt_divider))) != null) {
                        i14 = C9867R.id.view_receipt_past_trips;
                        TextView textView3 = (TextView) C29071b.m86554a(view, i14);
                        if (textView3 != null) {
                            i14 = C9867R.id.view_receipt_past_trips_button;
                            LinearLayout linearLayout3 = (LinearLayout) C29071b.m86554a(view, i14);
                            if (linearLayout3 != null) {
                                return new TripProductOverviewItemsBinding((LinearLayout) view, textView, linearLayout, textView2, linearLayout2, viewM86554a, viewM86554a2, viewM86554a3, textView3, linearLayout3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static TripProductOverviewItemsBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static TripProductOverviewItemsBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9867R.layout.trip_product_overview_items, viewGroup, false);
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
