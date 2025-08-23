package com.expedia.bookings.dagger;

import com.expedia.bookings.authrefresh.SignOutBannerDisplayedEvent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideSignOutBannerDisplayedEventFactory implements InterfaceC86007c<SystemEvent> {
    private final InterfaceC83974a<SignOutBannerDisplayedEvent> eventProvider;

    public AppModule_ProvideSignOutBannerDisplayedEventFactory(InterfaceC83974a<SignOutBannerDisplayedEvent> interfaceC83974a) {
        this.eventProvider = interfaceC83974a;
    }

    public static AppModule_ProvideSignOutBannerDisplayedEventFactory create(InterfaceC83974a<SignOutBannerDisplayedEvent> interfaceC83974a) {
        return new AppModule_ProvideSignOutBannerDisplayedEventFactory(interfaceC83974a);
    }

    public static SystemEvent provideSignOutBannerDisplayedEvent(SignOutBannerDisplayedEvent signOutBannerDisplayedEvent) {
        return (SystemEvent) C86010f.m270122e(AppModule.INSTANCE.provideSignOutBannerDisplayedEvent(signOutBannerDisplayedEvent));
    }

    @Override // xt3.InterfaceC83974a
    public SystemEvent get() {
        return provideSignOutBannerDisplayedEvent(this.eventProvider.get());
    }
}
