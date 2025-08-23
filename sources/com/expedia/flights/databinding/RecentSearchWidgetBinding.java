package com.expedia.flights.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.flights.C14424R;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class RecentSearchWidgetBinding implements InterfaceC29070a {

    @NonNull
    public final ImageView recentSearchHeaderChevron;

    @NonNull
    public final RecyclerView recentSearchRecyclerview;

    @NonNull
    public final LinearLayout recentSearchWidget;

    @NonNull
    private final LinearLayout rootView;

    private RecentSearchWidgetBinding(@NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull RecyclerView recyclerView, @NonNull LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.recentSearchHeaderChevron = imageView;
        this.recentSearchRecyclerview = recyclerView;
        this.recentSearchWidget = linearLayout2;
    }

    @NonNull
    public static RecentSearchWidgetBinding bind(@NonNull View view) {
        int i14 = C14424R.id.recent_search_header_chevron;
        ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
        if (imageView != null) {
            i14 = C14424R.id.recent_search_recyclerview;
            RecyclerView recyclerView = (RecyclerView) C29071b.m86554a(view, i14);
            if (recyclerView != null) {
                LinearLayout linearLayout = (LinearLayout) view;
                return new RecentSearchWidgetBinding(linearLayout, imageView, recyclerView, linearLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static RecentSearchWidgetBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static RecentSearchWidgetBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C14424R.layout.recent_search_widget, viewGroup, false);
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
