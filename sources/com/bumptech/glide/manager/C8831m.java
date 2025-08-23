package com.bumptech.glide.manager;

import androidx.annotation.NonNull;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4110l0;
import androidx.view.InterfaceC4147w;
import androidx.view.InterfaceC4149x;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import xe0.C82588l;

/* compiled from: LifecycleLifecycle.java */
/* renamed from: com.bumptech.glide.manager.m */
/* loaded from: classes17.dex */
public final class C8831m implements InterfaceC8830l, InterfaceC4147w {

    /* renamed from: d */
    @NonNull
    public final Set<InterfaceC8832n> f44177d = new HashSet();

    /* renamed from: e */
    @NonNull
    public final AbstractC4126q f44178e;

    public C8831m(AbstractC4126q abstractC4126q) {
        this.f44178e = abstractC4126q;
        abstractC4126q.mo18743a(this);
    }

    @Override // com.bumptech.glide.manager.InterfaceC8830l
    /* renamed from: a */
    public void mo35378a(@NonNull InterfaceC8832n interfaceC8832n) {
        this.f44177d.remove(interfaceC8832n);
    }

    @Override // com.bumptech.glide.manager.InterfaceC8830l
    /* renamed from: b */
    public void mo35379b(@NonNull InterfaceC8832n interfaceC8832n) {
        this.f44177d.add(interfaceC8832n);
        if (this.f44178e.getState() == AbstractC4126q.b.DESTROYED) {
            interfaceC8832n.onDestroy();
        } else if (this.f44178e.getState().m18755b(AbstractC4126q.b.STARTED)) {
            interfaceC8832n.onStart();
        } else {
            interfaceC8832n.onStop();
        }
    }

    @InterfaceC4110l0(AbstractC4126q.a.ON_DESTROY)
    public void onDestroy(@NonNull InterfaceC4149x interfaceC4149x) {
        Iterator it = C82588l.m260886i(this.f44177d).iterator();
        while (it.hasNext()) {
            ((InterfaceC8832n) it.next()).onDestroy();
        }
        interfaceC4149x.getLifecycle().mo18746d(this);
    }

    @InterfaceC4110l0(AbstractC4126q.a.ON_START)
    public void onStart(@NonNull InterfaceC4149x interfaceC4149x) {
        Iterator it = C82588l.m260886i(this.f44177d).iterator();
        while (it.hasNext()) {
            ((InterfaceC8832n) it.next()).onStart();
        }
    }

    @InterfaceC4110l0(AbstractC4126q.a.ON_STOP)
    public void onStop(@NonNull InterfaceC4149x interfaceC4149x) {
        Iterator it = C82588l.m260886i(this.f44177d).iterator();
        while (it.hasNext()) {
            ((InterfaceC8832n) it.next()).onStop();
        }
    }
}
