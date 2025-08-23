package com.expedia.bookings.affiliate;

import com.expedia.bookings.androidcommon.utils.AffiliateTokenSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AffiliateUserStateImp_Factory implements InterfaceC86007c<AffiliateUserStateImp> {
    private final InterfaceC83974a<AffiliateTokenSource> affiliateTokenSourceProvider;

    public AffiliateUserStateImp_Factory(InterfaceC83974a<AffiliateTokenSource> interfaceC83974a) {
        this.affiliateTokenSourceProvider = interfaceC83974a;
    }

    public static AffiliateUserStateImp_Factory create(InterfaceC83974a<AffiliateTokenSource> interfaceC83974a) {
        return new AffiliateUserStateImp_Factory(interfaceC83974a);
    }

    public static AffiliateUserStateImp newInstance(AffiliateTokenSource affiliateTokenSource) {
        return new AffiliateUserStateImp(affiliateTokenSource);
    }

    @Override // xt3.InterfaceC83974a
    public AffiliateUserStateImp get() {
        return newInstance(this.affiliateTokenSourceProvider.get());
    }
}
