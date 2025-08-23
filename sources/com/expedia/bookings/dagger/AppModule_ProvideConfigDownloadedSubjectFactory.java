package com.expedia.bookings.dagger;

import vt3.AbstractC78335e;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideConfigDownloadedSubjectFactory implements InterfaceC86007c<AbstractC78335e<Integer>> {

    public static final class InstanceHolder {
        private static final AppModule_ProvideConfigDownloadedSubjectFactory INSTANCE = new AppModule_ProvideConfigDownloadedSubjectFactory();

        private InstanceHolder() {
        }
    }

    public static AppModule_ProvideConfigDownloadedSubjectFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AbstractC78335e<Integer> provideConfigDownloadedSubject() {
        return (AbstractC78335e) C86010f.m270122e(AppModule.INSTANCE.provideConfigDownloadedSubject());
    }

    @Override // xt3.InterfaceC83974a
    public AbstractC78335e<Integer> get() {
        return provideConfigDownloadedSubject();
    }
}
