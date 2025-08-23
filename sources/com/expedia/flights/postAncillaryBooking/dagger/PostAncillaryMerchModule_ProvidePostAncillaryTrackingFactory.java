package com.expedia.flights.postAncillaryBooking.dagger;

import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.flights.rateDetails.ancillary.tracking.FlightsAncillaryTracking;
import com.expedia.flights.shared.tracking.PostPurchaseIdentity;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class PostAncillaryMerchModule_ProvidePostAncillaryTrackingFactory implements InterfaceC86007c<FlightsAncillaryTracking> {
    private final InterfaceC83974a<ExtensionProvider> extensionProvider;
    private final PostAncillaryMerchModule module;
    private final InterfaceC83974a<ParentViewProvider> parentViewProvider;
    private final InterfaceC83974a<PostPurchaseIdentity> purchaseIdentityProvider;
    private final InterfaceC83974a<UISPrimeTracking> uisPrimeTrackingProvider;

    public PostAncillaryMerchModule_ProvidePostAncillaryTrackingFactory(PostAncillaryMerchModule postAncillaryMerchModule, InterfaceC83974a<UISPrimeTracking> interfaceC83974a, InterfaceC83974a<PostPurchaseIdentity> interfaceC83974a2, InterfaceC83974a<ParentViewProvider> interfaceC83974a3, InterfaceC83974a<ExtensionProvider> interfaceC83974a4) {
        this.module = postAncillaryMerchModule;
        this.uisPrimeTrackingProvider = interfaceC83974a;
        this.purchaseIdentityProvider = interfaceC83974a2;
        this.parentViewProvider = interfaceC83974a3;
        this.extensionProvider = interfaceC83974a4;
    }

    public static PostAncillaryMerchModule_ProvidePostAncillaryTrackingFactory create(PostAncillaryMerchModule postAncillaryMerchModule, InterfaceC83974a<UISPrimeTracking> interfaceC83974a, InterfaceC83974a<PostPurchaseIdentity> interfaceC83974a2, InterfaceC83974a<ParentViewProvider> interfaceC83974a3, InterfaceC83974a<ExtensionProvider> interfaceC83974a4) {
        return new PostAncillaryMerchModule_ProvidePostAncillaryTrackingFactory(postAncillaryMerchModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static FlightsAncillaryTracking providePostAncillaryTracking(PostAncillaryMerchModule postAncillaryMerchModule, UISPrimeTracking uISPrimeTracking, PostPurchaseIdentity postPurchaseIdentity, ParentViewProvider parentViewProvider, ExtensionProvider extensionProvider) {
        return (FlightsAncillaryTracking) C86010f.m270122e(postAncillaryMerchModule.providePostAncillaryTracking(uISPrimeTracking, postPurchaseIdentity, parentViewProvider, extensionProvider));
    }

    @Override // xt3.InterfaceC83974a
    public FlightsAncillaryTracking get() {
        return providePostAncillaryTracking(this.module, this.uisPrimeTrackingProvider.get(), this.purchaseIdentityProvider.get(), this.parentViewProvider.get(), this.extensionProvider.get());
    }
}
