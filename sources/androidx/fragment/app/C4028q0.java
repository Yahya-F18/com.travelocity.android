package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.view.AbstractC4126q;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import androidx.view.C4142v0;
import androidx.view.C4152y0;
import androidx.view.C4153z;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import p692w4.AbstractC78835a;
import p692w4.C78838d;
import p695w7.C78942c;
import p695w7.C78943d;
import p695w7.InterfaceC78944e;

/* compiled from: FragmentViewLifecycleOwner.java */
/* renamed from: androidx.fragment.app.q0 */
/* loaded from: classes.dex */
public class C4028q0 implements InterfaceC4121o, InterfaceC78944e, InterfaceC4101i1 {

    /* renamed from: d */
    public final Fragment f22282d;

    /* renamed from: e */
    public final C4098h1 f22283e;

    /* renamed from: f */
    public final Runnable f22284f;

    /* renamed from: g */
    public C4095g1.c f22285g;

    /* renamed from: h */
    public C4153z f22286h = null;

    /* renamed from: i */
    public C78943d f22287i = null;

    public C4028q0(@NonNull Fragment fragment, @NonNull C4098h1 c4098h1, @NonNull Runnable runnable) {
        this.f22282d = fragment;
        this.f22283e = c4098h1;
        this.f22284f = runnable;
    }

    /* renamed from: a */
    public void m18429a(@NonNull AbstractC4126q.a aVar) {
        this.f22286h.m18803i(aVar);
    }

    /* renamed from: b */
    public void m18430b() {
        if (this.f22286h == null) {
            this.f22286h = new C4153z(this);
            C78943d c78943dM247840a = C78943d.m247840a(this);
            this.f22287i = c78943dM247840a;
            c78943dM247840a.m247842c();
            this.f22284f.run();
        }
    }

    /* renamed from: c */
    public boolean m18431c() {
        return this.f22286h != null;
    }

    /* renamed from: d */
    public void m18432d(Bundle bundle) {
        this.f22287i.m247843d(bundle);
    }

    /* renamed from: e */
    public void m18433e(@NonNull Bundle bundle) {
        this.f22287i.m247844e(bundle);
    }

    /* renamed from: f */
    public void m18434f(@NonNull AbstractC4126q.b bVar) {
        this.f22286h.m18808n(bVar);
    }

    @Override // androidx.view.InterfaceC4121o
    @NonNull
    public AbstractC78835a getDefaultViewModelCreationExtras() {
        Application application;
        Context applicationContext = this.f22282d.requireContext().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        C78838d c78838d = new C78838d();
        if (application != null) {
            c78838d.m247561c(C4095g1.a.f22514e, application);
        }
        c78838d.m247561c(C4142v0.f22646a, this.f22282d);
        c78838d.m247561c(C4142v0.f22647b, this);
        if (this.f22282d.getArguments() != null) {
            c78838d.m247561c(C4142v0.f22648c, this.f22282d.getArguments());
        }
        return c78838d;
    }

    @Override // androidx.view.InterfaceC4121o
    @NonNull
    public C4095g1.c getDefaultViewModelProviderFactory() {
        Application application;
        C4095g1.c defaultViewModelProviderFactory = this.f22282d.getDefaultViewModelProviderFactory();
        if (!defaultViewModelProviderFactory.equals(this.f22282d.mDefaultFactory)) {
            this.f22285g = defaultViewModelProviderFactory;
            return defaultViewModelProviderFactory;
        }
        if (this.f22285g == null) {
            Context applicationContext = this.f22282d.requireContext().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            Fragment fragment = this.f22282d;
            this.f22285g = new C4152y0(application, fragment, fragment.getArguments());
        }
        return this.f22285g;
    }

    @Override // androidx.view.InterfaceC4149x
    @NonNull
    public AbstractC4126q getLifecycle() {
        m18430b();
        return this.f22286h;
    }

    @Override // p695w7.InterfaceC78944e
    @NonNull
    public C78942c getSavedStateRegistry() {
        m18430b();
        return this.f22287i.getSavedStateRegistry();
    }

    @Override // androidx.view.InterfaceC4101i1
    @NonNull
    public C4098h1 getViewModelStore() {
        m18430b();
        return this.f22283e;
    }
}
