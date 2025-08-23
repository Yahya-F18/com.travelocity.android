package com.expedia.flights.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.compose.p019ui.platform.ComposeView;
import com.expedia.flights.C14424R;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class FlightsQuickFiltersComposeViewBinding implements InterfaceC29070a {

    @NonNull
    private final ComposeView rootView;

    private FlightsQuickFiltersComposeViewBinding(@NonNull ComposeView composeView) {
        this.rootView = composeView;
    }

    @NonNull
    public static FlightsQuickFiltersComposeViewBinding bind(@NonNull View view) {
        if (view != null) {
            return new FlightsQuickFiltersComposeViewBinding((ComposeView) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static FlightsQuickFiltersComposeViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FlightsQuickFiltersComposeViewBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C14424R.layout.flights_quick_filters_compose_view, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public ComposeView getRoot() {
        return this.rootView;
    }
}
