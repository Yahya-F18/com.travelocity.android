package com.expedia.android.trips.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.itin.confirmation.productdescription.ProductVendorTextView;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class ProductVendorTextViewBinding implements InterfaceC29070a {

    @NonNull
    private final ProductVendorTextView rootView;

    private ProductVendorTextViewBinding(@NonNull ProductVendorTextView productVendorTextView) {
        this.rootView = productVendorTextView;
    }

    @NonNull
    public static ProductVendorTextViewBinding bind(@NonNull View view) {
        if (view != null) {
            return new ProductVendorTextViewBinding((ProductVendorTextView) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static ProductVendorTextViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ProductVendorTextViewBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9867R.layout.product_vendor_text_view, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public ProductVendorTextView getRoot() {
        return this.rootView;
    }
}
