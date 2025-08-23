package com.expedia.bookings.dagger;

import java.util.List;
import vt3.C78332b;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideActionContextSubjectFactory implements InterfaceC86007c<C78332b<List<String>>> {

    public static final class InstanceHolder {
        private static final AppModule_ProvideActionContextSubjectFactory INSTANCE = new AppModule_ProvideActionContextSubjectFactory();

        private InstanceHolder() {
        }
    }

    public static AppModule_ProvideActionContextSubjectFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static C78332b<List<String>> provideActionContextSubject() {
        return (C78332b) C86010f.m270122e(AppModule.INSTANCE.provideActionContextSubject());
    }

    @Override // xt3.InterfaceC83974a
    public C78332b<List<String>> get() {
        return provideActionContextSubject();
    }
}
