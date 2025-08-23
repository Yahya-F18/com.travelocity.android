package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSCardView;
import com.expedia.bookings.C9869R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class TripPlanningGenericSearchCardViewBinding implements InterfaceC29070a {

    @NonNull
    private final UDSCardView rootView;

    @NonNull
    public final TextView searchCardSubtitleTextView;

    @NonNull
    public final TextView searchCardTitleTextView;

    private TripPlanningGenericSearchCardViewBinding(@NonNull UDSCardView uDSCardView, @NonNull TextView textView, @NonNull TextView textView2) {
        this.rootView = uDSCardView;
        this.searchCardSubtitleTextView = textView;
        this.searchCardTitleTextView = textView2;
    }

    @NonNull
    public static TripPlanningGenericSearchCardViewBinding bind(@NonNull View view) {
        int i14 = C9869R.id.search_card_subtitle_text_view;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            i14 = C9869R.id.search_card_title_text_view;
            TextView textView2 = (TextView) C29071b.m86554a(view, i14);
            if (textView2 != null) {
                return new TripPlanningGenericSearchCardViewBinding((UDSCardView) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static TripPlanningGenericSearchCardViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static TripPlanningGenericSearchCardViewBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9869R.layout.trip_planning_generic_search_card_view, viewGroup, false);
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
