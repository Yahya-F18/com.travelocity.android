package com.expedia.bookings.dagger;

import kotlin.C36723b4;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideAffiliateViewModelFactory implements InterfaceC86007c<C36723b4> {

    public static final class InstanceHolder {
        private static final AppModule_ProvideAffiliateViewModelFactory INSTANCE = new AppModule_ProvideAffiliateViewModelFactory();

        private InstanceHolder() {
        }
    }

    public static AppModule_ProvideAffiliateViewModelFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static C36723b4 provideAffiliateViewModel() {
        return (C36723b4) C86010f.m270122e(AppModule.INSTANCE.provideAffiliateViewModel());
    }

    @Override // xt3.InterfaceC83974a
    public C36723b4 get() {
        return provideAffiliateViewModel();
    }
}
