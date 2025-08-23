package com.expedia.flights.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.flights.C14424R;
import com.expedia.legacy.search.recentSearch.view.RecentSearchWidgetContainer;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class FlightRecentSearchWidgetBinding implements InterfaceC29070a {

    @NonNull
    public final RecentSearchWidgetContainer recentSearchesWidget;

    @NonNull
    private final RecentSearchWidgetContainer rootView;

    private FlightRecentSearchWidgetBinding(@NonNull RecentSearchWidgetContainer recentSearchWidgetContainer, @NonNull RecentSearchWidgetContainer recentSearchWidgetContainer2) {
        this.rootView = recentSearchWidgetContainer;
        this.recentSearchesWidget = recentSearchWidgetContainer2;
    }

    @NonNull
    public static FlightRecentSearchWidgetBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        RecentSearchWidgetContainer recentSearchWidgetContainer = (RecentSearchWidgetContainer) view;
        return new FlightRecentSearchWidgetBinding(recentSearchWidgetContainer, recentSearchWidgetContainer);
    }

    @NonNull
    public static FlightRecentSearchWidgetBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FlightRecentSearchWidgetBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C14424R.layout.flight_recent_search_widget, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public RecentSearchWidgetContainer getRoot() {
        return this.rootView;
    }
}
