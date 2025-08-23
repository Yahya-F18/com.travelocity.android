package com.expedia.bookings.account;

import com.expedia.bookings.androidcommon.service.BaseService;
import ur3.C76322i;
import xr3.C83897f;
import xr3.InterfaceC83894c;

/* loaded from: classes3.dex */
public abstract class Hilt_AccountSyncService extends BaseService implements InterfaceC83894c {
    private volatile C76322i componentManager;
    private final Object componentManagerLock = new Object();
    private boolean injected = false;

    public C76322i createComponentManager() {
        return new C76322i(this);
    }

    @Override // xr3.InterfaceC83893b
    public final Object generatedComponent() {
        return componentManager().generatedComponent();
    }

    public void inject() {
        if (this.injected) {
            return;
        }
        this.injected = true;
        ((AccountSyncService_GeneratedInjector) generatedComponent()).injectAccountSyncService((AccountSyncService) C83897f.m264099a(this));
    }

    @Override // com.expedia.bookings.androidcommon.service.BaseService, android.app.Service
    public void onCreate() {
        inject();
        super.onCreate();
    }

    @Override // xr3.InterfaceC83894c
    public final C76322i componentManager() {
        if (this.componentManager == null) {
            synchronized (this.componentManagerLock) {
                try {
                    if (this.componentManager == null) {
                        this.componentManager = createComponentManager();
                    }
                } finally {
                }
            }
        }
        return this.componentManager;
    }
}
