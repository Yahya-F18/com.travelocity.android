package com.expedia.bookings.dagger;

import com.expedia.bookings.authrefresh.AuthRefreshErrorEvent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideAuthRefreshErrorEventFactory implements InterfaceC86007c<SystemEvent> {
    private final InterfaceC83974a<AuthRefreshErrorEvent> eventProvider;

    public AppModule_ProvideAuthRefreshErrorEventFactory(InterfaceC83974a<AuthRefreshErrorEvent> interfaceC83974a) {
        this.eventProvider = interfaceC83974a;
    }

    public static AppModule_ProvideAuthRefreshErrorEventFactory create(InterfaceC83974a<AuthRefreshErrorEvent> interfaceC83974a) {
        return new AppModule_ProvideAuthRefreshErrorEventFactory(interfaceC83974a);
    }

    public static SystemEvent provideAuthRefreshErrorEvent(AuthRefreshErrorEvent authRefreshErrorEvent) {
        return (SystemEvent) C86010f.m270122e(AppModule.INSTANCE.provideAuthRefreshErrorEvent(authRefreshErrorEvent));
    }

    @Override // xt3.InterfaceC83974a
    public SystemEvent get() {
        return provideAuthRefreshErrorEvent(this.eventProvider.get());
    }
}
