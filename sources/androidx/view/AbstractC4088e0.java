package androidx.view;

import androidx.annotation.NonNull;
import androidx.view.AbstractC4126q;
import p393l.C42536c;
import p419m.C45720b;

/* compiled from: LiveData.java */
/* renamed from: androidx.lifecycle.e0 */
/* loaded from: classes.dex */
public abstract class AbstractC4088e0<T> {

    /* renamed from: k */
    public static final Object f22473k = new Object();

    /* renamed from: a */
    public final Object f22474a;

    /* renamed from: b */
    public C45720b<InterfaceC4106k0<? super T>, AbstractC4088e0<T>.d> f22475b;

    /* renamed from: c */
    public int f22476c;

    /* renamed from: d */
    public boolean f22477d;

    /* renamed from: e */
    public volatile Object f22478e;

    /* renamed from: f */
    public volatile Object f22479f;

    /* renamed from: g */
    public int f22480g;

    /* renamed from: h */
    public boolean f22481h;

    /* renamed from: i */
    public boolean f22482i;

    /* renamed from: j */
    public final Runnable f22483j;

    /* compiled from: LiveData.java */
    /* renamed from: androidx.lifecycle.e0$a */
    public class a implements Runnable {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            synchronized (AbstractC4088e0.this.f22474a) {
                obj = AbstractC4088e0.this.f22479f;
                AbstractC4088e0.this.f22479f = AbstractC4088e0.f22473k;
            }
            AbstractC4088e0.this.mo18675p(obj);
        }
    }

    /* compiled from: LiveData.java */
    /* renamed from: androidx.lifecycle.e0$b */
    public class b extends AbstractC4088e0<T>.d {
        public b(InterfaceC4106k0<? super T> interfaceC4106k0) {
            super(interfaceC4106k0);
        }

        @Override // androidx.view.AbstractC4088e0.d
        /* renamed from: d */
        public boolean mo18676d() {
            return true;
        }
    }

    /* compiled from: LiveData.java */
    /* renamed from: androidx.lifecycle.e0$c */
    public class c extends AbstractC4088e0<T>.d implements InterfaceC4139u {

        /* renamed from: h */
        @NonNull
        public final InterfaceC4149x f22486h;

        public c(@NonNull InterfaceC4149x interfaceC4149x, InterfaceC4106k0<? super T> interfaceC4106k0) {
            super(interfaceC4106k0);
            this.f22486h = interfaceC4149x;
        }

        @Override // androidx.view.AbstractC4088e0.d
        /* renamed from: b */
        public void mo18677b() {
            this.f22486h.getLifecycle().mo18746d(this);
        }

        @Override // androidx.view.AbstractC4088e0.d
        /* renamed from: c */
        public boolean mo18678c(InterfaceC4149x interfaceC4149x) {
            return this.f22486h == interfaceC4149x;
        }

        @Override // androidx.view.AbstractC4088e0.d
        /* renamed from: d */
        public boolean mo18676d() {
            return this.f22486h.getLifecycle().mo18744b().m18755b(AbstractC4126q.b.STARTED);
        }

        @Override // androidx.view.InterfaceC4139u
        public void onStateChanged(@NonNull InterfaceC4149x interfaceC4149x, @NonNull AbstractC4126q.a aVar) {
            AbstractC4126q.b bVarMo18744b = this.f22486h.getLifecycle().mo18744b();
            if (bVarMo18744b == AbstractC4126q.b.DESTROYED) {
                AbstractC4088e0.this.mo18674o(this.f22488d);
                return;
            }
            AbstractC4126q.b bVar = null;
            while (bVar != bVarMo18744b) {
                m18679a(mo18676d());
                bVar = bVarMo18744b;
                bVarMo18744b = this.f22486h.getLifecycle().mo18744b();
            }
        }
    }

    public AbstractC4088e0(T t14) {
        this.f22474a = new Object();
        this.f22475b = new C45720b<>();
        this.f22476c = 0;
        this.f22479f = f22473k;
        this.f22483j = new a();
        this.f22478e = t14;
        this.f22480g = 0;
    }

    /* renamed from: b */
    public static void m18661b(String str) {
        if (C42536c.m133906h().mo133908c()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }

    /* renamed from: c */
    public void m18662c(int i14) {
        int i15 = this.f22476c;
        this.f22476c = i14 + i15;
        if (this.f22477d) {
            return;
        }
        this.f22477d = true;
        while (true) {
            try {
                int i16 = this.f22476c;
                if (i15 == i16) {
                    this.f22477d = false;
                    return;
                }
                boolean z14 = i15 == 0 && i16 > 0;
                boolean z15 = i15 > 0 && i16 == 0;
                if (z14) {
                    mo18671l();
                } else if (z15) {
                    mo18672m();
                }
                i15 = i16;
            } catch (Throwable th4) {
                this.f22477d = false;
                throw th4;
            }
        }
    }

    /* renamed from: d */
    public final void m18663d(AbstractC4088e0<T>.d dVar) {
        if (dVar.f22489e) {
            if (!dVar.mo18676d()) {
                dVar.m18679a(false);
                return;
            }
            int i14 = dVar.f22490f;
            int i15 = this.f22480g;
            if (i14 >= i15) {
                return;
            }
            dVar.f22490f = i15;
            dVar.f22488d.onChanged((Object) this.f22478e);
        }
    }

    /* renamed from: e */
    public void m18664e(AbstractC4088e0<T>.d dVar) {
        if (this.f22481h) {
            this.f22482i = true;
            return;
        }
        this.f22481h = true;
        do {
            this.f22482i = false;
            if (dVar != null) {
                m18663d(dVar);
                dVar = null;
            } else {
                C45720b<InterfaceC4106k0<? super T>, AbstractC4088e0<T>.d>.d dVarM144020j = this.f22475b.m144020j();
                while (dVarM144020j.hasNext()) {
                    m18663d((d) dVarM144020j.next().getValue());
                    if (this.f22482i) {
                        break;
                    }
                }
            }
        } while (this.f22482i);
        this.f22481h = false;
    }

    /* renamed from: f */
    public T m18665f() {
        T t14 = (T) this.f22478e;
        if (t14 != f22473k) {
            return t14;
        }
        return null;
    }

    /* renamed from: g */
    public int m18666g() {
        return this.f22480g;
    }

    /* renamed from: h */
    public boolean m18667h() {
        return this.f22476c > 0;
    }

    /* renamed from: i */
    public boolean m18668i() {
        return this.f22478e != f22473k;
    }

    /* renamed from: j */
    public void m18669j(@NonNull InterfaceC4149x interfaceC4149x, @NonNull InterfaceC4106k0<? super T> interfaceC4106k0) {
        m18661b("observe");
        if (interfaceC4149x.getLifecycle().mo18744b() == AbstractC4126q.b.DESTROYED) {
            return;
        }
        c cVar = new c(interfaceC4149x, interfaceC4106k0);
        AbstractC4088e0<T>.d dVarMo144016m = this.f22475b.mo144016m(interfaceC4106k0, cVar);
        if (dVarMo144016m != null && !dVarMo144016m.mo18678c(interfaceC4149x)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (dVarMo144016m != null) {
            return;
        }
        interfaceC4149x.getLifecycle().mo18743a(cVar);
    }

    /* renamed from: k */
    public void m18670k(@NonNull InterfaceC4106k0<? super T> interfaceC4106k0) {
        m18661b("observeForever");
        b bVar = new b(interfaceC4106k0);
        AbstractC4088e0<T>.d dVarMo144016m = this.f22475b.mo144016m(interfaceC4106k0, bVar);
        if (dVarMo144016m instanceof c) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (dVarMo144016m != null) {
            return;
        }
        bVar.m18679a(true);
    }

    /* renamed from: n */
    public void mo18673n(T t14) {
        boolean z14;
        synchronized (this.f22474a) {
            z14 = this.f22479f == f22473k;
            this.f22479f = t14;
        }
        if (z14) {
            C42536c.m133906h().mo133909d(this.f22483j);
        }
    }

    /* renamed from: o */
    public void mo18674o(@NonNull InterfaceC4106k0<? super T> interfaceC4106k0) {
        m18661b("removeObserver");
        AbstractC4088e0<T>.d dVarMo144017n = this.f22475b.mo144017n(interfaceC4106k0);
        if (dVarMo144017n == null) {
            return;
        }
        dVarMo144017n.mo18677b();
        dVarMo144017n.m18679a(false);
    }

    /* renamed from: p */
    public void mo18675p(T t14) {
        m18661b("setValue");
        this.f22480g++;
        this.f22478e = t14;
        m18664e(null);
    }

    public AbstractC4088e0() {
        this.f22474a = new Object();
        this.f22475b = new C45720b<>();
        this.f22476c = 0;
        Object obj = f22473k;
        this.f22479f = obj;
        this.f22483j = new a();
        this.f22478e = obj;
        this.f22480g = -1;
    }

    /* compiled from: LiveData.java */
    /* renamed from: androidx.lifecycle.e0$d */
    public abstract class d {

        /* renamed from: d */
        public final InterfaceC4106k0<? super T> f22488d;

        /* renamed from: e */
        public boolean f22489e;

        /* renamed from: f */
        public int f22490f = -1;

        public d(InterfaceC4106k0<? super T> interfaceC4106k0) {
            this.f22488d = interfaceC4106k0;
        }

        /* renamed from: a */
        public void m18679a(boolean z14) {
            if (z14 == this.f22489e) {
                return;
            }
            this.f22489e = z14;
            AbstractC4088e0.this.m18662c(z14 ? 1 : -1);
            if (this.f22489e) {
                AbstractC4088e0.this.m18664e(this);
            }
        }

        /* renamed from: c */
        public boolean mo18678c(InterfaceC4149x interfaceC4149x) {
            return false;
        }

        /* renamed from: d */
        public abstract boolean mo18676d();

        /* renamed from: b */
        public void mo18677b() {
        }
    }

    /* renamed from: l */
    public void mo18671l() {
    }

    /* renamed from: m */
    public void mo18672m() {
    }
}
