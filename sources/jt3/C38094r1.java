package jt3;

import bt3.C7014a;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import rt3.AbstractC65979a;
import ws3.AbstractC80849q;
import ws3.AbstractC80857y;
import ws3.InterfaceC80837e;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import zs3.InterfaceC88511a;
import zs3.InterfaceC88512b;
import zs3.InterfaceC88513c;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88525o;
import zs3.InterfaceC88528r;

/* compiled from: ObservableInternalHelper.java */
/* renamed from: jt3.r1 */
/* loaded from: classes11.dex */
public final class C38094r1 {

    /* compiled from: ObservableInternalHelper.java */
    /* renamed from: jt3.r1$a */
    public static final class a<T> implements InterfaceC88528r<AbstractC65979a<T>> {

        /* renamed from: d */
        public final AbstractC80849q<T> f147094d;

        /* renamed from: e */
        public final int f147095e;

        /* renamed from: f */
        public final boolean f147096f;

        public a(AbstractC80849q<T> abstractC80849q, int i14, boolean z14) {
            this.f147094d = abstractC80849q;
            this.f147095e = i14;
            this.f147096f = z14;
        }

        @Override // zs3.InterfaceC88528r
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbstractC65979a<T> get() {
            return this.f147094d.replay(this.f147095e, this.f147096f);
        }
    }

    /* compiled from: ObservableInternalHelper.java */
    /* renamed from: jt3.r1$b */
    public static final class b<T> implements InterfaceC88528r<AbstractC65979a<T>> {

        /* renamed from: d */
        public final AbstractC80849q<T> f147097d;

        /* renamed from: e */
        public final int f147098e;

        /* renamed from: f */
        public final long f147099f;

        /* renamed from: g */
        public final TimeUnit f147100g;

        /* renamed from: h */
        public final AbstractC80857y f147101h;

        /* renamed from: i */
        public final boolean f147102i;

        public b(AbstractC80849q<T> abstractC80849q, int i14, long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y, boolean z14) {
            this.f147097d = abstractC80849q;
            this.f147098e = i14;
            this.f147099f = j14;
            this.f147100g = timeUnit;
            this.f147101h = abstractC80857y;
            this.f147102i = z14;
        }

        @Override // zs3.InterfaceC88528r
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbstractC65979a<T> get() {
            return this.f147097d.replay(this.f147098e, this.f147099f, this.f147100g, this.f147101h, this.f147102i);
        }
    }

    /* compiled from: ObservableInternalHelper.java */
    /* renamed from: jt3.r1$c */
    public static final class c<T, U> implements InterfaceC88525o<T, InterfaceC80854v<U>> {

        /* renamed from: d */
        public final InterfaceC88525o<? super T, ? extends Iterable<? extends U>> f147103d;

        public c(InterfaceC88525o<? super T, ? extends Iterable<? extends U>> interfaceC88525o) {
            this.f147103d = interfaceC88525o;
        }

        @Override // zs3.InterfaceC88525o
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public InterfaceC80854v<U> apply(T t14) throws Throwable {
            Iterable<? extends U> iterableApply = this.f147103d.apply(t14);
            Objects.requireNonNull(iterableApply, "The mapper returned a null Iterable");
            return new C38028g1(iterableApply);
        }
    }

    /* compiled from: ObservableInternalHelper.java */
    /* renamed from: jt3.r1$d */
    public static final class d<U, R, T> implements InterfaceC88525o<U, R> {

        /* renamed from: d */
        public final InterfaceC88513c<? super T, ? super U, ? extends R> f147104d;

        /* renamed from: e */
        public final T f147105e;

        public d(InterfaceC88513c<? super T, ? super U, ? extends R> interfaceC88513c, T t14) {
            this.f147104d = interfaceC88513c;
            this.f147105e = t14;
        }

        @Override // zs3.InterfaceC88525o
        public R apply(U u14) throws Throwable {
            return this.f147104d.apply(this.f147105e, u14);
        }
    }

    /* compiled from: ObservableInternalHelper.java */
    /* renamed from: jt3.r1$e */
    public static final class e<T, R, U> implements InterfaceC88525o<T, InterfaceC80854v<R>> {

        /* renamed from: d */
        public final InterfaceC88513c<? super T, ? super U, ? extends R> f147106d;

        /* renamed from: e */
        public final InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends U>> f147107e;

        public e(InterfaceC88513c<? super T, ? super U, ? extends R> interfaceC88513c, InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends U>> interfaceC88525o) {
            this.f147106d = interfaceC88513c;
            this.f147107e = interfaceC88525o;
        }

        @Override // zs3.InterfaceC88525o
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public InterfaceC80854v<R> apply(T t14) throws Throwable {
            InterfaceC80854v<? extends U> interfaceC80854vApply = this.f147107e.apply(t14);
            Objects.requireNonNull(interfaceC80854vApply, "The mapper returned a null ObservableSource");
            return new C38135z1(interfaceC80854vApply, new d(this.f147106d, t14));
        }
    }

    /* compiled from: ObservableInternalHelper.java */
    /* renamed from: jt3.r1$f */
    public static final class f<T, U> implements InterfaceC88525o<T, InterfaceC80854v<T>> {

        /* renamed from: d */
        public final InterfaceC88525o<? super T, ? extends InterfaceC80854v<U>> f147108d;

        public f(InterfaceC88525o<? super T, ? extends InterfaceC80854v<U>> interfaceC88525o) {
            this.f147108d = interfaceC88525o;
        }

        @Override // zs3.InterfaceC88525o
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public InterfaceC80854v<T> apply(T t14) throws Throwable {
            InterfaceC80854v<U> interfaceC80854vApply = this.f147108d.apply(t14);
            Objects.requireNonNull(interfaceC80854vApply, "The itemDelay returned a null ObservableSource");
            return new C38096r3(interfaceC80854vApply, 1L).map(C7014a.m29907l(t14)).defaultIfEmpty(t14);
        }
    }

    /* compiled from: ObservableInternalHelper.java */
    /* renamed from: jt3.r1$g */
    public static final class g<T> implements InterfaceC88511a {

        /* renamed from: d */
        public final InterfaceC80856x<T> f147109d;

        public g(InterfaceC80856x<T> interfaceC80856x) {
            this.f147109d = interfaceC80856x;
        }

        @Override // zs3.InterfaceC88511a
        public void run() {
            this.f147109d.onComplete();
        }
    }

    /* compiled from: ObservableInternalHelper.java */
    /* renamed from: jt3.r1$h */
    public static final class h<T> implements InterfaceC88517g<Throwable> {

        /* renamed from: d */
        public final InterfaceC80856x<T> f147110d;

        public h(InterfaceC80856x<T> interfaceC80856x) {
            this.f147110d = interfaceC80856x;
        }

        @Override // zs3.InterfaceC88517g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th4) {
            this.f147110d.onError(th4);
        }
    }

    /* compiled from: ObservableInternalHelper.java */
    /* renamed from: jt3.r1$i */
    public static final class i<T> implements InterfaceC88517g<T> {

        /* renamed from: d */
        public final InterfaceC80856x<T> f147111d;

        public i(InterfaceC80856x<T> interfaceC80856x) {
            this.f147111d = interfaceC80856x;
        }

        @Override // zs3.InterfaceC88517g
        public void accept(T t14) {
            this.f147111d.onNext(t14);
        }
    }

    /* compiled from: ObservableInternalHelper.java */
    /* renamed from: jt3.r1$j */
    public static final class j<T> implements InterfaceC88528r<AbstractC65979a<T>> {

        /* renamed from: d */
        public final AbstractC80849q<T> f147112d;

        public j(AbstractC80849q<T> abstractC80849q) {
            this.f147112d = abstractC80849q;
        }

        @Override // zs3.InterfaceC88528r
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbstractC65979a<T> get() {
            return this.f147112d.replay();
        }
    }

    /* compiled from: ObservableInternalHelper.java */
    /* renamed from: jt3.r1$k */
    public static final class k<T, S> implements InterfaceC88513c<S, InterfaceC80837e<T>, S> {

        /* renamed from: a */
        public final InterfaceC88512b<S, InterfaceC80837e<T>> f147113a;

        public k(InterfaceC88512b<S, InterfaceC80837e<T>> interfaceC88512b) {
            this.f147113a = interfaceC88512b;
        }

        @Override // zs3.InterfaceC88513c
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public S apply(S s14, InterfaceC80837e<T> interfaceC80837e) throws Throwable {
            this.f147113a.accept(s14, interfaceC80837e);
            return s14;
        }
    }

    /* compiled from: ObservableInternalHelper.java */
    /* renamed from: jt3.r1$l */
    public static final class l<T, S> implements InterfaceC88513c<S, InterfaceC80837e<T>, S> {

        /* renamed from: a */
        public final InterfaceC88517g<InterfaceC80837e<T>> f147114a;

        public l(InterfaceC88517g<InterfaceC80837e<T>> interfaceC88517g) {
            this.f147114a = interfaceC88517g;
        }

        @Override // zs3.InterfaceC88513c
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public S apply(S s14, InterfaceC80837e<T> interfaceC80837e) throws Throwable {
            this.f147114a.accept(interfaceC80837e);
            return s14;
        }
    }

    /* compiled from: ObservableInternalHelper.java */
    /* renamed from: jt3.r1$m */
    public static final class m<T> implements InterfaceC88528r<AbstractC65979a<T>> {

        /* renamed from: d */
        public final AbstractC80849q<T> f147115d;

        /* renamed from: e */
        public final long f147116e;

        /* renamed from: f */
        public final TimeUnit f147117f;

        /* renamed from: g */
        public final AbstractC80857y f147118g;

        /* renamed from: h */
        public final boolean f147119h;

        public m(AbstractC80849q<T> abstractC80849q, long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y, boolean z14) {
            this.f147115d = abstractC80849q;
            this.f147116e = j14;
            this.f147117f = timeUnit;
            this.f147118g = abstractC80857y;
            this.f147119h = z14;
        }

        @Override // zs3.InterfaceC88528r
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbstractC65979a<T> get() {
            return this.f147115d.replay(this.f147116e, this.f147117f, this.f147118g, this.f147119h);
        }
    }

    /* renamed from: a */
    public static <T, U> InterfaceC88525o<T, InterfaceC80854v<U>> m114142a(InterfaceC88525o<? super T, ? extends Iterable<? extends U>> interfaceC88525o) {
        return new c(interfaceC88525o);
    }

    /* renamed from: b */
    public static <T, U, R> InterfaceC88525o<T, InterfaceC80854v<R>> m114143b(InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends U>> interfaceC88525o, InterfaceC88513c<? super T, ? super U, ? extends R> interfaceC88513c) {
        return new e(interfaceC88513c, interfaceC88525o);
    }

    /* renamed from: c */
    public static <T, U> InterfaceC88525o<T, InterfaceC80854v<T>> m114144c(InterfaceC88525o<? super T, ? extends InterfaceC80854v<U>> interfaceC88525o) {
        return new f(interfaceC88525o);
    }

    /* renamed from: d */
    public static <T> InterfaceC88511a m114145d(InterfaceC80856x<T> interfaceC80856x) {
        return new g(interfaceC80856x);
    }

    /* renamed from: e */
    public static <T> InterfaceC88517g<Throwable> m114146e(InterfaceC80856x<T> interfaceC80856x) {
        return new h(interfaceC80856x);
    }

    /* renamed from: f */
    public static <T> InterfaceC88517g<T> m114147f(InterfaceC80856x<T> interfaceC80856x) {
        return new i(interfaceC80856x);
    }

    /* renamed from: g */
    public static <T> InterfaceC88528r<AbstractC65979a<T>> m114148g(AbstractC80849q<T> abstractC80849q) {
        return new j(abstractC80849q);
    }

    /* renamed from: h */
    public static <T> InterfaceC88528r<AbstractC65979a<T>> m114149h(AbstractC80849q<T> abstractC80849q, int i14, long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y, boolean z14) {
        return new b(abstractC80849q, i14, j14, timeUnit, abstractC80857y, z14);
    }

    /* renamed from: i */
    public static <T> InterfaceC88528r<AbstractC65979a<T>> m114150i(AbstractC80849q<T> abstractC80849q, int i14, boolean z14) {
        return new a(abstractC80849q, i14, z14);
    }

    /* renamed from: j */
    public static <T> InterfaceC88528r<AbstractC65979a<T>> m114151j(AbstractC80849q<T> abstractC80849q, long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y, boolean z14) {
        return new m(abstractC80849q, j14, timeUnit, abstractC80857y, z14);
    }

    /* renamed from: k */
    public static <T, S> InterfaceC88513c<S, InterfaceC80837e<T>, S> m114152k(InterfaceC88512b<S, InterfaceC80837e<T>> interfaceC88512b) {
        return new k(interfaceC88512b);
    }

    /* renamed from: l */
    public static <T, S> InterfaceC88513c<S, InterfaceC80837e<T>, S> m114153l(InterfaceC88517g<InterfaceC80837e<T>> interfaceC88517g) {
        return new l(interfaceC88517g);
    }
}
