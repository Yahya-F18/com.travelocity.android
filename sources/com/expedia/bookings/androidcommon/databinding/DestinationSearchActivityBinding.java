package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.search.suggestion.SearchSuggestionPresenter;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class DestinationSearchActivityBinding implements InterfaceC29070a {

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final SearchSuggestionPresenter searchSuggestionPresenter;

    private DestinationSearchActivityBinding(@NonNull LinearLayout linearLayout, @NonNull SearchSuggestionPresenter searchSuggestionPresenter) {
        this.rootView = linearLayout;
        this.searchSuggestionPresenter = searchSuggestionPresenter;
    }

    @NonNull
    public static DestinationSearchActivityBinding bind(@NonNull View view) {
        int i14 = C10001R.id.search_suggestion_presenter;
        SearchSuggestionPresenter searchSuggestionPresenter = (SearchSuggestionPresenter) C29071b.m86554a(view, i14);
        if (searchSuggestionPresenter != null) {
            return new DestinationSearchActivityBinding((LinearLayout) view, searchSuggestionPresenter);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static DestinationSearchActivityBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DestinationSearchActivityBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.destination_search_activity, viewGroup, false);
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
