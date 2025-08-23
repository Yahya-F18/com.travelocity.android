package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.bookings.C9869R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class TripPlanningCarouselBinding implements InterfaceC29070a {

    @NonNull
    public final RecyclerView carouselRecyclerView;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TextView tripPlanningCarouselHeader;

    private TripPlanningCarouselBinding(@NonNull ConstraintLayout constraintLayout, @NonNull RecyclerView recyclerView, @NonNull TextView textView) {
        this.rootView = constraintLayout;
        this.carouselRecyclerView = recyclerView;
        this.tripPlanningCarouselHeader = textView;
    }

    @NonNull
    public static TripPlanningCarouselBinding bind(@NonNull View view) {
        int i14 = C9869R.id.carousel_recycler_view;
        RecyclerView recyclerView = (RecyclerView) C29071b.m86554a(view, i14);
        if (recyclerView != null) {
            i14 = C9869R.id.trip_planning_carousel_header;
            TextView textView = (TextView) C29071b.m86554a(view, i14);
            if (textView != null) {
                return new TripPlanningCarouselBinding((ConstraintLayout) view, recyclerView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static TripPlanningCarouselBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static TripPlanningCarouselBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9869R.layout.trip_planning_carousel, viewGroup, false);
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
