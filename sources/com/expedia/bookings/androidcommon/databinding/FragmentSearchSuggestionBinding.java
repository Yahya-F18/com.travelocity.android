package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.search.suggestion.SearchSuggestionPresenter;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class FragmentSearchSuggestionBinding implements InterfaceC29070a {

    @NonNull
    public final FrameLayout designBottomSheet;

    @NonNull
    private final FrameLayout rootView;

    @NonNull
    public final SearchSuggestionPresenter searchSuggestionPresenter;

    private FragmentSearchSuggestionBinding(@NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2, @NonNull SearchSuggestionPresenter searchSuggestionPresenter) {
        this.rootView = frameLayout;
        this.designBottomSheet = frameLayout2;
        this.searchSuggestionPresenter = searchSuggestionPresenter;
    }

    @NonNull
    public static FragmentSearchSuggestionBinding bind(@NonNull View view) {
        FrameLayout frameLayout = (FrameLayout) view;
        int i14 = C10001R.id.search_suggestion_presenter;
        SearchSuggestionPresenter searchSuggestionPresenter = (SearchSuggestionPresenter) C29071b.m86554a(view, i14);
        if (searchSuggestionPresenter != null) {
            return new FragmentSearchSuggestionBinding(frameLayout, frameLayout, searchSuggestionPresenter);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static FragmentSearchSuggestionBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentSearchSuggestionBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.fragment_search_suggestion, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
