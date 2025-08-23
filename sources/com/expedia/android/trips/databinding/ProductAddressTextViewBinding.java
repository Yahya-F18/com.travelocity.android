package com.expedia.android.trips.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.itin.confirmation.productdescription.ProductAddressTextView;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class ProductAddressTextViewBinding implements InterfaceC29070a {

    @NonNull
    private final ProductAddressTextView rootView;

    private ProductAddressTextViewBinding(@NonNull ProductAddressTextView productAddressTextView) {
        this.rootView = productAddressTextView;
    }

    @NonNull
    public static ProductAddressTextViewBinding bind(@NonNull View view) {
        if (view != null) {
            return new ProductAddressTextViewBinding((ProductAddressTextView) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static ProductAddressTextViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ProductAddressTextViewBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9867R.layout.product_address_text_view, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public ProductAddressTextView getRoot() {
        return this.rootView;
    }
}
