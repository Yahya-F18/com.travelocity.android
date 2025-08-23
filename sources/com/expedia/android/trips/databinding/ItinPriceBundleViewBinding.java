package com.expedia.android.trips.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.android.trips.C9867R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class ItinPriceBundleViewBinding implements InterfaceC29070a {

    @NonNull
    public final LinearLayout itinPriceBundleContainerView;

    @NonNull
    private final View rootView;

    private ItinPriceBundleViewBinding(@NonNull View view, @NonNull LinearLayout linearLayout) {
        this.rootView = view;
        this.itinPriceBundleContainerView = linearLayout;
    }

    @NonNull
    public static ItinPriceBundleViewBinding bind(@NonNull View view) {
        int i14 = C9867R.id.itin_price_bundle_container_view;
        LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
        if (linearLayout != null) {
            return new ItinPriceBundleViewBinding(view, linearLayout);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static ItinPriceBundleViewBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C9867R.layout.itin_price_bundle_view, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
