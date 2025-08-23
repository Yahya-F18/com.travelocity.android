package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.checkout.WebCheckoutView;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class WebCheckoutViewStubBinding implements InterfaceC29070a {

    @NonNull
    private final WebCheckoutView rootView;

    private WebCheckoutViewStubBinding(@NonNull WebCheckoutView webCheckoutView) {
        this.rootView = webCheckoutView;
    }

    @NonNull
    public static WebCheckoutViewStubBinding bind(@NonNull View view) {
        if (view != null) {
            return new WebCheckoutViewStubBinding((WebCheckoutView) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static WebCheckoutViewStubBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static WebCheckoutViewStubBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.web_checkout_view_stub, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public WebCheckoutView getRoot() {
        return this.rootView;
    }
}
