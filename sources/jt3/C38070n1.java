package jt3;

import at3.EnumC5403c;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import pt3.C60986j;
import st3.C69718i;
import tt3.C74134a;
import vt3.C78336f;
import ws3.AbstractC80849q;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88513c;
import zs3.InterfaceC88525o;

/* compiled from: ObservableGroupJoin.java */
/* renamed from: jt3.n1 */
/* loaded from: classes11.dex */
public final class C38070n1<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AbstractC37990a<TLeft, R> {

    /* renamed from: e */
    public final InterfaceC80854v<? extends TRight> f146860e;

    /* renamed from: f */
    public final InterfaceC88525o<? super TLeft, ? extends InterfaceC80854v<TLeftEnd>> f146861f;

    /* renamed from: g */
    public final InterfaceC88525o<? super TRight, ? extends InterfaceC80854v<TRightEnd>> f146862g;

    /* renamed from: h */
    public final InterfaceC88513c<? super TLeft, ? super AbstractC80849q<TRight>, ? extends R> f146863h;

    /* compiled from: ObservableGroupJoin.java */
    /* renamed from: jt3.n1$a */
    public static final class a<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements InterfaceC83962c, b {
        private static final long serialVersionUID = -6071216598687999801L;

        /* renamed from: d */
        public final InterfaceC80856x<? super R> f146868d;

        /* renamed from: j */
        public final InterfaceC88525o<? super TLeft, ? extends InterfaceC80854v<TLeftEnd>> f146874j;

        /* renamed from: k */
        public final InterfaceC88525o<? super TRight, ? extends InterfaceC80854v<TRightEnd>> f146875k;

        /* renamed from: l */
        public final InterfaceC88513c<? super TLeft, ? super AbstractC80849q<TRight>, ? extends R> f146876l;

        /* renamed from: n */
        public int f146878n;

        /* renamed from: o */
        public int f146879o;

        /* renamed from: p */
        public volatile boolean f146880p;

        /* renamed from: q */
        public static final Integer f146864q = 1;

        /* renamed from: r */
        public static final Integer f146865r = 2;

        /* renamed from: s */
        public static final Integer f146866s = 3;

        /* renamed from: t */
        public static final Integer f146867t = 4;

        /* renamed from: f */
        public final C83961b f146870f = new C83961b();

        /* renamed from: e */
        public final C69718i<Object> f146869e = new C69718i<>(AbstractC80849q.bufferSize());

        /* renamed from: g */
        public final Map<Integer, C78336f<TRight>> f146871g = new LinkedHashMap();

        /* renamed from: h */
        public final Map<Integer, TRight> f146872h = new LinkedHashMap();

        /* renamed from: i */
        public final AtomicReference<Throwable> f146873i = new AtomicReference<>();

        /* renamed from: m */
        public final AtomicInteger f146877m = new AtomicInteger(2);

        public a(InterfaceC80856x<? super R> interfaceC80856x, InterfaceC88525o<? super TLeft, ? extends InterfaceC80854v<TLeftEnd>> interfaceC88525o, InterfaceC88525o<? super TRight, ? extends InterfaceC80854v<TRightEnd>> interfaceC88525o2, InterfaceC88513c<? super TLeft, ? super AbstractC80849q<TRight>, ? extends R> interfaceC88513c) {
            this.f146868d = interfaceC80856x;
            this.f146874j = interfaceC88525o;
            this.f146875k = interfaceC88525o2;
            this.f146876l = interfaceC88513c;
        }

        @Override // jt3.C38070n1.b
        /* renamed from: a */
        public void mo114102a(Throwable th4) {
            if (!C60986j.m190453a(this.f146873i, th4)) {
                C74134a.m233755t(th4);
            } else {
                this.f146877m.decrementAndGet();
                m114108g();
            }
        }

        @Override // jt3.C38070n1.b
        /* renamed from: b */
        public void mo114103b(Throwable th4) {
            if (C60986j.m190453a(this.f146873i, th4)) {
                m114108g();
            } else {
                C74134a.m233755t(th4);
            }
        }

        @Override // jt3.C38070n1.b
        /* renamed from: c */
        public void mo114104c(d dVar) {
            this.f146870f.mo25120c(dVar);
            this.f146877m.decrementAndGet();
            m114108g();
        }

        @Override // jt3.C38070n1.b
        /* renamed from: d */
        public void mo114105d(boolean z14, c cVar) {
            synchronized (this) {
                try {
                    this.f146869e.m217690m(z14 ? f146866s : f146867t, cVar);
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            m114108g();
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            if (this.f146880p) {
                return;
            }
            this.f146880p = true;
            m114107f();
            if (getAndIncrement() == 0) {
                this.f146869e.clear();
            }
        }

        @Override // jt3.C38070n1.b
        /* renamed from: e */
        public void mo114106e(boolean z14, Object obj) {
            synchronized (this) {
                try {
                    this.f146869e.m217690m(z14 ? f146864q : f146865r, obj);
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            m114108g();
        }

        /* renamed from: f */
        public void m114107f() {
            this.f146870f.dispose();
        }

        /* renamed from: g */
        public void m114108g() {
            if (getAndIncrement() != 0) {
                return;
            }
            C69718i<?> c69718i = this.f146869e;
            InterfaceC80856x<? super R> interfaceC80856x = this.f146868d;
            int iAddAndGet = 1;
            while (!this.f146880p) {
                if (this.f146873i.get() != null) {
                    c69718i.clear();
                    m114107f();
                    m114109h(interfaceC80856x);
                    return;
                }
                boolean z14 = this.f146877m.get() == 0;
                Integer num = (Integer) c69718i.poll();
                boolean z15 = num == null;
                if (z14 && z15) {
                    Iterator<C78336f<TRight>> it = this.f146871g.values().iterator();
                    while (it.hasNext()) {
                        it.next().onComplete();
                    }
                    this.f146871g.clear();
                    this.f146872h.clear();
                    this.f146870f.dispose();
                    interfaceC80856x.onComplete();
                    return;
                }
                if (z15) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    Object objPoll = c69718i.poll();
                    if (num == f146864q) {
                        C78336f c78336fM246072b = C78336f.m246072b();
                        int i14 = this.f146878n;
                        this.f146878n = i14 + 1;
                        this.f146871g.put(Integer.valueOf(i14), c78336fM246072b);
                        try {
                            InterfaceC80854v interfaceC80854vApply = this.f146874j.apply(objPoll);
                            Objects.requireNonNull(interfaceC80854vApply, "The leftEnd returned a null ObservableSource");
                            InterfaceC80854v interfaceC80854v = interfaceC80854vApply;
                            c cVar = new c(this, true, i14);
                            this.f146870f.mo25118a(cVar);
                            interfaceC80854v.subscribe(cVar);
                            if (this.f146873i.get() != null) {
                                c69718i.clear();
                                m114107f();
                                m114109h(interfaceC80856x);
                                return;
                            }
                            try {
                                R rApply = this.f146876l.apply(objPoll, c78336fM246072b);
                                Objects.requireNonNull(rApply, "The resultSelector returned a null value");
                                interfaceC80856x.onNext(rApply);
                                Iterator<TRight> it4 = this.f146872h.values().iterator();
                                while (it4.hasNext()) {
                                    c78336fM246072b.onNext(it4.next());
                                }
                            } catch (Throwable th4) {
                                m114110j(th4, interfaceC80856x, c69718i);
                                return;
                            }
                        } catch (Throwable th5) {
                            m114110j(th5, interfaceC80856x, c69718i);
                            return;
                        }
                    } else if (num == f146865r) {
                        int i15 = this.f146879o;
                        this.f146879o = i15 + 1;
                        this.f146872h.put(Integer.valueOf(i15), objPoll);
                        try {
                            InterfaceC80854v interfaceC80854vApply2 = this.f146875k.apply(objPoll);
                            Objects.requireNonNull(interfaceC80854vApply2, "The rightEnd returned a null ObservableSource");
                            InterfaceC80854v interfaceC80854v2 = interfaceC80854vApply2;
                            c cVar2 = new c(this, false, i15);
                            this.f146870f.mo25118a(cVar2);
                            interfaceC80854v2.subscribe(cVar2);
                            if (this.f146873i.get() != null) {
                                c69718i.clear();
                                m114107f();
                                m114109h(interfaceC80856x);
                                return;
                            } else {
                                Iterator<C78336f<TRight>> it5 = this.f146871g.values().iterator();
                                while (it5.hasNext()) {
                                    it5.next().onNext(objPoll);
                                }
                            }
                        } catch (Throwable th6) {
                            m114110j(th6, interfaceC80856x, c69718i);
                            return;
                        }
                    } else if (num == f146866s) {
                        c cVar3 = (c) objPoll;
                        C78336f<TRight> c78336fRemove = this.f146871g.remove(Integer.valueOf(cVar3.f146883f));
                        this.f146870f.mo25119b(cVar3);
                        if (c78336fRemove != null) {
                            c78336fRemove.onComplete();
                        }
                    } else {
                        c cVar4 = (c) objPoll;
                        this.f146872h.remove(Integer.valueOf(cVar4.f146883f));
                        this.f146870f.mo25119b(cVar4);
                    }
                }
            }
            c69718i.clear();
        }

        /* renamed from: h */
        public void m114109h(InterfaceC80856x<?> interfaceC80856x) {
            Throwable thM190457e = C60986j.m190457e(this.f146873i);
            Iterator<C78336f<TRight>> it = this.f146871g.values().iterator();
            while (it.hasNext()) {
                it.next().onError(thM190457e);
            }
            this.f146871g.clear();
            this.f146872h.clear();
            interfaceC80856x.onError(thM190457e);
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f146880p;
        }

        /* renamed from: j */
        public void m114110j(Throwable th4, InterfaceC80856x<?> interfaceC80856x, C69718i<?> c69718i) {
            C86095a.m270326b(th4);
            C60986j.m190453a(this.f146873i, th4);
            c69718i.clear();
            m114107f();
            m114109h(interfaceC80856x);
        }
    }

    /* compiled from: ObservableGroupJoin.java */
    /* renamed from: jt3.n1$b */
    public interface b {
        /* renamed from: a */
        void mo114102a(Throwable th4);

        /* renamed from: b */
        void mo114103b(Throwable th4);

        /* renamed from: c */
        void mo114104c(d dVar);

        /* renamed from: d */
        void mo114105d(boolean z14, c cVar);

        /* renamed from: e */
        void mo114106e(boolean z14, Object obj);
    }

    /* compiled from: ObservableGroupJoin.java */
    /* renamed from: jt3.n1$c */
    public static final class c extends AtomicReference<InterfaceC83962c> implements InterfaceC80856x<Object>, InterfaceC83962c {
        private static final long serialVersionUID = 1883890389173668373L;

        /* renamed from: d */
        public final b f146881d;

        /* renamed from: e */
        public final boolean f146882e;

        /* renamed from: f */
        public final int f146883f;

        public c(b bVar, boolean z14, int i14) {
            this.f146881d = bVar;
            this.f146882e = z14;
            this.f146883f = i14;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            EnumC5403c.m25104a(this);
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return EnumC5403c.m25105b(get());
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f146881d.mo114105d(this.f146882e, this);
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            this.f146881d.mo114103b(th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(Object obj) {
            if (EnumC5403c.m25104a(this)) {
                this.f146881d.mo114105d(this.f146882e, this);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            EnumC5403c.m25109s(this, interfaceC83962c);
        }
    }

    /* compiled from: ObservableGroupJoin.java */
    /* renamed from: jt3.n1$d */
    public static final class d extends AtomicReference<InterfaceC83962c> implements InterfaceC80856x<Object>, InterfaceC83962c {
        private static final long serialVersionUID = 1883890389173668373L;

        /* renamed from: d */
        public final b f146884d;

        /* renamed from: e */
        public final boolean f146885e;

        public d(b bVar, boolean z14) {
            this.f146884d = bVar;
            this.f146885e = z14;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            EnumC5403c.m25104a(this);
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return EnumC5403c.m25105b(get());
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f146884d.mo114104c(this);
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            this.f146884d.mo114102a(th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(Object obj) {
            this.f146884d.mo114106e(this.f146885e, obj);
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            EnumC5403c.m25109s(this, interfaceC83962c);
        }
    }

    public C38070n1(InterfaceC80854v<TLeft> interfaceC80854v, InterfaceC80854v<? extends TRight> interfaceC80854v2, InterfaceC88525o<? super TLeft, ? extends InterfaceC80854v<TLeftEnd>> interfaceC88525o, InterfaceC88525o<? super TRight, ? extends InterfaceC80854v<TRightEnd>> interfaceC88525o2, InterfaceC88513c<? super TLeft, ? super AbstractC80849q<TRight>, ? extends R> interfaceC88513c) {
        super(interfaceC80854v);
        this.f146860e = interfaceC80854v2;
        this.f146861f = interfaceC88525o;
        this.f146862g = interfaceC88525o2;
        this.f146863h = interfaceC88513c;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super R> interfaceC80856x) {
        a aVar = new a(interfaceC80856x, this.f146861f, this.f146862g, this.f146863h);
        interfaceC80856x.onSubscribe(aVar);
        d dVar = new d(aVar, true);
        aVar.f146870f.mo25118a(dVar);
        d dVar2 = new d(aVar, false);
        aVar.f146870f.mo25118a(dVar2);
        this.f146232d.subscribe(dVar);
        this.f146860e.subscribe(dVar2);
    }
}
