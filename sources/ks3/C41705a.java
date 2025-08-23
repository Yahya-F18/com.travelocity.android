package ks3;

import io.reactivex.exceptions.CompositeException;
import java.util.ArrayList;
import ls3.C45148a;
import ns3.InterfaceC56001a;
import os3.C58328b;
import ss3.C69659a;
import ss3.C69660b;

/* compiled from: CompositeDisposable.java */
/* renamed from: ks3.a */
/* loaded from: classes11.dex */
public final class C41705a implements InterfaceC41706b, InterfaceC56001a {

    /* renamed from: d */
    public C69660b<InterfaceC41706b> f165740d;

    /* renamed from: e */
    public volatile boolean f165741e;

    @Override // ns3.InterfaceC56001a
    /* renamed from: a */
    public boolean mo131448a(InterfaceC41706b interfaceC41706b) {
        if (!mo131449b(interfaceC41706b)) {
            return false;
        }
        interfaceC41706b.dispose();
        return true;
    }

    @Override // ns3.InterfaceC56001a
    /* renamed from: b */
    public boolean mo131449b(InterfaceC41706b interfaceC41706b) {
        C58328b.m182548c(interfaceC41706b, "disposables is null");
        if (this.f165741e) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.f165741e) {
                    return false;
                }
                C69660b<InterfaceC41706b> c69660b = this.f165740d;
                if (c69660b != null && c69660b.m217530e(interfaceC41706b)) {
                    return true;
                }
                return false;
            } finally {
            }
        }
    }

    @Override // ns3.InterfaceC56001a
    /* renamed from: c */
    public boolean mo131450c(InterfaceC41706b interfaceC41706b) {
        C58328b.m182548c(interfaceC41706b, "disposable is null");
        if (!this.f165741e) {
            synchronized (this) {
                try {
                    if (!this.f165741e) {
                        C69660b<InterfaceC41706b> c69660b = this.f165740d;
                        if (c69660b == null) {
                            c69660b = new C69660b<>();
                            this.f165740d = c69660b;
                        }
                        c69660b.m217527a(interfaceC41706b);
                        return true;
                    }
                } finally {
                }
            }
        }
        interfaceC41706b.dispose();
        return false;
    }

    /* renamed from: d */
    public void m131451d(C69660b<InterfaceC41706b> c69660b) {
        if (c69660b == null) {
            return;
        }
        ArrayList arrayList = null;
        for (Object obj : c69660b.m217528b()) {
            if (obj instanceof InterfaceC41706b) {
                try {
                    ((InterfaceC41706b) obj).dispose();
                } catch (Throwable th4) {
                    C45148a.m142528a(th4);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(th4);
                }
            }
        }
        if (arrayList != null) {
            if (arrayList.size() != 1) {
                throw new CompositeException(arrayList);
            }
            throw C69659a.m217525a((Throwable) arrayList.get(0));
        }
    }

    @Override // ks3.InterfaceC41706b
    public void dispose() {
        if (this.f165741e) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f165741e) {
                    return;
                }
                this.f165741e = true;
                C69660b<InterfaceC41706b> c69660b = this.f165740d;
                this.f165740d = null;
                m131451d(c69660b);
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // ks3.InterfaceC41706b
    public boolean isDisposed() {
        return this.f165741e;
    }
}
