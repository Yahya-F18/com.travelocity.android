package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.bookings.C9869R;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class MultiDestSearchSuggestionBinding implements InterfaceC29070a {

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final UDSToolbar searchSuggestionToolbar;

    @NonNull
    public final RecyclerView suggestionList;

    @NonNull
    public final SearchView toolbarSearchView;

    private MultiDestSearchSuggestionBinding(@NonNull LinearLayout linearLayout, @NonNull UDSToolbar uDSToolbar, @NonNull RecyclerView recyclerView, @NonNull SearchView searchView) {
        this.rootView = linearLayout;
        this.searchSuggestionToolbar = uDSToolbar;
        this.suggestionList = recyclerView;
        this.toolbarSearchView = searchView;
    }

    @NonNull
    public static MultiDestSearchSuggestionBinding bind(@NonNull View view) {
        int i14 = C9869R.id.search_suggestion_toolbar;
        UDSToolbar uDSToolbar = (UDSToolbar) C29071b.m86554a(view, i14);
        if (uDSToolbar != null) {
            i14 = C9869R.id.suggestion_list;
            RecyclerView recyclerView = (RecyclerView) C29071b.m86554a(view, i14);
            if (recyclerView != null) {
                i14 = C9869R.id.toolbar_searchView;
                SearchView searchView = (SearchView) C29071b.m86554a(view, i14);
                if (searchView != null) {
                    return new MultiDestSearchSuggestionBinding((LinearLayout) view, uDSToolbar, recyclerView, searchView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static MultiDestSearchSuggestionBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static MultiDestSearchSuggestionBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9869R.layout.multi_dest_search_suggestion, viewGroup, false);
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
