package com.expedia.bookings.dagger;

import xs3.C83961b;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_CompositeDisposableFactory implements InterfaceC86007c<C83961b> {

    public static final class InstanceHolder {
        private static final AppModule_CompositeDisposableFactory INSTANCE = new AppModule_CompositeDisposableFactory();

        private InstanceHolder() {
        }
    }

    public static C83961b compositeDisposable() {
        return (C83961b) C86010f.m270122e(AppModule.INSTANCE.compositeDisposable());
    }

    public static AppModule_CompositeDisposableFactory create() {
        return InstanceHolder.INSTANCE;
    }

    @Override // xt3.InterfaceC83974a
    public C83961b get() {
        return compositeDisposable();
    }
}
