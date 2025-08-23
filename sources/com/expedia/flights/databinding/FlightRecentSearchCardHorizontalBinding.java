package com.expedia.flights.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.flights.C14424R;
import com.expedia.legacy.search.recentSearch.view.DateFormatterTextView;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class FlightRecentSearchCardHorizontalBinding implements InterfaceC29070a {

    @NonNull
    public final TextView recentSearchClass;

    @NonNull
    public final DateFormatterTextView recentSearchDate;

    @NonNull
    public final TextView recentSearchDestination;

    @NonNull
    public final ImageView recentSearchOneWayArrow;

    @NonNull
    public final TextView recentSearchOrigin;

    @NonNull
    public final TextView recentSearchOriginDestinationSeparator;

    @NonNull
    public final TextView recentSearchTravelerCount;

    @NonNull
    public final TextView recentSearchTrip;

    @NonNull
    private final LinearLayout rootView;

    private FlightRecentSearchCardHorizontalBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull DateFormatterTextView dateFormatterTextView, @NonNull TextView textView2, @NonNull ImageView imageView, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6) {
        this.rootView = linearLayout;
        this.recentSearchClass = textView;
        this.recentSearchDate = dateFormatterTextView;
        this.recentSearchDestination = textView2;
        this.recentSearchOneWayArrow = imageView;
        this.recentSearchOrigin = textView3;
        this.recentSearchOriginDestinationSeparator = textView4;
        this.recentSearchTravelerCount = textView5;
        this.recentSearchTrip = textView6;
    }

    @NonNull
    public static FlightRecentSearchCardHorizontalBinding bind(@NonNull View view) {
        int i14 = C14424R.id.recent_search_class;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            i14 = C14424R.id.recent_search_date;
            DateFormatterTextView dateFormatterTextView = (DateFormatterTextView) C29071b.m86554a(view, i14);
            if (dateFormatterTextView != null) {
                i14 = C14424R.id.recent_search_destination;
                TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                if (textView2 != null) {
                    i14 = C14424R.id.recent_search_one_way_arrow;
                    ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
                    if (imageView != null) {
                        i14 = C14424R.id.recent_search_origin;
                        TextView textView3 = (TextView) C29071b.m86554a(view, i14);
                        if (textView3 != null) {
                            i14 = C14424R.id.recent_search_origin_destination_separator;
                            TextView textView4 = (TextView) C29071b.m86554a(view, i14);
                            if (textView4 != null) {
                                i14 = C14424R.id.recent_search_traveler_count;
                                TextView textView5 = (TextView) C29071b.m86554a(view, i14);
                                if (textView5 != null) {
                                    i14 = C14424R.id.recent_search_trip;
                                    TextView textView6 = (TextView) C29071b.m86554a(view, i14);
                                    if (textView6 != null) {
                                        return new FlightRecentSearchCardHorizontalBinding((LinearLayout) view, textView, dateFormatterTextView, textView2, imageView, textView3, textView4, textView5, textView6);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static FlightRecentSearchCardHorizontalBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FlightRecentSearchCardHorizontalBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C14424R.layout.flight_recent_search_card_horizontal, viewGroup, false);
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
