package com.expedia.bookings.dagger;

import java.util.List;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideActiveABTestsFactory implements InterfaceC86007c<List<Integer>> {

    public static final class InstanceHolder {
        private static final AppModule_ProvideActiveABTestsFactory INSTANCE = new AppModule_ProvideActiveABTestsFactory();

        private InstanceHolder() {
        }
    }

    public static AppModule_ProvideActiveABTestsFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static List<Integer> provideActiveABTests() {
        return (List) C86010f.m270122e(AppModule.INSTANCE.provideActiveABTests());
    }

    @Override // xt3.InterfaceC83974a
    public List<Integer> get() {
        return provideActiveABTests();
    }
}
