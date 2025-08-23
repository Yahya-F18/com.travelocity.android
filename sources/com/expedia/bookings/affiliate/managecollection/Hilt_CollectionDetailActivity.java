package com.expedia.bookings.affiliate.managecollection;

import android.content.Context;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.view.C4095g1;
import p194e.InterfaceC23731b;
import tr3.C74081a;
import ur3.C76314a;
import ur3.C76321h;
import xr3.C83897f;
import xr3.InterfaceC83893b;
import xr3.InterfaceC83894c;

/* loaded from: classes3.dex */
public abstract class Hilt_CollectionDetailActivity extends AppCompatActivity implements InterfaceC83894c {
    private volatile C76314a componentManager;
    private final Object componentManagerLock;
    private boolean injected;
    private C76321h savedStateHandleHolder;

    public Hilt_CollectionDetailActivity() {
        this.componentManagerLock = new Object();
        this.injected = false;
        _initHiltInternal();
    }

    private void _initHiltInternal() {
        addOnContextAvailableListener(new InterfaceC23731b() { // from class: com.expedia.bookings.affiliate.managecollection.Hilt_CollectionDetailActivity.1
            @Override // p194e.InterfaceC23731b
            public void onContextAvailable(Context context) {
                Hilt_CollectionDetailActivity.this.inject();
            }
        });
    }

    private void initSavedStateHandleHolder() {
        if (getApplication() instanceof InterfaceC83893b) {
            C76321h c76321hM239056b = componentManager().m239056b();
            this.savedStateHandleHolder = c76321hM239056b;
            if (c76321hM239056b.m239072b()) {
                this.savedStateHandleHolder.m239073c(getDefaultViewModelCreationExtras());
            }
        }
    }

    public C76314a createComponentManager() {
        return new C76314a(this);
    }

    @Override // xr3.InterfaceC83893b
    public final Object generatedComponent() {
        return componentManager().generatedComponent();
    }

    @Override // androidx.view.ComponentActivity, androidx.view.InterfaceC4121o
    public C4095g1.c getDefaultViewModelProviderFactory() {
        return C74081a.m233590a(this, super.getDefaultViewModelProviderFactory());
    }

    public void inject() {
        if (this.injected) {
            return;
        }
        this.injected = true;
        ((CollectionDetailActivity_GeneratedInjector) generatedComponent()).injectCollectionDetailActivity((CollectionDetailActivity) C83897f.m264099a(this));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initSavedStateHandleHolder();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C76321h c76321h = this.savedStateHandleHolder;
        if (c76321h != null) {
            c76321h.m239071a();
        }
    }

    @Override // xr3.InterfaceC83894c
    public final C76314a componentManager() {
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

    public Hilt_CollectionDetailActivity(int i14) {
        super(i14);
        this.componentManagerLock = new Object();
        this.injected = false;
        _initHiltInternal();
    }
}
