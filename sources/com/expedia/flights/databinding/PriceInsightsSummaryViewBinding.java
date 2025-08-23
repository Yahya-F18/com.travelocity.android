package com.expedia.flights.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentContainerView;
import com.expedia.flights.C14424R;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class PriceInsightsSummaryViewBinding implements InterfaceC29070a {

    @NonNull
    public final FragmentContainerView priceInsightsFragment;

    @NonNull
    private final FragmentContainerView rootView;

    private PriceInsightsSummaryViewBinding(@NonNull FragmentContainerView fragmentContainerView, @NonNull FragmentContainerView fragmentContainerView2) {
        this.rootView = fragmentContainerView;
        this.priceInsightsFragment = fragmentContainerView2;
    }

    @NonNull
    public static PriceInsightsSummaryViewBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        FragmentContainerView fragmentContainerView = (FragmentContainerView) view;
        return new PriceInsightsSummaryViewBinding(fragmentContainerView, fragmentContainerView);
    }

    @NonNull
    public static PriceInsightsSummaryViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static PriceInsightsSummaryViewBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C14424R.layout.price_insights_summary_view, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public FragmentContainerView getRoot() {
        return this.rootView;
    }
}
