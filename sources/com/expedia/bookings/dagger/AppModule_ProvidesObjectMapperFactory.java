package com.expedia.bookings.dagger;

import ij3.C34830s;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvidesObjectMapperFactory implements InterfaceC86007c<C34830s> {

    public static final class InstanceHolder {
        private static final AppModule_ProvidesObjectMapperFactory INSTANCE = new AppModule_ProvidesObjectMapperFactory();

        private InstanceHolder() {
        }
    }

    public static AppModule_ProvidesObjectMapperFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static C34830s providesObjectMapper() {
        return (C34830s) C86010f.m270122e(AppModule.INSTANCE.providesObjectMapper());
    }

    @Override // xt3.InterfaceC83974a
    public C34830s get() {
        return providesObjectMapper();
    }
}
