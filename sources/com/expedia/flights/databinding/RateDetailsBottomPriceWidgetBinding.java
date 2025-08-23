package com.expedia.flights.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.compose.p019ui.platform.ComposeView;
import com.expedia.android.design.component.UDSButton;
import com.expedia.android.design.component.UDSLink;
import com.expedia.android.design.component.UDSPriceLockup;
import com.expedia.flights.C14424R;
import com.p063eg.android.p064ui.components.skeleton.EGDSSkeleton;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class RateDetailsBottomPriceWidgetBinding implements InterfaceC29070a {

    @NonNull
    public final UDSButton checkOutButton;

    @NonNull
    public final ComposeView priceDisplay;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final UDSPriceLockup tripTotal;

    @NonNull
    public final UDSPriceLockup tripTotalLabel;

    @NonNull
    public final EGDSSkeleton tripTotalSkeleton;

    @NonNull
    public final UDSLink viewPriceSummary;

    @NonNull
    public final EGDSSkeleton viewPriceSummarySkeleton;

    private RateDetailsBottomPriceWidgetBinding(@NonNull LinearLayout linearLayout, @NonNull UDSButton uDSButton, @NonNull ComposeView composeView, @NonNull UDSPriceLockup uDSPriceLockup, @NonNull UDSPriceLockup uDSPriceLockup2, @NonNull EGDSSkeleton eGDSSkeleton, @NonNull UDSLink uDSLink, @NonNull EGDSSkeleton eGDSSkeleton2) {
        this.rootView = linearLayout;
        this.checkOutButton = uDSButton;
        this.priceDisplay = composeView;
        this.tripTotal = uDSPriceLockup;
        this.tripTotalLabel = uDSPriceLockup2;
        this.tripTotalSkeleton = eGDSSkeleton;
        this.viewPriceSummary = uDSLink;
        this.viewPriceSummarySkeleton = eGDSSkeleton2;
    }

    @NonNull
    public static RateDetailsBottomPriceWidgetBinding bind(@NonNull View view) {
        int i14 = C14424R.id.check_out_button;
        UDSButton uDSButton = (UDSButton) C29071b.m86554a(view, i14);
        if (uDSButton != null) {
            i14 = C14424R.id.price_display;
            ComposeView composeView = (ComposeView) C29071b.m86554a(view, i14);
            if (composeView != null) {
                i14 = C14424R.id.trip_total;
                UDSPriceLockup uDSPriceLockup = (UDSPriceLockup) C29071b.m86554a(view, i14);
                if (uDSPriceLockup != null) {
                    i14 = C14424R.id.trip_total_label;
                    UDSPriceLockup uDSPriceLockup2 = (UDSPriceLockup) C29071b.m86554a(view, i14);
                    if (uDSPriceLockup2 != null) {
                        i14 = C14424R.id.trip_total_skeleton;
                        EGDSSkeleton eGDSSkeleton = (EGDSSkeleton) C29071b.m86554a(view, i14);
                        if (eGDSSkeleton != null) {
                            i14 = C14424R.id.view_price_summary;
                            UDSLink uDSLink = (UDSLink) C29071b.m86554a(view, i14);
                            if (uDSLink != null) {
                                i14 = C14424R.id.view_price_summary_skeleton;
                                EGDSSkeleton eGDSSkeleton2 = (EGDSSkeleton) C29071b.m86554a(view, i14);
                                if (eGDSSkeleton2 != null) {
                                    return new RateDetailsBottomPriceWidgetBinding((LinearLayout) view, uDSButton, composeView, uDSPriceLockup, uDSPriceLockup2, eGDSSkeleton, uDSLink, eGDSSkeleton2);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static RateDetailsBottomPriceWidgetBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static RateDetailsBottomPriceWidgetBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C14424R.layout.rate_details_bottom_price_widget, viewGroup, false);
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
