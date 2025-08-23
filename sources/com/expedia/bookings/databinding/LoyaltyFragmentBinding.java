package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.loyalty.LoyaltyWebView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class LoyaltyFragmentBinding implements InterfaceC29070a {

    @NonNull
    public final UDSToolbar loyaltyToolbar;

    @NonNull
    public final LoyaltyWebView loyaltyWebView;

    @NonNull
    private final RelativeLayout rootView;

    private LoyaltyFragmentBinding(@NonNull RelativeLayout relativeLayout, @NonNull UDSToolbar uDSToolbar, @NonNull LoyaltyWebView loyaltyWebView) {
        this.rootView = relativeLayout;
        this.loyaltyToolbar = uDSToolbar;
        this.loyaltyWebView = loyaltyWebView;
    }

    @NonNull
    public static LoyaltyFragmentBinding bind(@NonNull View view) {
        int i14 = C9869R.id.loyalty_toolbar;
        UDSToolbar uDSToolbar = (UDSToolbar) C29071b.m86554a(view, i14);
        if (uDSToolbar != null) {
            i14 = C9869R.id.loyalty_web_view;
            LoyaltyWebView loyaltyWebView = (LoyaltyWebView) C29071b.m86554a(view, i14);
            if (loyaltyWebView != null) {
                return new LoyaltyFragmentBinding((RelativeLayout) view, uDSToolbar, loyaltyWebView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static LoyaltyFragmentBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LoyaltyFragmentBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9869R.layout.loyalty_fragment, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
