package com.expedia.bookings.dagger;

import com.expedia.bookings.utils.AppEvent;
import vt3.AbstractC78335e;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideAppEventSubjectFactory implements InterfaceC86007c<AbstractC78335e<AppEvent>> {

    public static final class InstanceHolder {
        private static final AppModule_ProvideAppEventSubjectFactory INSTANCE = new AppModule_ProvideAppEventSubjectFactory();

        private InstanceHolder() {
        }
    }

    public static AppModule_ProvideAppEventSubjectFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AbstractC78335e<AppEvent> provideAppEventSubject() {
        return (AbstractC78335e) C86010f.m270122e(AppModule.INSTANCE.provideAppEventSubject());
    }

    @Override // xt3.InterfaceC83974a
    public AbstractC78335e<AppEvent> get() {
        return provideAppEventSubject();
    }
}
