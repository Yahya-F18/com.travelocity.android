package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.widget.NestedScrollView;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.infosite.pricebreakdown.PriceDetailView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class LayoutPriceDetailBottomSheetBinding implements InterfaceC29070a {

    @NonNull
    public final PriceDetailView priceDetailContainer;

    @NonNull
    private final NestedScrollView rootView;

    private LayoutPriceDetailBottomSheetBinding(@NonNull NestedScrollView nestedScrollView, @NonNull PriceDetailView priceDetailView) {
        this.rootView = nestedScrollView;
        this.priceDetailContainer = priceDetailView;
    }

    @NonNull
    public static LayoutPriceDetailBottomSheetBinding bind(@NonNull View view) {
        int i14 = C15181R.id.price_detail_container;
        PriceDetailView priceDetailView = (PriceDetailView) C29071b.m86554a(view, i14);
        if (priceDetailView != null) {
            return new LayoutPriceDetailBottomSheetBinding((NestedScrollView) view, priceDetailView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static LayoutPriceDetailBottomSheetBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LayoutPriceDetailBottomSheetBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C15181R.layout.layout_price_detail_bottom_sheet, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public NestedScrollView getRoot() {
        return this.rootView;
    }
}
