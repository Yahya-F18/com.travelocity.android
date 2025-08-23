package gt3;

import at3.C5406f;
import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import ot3.EnumC58361b;
import pt3.C60980d;
import pt3.C60986j;
import rx3.InterfaceC66731b;
import rx3.InterfaceC66732c;
import st3.C69718i;
import tt3.C74134a;
import ws3.AbstractC80838f;
import ws3.EnumC80831a;
import ws3.InterfaceC80839g;
import ws3.InterfaceC80840h;
import xs3.InterfaceC83962c;
import ys3.C86095a;

/* compiled from: FlowableCreate.java */
/* renamed from: gt3.c */
/* loaded from: classes11.dex */
public final class C30670c<T> extends AbstractC80838f<T> {

    /* renamed from: e */
    public final InterfaceC80840h<T> f114618e;

    /* renamed from: f */
    public final EnumC80831a f114619f;

    /* compiled from: FlowableCreate.java */
    /* renamed from: gt3.c$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f114620a;

        static {
            int[] iArr = new int[EnumC80831a.values().length];
            f114620a = iArr;
            try {
                iArr[EnumC80831a.MISSING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f114620a[EnumC80831a.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f114620a[EnumC80831a.DROP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f114620a[EnumC80831a.LATEST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: FlowableCreate.java */
    /* renamed from: gt3.c$c */
    public static final class c<T> extends b<T> {
        private static final long serialVersionUID = 2427151001689639875L;

        /* renamed from: f */
        public final C69718i<T> f114623f;

        /* renamed from: g */
        public Throwable f114624g;

        /* renamed from: h */
        public volatile boolean f114625h;

        /* renamed from: i */
        public final AtomicInteger f114626i;

        public c(InterfaceC66731b<? super T> interfaceC66731b, int i14) {
            super(interfaceC66731b);
            this.f114623f = new C69718i<>(i14);
            this.f114626i = new AtomicInteger();
        }

        @Override // gt3.C30670c.b
        /* renamed from: f */
        public void mo91547f() {
            m91550i();
        }

        @Override // gt3.C30670c.b
        /* renamed from: g */
        public void mo91548g() {
            if (this.f114626i.getAndIncrement() == 0) {
                this.f114623f.clear();
            }
        }

        @Override // gt3.C30670c.b
        /* renamed from: h */
        public boolean mo91549h(Throwable th4) {
            if (this.f114625h || isCancelled()) {
                return false;
            }
            this.f114624g = th4;
            this.f114625h = true;
            m91550i();
            return true;
        }

        /* renamed from: i */
        public void m91550i() {
            if (this.f114626i.getAndIncrement() != 0) {
                return;
            }
            InterfaceC66731b<? super T> interfaceC66731b = this.f114621d;
            C69718i<T> c69718i = this.f114623f;
            int iAddAndGet = 1;
            do {
                long j14 = get();
                long j15 = 0;
                while (j15 != j14) {
                    if (isCancelled()) {
                        c69718i.clear();
                        return;
                    }
                    boolean z14 = this.f114625h;
                    T tPoll = c69718i.poll();
                    boolean z15 = tPoll == null;
                    if (z14 && z15) {
                        Throwable th4 = this.f114624g;
                        if (th4 != null) {
                            m91546e(th4);
                            return;
                        } else {
                            m91545d();
                            return;
                        }
                    }
                    if (z15) {
                        break;
                    }
                    interfaceC66731b.onNext(tPoll);
                    j15++;
                }
                if (j15 == j14) {
                    if (isCancelled()) {
                        c69718i.clear();
                        return;
                    }
                    boolean z16 = this.f114625h;
                    boolean zIsEmpty = c69718i.isEmpty();
                    if (z16 && zIsEmpty) {
                        Throwable th5 = this.f114624g;
                        if (th5 != null) {
                            m91546e(th5);
                            return;
                        } else {
                            m91545d();
                            return;
                        }
                    }
                }
                if (j15 != 0) {
                    C60980d.m190444c(this, j15);
                }
                iAddAndGet = this.f114626i.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // ws3.InterfaceC80837e
        public void onNext(T t14) {
            if (this.f114625h || isCancelled()) {
                return;
            }
            if (t14 == null) {
                onError(C60986j.m190454b("onNext called with a null value."));
            } else {
                this.f114623f.offer(t14);
                m91550i();
            }
        }
    }

    /* compiled from: FlowableCreate.java */
    /* renamed from: gt3.c$e */
    public static final class e<T> extends h<T> {
        private static final long serialVersionUID = 338953216916120960L;

        public e(InterfaceC66731b<? super T> interfaceC66731b) {
            super(interfaceC66731b);
        }

        @Override // gt3.C30670c.h
        /* renamed from: i */
        public void mo91551i() {
            onError(new MissingBackpressureException("create: Could not emit value due to lack of requests"));
        }
    }

    /* compiled from: FlowableCreate.java */
    /* renamed from: gt3.c$f */
    public static final class f<T> extends b<T> {
        private static final long serialVersionUID = 4023437720691792495L;

        /* renamed from: f */
        public final AtomicReference<T> f114627f;

        /* renamed from: g */
        public Throwable f114628g;

        /* renamed from: h */
        public volatile boolean f114629h;

        /* renamed from: i */
        public final AtomicInteger f114630i;

        public f(InterfaceC66731b<? super T> interfaceC66731b) {
            super(interfaceC66731b);
            this.f114627f = new AtomicReference<>();
            this.f114630i = new AtomicInteger();
        }

        @Override // gt3.C30670c.b
        /* renamed from: f */
        public void mo91547f() {
            m91552i();
        }

        @Override // gt3.C30670c.b
        /* renamed from: g */
        public void mo91548g() {
            if (this.f114630i.getAndIncrement() == 0) {
                this.f114627f.lazySet(null);
            }
        }

        @Override // gt3.C30670c.b
        /* renamed from: h */
        public boolean mo91549h(Throwable th4) {
            if (this.f114629h || isCancelled()) {
                return false;
            }
            this.f114628g = th4;
            this.f114629h = true;
            m91552i();
            return true;
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x0050, code lost:
        
            if (r9 != r5) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0056, code lost:
        
            if (isCancelled() == false) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0058, code lost:
        
            r2.lazySet(null);
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x005b, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x005c, code lost:
        
            r5 = r17.f114629h;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x0062, code lost:
        
            if (r2.get() != null) goto L36;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0064, code lost:
        
            r12 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x0065, code lost:
        
            if (r5 == false) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x0067, code lost:
        
            if (r12 == false) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x0069, code lost:
        
            r1 = r17.f114628g;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x006b, code lost:
        
            if (r1 == null) goto L42;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x006d, code lost:
        
            m91546e(r1);
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x0070, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x0071, code lost:
        
            m91545d();
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x0074, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x0077, code lost:
        
            if (r9 == 0) goto L47;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x0079, code lost:
        
            pt3.C60980d.m190444c(r17, r9);
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x007c, code lost:
        
            r4 = r17.f114630i.addAndGet(-r4);
         */
        /* renamed from: i */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void m91552i() {
            /*
                r17 = this;
                r0 = r17
                java.util.concurrent.atomic.AtomicInteger r1 = r0.f114630i
                int r1 = r1.getAndIncrement()
                if (r1 == 0) goto Lc
                goto L85
            Lc:
                rx3.b<? super T> r1 = r0.f114621d
                java.util.concurrent.atomic.AtomicReference<T> r2 = r0.f114627f
                r3 = 1
                r4 = r3
            L12:
                long r5 = r0.get()
                r7 = 0
                r9 = r7
            L19:
                int r11 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
                r12 = 0
                r13 = 0
                if (r11 == 0) goto L50
                boolean r14 = r0.isCancelled()
                if (r14 == 0) goto L29
                r2.lazySet(r13)
                return
            L29:
                boolean r14 = r0.f114629h
                java.lang.Object r15 = r2.getAndSet(r13)
                if (r15 != 0) goto L34
                r16 = r3
                goto L36
            L34:
                r16 = r12
            L36:
                if (r14 == 0) goto L46
                if (r16 == 0) goto L46
                java.lang.Throwable r1 = r0.f114628g
                if (r1 == 0) goto L42
                r0.m91546e(r1)
                return
            L42:
                r0.m91545d()
                return
            L46:
                if (r16 == 0) goto L49
                goto L50
            L49:
                r1.onNext(r15)
                r11 = 1
                long r9 = r9 + r11
                goto L19
            L50:
                if (r11 != 0) goto L75
                boolean r5 = r0.isCancelled()
                if (r5 == 0) goto L5c
                r2.lazySet(r13)
                return
            L5c:
                boolean r5 = r0.f114629h
                java.lang.Object r6 = r2.get()
                if (r6 != 0) goto L65
                r12 = r3
            L65:
                if (r5 == 0) goto L75
                if (r12 == 0) goto L75
                java.lang.Throwable r1 = r0.f114628g
                if (r1 == 0) goto L71
                r0.m91546e(r1)
                return
            L71:
                r0.m91545d()
                return
            L75:
                int r5 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
                if (r5 == 0) goto L7c
                pt3.C60980d.m190444c(r0, r9)
            L7c:
                java.util.concurrent.atomic.AtomicInteger r5 = r0.f114630i
                int r4 = -r4
                int r4 = r5.addAndGet(r4)
                if (r4 != 0) goto L12
            L85:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: gt3.C30670c.f.m91552i():void");
        }

        @Override // ws3.InterfaceC80837e
        public void onNext(T t14) {
            if (this.f114629h || isCancelled()) {
                return;
            }
            if (t14 == null) {
                onError(C60986j.m190454b("onNext called with a null value."));
            } else {
                this.f114627f.set(t14);
                m91552i();
            }
        }
    }

    /* compiled from: FlowableCreate.java */
    /* renamed from: gt3.c$g */
    public static final class g<T> extends b<T> {
        private static final long serialVersionUID = 3776720187248809713L;

        public g(InterfaceC66731b<? super T> interfaceC66731b) {
            super(interfaceC66731b);
        }

        @Override // ws3.InterfaceC80837e
        public void onNext(T t14) {
            long j14;
            if (isCancelled()) {
                return;
            }
            if (t14 == null) {
                onError(C60986j.m190454b("onNext called with a null value."));
                return;
            }
            this.f114621d.onNext(t14);
            do {
                j14 = get();
                if (j14 == 0) {
                    return;
                }
            } while (!compareAndSet(j14, j14 - 1));
        }
    }

    /* compiled from: FlowableCreate.java */
    /* renamed from: gt3.c$h */
    public static abstract class h<T> extends b<T> {
        private static final long serialVersionUID = 4127754106204442833L;

        public h(InterfaceC66731b<? super T> interfaceC66731b) {
            super(interfaceC66731b);
        }

        /* renamed from: i */
        public abstract void mo91551i();

        @Override // ws3.InterfaceC80837e
        public final void onNext(T t14) {
            if (isCancelled()) {
                return;
            }
            if (t14 == null) {
                onError(C60986j.m190454b("onNext called with a null value."));
            } else if (get() == 0) {
                mo91551i();
            } else {
                this.f114621d.onNext(t14);
                C60980d.m190444c(this, 1L);
            }
        }
    }

    public C30670c(InterfaceC80840h<T> interfaceC80840h, EnumC80831a enumC80831a) {
        this.f114618e = interfaceC80840h;
        this.f114619f = enumC80831a;
    }

    @Override // ws3.AbstractC80838f
    /* renamed from: q */
    public void mo91543q(InterfaceC66731b<? super T> interfaceC66731b) {
        int i14 = a.f114620a[this.f114619f.ordinal()];
        b cVar = i14 != 1 ? i14 != 2 ? i14 != 3 ? i14 != 4 ? new c(interfaceC66731b, AbstractC80838f.m255792b()) : new f(interfaceC66731b) : new d(interfaceC66731b) : new e(interfaceC66731b) : new g(interfaceC66731b);
        interfaceC66731b.mo91540a(cVar);
        try {
            this.f114618e.mo235236a(cVar);
        } catch (Throwable th4) {
            C86095a.m270326b(th4);
            cVar.onError(th4);
        }
    }

    /* compiled from: FlowableCreate.java */
    /* renamed from: gt3.c$b */
    public static abstract class b<T> extends AtomicLong implements InterfaceC80839g<T>, InterfaceC66732c {
        private static final long serialVersionUID = 7326289992464377023L;

        /* renamed from: d */
        public final InterfaceC66731b<? super T> f114621d;

        /* renamed from: e */
        public final C5406f f114622e = new C5406f();

        public b(InterfaceC66731b<? super T> interfaceC66731b) {
            this.f114621d = interfaceC66731b;
        }

        @Override // ws3.InterfaceC80839g
        /* renamed from: c */
        public final void mo91544c(InterfaceC83962c interfaceC83962c) {
            this.f114622e.m25123b(interfaceC83962c);
        }

        @Override // rx3.InterfaceC66732c
        public final void cancel() {
            this.f114622e.dispose();
            mo91548g();
        }

        /* renamed from: d */
        public void m91545d() {
            if (isCancelled()) {
                return;
            }
            try {
                this.f114621d.onComplete();
            } finally {
                this.f114622e.dispose();
            }
        }

        /* renamed from: e */
        public boolean m91546e(Throwable th4) {
            if (isCancelled()) {
                return false;
            }
            try {
                this.f114621d.onError(th4);
                this.f114622e.dispose();
                return true;
            } catch (Throwable th5) {
                this.f114622e.dispose();
                throw th5;
            }
        }

        /* renamed from: h */
        public boolean mo91549h(Throwable th4) {
            return m91546e(th4);
        }

        @Override // ws3.InterfaceC80839g
        public final boolean isCancelled() {
            return this.f114622e.isDisposed();
        }

        @Override // ws3.InterfaceC80837e
        public final void onError(Throwable th4) {
            if (th4 == null) {
                th4 = C60986j.m190454b("onError called with a null Throwable.");
            }
            if (mo91549h(th4)) {
                return;
            }
            C74134a.m233755t(th4);
        }

        @Override // rx3.InterfaceC66732c
        public final void request(long j14) {
            if (EnumC58361b.m182628p(j14)) {
                C60980d.m190442a(this, j14);
                mo91547f();
            }
        }

        @Override // java.util.concurrent.atomic.AtomicLong
        public String toString() {
            return String.format("%s{%s}", getClass().getSimpleName(), super.toString());
        }

        /* renamed from: f */
        public void mo91547f() {
        }

        /* renamed from: g */
        public void mo91548g() {
        }
    }

    /* compiled from: FlowableCreate.java */
    /* renamed from: gt3.c$d */
    public static final class d<T> extends h<T> {
        private static final long serialVersionUID = 8360058422307496563L;

        public d(InterfaceC66731b<? super T> interfaceC66731b) {
            super(interfaceC66731b);
        }

        @Override // gt3.C30670c.h
        /* renamed from: i */
        public void mo91551i() {
        }
    }
}
