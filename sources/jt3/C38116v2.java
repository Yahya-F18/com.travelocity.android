package jt3;

import at3.EnumC5403c;
import at3.EnumC5404d;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.C76896e1;
import pt3.C60986j;
import pt3.EnumC60989m;
import rt3.AbstractC65979a;
import tt3.C74134a;
import ut3.C76444b;
import ws3.AbstractC80849q;
import ws3.AbstractC80857y;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88525o;
import zs3.InterfaceC88528r;

/* compiled from: ObservableReplay.java */
/* renamed from: jt3.v2 */
/* loaded from: classes11.dex */
public final class C38116v2<T> extends AbstractC65979a<T> {

    /* renamed from: h */
    public static final b f147348h = new n();

    /* renamed from: d */
    public final InterfaceC80854v<T> f147349d;

    /* renamed from: e */
    public final AtomicReference<i<T>> f147350e;

    /* renamed from: f */
    public final b<T> f147351f;

    /* renamed from: g */
    public final InterfaceC80854v<T> f147352g;

    /* compiled from: ObservableReplay.java */
    /* renamed from: jt3.v2$b */
    public interface b<T> {
        g<T> call();
    }

    /* compiled from: ObservableReplay.java */
    /* renamed from: jt3.v2$c */
    public static final class c<R> implements InterfaceC88517g<InterfaceC83962c> {

        /* renamed from: d */
        public final C38097r4<R> f147356d;

        public c(C38097r4<R> c38097r4) {
            this.f147356d = c38097r4;
        }

        @Override // zs3.InterfaceC88517g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(InterfaceC83962c interfaceC83962c) {
            this.f147356d.m114168a(interfaceC83962c);
        }
    }

    /* compiled from: ObservableReplay.java */
    /* renamed from: jt3.v2$d */
    public static final class d<T> extends AtomicInteger implements InterfaceC83962c {
        private static final long serialVersionUID = 2728361546769921047L;

        /* renamed from: d */
        public final i<T> f147357d;

        /* renamed from: e */
        public final InterfaceC80856x<? super T> f147358e;

        /* renamed from: f */
        public Object f147359f;

        /* renamed from: g */
        public volatile boolean f147360g;

        public d(i<T> iVar, InterfaceC80856x<? super T> interfaceC80856x) {
            this.f147357d = iVar;
            this.f147358e = interfaceC80856x;
        }

        /* renamed from: a */
        public <U> U m114234a() {
            return (U) this.f147359f;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            if (this.f147360g) {
                return;
            }
            this.f147360g = true;
            this.f147357d.m114236b(this);
            this.f147359f = null;
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f147360g;
        }
    }

    /* compiled from: ObservableReplay.java */
    /* renamed from: jt3.v2$e */
    public static final class e<R, U> extends AbstractC80849q<R> {

        /* renamed from: d */
        public final InterfaceC88528r<? extends AbstractC65979a<U>> f147361d;

        /* renamed from: e */
        public final InterfaceC88525o<? super AbstractC80849q<U>, ? extends InterfaceC80854v<R>> f147362e;

        public e(InterfaceC88528r<? extends AbstractC65979a<U>> interfaceC88528r, InterfaceC88525o<? super AbstractC80849q<U>, ? extends InterfaceC80854v<R>> interfaceC88525o) {
            this.f147361d = interfaceC88528r;
            this.f147362e = interfaceC88525o;
        }

        @Override // ws3.AbstractC80849q
        public void subscribeActual(InterfaceC80856x<? super R> interfaceC80856x) {
            try {
                AbstractC65979a<U> abstractC65979a = this.f147361d.get();
                Objects.requireNonNull(abstractC65979a, "The connectableFactory returned a null ConnectableObservable");
                AbstractC65979a<U> abstractC65979a2 = abstractC65979a;
                InterfaceC80854v<R> interfaceC80854vApply = this.f147362e.apply(abstractC65979a2);
                Objects.requireNonNull(interfaceC80854vApply, "The selector returned a null ObservableSource");
                InterfaceC80854v<R> interfaceC80854v = interfaceC80854vApply;
                C38097r4 c38097r4 = new C38097r4(interfaceC80856x);
                interfaceC80854v.subscribe(c38097r4);
                abstractC65979a2.mo114059a(new c(c38097r4));
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                EnumC5404d.m25115r(th4, interfaceC80856x);
            }
        }
    }

    /* compiled from: ObservableReplay.java */
    /* renamed from: jt3.v2$f */
    public static final class f extends AtomicReference<f> {
        private static final long serialVersionUID = 245354315435971818L;

        /* renamed from: d */
        public final Object f147363d;

        public f(Object obj) {
            this.f147363d = obj;
        }
    }

    /* compiled from: ObservableReplay.java */
    /* renamed from: jt3.v2$g */
    public interface g<T> {
        /* renamed from: i */
        void mo114228i(T t14);

        /* renamed from: j */
        void mo114229j(d<T> dVar);

        /* renamed from: l */
        void mo114230l(Throwable th4);

        /* renamed from: m */
        void mo114231m();
    }

    /* compiled from: ObservableReplay.java */
    /* renamed from: jt3.v2$h */
    public static final class h<T> implements b<T> {

        /* renamed from: a */
        public final int f147364a;

        /* renamed from: b */
        public final boolean f147365b;

        public h(int i14, boolean z14) {
            this.f147364a = i14;
            this.f147365b = z14;
        }

        @Override // jt3.C38116v2.b
        public g<T> call() {
            return new m(this.f147364a, this.f147365b);
        }
    }

    /* compiled from: ObservableReplay.java */
    /* renamed from: jt3.v2$i */
    public static final class i<T> extends AtomicReference<InterfaceC83962c> implements InterfaceC80856x<T>, InterfaceC83962c {

        /* renamed from: i */
        public static final d[] f147366i = new d[0];

        /* renamed from: j */
        public static final d[] f147367j = new d[0];
        private static final long serialVersionUID = -533785617179540163L;

        /* renamed from: d */
        public final g<T> f147368d;

        /* renamed from: e */
        public boolean f147369e;

        /* renamed from: f */
        public final AtomicReference<d[]> f147370f = new AtomicReference<>(f147366i);

        /* renamed from: g */
        public final AtomicBoolean f147371g = new AtomicBoolean();

        /* renamed from: h */
        public final AtomicReference<i<T>> f147372h;

        public i(g<T> gVar, AtomicReference<i<T>> atomicReference) {
            this.f147368d = gVar;
            this.f147372h = atomicReference;
        }

        /* renamed from: a */
        public boolean m114235a(d<T> dVar) {
            d[] dVarArr;
            d[] dVarArr2;
            do {
                dVarArr = this.f147370f.get();
                if (dVarArr == f147367j) {
                    return false;
                }
                int length = dVarArr.length;
                dVarArr2 = new d[length + 1];
                System.arraycopy(dVarArr, 0, dVarArr2, 0, length);
                dVarArr2[length] = dVar;
            } while (!C76896e1.m240924a(this.f147370f, dVarArr, dVarArr2));
            return true;
        }

        /* renamed from: b */
        public void m114236b(d<T> dVar) {
            d[] dVarArr;
            d[] dVarArr2;
            do {
                dVarArr = this.f147370f.get();
                int length = dVarArr.length;
                if (length == 0) {
                    return;
                }
                int i14 = 0;
                while (true) {
                    if (i14 >= length) {
                        i14 = -1;
                        break;
                    } else if (dVarArr[i14].equals(dVar)) {
                        break;
                    } else {
                        i14++;
                    }
                }
                if (i14 < 0) {
                    return;
                }
                if (length == 1) {
                    dVarArr2 = f147366i;
                } else {
                    d[] dVarArr3 = new d[length - 1];
                    System.arraycopy(dVarArr, 0, dVarArr3, 0, i14);
                    System.arraycopy(dVarArr, i14 + 1, dVarArr3, i14, (length - i14) - 1);
                    dVarArr2 = dVarArr3;
                }
            } while (!C76896e1.m240924a(this.f147370f, dVarArr, dVarArr2));
        }

        /* renamed from: c */
        public void m114237c() {
            for (d<T> dVar : this.f147370f.get()) {
                this.f147368d.mo114229j(dVar);
            }
        }

        /* renamed from: d */
        public void m114238d() {
            for (d<T> dVar : this.f147370f.getAndSet(f147367j)) {
                this.f147368d.mo114229j(dVar);
            }
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f147370f.set(f147367j);
            C76896e1.m240924a(this.f147372h, this, null);
            EnumC5403c.m25104a(this);
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f147370f.get() == f147367j;
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            if (this.f147369e) {
                return;
            }
            this.f147369e = true;
            this.f147368d.mo114231m();
            m114238d();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (this.f147369e) {
                C74134a.m233755t(th4);
                return;
            }
            this.f147369e = true;
            this.f147368d.mo114230l(th4);
            m114238d();
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            if (this.f147369e) {
                return;
            }
            this.f147368d.mo114228i(t14);
            m114237c();
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25109s(this, interfaceC83962c)) {
                m114237c();
            }
        }
    }

    /* compiled from: ObservableReplay.java */
    /* renamed from: jt3.v2$j */
    public static final class j<T> implements InterfaceC80854v<T> {

        /* renamed from: d */
        public final AtomicReference<i<T>> f147373d;

        /* renamed from: e */
        public final b<T> f147374e;

        public j(AtomicReference<i<T>> atomicReference, b<T> bVar) {
            this.f147373d = atomicReference;
            this.f147374e = bVar;
        }

        @Override // ws3.InterfaceC80854v
        public void subscribe(InterfaceC80856x<? super T> interfaceC80856x) {
            i<T> iVar;
            while (true) {
                iVar = this.f147373d.get();
                if (iVar != null) {
                    break;
                }
                i<T> iVar2 = new i<>(this.f147374e.call(), this.f147373d);
                if (C76896e1.m240924a(this.f147373d, null, iVar2)) {
                    iVar = iVar2;
                    break;
                }
            }
            d<T> dVar = new d<>(iVar, interfaceC80856x);
            interfaceC80856x.onSubscribe(dVar);
            iVar.m114235a(dVar);
            if (dVar.isDisposed()) {
                iVar.m114236b(dVar);
            } else {
                iVar.f147368d.mo114229j(dVar);
            }
        }
    }

    /* compiled from: ObservableReplay.java */
    /* renamed from: jt3.v2$k */
    public static final class k<T> implements b<T> {

        /* renamed from: a */
        public final int f147375a;

        /* renamed from: b */
        public final long f147376b;

        /* renamed from: c */
        public final TimeUnit f147377c;

        /* renamed from: d */
        public final AbstractC80857y f147378d;

        /* renamed from: e */
        public final boolean f147379e;

        public k(int i14, long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y, boolean z14) {
            this.f147375a = i14;
            this.f147376b = j14;
            this.f147377c = timeUnit;
            this.f147378d = abstractC80857y;
            this.f147379e = z14;
        }

        @Override // jt3.C38116v2.b
        public g<T> call() {
            return new l(this.f147375a, this.f147376b, this.f147377c, this.f147378d, this.f147379e);
        }
    }

    /* compiled from: ObservableReplay.java */
    /* renamed from: jt3.v2$l */
    public static final class l<T> extends a<T> {
        private static final long serialVersionUID = 3457957419649567404L;

        /* renamed from: g */
        public final AbstractC80857y f147380g;

        /* renamed from: h */
        public final long f147381h;

        /* renamed from: i */
        public final TimeUnit f147382i;

        /* renamed from: j */
        public final int f147383j;

        public l(int i14, long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y, boolean z14) {
            super(z14);
            this.f147380g = abstractC80857y;
            this.f147383j = i14;
            this.f147381h = j14;
            this.f147382i = timeUnit;
        }

        @Override // jt3.C38116v2.a
        /* renamed from: b */
        public Object mo114221b(Object obj) {
            return new C76444b(obj, this.f147380g.m255829d(this.f147382i), this.f147382i);
        }

        @Override // jt3.C38116v2.a
        /* renamed from: c */
        public f mo114222c() {
            f fVar;
            long jM255829d = this.f147380g.m255829d(this.f147382i) - this.f147381h;
            f fVar2 = get();
            f fVar3 = fVar2.get();
            while (true) {
                f fVar4 = fVar3;
                fVar = fVar2;
                fVar2 = fVar4;
                if (fVar2 == null) {
                    break;
                }
                C76444b c76444b = (C76444b) fVar2.f147363d;
                if (EnumC60989m.m190475r(c76444b.m239508b()) || EnumC60989m.m190476s(c76444b.m239508b()) || c76444b.m239507a() > jM255829d) {
                    break;
                }
                fVar3 = fVar2.get();
            }
            return fVar;
        }

        @Override // jt3.C38116v2.a
        /* renamed from: d */
        public Object mo114223d(Object obj) {
            return ((C76444b) obj).m239508b();
        }

        @Override // jt3.C38116v2.a
        /* renamed from: h */
        public void mo114227h() {
            f fVar;
            long jM255829d = this.f147380g.m255829d(this.f147382i) - this.f147381h;
            f fVar2 = get();
            f fVar3 = fVar2.get();
            int i14 = 0;
            while (true) {
                f fVar4 = fVar3;
                fVar = fVar2;
                fVar2 = fVar4;
                int i15 = this.f147354e;
                if (i15 > 1) {
                    if (i15 <= this.f147383j) {
                        if (((C76444b) fVar2.f147363d).m239507a() > jM255829d) {
                            break;
                        }
                        i14++;
                        this.f147354e--;
                        fVar3 = fVar2.get();
                    } else {
                        i14++;
                        this.f147354e = i15 - 1;
                        fVar3 = fVar2.get();
                    }
                } else {
                    break;
                }
            }
            if (i14 != 0) {
                m114225f(fVar);
            }
        }

        @Override // jt3.C38116v2.a
        /* renamed from: n */
        public void mo114232n() {
            f fVar;
            long jM255829d = this.f147380g.m255829d(this.f147382i) - this.f147381h;
            f fVar2 = get();
            f fVar3 = fVar2.get();
            int i14 = 0;
            while (true) {
                f fVar4 = fVar3;
                fVar = fVar2;
                fVar2 = fVar4;
                if (this.f147354e <= 1 || ((C76444b) fVar2.f147363d).m239507a() > jM255829d) {
                    break;
                }
                i14++;
                this.f147354e--;
                fVar3 = fVar2.get();
            }
            if (i14 != 0) {
                m114225f(fVar);
            }
        }
    }

    /* compiled from: ObservableReplay.java */
    /* renamed from: jt3.v2$m */
    public static final class m<T> extends a<T> {
        private static final long serialVersionUID = -5898283885385201806L;

        /* renamed from: g */
        public final int f147384g;

        public m(int i14, boolean z14) {
            super(z14);
            this.f147384g = i14;
        }

        @Override // jt3.C38116v2.a
        /* renamed from: h */
        public void mo114227h() {
            if (this.f147354e > this.f147384g) {
                m114224e();
            }
        }
    }

    /* compiled from: ObservableReplay.java */
    /* renamed from: jt3.v2$n */
    public static final class n implements b<Object> {
        @Override // jt3.C38116v2.b
        public g<Object> call() {
            return new o(16);
        }
    }

    /* compiled from: ObservableReplay.java */
    /* renamed from: jt3.v2$o */
    public static final class o<T> extends ArrayList<Object> implements g<T> {
        private static final long serialVersionUID = 7063189396499112664L;

        /* renamed from: d */
        public volatile int f147385d;

        public o(int i14) {
            super(i14);
        }

        @Override // jt3.C38116v2.g
        /* renamed from: i */
        public void mo114228i(T t14) {
            add(EnumC60989m.m190477t(t14));
            this.f147385d++;
        }

        @Override // jt3.C38116v2.g
        /* renamed from: j */
        public void mo114229j(d<T> dVar) {
            if (dVar.getAndIncrement() != 0) {
                return;
            }
            InterfaceC80856x<? super T> interfaceC80856x = dVar.f147358e;
            int iAddAndGet = 1;
            while (!dVar.isDisposed()) {
                int i14 = this.f147385d;
                Integer num = (Integer) dVar.m114234a();
                int iIntValue = num != null ? num.intValue() : 0;
                while (iIntValue < i14) {
                    if (EnumC60989m.m190468a(get(iIntValue), interfaceC80856x) || dVar.isDisposed()) {
                        return;
                    } else {
                        iIntValue++;
                    }
                }
                dVar.f147359f = Integer.valueOf(iIntValue);
                iAddAndGet = dVar.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // jt3.C38116v2.g
        /* renamed from: l */
        public void mo114230l(Throwable th4) {
            add(EnumC60989m.m190472m(th4));
            this.f147385d++;
        }

        @Override // jt3.C38116v2.g
        /* renamed from: m */
        public void mo114231m() {
            add(EnumC60989m.m190470i());
            this.f147385d++;
        }
    }

    public C38116v2(InterfaceC80854v<T> interfaceC80854v, InterfaceC80854v<T> interfaceC80854v2, AtomicReference<i<T>> atomicReference, b<T> bVar) {
        this.f147352g = interfaceC80854v;
        this.f147349d = interfaceC80854v2;
        this.f147350e = atomicReference;
        this.f147351f = bVar;
    }

    /* renamed from: d */
    public static <T> AbstractC65979a<T> m114214d(InterfaceC80854v<T> interfaceC80854v, int i14, boolean z14) {
        return i14 == Integer.MAX_VALUE ? m114218h(interfaceC80854v) : m114217g(interfaceC80854v, new h(i14, z14));
    }

    /* renamed from: e */
    public static <T> AbstractC65979a<T> m114215e(InterfaceC80854v<T> interfaceC80854v, long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y, int i14, boolean z14) {
        return m114217g(interfaceC80854v, new k(i14, j14, timeUnit, abstractC80857y, z14));
    }

    /* renamed from: f */
    public static <T> AbstractC65979a<T> m114216f(InterfaceC80854v<T> interfaceC80854v, long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y, boolean z14) {
        return m114215e(interfaceC80854v, j14, timeUnit, abstractC80857y, Integer.MAX_VALUE, z14);
    }

    /* renamed from: g */
    public static <T> AbstractC65979a<T> m114217g(InterfaceC80854v<T> interfaceC80854v, b<T> bVar) {
        AtomicReference atomicReference = new AtomicReference();
        return C74134a.m233747l(new C38116v2(new j(atomicReference, bVar), interfaceC80854v, atomicReference, bVar));
    }

    /* renamed from: h */
    public static <T> AbstractC65979a<T> m114218h(InterfaceC80854v<? extends T> interfaceC80854v) {
        return m114217g(interfaceC80854v, f147348h);
    }

    /* renamed from: j */
    public static <U, R> AbstractC80849q<R> m114219j(InterfaceC88528r<? extends AbstractC65979a<U>> interfaceC88528r, InterfaceC88525o<? super AbstractC80849q<U>, ? extends InterfaceC80854v<R>> interfaceC88525o) {
        return C74134a.m233751p(new e(interfaceC88528r, interfaceC88525o));
    }

    @Override // rt3.AbstractC65979a
    /* renamed from: a */
    public void mo114059a(InterfaceC88517g<? super InterfaceC83962c> interfaceC88517g) {
        i<T> iVar;
        while (true) {
            iVar = this.f147350e.get();
            if (iVar != null && !iVar.isDisposed()) {
                break;
            }
            i<T> iVar2 = new i<>(this.f147351f.call(), this.f147350e);
            if (C76896e1.m240924a(this.f147350e, iVar, iVar2)) {
                iVar = iVar2;
                break;
            }
        }
        boolean z14 = !iVar.f147371g.get() && iVar.f147371g.compareAndSet(false, true);
        try {
            interfaceC88517g.accept(iVar);
            if (z14) {
                this.f147349d.subscribe(iVar);
            }
        } catch (Throwable th4) {
            C86095a.m270326b(th4);
            if (z14) {
                iVar.f147371g.compareAndSet(true, false);
            }
            C86095a.m270326b(th4);
            throw C60986j.m190459g(th4);
        }
    }

    @Override // rt3.AbstractC65979a
    /* renamed from: c */
    public void mo114060c() {
        i<T> iVar = this.f147350e.get();
        if (iVar == null || !iVar.isDisposed()) {
            return;
        }
        C76896e1.m240924a(this.f147350e, iVar, null);
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        this.f147352g.subscribe(interfaceC80856x);
    }

    /* compiled from: ObservableReplay.java */
    /* renamed from: jt3.v2$a */
    public static abstract class a<T> extends AtomicReference<f> implements g<T> {
        private static final long serialVersionUID = 2346567790059478686L;

        /* renamed from: d */
        public f f147353d;

        /* renamed from: e */
        public int f147354e;

        /* renamed from: f */
        public final boolean f147355f;

        public a(boolean z14) {
            this.f147355f = z14;
            f fVar = new f(null);
            this.f147353d = fVar;
            set(fVar);
        }

        /* renamed from: a */
        public final void m114220a(f fVar) {
            this.f147353d.set(fVar);
            this.f147353d = fVar;
            this.f147354e++;
        }

        /* renamed from: c */
        public f mo114222c() {
            return get();
        }

        /* renamed from: e */
        public final void m114224e() {
            this.f147354e--;
            m114225f(get().get());
        }

        /* renamed from: f */
        public final void m114225f(f fVar) {
            if (this.f147355f) {
                f fVar2 = new f(null);
                fVar2.lazySet(fVar.get());
                fVar = fVar2;
            }
            set(fVar);
        }

        /* renamed from: g */
        public final void m114226g() {
            f fVar = get();
            if (fVar.f147363d != null) {
                f fVar2 = new f(null);
                fVar2.lazySet(fVar.get());
                set(fVar2);
            }
        }

        /* renamed from: h */
        public abstract void mo114227h();

        @Override // jt3.C38116v2.g
        /* renamed from: i */
        public final void mo114228i(T t14) {
            m114220a(new f(mo114221b(EnumC60989m.m190477t(t14))));
            mo114227h();
        }

        @Override // jt3.C38116v2.g
        /* renamed from: j */
        public final void mo114229j(d<T> dVar) {
            if (dVar.getAndIncrement() != 0) {
                return;
            }
            int iAddAndGet = 1;
            do {
                f fVarMo114222c = (f) dVar.m114234a();
                if (fVarMo114222c == null) {
                    fVarMo114222c = mo114222c();
                    dVar.f147359f = fVarMo114222c;
                }
                while (!dVar.isDisposed()) {
                    f fVar = fVarMo114222c.get();
                    if (fVar == null) {
                        dVar.f147359f = fVarMo114222c;
                        iAddAndGet = dVar.addAndGet(-iAddAndGet);
                    } else {
                        if (EnumC60989m.m190468a(mo114223d(fVar.f147363d), dVar.f147358e)) {
                            dVar.f147359f = null;
                            return;
                        }
                        fVarMo114222c = fVar;
                    }
                }
                dVar.f147359f = null;
                return;
            } while (iAddAndGet != 0);
        }

        @Override // jt3.C38116v2.g
        /* renamed from: l */
        public final void mo114230l(Throwable th4) {
            m114220a(new f(mo114221b(EnumC60989m.m190472m(th4))));
            mo114232n();
        }

        @Override // jt3.C38116v2.g
        /* renamed from: m */
        public final void mo114231m() {
            m114220a(new f(mo114221b(EnumC60989m.m190470i())));
            mo114232n();
        }

        /* renamed from: n */
        public void mo114232n() {
            m114226g();
        }

        /* renamed from: b */
        public Object mo114221b(Object obj) {
            return obj;
        }

        /* renamed from: d */
        public Object mo114223d(Object obj) {
            return obj;
        }
    }
}
