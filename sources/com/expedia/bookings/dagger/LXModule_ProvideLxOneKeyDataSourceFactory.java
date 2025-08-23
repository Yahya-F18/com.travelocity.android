package com.expedia.bookings.dagger;

import com.expedia.p125lx.common.LXOneKeyLoyaltyDataSource;
import com.expedia.p125lx.common.LXOneKeyLoyaltyDataSourceImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LXModule_ProvideLxOneKeyDataSourceFactory implements InterfaceC86007c<LXOneKeyLoyaltyDataSource> {
    private final InterfaceC83974a<LXOneKeyLoyaltyDataSourceImpl> implProvider;

    public LXModule_ProvideLxOneKeyDataSourceFactory(InterfaceC83974a<LXOneKeyLoyaltyDataSourceImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static LXModule_ProvideLxOneKeyDataSourceFactory create(InterfaceC83974a<LXOneKeyLoyaltyDataSourceImpl> interfaceC83974a) {
        return new LXModule_ProvideLxOneKeyDataSourceFactory(interfaceC83974a);
    }

    public static LXOneKeyLoyaltyDataSource provideLxOneKeyDataSource(LXOneKeyLoyaltyDataSourceImpl lXOneKeyLoyaltyDataSourceImpl) {
        return (LXOneKeyLoyaltyDataSource) C86010f.m270122e(LXModule.INSTANCE.provideLxOneKeyDataSource(lXOneKeyLoyaltyDataSourceImpl));
    }

    @Override // xt3.InterfaceC83974a
    public LXOneKeyLoyaltyDataSource get() {
        return provideLxOneKeyDataSource(this.implProvider.get());
    }
}
