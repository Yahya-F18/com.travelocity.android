package com.bumptech.glide.manager;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import xe0.C82588l;

/* compiled from: ActivityFragmentLifecycle.java */
/* renamed from: com.bumptech.glide.manager.a */
/* loaded from: classes17.dex */
public class C8819a implements InterfaceC8830l {

    /* renamed from: d */
    public final Set<InterfaceC8832n> f44172d = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: e */
    public boolean f44173e;

    /* renamed from: f */
    public boolean f44174f;

    @Override // com.bumptech.glide.manager.InterfaceC8830l
    /* renamed from: a */
    public void mo35378a(@NonNull InterfaceC8832n interfaceC8832n) {
        this.f44172d.remove(interfaceC8832n);
    }

    @Override // com.bumptech.glide.manager.InterfaceC8830l
    /* renamed from: b */
    public void mo35379b(@NonNull InterfaceC8832n interfaceC8832n) {
        this.f44172d.add(interfaceC8832n);
        if (this.f44174f) {
            interfaceC8832n.onDestroy();
        } else if (this.f44173e) {
            interfaceC8832n.onStart();
        } else {
            interfaceC8832n.onStop();
        }
    }

    /* renamed from: c */
    public void m35380c() {
        this.f44174f = true;
        Iterator it = C82588l.m260886i(this.f44172d).iterator();
        while (it.hasNext()) {
            ((InterfaceC8832n) it.next()).onDestroy();
        }
    }

    /* renamed from: d */
    public void m35381d() {
        this.f44173e = true;
        Iterator it = C82588l.m260886i(this.f44172d).iterator();
        while (it.hasNext()) {
            ((InterfaceC8832n) it.next()).onStart();
        }
    }

    /* renamed from: e */
    public void m35382e() {
        this.f44173e = false;
        Iterator it = C82588l.m260886i(this.f44172d).iterator();
        while (it.hasNext()) {
            ((InterfaceC8832n) it.next()).onStop();
        }
    }
}
