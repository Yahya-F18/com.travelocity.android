package com.expedia.android.trips.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.itin.confirmation.productdescription.ProductTitleView;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class ProductTitleViewBinding implements InterfaceC29070a {

    @NonNull
    public final TextView productDescriptionTitleText;

    @NonNull
    private final ProductTitleView rootView;

    private ProductTitleViewBinding(@NonNull ProductTitleView productTitleView, @NonNull TextView textView) {
        this.rootView = productTitleView;
        this.productDescriptionTitleText = textView;
    }

    @NonNull
    public static ProductTitleViewBinding bind(@NonNull View view) {
        int i14 = C9867R.id.product_description_title_text;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            return new ProductTitleViewBinding((ProductTitleView) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static ProductTitleViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ProductTitleViewBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9867R.layout.product_title_view, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public ProductTitleView getRoot() {
        return this.rootView;
    }
}
