package com.expedia.bookings.dagger;

import com.expedia.account.onetap.OneTapSystemEvent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class UserModule_ProvideGoogleOneTapSystemEventFactory implements InterfaceC86007c<SystemEvent> {
    private final InterfaceC83974a<OneTapSystemEvent> eventProvider;
    private final UserModule module;

    public UserModule_ProvideGoogleOneTapSystemEventFactory(UserModule userModule, InterfaceC83974a<OneTapSystemEvent> interfaceC83974a) {
        this.module = userModule;
        this.eventProvider = interfaceC83974a;
    }

    public static UserModule_ProvideGoogleOneTapSystemEventFactory create(UserModule userModule, InterfaceC83974a<OneTapSystemEvent> interfaceC83974a) {
        return new UserModule_ProvideGoogleOneTapSystemEventFactory(userModule, interfaceC83974a);
    }

    public static SystemEvent provideGoogleOneTapSystemEvent(UserModule userModule, OneTapSystemEvent oneTapSystemEvent) {
        return (SystemEvent) C86010f.m270122e(userModule.provideGoogleOneTapSystemEvent(oneTapSystemEvent));
    }

    @Override // xt3.InterfaceC83974a
    public SystemEvent get() {
        return provideGoogleOneTapSystemEvent(this.module, this.eventProvider.get());
    }
}
