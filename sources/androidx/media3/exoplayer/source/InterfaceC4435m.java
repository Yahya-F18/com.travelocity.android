package androidx.media3.exoplayer.source;

import android.os.Handler;
import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.exoplayer.source.InterfaceC4434l;
import androidx.media3.exoplayer.source.InterfaceC4435m;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p632u5.C74793n;
import p632u5.C74794o;

/* compiled from: MediaSourceEventListener.java */
/* renamed from: androidx.media3.exoplayer.source.m */
/* loaded from: classes.dex */
public interface InterfaceC4435m {

    /* compiled from: MediaSourceEventListener.java */
    /* renamed from: androidx.media3.exoplayer.source.m$a */
    public static class a {

        /* renamed from: a */
        public final int f24602a;

        /* renamed from: b */
        public final InterfaceC4434l.b f24603b;

        /* renamed from: c */
        public final CopyOnWriteArrayList<C89266a> f24604c;

        /* compiled from: MediaSourceEventListener.java */
        /* renamed from: androidx.media3.exoplayer.source.m$a$a, reason: collision with other inner class name */
        public static final class C89266a {

            /* renamed from: a */
            public Handler f24605a;

            /* renamed from: b */
            public InterfaceC4435m f24606b;

            public C89266a(Handler handler, InterfaceC4435m interfaceC4435m) {
                this.f24605a = handler;
                this.f24606b = interfaceC4435m;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        /* renamed from: g */
        public void m21162g(Handler handler, InterfaceC4435m interfaceC4435m) {
            C4176a.m19074e(handler);
            C4176a.m19074e(interfaceC4435m);
            this.f24604c.add(new C89266a(handler, interfaceC4435m));
        }

        /* renamed from: h */
        public void m21163h(int i14, C4165a c4165a, int i15, Object obj, long j14) {
            m21164i(new C74794o(1, i14, c4165a, i15, obj, C4197k0.m19307x1(j14), -9223372036854775807L));
        }

        /* renamed from: i */
        public void m21164i(final C74794o c74794o) {
            Iterator<C89266a> it = this.f24604c.iterator();
            while (it.hasNext()) {
                C89266a next = it.next();
                final InterfaceC4435m interfaceC4435m = next.f24606b;
                C4197k0.m19235Z0(next.f24605a, new Runnable() { // from class: u5.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC4435m.a aVar = this.f302396d;
                        interfaceC4435m.mo20181D(aVar.f24602a, aVar.f24603b, c74794o);
                    }
                });
            }
        }

        /* renamed from: j */
        public void m21165j(C74793n c74793n, int i14) {
            m21166k(c74793n, i14, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        /* renamed from: k */
        public void m21166k(C74793n c74793n, int i14, int i15, C4165a c4165a, int i16, Object obj, long j14, long j15) {
            m21167l(c74793n, new C74794o(i14, i15, c4165a, i16, obj, C4197k0.m19307x1(j14), C4197k0.m19307x1(j15)));
        }

        /* renamed from: l */
        public void m21167l(final C74793n c74793n, final C74794o c74794o) {
            Iterator<C89266a> it = this.f24604c.iterator();
            while (it.hasNext()) {
                C89266a next = it.next();
                final InterfaceC4435m interfaceC4435m = next.f24606b;
                C4197k0.m19235Z0(next.f24605a, new Runnable() { // from class: u5.t
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC4435m.a aVar = this.f302413d;
                        interfaceC4435m.mo20180C(aVar.f24602a, aVar.f24603b, c74793n, c74794o);
                    }
                });
            }
        }

        /* renamed from: m */
        public void m21168m(C74793n c74793n, int i14) {
            m21169n(c74793n, i14, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        /* renamed from: n */
        public void m21169n(C74793n c74793n, int i14, int i15, C4165a c4165a, int i16, Object obj, long j14, long j15) {
            m21170o(c74793n, new C74794o(i14, i15, c4165a, i16, obj, C4197k0.m19307x1(j14), C4197k0.m19307x1(j15)));
        }

        /* renamed from: o */
        public void m21170o(final C74793n c74793n, final C74794o c74794o) {
            Iterator<C89266a> it = this.f24604c.iterator();
            while (it.hasNext()) {
                C89266a next = it.next();
                final InterfaceC4435m interfaceC4435m = next.f24606b;
                C4197k0.m19235Z0(next.f24605a, new Runnable() { // from class: u5.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC4435m.a aVar = this.f302403d;
                        interfaceC4435m.mo20184k(aVar.f24602a, aVar.f24603b, c74793n, c74794o);
                    }
                });
            }
        }

        /* renamed from: p */
        public void m21171p(C74793n c74793n, int i14, int i15, C4165a c4165a, int i16, Object obj, long j14, long j15, IOException iOException, boolean z14) {
            m21173r(c74793n, new C74794o(i14, i15, c4165a, i16, obj, C4197k0.m19307x1(j14), C4197k0.m19307x1(j15)), iOException, z14);
        }

        /* renamed from: q */
        public void m21172q(C74793n c74793n, int i14, IOException iOException, boolean z14) {
            m21171p(c74793n, i14, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z14);
        }

        /* renamed from: r */
        public void m21173r(final C74793n c74793n, final C74794o c74794o, final IOException iOException, final boolean z14) {
            Iterator<C89266a> it = this.f24604c.iterator();
            while (it.hasNext()) {
                C89266a next = it.next();
                final InterfaceC4435m interfaceC4435m = next.f24606b;
                C4197k0.m19235Z0(next.f24605a, new Runnable() { // from class: u5.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC4435m.a aVar = this.f302407d;
                        interfaceC4435m.mo20185x(aVar.f24602a, aVar.f24603b, c74793n, c74794o, iOException, z14);
                    }
                });
            }
        }

        /* renamed from: s */
        public void m21174s(C74793n c74793n, int i14) {
            m21175t(c74793n, i14, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        /* renamed from: t */
        public void m21175t(C74793n c74793n, int i14, int i15, C4165a c4165a, int i16, Object obj, long j14, long j15) {
            m21176u(c74793n, new C74794o(i14, i15, c4165a, i16, obj, C4197k0.m19307x1(j14), C4197k0.m19307x1(j15)));
        }

        /* renamed from: u */
        public void m21176u(final C74793n c74793n, final C74794o c74794o) {
            Iterator<C89266a> it = this.f24604c.iterator();
            while (it.hasNext()) {
                C89266a next = it.next();
                final InterfaceC4435m interfaceC4435m = next.f24606b;
                C4197k0.m19235Z0(next.f24605a, new Runnable() { // from class: u5.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC4435m.a aVar = this.f302399d;
                        interfaceC4435m.mo20183j(aVar.f24602a, aVar.f24603b, c74793n, c74794o);
                    }
                });
            }
        }

        /* renamed from: v */
        public void m21177v(InterfaceC4435m interfaceC4435m) {
            Iterator<C89266a> it = this.f24604c.iterator();
            while (it.hasNext()) {
                C89266a next = it.next();
                if (next.f24606b == interfaceC4435m) {
                    this.f24604c.remove(next);
                }
            }
        }

        /* renamed from: w */
        public void m21178w(int i14, long j14, long j15) {
            m21179x(new C74794o(1, i14, null, 3, null, C4197k0.m19307x1(j14), C4197k0.m19307x1(j15)));
        }

        /* renamed from: x */
        public void m21179x(final C74794o c74794o) {
            final InterfaceC4434l.b bVar = (InterfaceC4434l.b) C4176a.m19074e(this.f24603b);
            Iterator<C89266a> it = this.f24604c.iterator();
            while (it.hasNext()) {
                C89266a next = it.next();
                final InterfaceC4435m interfaceC4435m = next.f24606b;
                C4197k0.m19235Z0(next.f24605a, new Runnable() { // from class: u5.u
                    @Override // java.lang.Runnable
                    public final void run() {
                        interfaceC4435m.mo20186z(this.f302417d.f24602a, bVar, c74794o);
                    }
                });
            }
        }

        /* renamed from: y */
        public a m21180y(int i14, InterfaceC4434l.b bVar) {
            return new a(this.f24604c, i14, bVar);
        }

        public a(CopyOnWriteArrayList<C89266a> copyOnWriteArrayList, int i14, InterfaceC4434l.b bVar) {
            this.f24604c = copyOnWriteArrayList;
            this.f24602a = i14;
            this.f24603b = bVar;
        }
    }

    /* renamed from: D */
    default void mo20181D(int i14, InterfaceC4434l.b bVar, C74794o c74794o) {
    }

    /* renamed from: z */
    default void mo20186z(int i14, InterfaceC4434l.b bVar, C74794o c74794o) {
    }

    /* renamed from: C */
    default void mo20180C(int i14, InterfaceC4434l.b bVar, C74793n c74793n, C74794o c74794o) {
    }

    /* renamed from: j */
    default void mo20183j(int i14, InterfaceC4434l.b bVar, C74793n c74793n, C74794o c74794o) {
    }

    /* renamed from: k */
    default void mo20184k(int i14, InterfaceC4434l.b bVar, C74793n c74793n, C74794o c74794o) {
    }

    /* renamed from: x */
    default void mo20185x(int i14, InterfaceC4434l.b bVar, C74793n c74793n, C74794o c74794o, IOException iOException, boolean z14) {
    }
}
