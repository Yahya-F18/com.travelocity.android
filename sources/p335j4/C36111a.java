package p335j4;

import android.os.SystemClock;
import android.view.Choreographer;
import androidx.collection.C1739a1;
import java.util.ArrayList;

/* compiled from: AnimationHandler.java */
/* renamed from: j4.a */
/* loaded from: classes.dex */
public class C36111a {

    /* renamed from: g */
    public static final ThreadLocal<C36111a> f138528g = new ThreadLocal<>();

    /* renamed from: d */
    public c f138532d;

    /* renamed from: a */
    public final C1739a1<b, Long> f138529a = new C1739a1<>();

    /* renamed from: b */
    public final ArrayList<b> f138530b = new ArrayList<>();

    /* renamed from: c */
    public final a f138531c = new a();

    /* renamed from: e */
    public long f138533e = 0;

    /* renamed from: f */
    public boolean f138534f = false;

    /* compiled from: AnimationHandler.java */
    /* renamed from: j4.a$a */
    public class a {
        public a() {
        }

        /* renamed from: a */
        public void m108089a() {
            C36111a.this.f138533e = SystemClock.uptimeMillis();
            C36111a c36111a = C36111a.this;
            c36111a.m108085c(c36111a.f138533e);
            if (C36111a.this.f138530b.size() > 0) {
                C36111a.this.m108086e().mo108091a();
            }
        }
    }

    /* compiled from: AnimationHandler.java */
    /* renamed from: j4.a$b */
    public interface b {
        /* renamed from: a */
        boolean mo108090a(long j14);
    }

    /* compiled from: AnimationHandler.java */
    /* renamed from: j4.a$c */
    public static abstract class c {

        /* renamed from: a */
        public final a f138536a;

        public c(a aVar) {
            this.f138536a = aVar;
        }

        /* renamed from: a */
        public abstract void mo108091a();
    }

    /* compiled from: AnimationHandler.java */
    /* renamed from: j4.a$d */
    public static class d extends c {

        /* renamed from: b */
        public final Choreographer f138537b;

        /* renamed from: c */
        public final Choreographer.FrameCallback f138538c;

        /* compiled from: AnimationHandler.java */
        /* renamed from: j4.a$d$a */
        public class a implements Choreographer.FrameCallback {
            public a() {
            }

            @Override // android.view.Choreographer.FrameCallback
            public void doFrame(long j14) {
                d.this.f138536a.m108089a();
            }
        }

        public d(a aVar) {
            super(aVar);
            this.f138537b = Choreographer.getInstance();
            this.f138538c = new a();
        }

        @Override // p335j4.C36111a.c
        /* renamed from: a */
        public void mo108091a() {
            this.f138537b.postFrameCallback(this.f138538c);
        }
    }

    /* renamed from: d */
    public static C36111a m108082d() {
        ThreadLocal<C36111a> threadLocal = f138528g;
        if (threadLocal.get() == null) {
            threadLocal.set(new C36111a());
        }
        return threadLocal.get();
    }

    /* renamed from: a */
    public void m108083a(b bVar, long j14) {
        if (this.f138530b.size() == 0) {
            m108086e().mo108091a();
        }
        if (!this.f138530b.contains(bVar)) {
            this.f138530b.add(bVar);
        }
        if (j14 > 0) {
            this.f138529a.put(bVar, Long.valueOf(SystemClock.uptimeMillis() + j14));
        }
    }

    /* renamed from: b */
    public final void m108084b() {
        if (this.f138534f) {
            for (int size = this.f138530b.size() - 1; size >= 0; size--) {
                if (this.f138530b.get(size) == null) {
                    this.f138530b.remove(size);
                }
            }
            this.f138534f = false;
        }
    }

    /* renamed from: c */
    public void m108085c(long j14) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        for (int i14 = 0; i14 < this.f138530b.size(); i14++) {
            b bVar = this.f138530b.get(i14);
            if (bVar != null && m108087f(bVar, jUptimeMillis)) {
                bVar.mo108090a(j14);
            }
        }
        m108084b();
    }

    /* renamed from: e */
    public c m108086e() {
        if (this.f138532d == null) {
            this.f138532d = new d(this.f138531c);
        }
        return this.f138532d;
    }

    /* renamed from: f */
    public final boolean m108087f(b bVar, long j14) {
        Long l14 = this.f138529a.get(bVar);
        if (l14 == null) {
            return true;
        }
        if (l14.longValue() >= j14) {
            return false;
        }
        this.f138529a.remove(bVar);
        return true;
    }

    /* renamed from: g */
    public void m108088g(b bVar) {
        this.f138529a.remove(bVar);
        int iIndexOf = this.f138530b.indexOf(bVar);
        if (iIndexOf >= 0) {
            this.f138530b.set(iIndexOf, null);
            this.f138534f = true;
        }
    }
}
