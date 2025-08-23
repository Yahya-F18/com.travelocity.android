package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.SearchView;
import com.expedia.bookings.C9869R;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class ActivityPreferencesBinding implements InterfaceC29070a {

    @NonNull
    public final FrameLayout fragmentContainer;

    @NonNull
    public final SearchView preferenceSearchBar;

    @NonNull
    private final LinearLayout rootView;

    private ActivityPreferencesBinding(@NonNull LinearLayout linearLayout, @NonNull FrameLayout frameLayout, @NonNull SearchView searchView) {
        this.rootView = linearLayout;
        this.fragmentContainer = frameLayout;
        this.preferenceSearchBar = searchView;
    }

    @NonNull
    public static ActivityPreferencesBinding bind(@NonNull View view) {
        int i14 = C9869R.id.fragment_container;
        FrameLayout frameLayout = (FrameLayout) C29071b.m86554a(view, i14);
        if (frameLayout != null) {
            i14 = C9869R.id.preference_search_bar;
            SearchView searchView = (SearchView) C29071b.m86554a(view, i14);
            if (searchView != null) {
                return new ActivityPreferencesBinding((LinearLayout) view, frameLayout, searchView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static ActivityPreferencesBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityPreferencesBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9869R.layout.activity_preferences, viewGroup, false);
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
