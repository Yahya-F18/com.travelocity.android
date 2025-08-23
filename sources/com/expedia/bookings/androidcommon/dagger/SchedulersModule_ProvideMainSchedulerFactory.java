package com.expedia.bookings.androidcommon.dagger;

import ws3.AbstractC80857y;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class SchedulersModule_ProvideMainSchedulerFactory implements InterfaceC86007c<AbstractC80857y> {

    public static final class InstanceHolder {
        private static final SchedulersModule_ProvideMainSchedulerFactory INSTANCE = new SchedulersModule_ProvideMainSchedulerFactory();

        private InstanceHolder() {
        }
    }

    public static SchedulersModule_ProvideMainSchedulerFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AbstractC80857y provideMainScheduler() {
        return (AbstractC80857y) C86010f.m270122e(SchedulersModule.INSTANCE.provideMainScheduler());
    }

    @Override // xt3.InterfaceC83974a
    public AbstractC80857y get() {
        return provideMainScheduler();
    }
}
