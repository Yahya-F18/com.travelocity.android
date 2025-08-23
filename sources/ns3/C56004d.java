package ns3;

import io.reactivex.exceptions.CompositeException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import ks3.InterfaceC41706b;
import ls3.C45148a;
import os3.C58328b;
import ss3.C69659a;

/* compiled from: ListCompositeDisposable.java */
/* renamed from: ns3.d */
/* loaded from: classes11.dex */
public final class C56004d implements InterfaceC41706b, InterfaceC56001a {

    /* renamed from: d */
    public List<InterfaceC41706b> f222329d;

    /* renamed from: e */
    public volatile boolean f222330e;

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
        C58328b.m182548c(interfaceC41706b, "Disposable item is null");
        if (this.f222330e) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.f222330e) {
                    return false;
                }
                List<InterfaceC41706b> list = this.f222329d;
                if (list != null && list.remove(interfaceC41706b)) {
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
        C58328b.m182548c(interfaceC41706b, "d is null");
        if (!this.f222330e) {
            synchronized (this) {
                try {
                    if (!this.f222330e) {
                        List linkedList = this.f222329d;
                        if (linkedList == null) {
                            linkedList = new LinkedList();
                            this.f222329d = linkedList;
                        }
                        linkedList.add(interfaceC41706b);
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
    public void m174794d(List<InterfaceC41706b> list) {
        if (list == null) {
            return;
        }
        Iterator<InterfaceC41706b> it = list.iterator();
        ArrayList arrayList = null;
        while (it.hasNext()) {
            try {
                it.next().dispose();
            } catch (Throwable th4) {
                C45148a.m142528a(th4);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(th4);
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
        if (this.f222330e) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f222330e) {
                    return;
                }
                this.f222330e = true;
                List<InterfaceC41706b> list = this.f222329d;
                this.f222329d = null;
                m174794d(list);
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // ks3.InterfaceC41706b
    public boolean isDisposed() {
        return this.f222330e;
    }
}
