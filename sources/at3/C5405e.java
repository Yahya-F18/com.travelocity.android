package at3;

import io.reactivex.rxjava3.exceptions.CompositeException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import pt3.C60986j;
import xs3.InterfaceC83962c;
import xs3.InterfaceC83963d;
import ys3.C86095a;

/* compiled from: ListCompositeDisposable.java */
/* renamed from: at3.e */
/* loaded from: classes11.dex */
public final class C5405e implements InterfaceC83962c, InterfaceC83963d {

    /* renamed from: d */
    public List<InterfaceC83962c> f29179d;

    /* renamed from: e */
    public volatile boolean f29180e;

    @Override // xs3.InterfaceC83963d
    /* renamed from: a */
    public boolean mo25118a(InterfaceC83962c interfaceC83962c) {
        Objects.requireNonNull(interfaceC83962c, "d is null");
        if (!this.f29180e) {
            synchronized (this) {
                try {
                    if (!this.f29180e) {
                        List linkedList = this.f29179d;
                        if (linkedList == null) {
                            linkedList = new LinkedList();
                            this.f29179d = linkedList;
                        }
                        linkedList.add(interfaceC83962c);
                        return true;
                    }
                } finally {
                }
            }
        }
        interfaceC83962c.dispose();
        return false;
    }

    @Override // xs3.InterfaceC83963d
    /* renamed from: b */
    public boolean mo25119b(InterfaceC83962c interfaceC83962c) {
        if (!mo25120c(interfaceC83962c)) {
            return false;
        }
        interfaceC83962c.dispose();
        return true;
    }

    @Override // xs3.InterfaceC83963d
    /* renamed from: c */
    public boolean mo25120c(InterfaceC83962c interfaceC83962c) {
        Objects.requireNonNull(interfaceC83962c, "Disposable item is null");
        if (this.f29180e) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.f29180e) {
                    return false;
                }
                List<InterfaceC83962c> list = this.f29179d;
                if (list != null && list.remove(interfaceC83962c)) {
                    return true;
                }
                return false;
            } finally {
            }
        }
    }

    /* renamed from: d */
    public void m25121d(List<InterfaceC83962c> list) {
        if (list == null) {
            return;
        }
        Iterator<InterfaceC83962c> it = list.iterator();
        ArrayList arrayList = null;
        while (it.hasNext()) {
            try {
                it.next().dispose();
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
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
            throw C60986j.m190459g((Throwable) arrayList.get(0));
        }
    }

    @Override // xs3.InterfaceC83962c
    public void dispose() {
        if (this.f29180e) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f29180e) {
                    return;
                }
                this.f29180e = true;
                List<InterfaceC83962c> list = this.f29179d;
                this.f29179d = null;
                m25121d(list);
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // xs3.InterfaceC83962c
    public boolean isDisposed() {
        return this.f29180e;
    }
}
