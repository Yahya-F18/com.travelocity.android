package xs3;

import io.reactivex.rxjava3.exceptions.CompositeException;
import java.util.ArrayList;
import java.util.Objects;
import pt3.C60986j;
import pt3.C60991o;
import ys3.C86095a;

/* compiled from: CompositeDisposable.java */
/* renamed from: xs3.b */
/* loaded from: classes11.dex */
public final class C83961b implements InterfaceC83962c, InterfaceC83963d {

    /* renamed from: d */
    public C60991o<InterfaceC83962c> f346401d;

    /* renamed from: e */
    public volatile boolean f346402e;

    @Override // xs3.InterfaceC83963d
    /* renamed from: a */
    public boolean mo25118a(InterfaceC83962c interfaceC83962c) {
        Objects.requireNonNull(interfaceC83962c, "disposable is null");
        if (!this.f346402e) {
            synchronized (this) {
                try {
                    if (!this.f346402e) {
                        C60991o<InterfaceC83962c> c60991o = this.f346401d;
                        if (c60991o == null) {
                            c60991o = new C60991o<>();
                            this.f346401d = c60991o;
                        }
                        c60991o.m190479a(interfaceC83962c);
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
        Objects.requireNonNull(interfaceC83962c, "disposable is null");
        if (this.f346402e) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.f346402e) {
                    return false;
                }
                C60991o<InterfaceC83962c> c60991o = this.f346401d;
                if (c60991o != null && c60991o.m190482e(interfaceC83962c)) {
                    return true;
                }
                return false;
            } finally {
            }
        }
    }

    /* renamed from: d */
    public boolean m264281d(InterfaceC83962c... interfaceC83962cArr) {
        Objects.requireNonNull(interfaceC83962cArr, "disposables is null");
        if (!this.f346402e) {
            synchronized (this) {
                try {
                    if (!this.f346402e) {
                        C60991o<InterfaceC83962c> c60991o = this.f346401d;
                        if (c60991o == null) {
                            c60991o = new C60991o<>(interfaceC83962cArr.length + 1);
                            this.f346401d = c60991o;
                        }
                        for (InterfaceC83962c interfaceC83962c : interfaceC83962cArr) {
                            Objects.requireNonNull(interfaceC83962c, "A Disposable in the disposables array is null");
                            c60991o.m190479a(interfaceC83962c);
                        }
                        return true;
                    }
                } finally {
                }
            }
        }
        for (InterfaceC83962c interfaceC83962c2 : interfaceC83962cArr) {
            interfaceC83962c2.dispose();
        }
        return false;
    }

    @Override // xs3.InterfaceC83962c
    public void dispose() {
        if (this.f346402e) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f346402e) {
                    return;
                }
                this.f346402e = true;
                C60991o<InterfaceC83962c> c60991o = this.f346401d;
                this.f346401d = null;
                m264283f(c60991o);
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: e */
    public void m264282e() {
        if (this.f346402e) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f346402e) {
                    return;
                }
                C60991o<InterfaceC83962c> c60991o = this.f346401d;
                this.f346401d = null;
                m264283f(c60991o);
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: f */
    public void m264283f(C60991o<InterfaceC83962c> c60991o) {
        if (c60991o == null) {
            return;
        }
        ArrayList arrayList = null;
        for (Object obj : c60991o.m190480b()) {
            if (obj instanceof InterfaceC83962c) {
                try {
                    ((InterfaceC83962c) obj).dispose();
                } catch (Throwable th4) {
                    C86095a.m270326b(th4);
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
            throw C60986j.m190459g((Throwable) arrayList.get(0));
        }
    }

    /* renamed from: g */
    public int m264284g() {
        if (this.f346402e) {
            return 0;
        }
        synchronized (this) {
            try {
                if (this.f346402e) {
                    return 0;
                }
                C60991o<InterfaceC83962c> c60991o = this.f346401d;
                return c60991o != null ? c60991o.m190484g() : 0;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // xs3.InterfaceC83962c
    public boolean isDisposed() {
        return this.f346402e;
    }
}
