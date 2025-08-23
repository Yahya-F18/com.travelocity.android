package com.expedia.bookings.dagger;

import com.expedia.bookings.platformfeatures.user.INoOpAccountRefresher;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvidesNoOpAccountRefresherFactory implements InterfaceC86007c<INoOpAccountRefresher> {

    public static final class InstanceHolder {
        private static final AppModule_ProvidesNoOpAccountRefresherFactory INSTANCE = new AppModule_ProvidesNoOpAccountRefresherFactory();

        private InstanceHolder() {
        }
    }

    public static AppModule_ProvidesNoOpAccountRefresherFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static INoOpAccountRefresher providesNoOpAccountRefresher() {
        return (INoOpAccountRefresher) C86010f.m270122e(AppModule.INSTANCE.providesNoOpAccountRefresher());
    }

    @Override // xt3.InterfaceC83974a
    public INoOpAccountRefresher get() {
        return providesNoOpAccountRefresher();
    }
}
