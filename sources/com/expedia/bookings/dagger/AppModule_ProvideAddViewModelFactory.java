package com.expedia.bookings.dagger;

import kotlin.C61262k;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideAddViewModelFactory implements InterfaceC86007c<C61262k> {

    public static final class InstanceHolder {
        private static final AppModule_ProvideAddViewModelFactory INSTANCE = new AppModule_ProvideAddViewModelFactory();

        private InstanceHolder() {
        }
    }

    public static AppModule_ProvideAddViewModelFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static C61262k provideAddViewModel() {
        return (C61262k) C86010f.m270122e(AppModule.INSTANCE.provideAddViewModel());
    }

    @Override // xt3.InterfaceC83974a
    public C61262k get() {
        return provideAddViewModel();
    }
}
