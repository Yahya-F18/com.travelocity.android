package com.expedia.p125lx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.compose.p019ui.platform.ComposeView;
import com.expedia.android.design.component.UDSLink;
import com.expedia.android.design.component.UDSMoreInfoTrigger;
import com.expedia.bookings.androidcommon.banner.UDSBannerWidgetWithChromeTabsSupport;
import com.expedia.p125lx.C16007R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes2.dex */
public final class LxActivityCountHeaderCellBinding implements InterfaceC29070a {

    @NonNull
    public final TextView lxActivityCountHeader;

    @NonNull
    public final TextView lxActivitySwpHeader;

    @NonNull
    public final UDSLink lxActivitySwpPtsToggle;

    @NonNull
    public final ComposeView oneKeyComposeView;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final UDSMoreInfoTrigger sortOrderDisclaimer;

    @NonNull
    public final LinearLayout swpHeaderContainer;

    @NonNull
    public final UDSBannerWidgetWithChromeTabsSupport travelAdvisoryBanner;

    private LxActivityCountHeaderCellBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull UDSLink uDSLink, @NonNull ComposeView composeView, @NonNull UDSMoreInfoTrigger uDSMoreInfoTrigger, @NonNull LinearLayout linearLayout2, @NonNull UDSBannerWidgetWithChromeTabsSupport uDSBannerWidgetWithChromeTabsSupport) {
        this.rootView = linearLayout;
        this.lxActivityCountHeader = textView;
        this.lxActivitySwpHeader = textView2;
        this.lxActivitySwpPtsToggle = uDSLink;
        this.oneKeyComposeView = composeView;
        this.sortOrderDisclaimer = uDSMoreInfoTrigger;
        this.swpHeaderContainer = linearLayout2;
        this.travelAdvisoryBanner = uDSBannerWidgetWithChromeTabsSupport;
    }

    @NonNull
    public static LxActivityCountHeaderCellBinding bind(@NonNull View view) {
        int i14 = C16007R.id.lx_activity_count_header;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            i14 = C16007R.id.lx_activity_swp_header;
            TextView textView2 = (TextView) C29071b.m86554a(view, i14);
            if (textView2 != null) {
                i14 = C16007R.id.lx_activity_swp_pts_toggle;
                UDSLink uDSLink = (UDSLink) C29071b.m86554a(view, i14);
                if (uDSLink != null) {
                    i14 = C16007R.id.oneKeyComposeView;
                    ComposeView composeView = (ComposeView) C29071b.m86554a(view, i14);
                    if (composeView != null) {
                        i14 = C16007R.id.sort_order_disclaimer;
                        UDSMoreInfoTrigger uDSMoreInfoTrigger = (UDSMoreInfoTrigger) C29071b.m86554a(view, i14);
                        if (uDSMoreInfoTrigger != null) {
                            i14 = C16007R.id.swp_header_container;
                            LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
                            if (linearLayout != null) {
                                i14 = C16007R.id.travel_advisory_banner;
                                UDSBannerWidgetWithChromeTabsSupport uDSBannerWidgetWithChromeTabsSupport = (UDSBannerWidgetWithChromeTabsSupport) C29071b.m86554a(view, i14);
                                if (uDSBannerWidgetWithChromeTabsSupport != null) {
                                    return new LxActivityCountHeaderCellBinding((LinearLayout) view, textView, textView2, uDSLink, composeView, uDSMoreInfoTrigger, linearLayout, uDSBannerWidgetWithChromeTabsSupport);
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
    public static LxActivityCountHeaderCellBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LxActivityCountHeaderCellBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C16007R.layout.lx_activity_count_header_cell, viewGroup, false);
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
