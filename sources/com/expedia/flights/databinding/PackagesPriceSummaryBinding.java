package com.expedia.flights.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.compose.p019ui.platform.ComposeView;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.flights.C14424R;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class PackagesPriceSummaryBinding implements InterfaceC29070a {

    @NonNull
    public final ComposeView klarnaBannerView;

    @NonNull
    public final View klarnaViewDivider;

    @NonNull
    public final UDSToolbar packagesPriceSummaryToolbar;

    @NonNull
    public final LinearLayout priceTableContainer;

    @NonNull
    public final ComposeView reassuranceBadgeView;

    @NonNull
    private final LinearLayout rootView;

    private PackagesPriceSummaryBinding(@NonNull LinearLayout linearLayout, @NonNull ComposeView composeView, @NonNull View view, @NonNull UDSToolbar uDSToolbar, @NonNull LinearLayout linearLayout2, @NonNull ComposeView composeView2) {
        this.rootView = linearLayout;
        this.klarnaBannerView = composeView;
        this.klarnaViewDivider = view;
        this.packagesPriceSummaryToolbar = uDSToolbar;
        this.priceTableContainer = linearLayout2;
        this.reassuranceBadgeView = composeView2;
    }

    @NonNull
    public static PackagesPriceSummaryBinding bind(@NonNull View view) {
        View viewM86554a;
        int i14 = C14424R.id.klarnaBannerView;
        ComposeView composeView = (ComposeView) C29071b.m86554a(view, i14);
        if (composeView != null && (viewM86554a = C29071b.m86554a(view, (i14 = C14424R.id.klarnaViewDivider))) != null) {
            i14 = C14424R.id.packagesPriceSummaryToolbar;
            UDSToolbar uDSToolbar = (UDSToolbar) C29071b.m86554a(view, i14);
            if (uDSToolbar != null) {
                i14 = C14424R.id.priceTableContainer;
                LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
                if (linearLayout != null) {
                    i14 = C14424R.id.reassuranceBadgeView;
                    ComposeView composeView2 = (ComposeView) C29071b.m86554a(view, i14);
                    if (composeView2 != null) {
                        return new PackagesPriceSummaryBinding((LinearLayout) view, composeView, viewM86554a, uDSToolbar, linearLayout, composeView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static PackagesPriceSummaryBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static PackagesPriceSummaryBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C14424R.layout.packages_price_summary, viewGroup, false);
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
