package com.expedia.bookings.dagger;

import com.expedia.p125lx.mapper.LXResultsMapper;
import com.expedia.p125lx.mapper.LXResultsMapperImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LXModule_ProvideLXResultsMapperFactory implements InterfaceC86007c<LXResultsMapper> {
    private final InterfaceC83974a<LXResultsMapperImpl> lxResultsMapperProvider;

    public LXModule_ProvideLXResultsMapperFactory(InterfaceC83974a<LXResultsMapperImpl> interfaceC83974a) {
        this.lxResultsMapperProvider = interfaceC83974a;
    }

    public static LXModule_ProvideLXResultsMapperFactory create(InterfaceC83974a<LXResultsMapperImpl> interfaceC83974a) {
        return new LXModule_ProvideLXResultsMapperFactory(interfaceC83974a);
    }

    public static LXResultsMapper provideLXResultsMapper(LXResultsMapperImpl lXResultsMapperImpl) {
        return (LXResultsMapper) C86010f.m270122e(LXModule.INSTANCE.provideLXResultsMapper(lXResultsMapperImpl));
    }

    @Override // xt3.InterfaceC83974a
    public LXResultsMapper get() {
        return provideLXResultsMapper(this.lxResultsMapperProvider.get());
    }
}
