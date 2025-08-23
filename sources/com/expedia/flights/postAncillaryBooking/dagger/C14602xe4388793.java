package com.expedia.flights.postAncillaryBooking.dagger;

import com.expedia.flights.shared.tracking.PostPurchaseIdentity;
import com.expedia.flights.shared.tracking.PostPurchasePagerIdentityImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.postAncillaryBooking.dagger.PostAncillaryMerchModule_ProvidePostPurchasePageIdentityProviderFactory */
/* loaded from: classes5.dex */
public final class C14602xe4388793 implements InterfaceC86007c<PostPurchaseIdentity> {
    private final InterfaceC83974a<PostPurchasePagerIdentityImpl> implProvider;
    private final PostAncillaryMerchModule module;

    public C14602xe4388793(PostAncillaryMerchModule postAncillaryMerchModule, InterfaceC83974a<PostPurchasePagerIdentityImpl> interfaceC83974a) {
        this.module = postAncillaryMerchModule;
        this.implProvider = interfaceC83974a;
    }

    public static C14602xe4388793 create(PostAncillaryMerchModule postAncillaryMerchModule, InterfaceC83974a<PostPurchasePagerIdentityImpl> interfaceC83974a) {
        return new C14602xe4388793(postAncillaryMerchModule, interfaceC83974a);
    }

    public static PostPurchaseIdentity providePostPurchasePageIdentityProvider(PostAncillaryMerchModule postAncillaryMerchModule, PostPurchasePagerIdentityImpl postPurchasePagerIdentityImpl) {
        return (PostPurchaseIdentity) C86010f.m270122e(postAncillaryMerchModule.providePostPurchasePageIdentityProvider(postPurchasePagerIdentityImpl));
    }

    @Override // xt3.InterfaceC83974a
    public PostPurchaseIdentity get() {
        return providePostPurchasePageIdentityProvider(this.module, this.implProvider.get());
    }
}
