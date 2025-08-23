package com.expedia.bookings.dagger;

import androidx.view.C4103j0;
import p604sw.AndroidOneKeyLoyaltyBannerQuery;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideMutableLiveDataOneKeyBanner$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10891xd7dc3776 implements InterfaceC86007c<C4103j0<AndroidOneKeyLoyaltyBannerQuery.Data>> {
    private final ItinConfirmationScreenModule module;

    public C10891xd7dc3776(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        this.module = itinConfirmationScreenModule;
    }

    public static C10891xd7dc3776 create(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return new C10891xd7dc3776(itinConfirmationScreenModule);
    }

    public static C4103j0<AndroidOneKeyLoyaltyBannerQuery.Data> provideMutableLiveDataOneKeyBanner$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return (C4103j0) C86010f.m270122e(itinConfirmationScreenModule.provideMutableLiveDataOneKeyBanner$trips_release());
    }

    @Override // xt3.InterfaceC83974a
    public C4103j0<AndroidOneKeyLoyaltyBannerQuery.Data> get() {
        return provideMutableLiveDataOneKeyBanner$trips_release(this.module);
    }
}
