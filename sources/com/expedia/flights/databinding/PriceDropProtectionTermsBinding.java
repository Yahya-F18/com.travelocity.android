package com.expedia.flights.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.flights.C14424R;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class PriceDropProtectionTermsBinding implements InterfaceC29070a {

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final UDSToolbar toolbar;

    @NonNull
    public final WebView webView;

    private PriceDropProtectionTermsBinding(@NonNull ConstraintLayout constraintLayout, @NonNull UDSToolbar uDSToolbar, @NonNull WebView webView) {
        this.rootView = constraintLayout;
        this.toolbar = uDSToolbar;
        this.webView = webView;
    }

    @NonNull
    public static PriceDropProtectionTermsBinding bind(@NonNull View view) {
        int i14 = C14424R.id.toolbar;
        UDSToolbar uDSToolbar = (UDSToolbar) C29071b.m86554a(view, i14);
        if (uDSToolbar != null) {
            i14 = C14424R.id.web_view;
            WebView webView = (WebView) C29071b.m86554a(view, i14);
            if (webView != null) {
                return new PriceDropProtectionTermsBinding((ConstraintLayout) view, uDSToolbar, webView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static PriceDropProtectionTermsBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static PriceDropProtectionTermsBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C14424R.layout.price_drop_protection_terms, viewGroup, false);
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
