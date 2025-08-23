package com.expedia.bookings.dagger;

import com.expedia.bookings.launch.BadgeHelper;
import com.expedia.bookings.launch.BadgeHelperImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideBadgeHelperFactory implements InterfaceC86007c<BadgeHelper> {
    private final InterfaceC83974a<BadgeHelperImpl> implProvider;

    public AppModule_ProvideBadgeHelperFactory(InterfaceC83974a<BadgeHelperImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvideBadgeHelperFactory create(InterfaceC83974a<BadgeHelperImpl> interfaceC83974a) {
        return new AppModule_ProvideBadgeHelperFactory(interfaceC83974a);
    }

    public static BadgeHelper provideBadgeHelper(BadgeHelperImpl badgeHelperImpl) {
        return (BadgeHelper) C86010f.m270122e(AppModule.INSTANCE.provideBadgeHelper(badgeHelperImpl));
    }

    @Override // xt3.InterfaceC83974a
    public BadgeHelper get() {
        return provideBadgeHelper(this.implProvider.get());
    }
}
