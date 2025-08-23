package xk0;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.fragment.app.Fragment;
import androidx.view.C4095g1;
import com.p063eg.checkout.presentation.webview.CheckoutWebViewFragment;
import qr3.C62981a;
import tr3.C74081a;
import ur3.C76320g;
import xr3.C83895d;
import xr3.C83897f;
import xr3.InterfaceC83894c;

/* compiled from: Hilt_CheckoutWebViewFragment.java */
/* renamed from: xk0.h */
/* loaded from: classes17.dex */
public abstract class AbstractC83134h extends Fragment implements InterfaceC83894c {

    /* renamed from: d */
    public ContextWrapper f343187d;

    /* renamed from: e */
    public boolean f343188e;

    /* renamed from: f */
    public volatile C76320g f343189f;

    /* renamed from: g */
    public final Object f343190g = new Object();

    /* renamed from: h */
    public boolean f343191h = false;

    public C76320g createComponentManager() {
        return new C76320g(this);
    }

    @Override // xr3.InterfaceC83893b
    public final Object generatedComponent() {
        return componentManager().generatedComponent();
    }

    @Override // androidx.fragment.app.Fragment
    public Context getContext() {
        if (super.getContext() == null && !this.f343188e) {
            return null;
        }
        initializeComponentContext();
        return this.f343187d;
    }

    @Override // androidx.fragment.app.Fragment, androidx.view.InterfaceC4121o
    public C4095g1.c getDefaultViewModelProviderFactory() {
        return C74081a.m233591b(this, super.getDefaultViewModelProviderFactory());
    }

    public final void initializeComponentContext() {
        if (this.f343187d == null) {
            this.f343187d = C76320g.m239067b(super.getContext(), this);
            this.f343188e = C62981a.m196017a(super.getContext());
        }
    }

    public void inject() {
        if (this.f343191h) {
            return;
        }
        this.f343191h = true;
        ((InterfaceC83131e) generatedComponent()).injectCheckoutWebViewFragment((CheckoutWebViewFragment) C83897f.m264099a(this));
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
        if (this.f343189f == null) {
            synchronized (this.f343190g) {
                try {
                    if (this.f343189f == null) {
                        this.f343189f = createComponentManager();
                    }
                } finally {
                }
            }
        }
        return this.f343189f;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f343187d;
        C83895d.m264097d(contextWrapper == null || C76320g.m239069d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        initializeComponentContext();
        inject();
    }
}
