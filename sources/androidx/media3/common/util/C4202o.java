package androidx.media3.common.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import p200e5.C24021r;

/* compiled from: ListenerSet.java */
/* renamed from: androidx.media3.common.util.o */
/* loaded from: classes.dex */
public final class C4202o<T> {

    /* renamed from: a */
    public final InterfaceC4182d f23041a;

    /* renamed from: b */
    public final InterfaceC4198l f23042b;

    /* renamed from: c */
    public final b<T> f23043c;

    /* renamed from: d */
    public final CopyOnWriteArraySet<c<T>> f23044d;

    /* renamed from: e */
    public final ArrayDeque<Runnable> f23045e;

    /* renamed from: f */
    public final ArrayDeque<Runnable> f23046f;

    /* renamed from: g */
    public final Object f23047g;

    /* renamed from: h */
    public boolean f23048h;

    /* renamed from: i */
    public boolean f23049i;

    /* compiled from: ListenerSet.java */
    /* renamed from: androidx.media3.common.util.o$a */
    public interface a<T> {
        void invoke(T t14);
    }

    /* compiled from: ListenerSet.java */
    /* renamed from: androidx.media3.common.util.o$b */
    public interface b<T> {
        /* renamed from: a */
        void mo19331a(T t14, C24021r c24021r);
    }

    /* compiled from: ListenerSet.java */
    /* renamed from: androidx.media3.common.util.o$c */
    public static final class c<T> {

        /* renamed from: a */
        public final T f23050a;

        /* renamed from: b */
        public C24021r.b f23051b = new C24021r.b();

        /* renamed from: c */
        public boolean f23052c;

        /* renamed from: d */
        public boolean f23053d;

        public c(T t14) {
            this.f23050a = t14;
        }

        /* renamed from: a */
        public void m19332a(int i14, a<T> aVar) {
            if (this.f23053d) {
                return;
            }
            if (i14 != -1) {
                this.f23051b.m70680a(i14);
            }
            this.f23052c = true;
            aVar.invoke(this.f23050a);
        }

        /* renamed from: b */
        public void m19333b(b<T> bVar) {
            if (this.f23053d || !this.f23052c) {
                return;
            }
            C24021r c24021rM70684e = this.f23051b.m70684e();
            this.f23051b = new C24021r.b();
            this.f23052c = false;
            bVar.mo19331a(this.f23050a, c24021rM70684e);
        }

        /* renamed from: c */
        public void m19334c(b<T> bVar) {
            this.f23053d = true;
            if (this.f23052c) {
                this.f23052c = false;
                bVar.mo19331a(this.f23050a, this.f23051b.m70684e());
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || c.class != obj.getClass()) {
                return false;
            }
            return this.f23050a.equals(((c) obj).f23050a);
        }

        public int hashCode() {
            return this.f23050a.hashCode();
        }
    }

    public C4202o(Looper looper, InterfaceC4182d interfaceC4182d, b<T> bVar) {
        this(new CopyOnWriteArraySet(), looper, interfaceC4182d, bVar, true);
    }

    /* renamed from: a */
    public static /* synthetic */ void m19319a(CopyOnWriteArraySet copyOnWriteArraySet, int i14, a aVar) {
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((c) it.next()).m19332a(i14, aVar);
        }
    }

    /* renamed from: c */
    public void m19321c(T t14) {
        C4176a.m19074e(t14);
        synchronized (this.f23047g) {
            try {
                if (this.f23048h) {
                    return;
                }
                this.f23044d.add(new c<>(t14));
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: d */
    public C4202o<T> m19322d(Looper looper, InterfaceC4182d interfaceC4182d, b<T> bVar) {
        return new C4202o<>(this.f23044d, looper, interfaceC4182d, bVar, this.f23049i);
    }

    /* renamed from: e */
    public C4202o<T> m19323e(Looper looper, b<T> bVar) {
        return m19322d(looper, this.f23041a, bVar);
    }

    /* renamed from: f */
    public void m19324f() {
        m19330l();
        if (this.f23046f.isEmpty()) {
            return;
        }
        if (!this.f23042b.mo19096b(0)) {
            InterfaceC4198l interfaceC4198l = this.f23042b;
            interfaceC4198l.mo19100f(interfaceC4198l.mo19095a(0));
        }
        boolean zIsEmpty = this.f23045e.isEmpty();
        this.f23045e.addAll(this.f23046f);
        this.f23046f.clear();
        if (zIsEmpty) {
            while (!this.f23045e.isEmpty()) {
                this.f23045e.peekFirst().run();
                this.f23045e.removeFirst();
            }
        }
    }

    /* renamed from: g */
    public final boolean m19325g(Message message) {
        Iterator<c<T>> it = this.f23044d.iterator();
        while (it.hasNext()) {
            it.next().m19333b(this.f23043c);
            if (this.f23042b.mo19096b(0)) {
                return true;
            }
        }
        return true;
    }

    /* renamed from: h */
    public void m19326h(final int i14, final a<T> aVar) {
        m19330l();
        final CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(this.f23044d);
        this.f23046f.add(new Runnable() { // from class: androidx.media3.common.util.n
            @Override // java.lang.Runnable
            public final void run() {
                C4202o.m19319a(copyOnWriteArraySet, i14, aVar);
            }
        });
    }

    /* renamed from: i */
    public void m19327i() {
        m19330l();
        synchronized (this.f23047g) {
            this.f23048h = true;
        }
        Iterator<c<T>> it = this.f23044d.iterator();
        while (it.hasNext()) {
            it.next().m19334c(this.f23043c);
        }
        this.f23044d.clear();
    }

    /* renamed from: j */
    public void m19328j(T t14) {
        m19330l();
        Iterator<c<T>> it = this.f23044d.iterator();
        while (it.hasNext()) {
            c<T> next = it.next();
            if (next.f23050a.equals(t14)) {
                next.m19334c(this.f23043c);
                this.f23044d.remove(next);
            }
        }
    }

    /* renamed from: k */
    public void m19329k(int i14, a<T> aVar) {
        m19326h(i14, aVar);
        m19324f();
    }

    /* renamed from: l */
    public final void m19330l() {
        if (this.f23049i) {
            C4176a.m19076g(Thread.currentThread() == this.f23042b.mo19102h().getThread());
        }
    }

    public C4202o(CopyOnWriteArraySet<c<T>> copyOnWriteArraySet, Looper looper, InterfaceC4182d interfaceC4182d, b<T> bVar, boolean z14) {
        this.f23041a = interfaceC4182d;
        this.f23044d = copyOnWriteArraySet;
        this.f23043c = bVar;
        this.f23047g = new Object();
        this.f23045e = new ArrayDeque<>();
        this.f23046f = new ArrayDeque<>();
        this.f23042b = interfaceC4182d.mo19089b(looper, new Handler.Callback() { // from class: androidx.media3.common.util.m
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f23037d.m19325g(message);
            }
        });
        this.f23049i = z14;
    }
}
