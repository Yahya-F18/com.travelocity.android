package com.expedia.trips.template;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.fragment.app.Fragment;
import androidx.view.C4095g1;
import qr3.C62981a;
import tr3.C74081a;
import ur3.C76320g;
import xr3.C83895d;
import xr3.C83897f;
import xr3.InterfaceC83894c;

/* loaded from: classes6.dex */
public abstract class Hilt_TripsTemplateViewFragment extends Fragment implements InterfaceC83894c {
    private ContextWrapper componentContext;
    private volatile C76320g componentManager;
    private final Object componentManagerLock;
    private boolean disableGetContextFix;
    private boolean injected;

    public Hilt_TripsTemplateViewFragment() {
        this.componentManagerLock = new Object();
        this.injected = false;
    }

    private void initializeComponentContext() {
        if (this.componentContext == null) {
            this.componentContext = C76320g.m239067b(super.getContext(), this);
            this.disableGetContextFix = C62981a.m196017a(super.getContext());
        }
    }

    public C76320g createComponentManager() {
        return new C76320g(this);
    }

    @Override // xr3.InterfaceC83893b
    public final Object generatedComponent() {
        return componentManager().generatedComponent();
    }

    @Override // androidx.fragment.app.Fragment
    public Context getContext() {
        if (super.getContext() == null && !this.disableGetContextFix) {
            return null;
        }
        initializeComponentContext();
        return this.componentContext;
    }

    @Override // androidx.fragment.app.Fragment, androidx.view.InterfaceC4121o
    public C4095g1.c getDefaultViewModelProviderFactory() {
        return C74081a.m233591b(this, super.getDefaultViewModelProviderFactory());
    }

    public void inject() {
        if (this.injected) {
            return;
        }
        this.injected = true;
        ((TripsTemplateViewFragment_GeneratedInjector) generatedComponent()).injectTripsTemplateViewFragment((TripsTemplateViewFragment) C83897f.m264099a(this));
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        initializeComponentContext();
        inject();
    }

    @Override // androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return layoutInflaterOnGetLayoutInflater.cloneInContext(C76320g.m239068c(layoutInflaterOnGetLayoutInflater, this));
    }

    @Override // xr3.InterfaceC83894c
    public final C76320g componentManager() {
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

    public Hilt_TripsTemplateViewFragment(int i14) {
        super(i14);
        this.componentManagerLock = new Object();
        this.injected = false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.componentContext;
        C83895d.m264097d(contextWrapper == null || C76320g.m239069d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        initializeComponentContext();
        inject();
    }
}
