package com.expedia.bookings.activity;

import ur3.C76317d;
import ur3.InterfaceC76319f;
import vr3.C78273a;
import xr3.C83897f;
import xr3.InterfaceC83894c;

/* loaded from: classes3.dex */
public abstract class Hilt_ExpediaBookingApp extends BaseExpediaBookingApp implements InterfaceC83894c {
    private boolean injected = false;
    private final C76317d componentManager = new C76317d(new InterfaceC76319f() { // from class: com.expedia.bookings.activity.Hilt_ExpediaBookingApp.1
        @Override // ur3.InterfaceC76319f
        public Object get() {
            return DaggerExpediaBookingApp_HiltComponents_SingletonC.builder().applicationContextModule(new C78273a(Hilt_ExpediaBookingApp.this)).build();
        }
    });

    @Override // xr3.InterfaceC83893b
    public final Object generatedComponent() {
        return componentManager().generatedComponent();
    }

    public void hiltInternalInject() {
        if (this.injected) {
            return;
        }
        this.injected = true;
        ((ExpediaBookingApp_GeneratedInjector) generatedComponent()).injectExpediaBookingApp((ExpediaBookingApp) C83897f.m264099a(this));
    }

    @Override // com.expedia.bookings.activity.BaseExpediaBookingApp, android.app.Application
    public void onCreate() {
        hiltInternalInject();
        super.onCreate();
    }

    @Override // xr3.InterfaceC83894c
    public final C76317d componentManager() {
        return this.componentManager;
    }
}
