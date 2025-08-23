package com.expedia.bookings.androidcommon.dagger;

import ws3.AbstractC80857y;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class SchedulersModule_ProvideSingleSchedulerFactory implements InterfaceC86007c<AbstractC80857y> {

    public static final class InstanceHolder {
        private static final SchedulersModule_ProvideSingleSchedulerFactory INSTANCE = new SchedulersModule_ProvideSingleSchedulerFactory();

        private InstanceHolder() {
        }
    }

    public static SchedulersModule_ProvideSingleSchedulerFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AbstractC80857y provideSingleScheduler() {
        return (AbstractC80857y) C86010f.m270122e(SchedulersModule.INSTANCE.provideSingleScheduler());
    }

    @Override // xt3.InterfaceC83974a
    public AbstractC80857y get() {
        return provideSingleScheduler();
    }
}
