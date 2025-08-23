package lh3;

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

/* compiled from: Hilt_ProductSelectorFragment.java */
/* renamed from: lh3.b */
/* loaded from: classes7.dex */
public abstract class AbstractC44019b extends Fragment implements InterfaceC83894c {

    /* renamed from: d */
    public ContextWrapper f176591d;

    /* renamed from: e */
    public boolean f176592e;

    /* renamed from: f */
    public volatile C76320g f176593f;

    /* renamed from: g */
    public final Object f176594g = new Object();

    /* renamed from: h */
    public boolean f176595h = false;

    private void initializeComponentContext() {
        if (this.f176591d == null) {
            this.f176591d = C76320g.m239067b(super.getContext(), this);
            this.f176592e = C62981a.m196017a(super.getContext());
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
        if (super.getContext() == null && !this.f176592e) {
            return null;
        }
        initializeComponentContext();
        return this.f176591d;
    }

    @Override // androidx.fragment.app.Fragment, androidx.view.InterfaceC4121o
    public C4095g1.c getDefaultViewModelProviderFactory() {
        return C74081a.m233591b(this, super.getDefaultViewModelProviderFactory());
    }

    public void inject() {
        if (this.f176595h) {
            return;
        }
        this.f176595h = true;
        ((InterfaceC44024g) generatedComponent()).injectProductSelectorFragment((C44022e) C83897f.m264099a(this));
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
        if (this.f176593f == null) {
            synchronized (this.f176594g) {
                try {
                    if (this.f176593f == null) {
                        this.f176593f = createComponentManager();
                    }
                } finally {
                }
            }
        }
        return this.f176593f;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f176591d;
        C83895d.m264097d(contextWrapper == null || C76320g.m239069d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        initializeComponentContext();
        inject();
    }
}
