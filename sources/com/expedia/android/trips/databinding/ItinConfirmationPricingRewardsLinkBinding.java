package com.expedia.android.trips.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.itin.confirmation.pricingRewards.ItinConfirmationPricingRewardsLinkView;
import com.expediagroup.egds.components.core.views.EGDSLink;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class ItinConfirmationPricingRewardsLinkBinding implements InterfaceC29070a {

    @NonNull
    public final EGDSLink pricingAndRewardsLink;

    @NonNull
    private final ItinConfirmationPricingRewardsLinkView rootView;

    private ItinConfirmationPricingRewardsLinkBinding(@NonNull ItinConfirmationPricingRewardsLinkView itinConfirmationPricingRewardsLinkView, @NonNull EGDSLink eGDSLink) {
        this.rootView = itinConfirmationPricingRewardsLinkView;
        this.pricingAndRewardsLink = eGDSLink;
    }

    @NonNull
    public static ItinConfirmationPricingRewardsLinkBinding bind(@NonNull View view) {
        int i14 = C9867R.id.pricing_and_rewards_link;
        EGDSLink eGDSLink = (EGDSLink) C29071b.m86554a(view, i14);
        if (eGDSLink != null) {
            return new ItinConfirmationPricingRewardsLinkBinding((ItinConfirmationPricingRewardsLinkView) view, eGDSLink);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static ItinConfirmationPricingRewardsLinkBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItinConfirmationPricingRewardsLinkBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9867R.layout.itin_confirmation_pricing_rewards_link, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public ItinConfirmationPricingRewardsLinkView getRoot() {
        return this.rootView;
    }
}
