package com.expedia.bookings.androidcommon.dagger;

import ws3.AbstractC80857y;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class SchedulersModule_ProvideIoSchedulerFactory implements InterfaceC86007c<AbstractC80857y> {

    public static final class InstanceHolder {
        private static final SchedulersModule_ProvideIoSchedulerFactory INSTANCE = new SchedulersModule_ProvideIoSchedulerFactory();

        private InstanceHolder() {
        }
    }

    public static SchedulersModule_ProvideIoSchedulerFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AbstractC80857y provideIoScheduler() {
        return (AbstractC80857y) C86010f.m270122e(SchedulersModule.INSTANCE.provideIoScheduler());
    }

    @Override // xt3.InterfaceC83974a
    public AbstractC80857y get() {
        return provideIoScheduler();
    }
}
