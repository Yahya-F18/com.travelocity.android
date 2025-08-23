package com.expedia.android.trips.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.itin.confirmation.common.ItinConfirmationWalletButtonView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class ItinConfirmationWalletButtonBinding implements InterfaceC29070a {

    @NonNull
    public final ImageView itinButtonWallet;

    @NonNull
    private final ItinConfirmationWalletButtonView rootView;

    private ItinConfirmationWalletButtonBinding(@NonNull ItinConfirmationWalletButtonView itinConfirmationWalletButtonView, @NonNull ImageView imageView) {
        this.rootView = itinConfirmationWalletButtonView;
        this.itinButtonWallet = imageView;
    }

    @NonNull
    public static ItinConfirmationWalletButtonBinding bind(@NonNull View view) {
        int i14 = C9867R.id.itin_button_wallet;
        ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
        if (imageView != null) {
            return new ItinConfirmationWalletButtonBinding((ItinConfirmationWalletButtonView) view, imageView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static ItinConfirmationWalletButtonBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItinConfirmationWalletButtonBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9867R.layout.itin_confirmation_wallet_button, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public ItinConfirmationWalletButtonView getRoot() {
        return this.rootView;
    }
}
