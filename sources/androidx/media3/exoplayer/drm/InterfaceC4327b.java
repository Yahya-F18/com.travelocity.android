package androidx.media3.exoplayer.drm;

import android.os.Handler;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.exoplayer.drm.InterfaceC4327b;
import androidx.media3.exoplayer.source.InterfaceC4434l;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: DrmSessionEventListener.java */
/* renamed from: androidx.media3.exoplayer.drm.b */
/* loaded from: classes.dex */
public interface InterfaceC4327b {

    /* compiled from: DrmSessionEventListener.java */
    /* renamed from: androidx.media3.exoplayer.drm.b$a */
    public static class a {

        /* renamed from: a */
        public final int f23703a;

        /* renamed from: b */
        public final InterfaceC4434l.b f23704b;

        /* renamed from: c */
        public final CopyOnWriteArrayList<C89265a> f23705c;

        /* compiled from: DrmSessionEventListener.java */
        /* renamed from: androidx.media3.exoplayer.drm.b$a$a, reason: collision with other inner class name */
        public static final class C89265a {

            /* renamed from: a */
            public Handler f23706a;

            /* renamed from: b */
            public InterfaceC4327b f23707b;

            public C89265a(Handler handler, InterfaceC4327b interfaceC4327b) {
                this.f23706a = handler;
                this.f23707b = interfaceC4327b;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        /* renamed from: c */
        public static /* synthetic */ void m20074c(a aVar, InterfaceC4327b interfaceC4327b, int i14) {
            interfaceC4327b.m20067F(aVar.f23703a, aVar.f23704b);
            interfaceC4327b.mo20066E(aVar.f23703a, aVar.f23704b, i14);
        }

        /* renamed from: g */
        public void m20078g(Handler handler, InterfaceC4327b interfaceC4327b) {
            C4176a.m19074e(handler);
            C4176a.m19074e(interfaceC4327b);
            this.f23705c.add(new C89265a(handler, interfaceC4327b));
        }

        /* renamed from: h */
        public void m20079h() {
            Iterator<C89265a> it = this.f23705c.iterator();
            while (it.hasNext()) {
                C89265a next = it.next();
                final InterfaceC4327b interfaceC4327b = next.f23707b;
                C4197k0.m19235Z0(next.f23706a, new Runnable() { // from class: n5.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC4327b.a aVar = this.f215163d;
                        interfaceC4327b.mo20071y(aVar.f23703a, aVar.f23704b);
                    }
                });
            }
        }

        /* renamed from: i */
        public void m20080i() {
            Iterator<C89265a> it = this.f23705c.iterator();
            while (it.hasNext()) {
                C89265a next = it.next();
                final InterfaceC4327b interfaceC4327b = next.f23707b;
                C4197k0.m19235Z0(next.f23706a, new Runnable() { // from class: n5.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC4327b.a aVar = this.f215159d;
                        interfaceC4327b.mo20068G(aVar.f23703a, aVar.f23704b);
                    }
                });
            }
        }

        /* renamed from: j */
        public void m20081j() {
            Iterator<C89265a> it = this.f23705c.iterator();
            while (it.hasNext()) {
                C89265a next = it.next();
                final InterfaceC4327b interfaceC4327b = next.f23707b;
                C4197k0.m19235Z0(next.f23706a, new Runnable() { // from class: n5.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC4327b.a aVar = this.f215161d;
                        interfaceC4327b.mo20070I(aVar.f23703a, aVar.f23704b);
                    }
                });
            }
        }

        /* renamed from: k */
        public void m20082k(final int i14) {
            Iterator<C89265a> it = this.f23705c.iterator();
            while (it.hasNext()) {
                C89265a next = it.next();
                final InterfaceC4327b interfaceC4327b = next.f23707b;
                C4197k0.m19235Z0(next.f23706a, new Runnable() { // from class: n5.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC4327b.a.m20074c(this.f215154d, interfaceC4327b, i14);
                    }
                });
            }
        }

        /* renamed from: l */
        public void m20083l(final Exception exc) {
            Iterator<C89265a> it = this.f23705c.iterator();
            while (it.hasNext()) {
                C89265a next = it.next();
                final InterfaceC4327b interfaceC4327b = next.f23707b;
                C4197k0.m19235Z0(next.f23706a, new Runnable() { // from class: n5.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC4327b.a aVar = this.f215151d;
                        interfaceC4327b.mo20069H(aVar.f23703a, aVar.f23704b, exc);
                    }
                });
            }
        }

        /* renamed from: m */
        public void m20084m() {
            Iterator<C89265a> it = this.f23705c.iterator();
            while (it.hasNext()) {
                C89265a next = it.next();
                final InterfaceC4327b interfaceC4327b = next.f23707b;
                C4197k0.m19235Z0(next.f23706a, new Runnable() { // from class: n5.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC4327b.a aVar = this.f215157d;
                        interfaceC4327b.mo20065A(aVar.f23703a, aVar.f23704b);
                    }
                });
            }
        }

        /* renamed from: n */
        public void m20085n(InterfaceC4327b interfaceC4327b) {
            Iterator<C89265a> it = this.f23705c.iterator();
            while (it.hasNext()) {
                C89265a next = it.next();
                if (next.f23707b == interfaceC4327b) {
                    this.f23705c.remove(next);
                }
            }
        }

        /* renamed from: o */
        public a m20086o(int i14, InterfaceC4434l.b bVar) {
            return new a(this.f23705c, i14, bVar);
        }

        public a(CopyOnWriteArrayList<C89265a> copyOnWriteArrayList, int i14, InterfaceC4434l.b bVar) {
            this.f23705c = copyOnWriteArrayList;
            this.f23703a = i14;
            this.f23704b = bVar;
        }
    }

    /* renamed from: A */
    default void mo20065A(int i14, InterfaceC4434l.b bVar) {
    }

    @Deprecated
    /* renamed from: F */
    default void m20067F(int i14, InterfaceC4434l.b bVar) {
    }

    /* renamed from: G */
    default void mo20068G(int i14, InterfaceC4434l.b bVar) {
    }

    /* renamed from: I */
    default void mo20070I(int i14, InterfaceC4434l.b bVar) {
    }

    /* renamed from: y */
    default void mo20071y(int i14, InterfaceC4434l.b bVar) {
    }

    /* renamed from: E */
    default void mo20066E(int i14, InterfaceC4434l.b bVar, int i15) {
    }

    /* renamed from: H */
    default void mo20069H(int i14, InterfaceC4434l.b bVar, Exception exc) {
    }
}
