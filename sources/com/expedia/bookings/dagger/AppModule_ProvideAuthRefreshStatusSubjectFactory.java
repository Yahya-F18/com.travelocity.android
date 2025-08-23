package com.expedia.bookings.dagger;

import com.expedia.bookings.platformfeatures.user.AuthRefreshStatus;
import vt3.AbstractC78335e;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideAuthRefreshStatusSubjectFactory implements InterfaceC86007c<AbstractC78335e<AuthRefreshStatus>> {

    public static final class InstanceHolder {
        private static final AppModule_ProvideAuthRefreshStatusSubjectFactory INSTANCE = new AppModule_ProvideAuthRefreshStatusSubjectFactory();

        private InstanceHolder() {
        }
    }

    public static AppModule_ProvideAuthRefreshStatusSubjectFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AbstractC78335e<AuthRefreshStatus> provideAuthRefreshStatusSubject() {
        return (AbstractC78335e) C86010f.m270122e(AppModule.INSTANCE.provideAuthRefreshStatusSubject());
    }

    @Override // xt3.InterfaceC83974a
    public AbstractC78335e<AuthRefreshStatus> get() {
        return provideAuthRefreshStatusSubject();
    }
}
