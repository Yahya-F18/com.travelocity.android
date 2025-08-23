package zi0;

import bf0.InterfaceC6448a;
import java.io.Closeable;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.C76896e1;
import kotlin.jvm.functions.Function0;
import si0.C68760a;
import wi0.C79490a;

/* compiled from: PendingTrace.java */
/* renamed from: zi0.u */
/* loaded from: classes17.dex */
public class C87451u extends LinkedList<C87432b> {

    /* renamed from: o */
    public static final AtomicReference<b> f362095o = new AtomicReference<>();

    /* renamed from: d */
    public final C87436f f362096d;

    /* renamed from: e */
    public final BigInteger f362097e;

    /* renamed from: n */
    public final InterfaceC6448a f362106n;

    /* renamed from: h */
    public final ReferenceQueue f362100h = new ReferenceQueue();

    /* renamed from: i */
    public final Set<WeakReference<?>> f362101i = Collections.newSetFromMap(new ConcurrentHashMap());

    /* renamed from: j */
    public final AtomicInteger f362102j = new AtomicInteger(0);

    /* renamed from: k */
    public final AtomicInteger f362103k = new AtomicInteger(0);

    /* renamed from: l */
    public final AtomicReference<WeakReference<C87432b>> f362104l = new AtomicReference<>();

    /* renamed from: m */
    public final AtomicBoolean f362105m = new AtomicBoolean(false);

    /* renamed from: f */
    public final long f362098f = C79490a.m250651c();

    /* renamed from: g */
    public final long f362099g = C79490a.m250650b();

    /* compiled from: PendingTrace.java */
    /* renamed from: zi0.u$a */
    public static class a {

        /* renamed from: a */
        public final C87451u f362107a;

        public a(C87451u c87451u) {
            this.f362107a = c87451u;
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && ((a) obj).f362107a == this.f362107a;
        }

        public int hashCode() {
            return System.identityHashCode(this.f362107a);
        }
    }

    /* compiled from: PendingTrace.java */
    /* renamed from: zi0.u$b */
    public static class b implements Runnable, Closeable {

        /* renamed from: d */
        public final Map<a, C87451u> f362108d = new ConcurrentHashMap();

        public b() {
            C68760a.f275574e.m214920a(c.f362109a, this, 0L, 1L, TimeUnit.SECONDS, "Pending trace cleaner");
        }

        /* renamed from: a */
        public void m274746a(C87451u c87451u) {
            this.f362108d.put(new a(c87451u), c87451u);
        }

        /* renamed from: b */
        public void m274747b(C87451u c87451u) {
            this.f362108d.remove(new a(c87451u));
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            run();
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator<C87451u> it = this.f362108d.values().iterator();
            while (it.hasNext()) {
                it.next().m274735B();
            }
        }
    }

    /* compiled from: PendingTrace.java */
    /* renamed from: zi0.u$c */
    public static class c implements C68760a.c<b> {

        /* renamed from: a */
        public static final c f362109a = new c();

        @Override // si0.C68760a.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo214922a(b bVar) {
            bVar.run();
        }
    }

    public C87451u(C87436f c87436f, BigInteger bigInteger, InterfaceC6448a interfaceC6448a) {
        this.f362096d = c87436f;
        this.f362097e = bigInteger;
        this.f362106n = interfaceC6448a;
        m274745y();
    }

    /* renamed from: H */
    public static void m274722H() {
        b andSet = f362095o.getAndSet(new b());
        if (andSet != null) {
            andSet.close();
        }
    }

    public static void close() {
        b andSet = f362095o.getAndSet(null);
        if (andSet != null) {
            andSet.close();
        }
    }

    /* renamed from: i */
    public static /* synthetic */ String m274723i(C87451u c87451u, C87432b c87432b, BigInteger bigInteger) {
        c87451u.getClass();
        return "Span " + c87432b.m274659q() + " not registered because of traceId mismatch; spanId:" + c87432b.m274664v() + " span.traceid:" + bigInteger + " traceid:" + c87451u.f362097e;
    }

    /* renamed from: j */
    public static /* synthetic */ String m274724j(C87451u c87451u, C87432b c87432b) {
        c87451u.getClass();
        return "Span " + c87432b.m274659q() + " not expired because it's not registered; spanId:" + c87432b.m274664v() + " traceid:" + c87451u.f362097e;
    }

    /* renamed from: l */
    public static /* synthetic */ String m274725l(C87451u c87451u, C87432b c87432b) {
        c87451u.getClass();
        return "Span " + c87432b.m274659q() + " not registered because of null traceId or context; spanId:" + c87432b.m274664v() + " traceid:" + c87451u.f362097e;
    }

    /* renamed from: m */
    public static /* synthetic */ String m274726m(C87451u c87451u, C87432b c87432b) {
        c87451u.getClass();
        return "Span " + c87432b.m274659q() + " not added because of null traceId or context; spanId:" + c87432b.m274664v() + " traceid:" + c87451u.f362097e;
    }

    /* renamed from: n */
    public static /* synthetic */ String m274727n(C87451u c87451u, C87432b c87432b) {
        c87451u.getClass();
        return "Span " + c87432b.m274659q() + " not registered because it is already registered; spanId:" + c87432b.m274664v() + " traceid:" + c87451u.f362097e;
    }

    /* renamed from: o */
    public static /* synthetic */ String m274728o(C87451u c87451u) {
        c87451u.getClass();
        return "Trace " + c87451u.f362097e + " write ignored: isWritten already true";
    }

    /* renamed from: p */
    public static /* synthetic */ String m274729p(C87451u c87451u, C87432b c87432b, BigInteger bigInteger) {
        c87451u.getClass();
        return "Span " + c87432b.m274659q() + " not expired because of traceId mismatch; spanId:" + c87432b.m274664v() + " span.traceid:" + bigInteger + " traceid:" + c87451u.f362097e;
    }

    /* renamed from: q */
    public static /* synthetic */ String m274730q(C87451u c87451u, C87432b c87432b) {
        c87451u.getClass();
        return "Span " + c87432b.m274659q() + " not added because trace already written; spanId:" + c87432b.m274664v() + " traceid:" + c87451u.f362097e;
    }

    /* renamed from: t */
    public static /* synthetic */ String m274731t(C87451u c87451u, C87432b c87432b) {
        c87451u.getClass();
        return "Span " + c87432b.m274659q() + " not expired because of null traceId or context; spanId:" + c87432b.m274664v() + " traceid:" + c87451u.f362097e;
    }

    /* renamed from: u */
    public static /* synthetic */ String m274732u(C87451u c87451u, C87432b c87432b) {
        c87451u.getClass();
        return "Span " + c87432b.m274659q() + " not added because of traceId mismatch; spanId:" + c87432b.m274664v() + " traceid:" + c87451u.f362097e;
    }

    /* renamed from: v */
    public static /* synthetic */ String m274733v(C87451u c87451u, C87432b c87432b) {
        c87451u.getClass();
        return "Span " + c87432b.m274659q() + " not added because duration is zero; spanId:" + c87432b.m274664v() + " traceid:" + c87451u.f362097e;
    }

    /* renamed from: A */
    public void m274734A(final C87432b c87432b) {
        synchronized (this) {
            try {
                if (c87432b.m274655m() == 0) {
                    this.f362106n.mo28019a(InterfaceC6448a.c.ERROR, InterfaceC6448a.d.USER, new Function0() { // from class: zi0.r
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C87451u.m274733v(this.f362089d, c87432b);
                        }
                    }, null, false, new HashMap());
                    return;
                }
                if (this.f362097e != null && c87432b.mo83370e() != null) {
                    if (!this.f362097e.equals(c87432b.m274667y())) {
                        this.f362106n.mo28019a(InterfaceC6448a.c.ERROR, InterfaceC6448a.d.USER, new Function0() { // from class: zi0.t
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C87451u.m274732u(this.f362093d, c87432b);
                            }
                        }, null, false, new HashMap());
                        return;
                    }
                    if (this.f362105m.get()) {
                        this.f362106n.mo28019a(InterfaceC6448a.c.ERROR, InterfaceC6448a.d.USER, new Function0() { // from class: zi0.k
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C87451u.m274730q(this.f362073d, c87432b);
                            }
                        }, null, false, new HashMap());
                    } else {
                        addFirst(c87432b);
                    }
                    m274738E(c87432b, true);
                    return;
                }
                this.f362106n.mo28019a(InterfaceC6448a.c.ERROR, InterfaceC6448a.d.USER, new Function0() { // from class: zi0.s
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C87451u.m274726m(this.f362091d, c87432b);
                    }
                }, null, false, new HashMap());
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: B */
    public synchronized boolean m274735B() {
        int i14;
        i14 = 0;
        while (true) {
            try {
                Reference referencePoll = this.f362100h.poll();
                if (referencePoll == null) {
                    break;
                }
                this.f362101i.remove(referencePoll);
                if (this.f362105m.compareAndSet(false, true)) {
                    m274742K();
                    this.f362096d.m274699F0();
                }
                i14++;
                m274737D();
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return i14 > 0;
    }

    /* renamed from: C */
    public void m274736C(C87432b c87432b) {
        m274738E(c87432b, false);
        if (this.f362102j.get() == 0 && this.f362101i.isEmpty()) {
            m274742K();
        }
    }

    /* renamed from: D */
    public final void m274737D() {
        if (this.f362102j.decrementAndGet() == 0) {
            m274743L();
            return;
        }
        if (this.f362096d.m274703m() <= 0 || size() <= this.f362096d.m274703m()) {
            return;
        }
        synchronized (this) {
            try {
                if (size() > this.f362096d.m274703m()) {
                    C87432b c87432bM274740G = m274740G();
                    ArrayList arrayList = new ArrayList(size());
                    Iterator<C87432b> it = iterator();
                    while (it.hasNext()) {
                        C87432b next = it.next();
                        if (next != c87432bM274740G) {
                            arrayList.add(next);
                            this.f362103k.decrementAndGet();
                            it.remove();
                        }
                    }
                    this.f362096d.m274708y(arrayList);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: E */
    public final void m274738E(final C87432b c87432b, boolean z14) {
        if (this.f362097e == null || c87432b.mo83370e() == null) {
            this.f362106n.mo28019a(InterfaceC6448a.c.ERROR, InterfaceC6448a.d.USER, new Function0() { // from class: zi0.l
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C87451u.m274731t(this.f362075d, c87432b);
                }
            }, null, false, new HashMap());
            return;
        }
        final BigInteger bigIntegerM274684r = c87432b.mo83370e().m274684r();
        if (!this.f362097e.equals(bigIntegerM274684r)) {
            this.f362106n.mo28019a(InterfaceC6448a.c.ERROR, InterfaceC6448a.d.USER, new Function0() { // from class: zi0.m
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C87451u.m274729p(this.f362077d, c87432b, bigIntegerM274684r);
                }
            }, null, false, new HashMap());
            return;
        }
        synchronized (c87432b) {
            try {
                if (c87432b.f362016g == null) {
                    this.f362106n.mo28019a(InterfaceC6448a.c.ERROR, InterfaceC6448a.d.USER, new Function0() { // from class: zi0.n
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C87451u.m274724j(this.f362080d, c87432b);
                        }
                    }, null, false, new HashMap());
                    return;
                }
                this.f362101i.remove(c87432b.f362016g);
                c87432b.f362016g.clear();
                c87432b.f362016g = null;
                if (z14) {
                    m274737D();
                } else {
                    this.f362102j.decrementAndGet();
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: F */
    public long m274739F() {
        return this.f362098f + Math.max(0L, C79490a.m250650b() - this.f362099g);
    }

    /* renamed from: G */
    public C87432b m274740G() {
        WeakReference<C87432b> weakReference = this.f362104l.get();
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    /* renamed from: J */
    public void m274741J(final C87432b c87432b) {
        if (this.f362097e == null || c87432b.mo83370e() == null) {
            this.f362106n.mo28019a(InterfaceC6448a.c.ERROR, InterfaceC6448a.d.USER, new Function0() { // from class: zi0.o
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C87451u.m274725l(this.f362082d, c87432b);
                }
            }, null, false, new HashMap());
            return;
        }
        final BigInteger bigIntegerM274684r = c87432b.mo83370e().m274684r();
        if (!this.f362097e.equals(bigIntegerM274684r)) {
            this.f362106n.mo28019a(InterfaceC6448a.c.ERROR, InterfaceC6448a.d.USER, new Function0() { // from class: zi0.p
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C87451u.m274723i(this.f362084d, c87432b, bigIntegerM274684r);
                }
            }, null, false, new HashMap());
            return;
        }
        C76896e1.m240924a(this.f362104l, null, new WeakReference(c87432b));
        synchronized (c87432b) {
            try {
                if (c87432b.f362016g == null) {
                    c87432b.f362016g = new WeakReference<>(c87432b, this.f362100h);
                    this.f362101i.add(c87432b.f362016g);
                    this.f362102j.incrementAndGet();
                } else {
                    this.f362106n.mo28019a(InterfaceC6448a.c.ERROR, InterfaceC6448a.d.USER, new Function0() { // from class: zi0.q
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C87451u.m274727n(this.f362087d, c87432b);
                        }
                    }, null, false, new HashMap());
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: K */
    public final void m274742K() {
        b bVar = f362095o.get();
        if (bVar != null) {
            bVar.m274747b(this);
        }
    }

    /* renamed from: L */
    public final synchronized void m274743L() {
        try {
            if (this.f362105m.compareAndSet(false, true)) {
                m274742K();
                if (!isEmpty()) {
                    this.f362096d.m274708y(this);
                }
            } else {
                this.f362106n.mo28019a(InterfaceC6448a.c.ERROR, InterfaceC6448a.d.USER, new Function0() { // from class: zi0.j
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C87451u.m274728o(this.f362072d);
                    }
                }, null, false, new HashMap());
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
    public int size() {
        return this.f362103k.get();
    }

    @Override // java.util.LinkedList, java.util.Deque
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void addFirst(C87432b c87432b) {
        synchronized (this) {
            super.add(0, c87432b);
        }
        this.f362103k.incrementAndGet();
    }

    /* renamed from: y */
    public final void m274745y() {
        b bVar = f362095o.get();
        if (bVar != null) {
            bVar.m274746a(this);
        }
    }
}
