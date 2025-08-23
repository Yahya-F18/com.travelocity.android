package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.utils.AffiliateTokenSource;
import com.expedia.bookings.androidcommon.utils.AffiliateTokenSourceIml;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideAffiliateTokenSourceFactory implements InterfaceC86007c<AffiliateTokenSource> {
    private final InterfaceC83974a<AffiliateTokenSourceIml> affiliateTokenSourceImlProvider;

    public AppModule_ProvideAffiliateTokenSourceFactory(InterfaceC83974a<AffiliateTokenSourceIml> interfaceC83974a) {
        this.affiliateTokenSourceImlProvider = interfaceC83974a;
    }

    public static AppModule_ProvideAffiliateTokenSourceFactory create(InterfaceC83974a<AffiliateTokenSourceIml> interfaceC83974a) {
        return new AppModule_ProvideAffiliateTokenSourceFactory(interfaceC83974a);
    }

    public static AffiliateTokenSource provideAffiliateTokenSource(AffiliateTokenSourceIml affiliateTokenSourceIml) {
        return (AffiliateTokenSource) C86010f.m270122e(AppModule.INSTANCE.provideAffiliateTokenSource(affiliateTokenSourceIml));
    }

    @Override // xt3.InterfaceC83974a
    public AffiliateTokenSource get() {
        return provideAffiliateTokenSource(this.affiliateTokenSourceImlProvider.get());
    }
}
