package com.expedia.packages.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.bookings.androidcommon.checkout.WebCheckoutView;
import com.expedia.packages.C16389R;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes6.dex */
public final class PackagesWebCheckoutFragmentBinding implements InterfaceC29070a {

    @NonNull
    public final WebCheckoutView pkgWebCheckoutView;

    @NonNull
    private final LinearLayout rootView;

    private PackagesWebCheckoutFragmentBinding(@NonNull LinearLayout linearLayout, @NonNull WebCheckoutView webCheckoutView) {
        this.rootView = linearLayout;
        this.pkgWebCheckoutView = webCheckoutView;
    }

    @NonNull
    public static PackagesWebCheckoutFragmentBinding bind(@NonNull View view) {
        int i14 = C16389R.id.pkg_web_checkout_view;
        WebCheckoutView webCheckoutView = (WebCheckoutView) C29071b.m86554a(view, i14);
        if (webCheckoutView != null) {
            return new PackagesWebCheckoutFragmentBinding((LinearLayout) view, webCheckoutView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static PackagesWebCheckoutFragmentBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static PackagesWebCheckoutFragmentBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C16389R.layout.packages_web_checkout_fragment, viewGroup, false);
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
