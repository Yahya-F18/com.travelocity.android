package com.expedia.packages.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.expedia.android.design.component.UDSButton;
import com.expedia.android.design.component.UDSLink;
import com.expedia.android.design.component.UDSPriceLockup;
import com.expedia.packages.C16389R;
import com.p063eg.android.p064ui.components.skeleton.EGDSSkeleton;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes6.dex */
public final class PackagesUdpBottomPriceWidgetBinding implements InterfaceC29070a {

    @NonNull
    public final Guideline centerGuideline;

    @NonNull
    public final UDSButton checkoutButtonUdp;

    @NonNull
    public final ComposeView composePriceSummary;

    @NonNull
    public final EGDSSkeleton priceContainerSkeleton;

    @NonNull
    public final LinearLayout priceContainerUdp;

    @NonNull
    public final ComposeView priceErrorTextCompose;

    @NonNull
    public final UDSPriceLockup priceLockupPrice;

    @NonNull
    public final UDSPriceLockup priceLockupStrikeThrough;

    @NonNull
    public final UDSPriceLockup priceLockupStrikeThroughRight;

    @NonNull
    public final UDSPriceLockup priceLockupSubtext;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final UDSLink viewPriceSummaryUdp;

    private PackagesUdpBottomPriceWidgetBinding(@NonNull ConstraintLayout constraintLayout, @NonNull Guideline guideline, @NonNull UDSButton uDSButton, @NonNull ComposeView composeView, @NonNull EGDSSkeleton eGDSSkeleton, @NonNull LinearLayout linearLayout, @NonNull ComposeView composeView2, @NonNull UDSPriceLockup uDSPriceLockup, @NonNull UDSPriceLockup uDSPriceLockup2, @NonNull UDSPriceLockup uDSPriceLockup3, @NonNull UDSPriceLockup uDSPriceLockup4, @NonNull UDSLink uDSLink) {
        this.rootView = constraintLayout;
        this.centerGuideline = guideline;
        this.checkoutButtonUdp = uDSButton;
        this.composePriceSummary = composeView;
        this.priceContainerSkeleton = eGDSSkeleton;
        this.priceContainerUdp = linearLayout;
        this.priceErrorTextCompose = composeView2;
        this.priceLockupPrice = uDSPriceLockup;
        this.priceLockupStrikeThrough = uDSPriceLockup2;
        this.priceLockupStrikeThroughRight = uDSPriceLockup3;
        this.priceLockupSubtext = uDSPriceLockup4;
        this.viewPriceSummaryUdp = uDSLink;
    }

    @NonNull
    public static PackagesUdpBottomPriceWidgetBinding bind(@NonNull View view) {
        int i14 = C16389R.id.centerGuideline;
        Guideline guideline = (Guideline) C29071b.m86554a(view, i14);
        if (guideline != null) {
            i14 = C16389R.id.checkout_button_udp;
            UDSButton uDSButton = (UDSButton) C29071b.m86554a(view, i14);
            if (uDSButton != null) {
                i14 = C16389R.id.compose_price_summary;
                ComposeView composeView = (ComposeView) C29071b.m86554a(view, i14);
                if (composeView != null) {
                    i14 = C16389R.id.price_container_skeleton;
                    EGDSSkeleton eGDSSkeleton = (EGDSSkeleton) C29071b.m86554a(view, i14);
                    if (eGDSSkeleton != null) {
                        i14 = C16389R.id.price_container_udp;
                        LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
                        if (linearLayout != null) {
                            i14 = C16389R.id.price_error_text_compose;
                            ComposeView composeView2 = (ComposeView) C29071b.m86554a(view, i14);
                            if (composeView2 != null) {
                                i14 = C16389R.id.price_lockup_price;
                                UDSPriceLockup uDSPriceLockup = (UDSPriceLockup) C29071b.m86554a(view, i14);
                                if (uDSPriceLockup != null) {
                                    i14 = C16389R.id.price_lockup_strike_through;
                                    UDSPriceLockup uDSPriceLockup2 = (UDSPriceLockup) C29071b.m86554a(view, i14);
                                    if (uDSPriceLockup2 != null) {
                                        i14 = C16389R.id.price_lockup_strike_through_right;
                                        UDSPriceLockup uDSPriceLockup3 = (UDSPriceLockup) C29071b.m86554a(view, i14);
                                        if (uDSPriceLockup3 != null) {
                                            i14 = C16389R.id.price_lockup_subtext;
                                            UDSPriceLockup uDSPriceLockup4 = (UDSPriceLockup) C29071b.m86554a(view, i14);
                                            if (uDSPriceLockup4 != null) {
                                                i14 = C16389R.id.view_price_summary_udp;
                                                UDSLink uDSLink = (UDSLink) C29071b.m86554a(view, i14);
                                                if (uDSLink != null) {
                                                    return new PackagesUdpBottomPriceWidgetBinding((ConstraintLayout) view, guideline, uDSButton, composeView, eGDSSkeleton, linearLayout, composeView2, uDSPriceLockup, uDSPriceLockup2, uDSPriceLockup3, uDSPriceLockup4, uDSLink);
                                                }
                                            }
                                        }
                                    }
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
    public static PackagesUdpBottomPriceWidgetBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static PackagesUdpBottomPriceWidgetBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C16389R.layout.packages_udp_bottom_price_widget, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
