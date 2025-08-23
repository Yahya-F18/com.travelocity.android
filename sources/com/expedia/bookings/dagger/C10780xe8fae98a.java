package com.expedia.bookings.dagger;

import r02.C63524e;
import r02.InterfaceC63523d;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.AppModule_ProvidesCollectionClickstreamAnalyticsToEventMapperFactory */
/* loaded from: classes4.dex */
public final class C10780xe8fae98a implements InterfaceC86007c<InterfaceC63523d> {
    private final InterfaceC83974a<C63524e> implProvider;

    public C10780xe8fae98a(InterfaceC83974a<C63524e> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static C10780xe8fae98a create(InterfaceC83974a<C63524e> interfaceC83974a) {
        return new C10780xe8fae98a(interfaceC83974a);
    }

    public static InterfaceC63523d providesCollectionClickstreamAnalyticsToEventMapper(C63524e c63524e) {
        return (InterfaceC63523d) C86010f.m270122e(AppModule.INSTANCE.providesCollectionClickstreamAnalyticsToEventMapper(c63524e));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC63523d get() {
        return providesCollectionClickstreamAnalyticsToEventMapper(this.implProvider.get());
    }
}
