package jt3;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import jt3.C38070n1;
import pt3.C60986j;
import st3.C69718i;
import tt3.C74134a;
import ws3.AbstractC80849q;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88513c;
import zs3.InterfaceC88525o;

/* compiled from: ObservableJoin.java */
/* renamed from: jt3.u1 */
/* loaded from: classes11.dex */
public final class C38110u1<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AbstractC37990a<TLeft, R> {

    /* renamed from: e */
    public final InterfaceC80854v<? extends TRight> f147242e;

    /* renamed from: f */
    public final InterfaceC88525o<? super TLeft, ? extends InterfaceC80854v<TLeftEnd>> f147243f;

    /* renamed from: g */
    public final InterfaceC88525o<? super TRight, ? extends InterfaceC80854v<TRightEnd>> f147244g;

    /* renamed from: h */
    public final InterfaceC88513c<? super TLeft, ? super TRight, ? extends R> f147245h;

    /* compiled from: ObservableJoin.java */
    /* renamed from: jt3.u1$a */
    public static final class a<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements InterfaceC83962c, C38070n1.b {
        private static final long serialVersionUID = -6071216598687999801L;

        /* renamed from: d */
        public final InterfaceC80856x<? super R> f147250d;

        /* renamed from: j */
        public final InterfaceC88525o<? super TLeft, ? extends InterfaceC80854v<TLeftEnd>> f147256j;

        /* renamed from: k */
        public final InterfaceC88525o<? super TRight, ? extends InterfaceC80854v<TRightEnd>> f147257k;

        /* renamed from: l */
        public final InterfaceC88513c<? super TLeft, ? super TRight, ? extends R> f147258l;

        /* renamed from: n */
        public int f147260n;

        /* renamed from: o */
        public int f147261o;

        /* renamed from: p */
        public volatile boolean f147262p;

        /* renamed from: q */
        public static final Integer f147246q = 1;

        /* renamed from: r */
        public static final Integer f147247r = 2;

        /* renamed from: s */
        public static final Integer f147248s = 3;

        /* renamed from: t */
        public static final Integer f147249t = 4;

        /* renamed from: f */
        public final C83961b f147252f = new C83961b();

        /* renamed from: e */
        public final C69718i<Object> f147251e = new C69718i<>(AbstractC80849q.bufferSize());

        /* renamed from: g */
        public final Map<Integer, TLeft> f147253g = new LinkedHashMap();

        /* renamed from: h */
        public final Map<Integer, TRight> f147254h = new LinkedHashMap();

        /* renamed from: i */
        public final AtomicReference<Throwable> f147255i = new AtomicReference<>();

        /* renamed from: m */
        public final AtomicInteger f147259m = new AtomicInteger(2);

        public a(InterfaceC80856x<? super R> interfaceC80856x, InterfaceC88525o<? super TLeft, ? extends InterfaceC80854v<TLeftEnd>> interfaceC88525o, InterfaceC88525o<? super TRight, ? extends InterfaceC80854v<TRightEnd>> interfaceC88525o2, InterfaceC88513c<? super TLeft, ? super TRight, ? extends R> interfaceC88513c) {
            this.f147250d = interfaceC80856x;
            this.f147256j = interfaceC88525o;
            this.f147257k = interfaceC88525o2;
            this.f147258l = interfaceC88513c;
        }

        @Override // jt3.C38070n1.b
        /* renamed from: a */
        public void mo114102a(Throwable th4) {
            if (!C60986j.m190453a(this.f147255i, th4)) {
                C74134a.m233755t(th4);
            } else {
                this.f147259m.decrementAndGet();
                m114190g();
            }
        }

        @Override // jt3.C38070n1.b
        /* renamed from: b */
        public void mo114103b(Throwable th4) {
            if (C60986j.m190453a(this.f147255i, th4)) {
                m114190g();
            } else {
                C74134a.m233755t(th4);
            }
        }

        @Override // jt3.C38070n1.b
        /* renamed from: c */
        public void mo114104c(C38070n1.d dVar) {
            this.f147252f.mo25120c(dVar);
            this.f147259m.decrementAndGet();
            m114190g();
        }

        @Override // jt3.C38070n1.b
        /* renamed from: d */
        public void mo114105d(boolean z14, C38070n1.c cVar) {
            synchronized (this) {
                try {
                    this.f147251e.m217690m(z14 ? f147248s : f147249t, cVar);
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            m114190g();
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            if (this.f147262p) {
                return;
            }
            this.f147262p = true;
            m114189f();
            if (getAndIncrement() == 0) {
                this.f147251e.clear();
            }
        }

        @Override // jt3.C38070n1.b
        /* renamed from: e */
        public void mo114106e(boolean z14, Object obj) {
            synchronized (this) {
                try {
                    this.f147251e.m217690m(z14 ? f147246q : f147247r, obj);
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            m114190g();
        }

        /* renamed from: f */
        public void m114189f() {
            this.f147252f.dispose();
        }

        /* renamed from: g */
        public void m114190g() {
            if (getAndIncrement() != 0) {
                return;
            }
            C69718i<?> c69718i = this.f147251e;
            InterfaceC80856x<? super R> interfaceC80856x = this.f147250d;
            int iAddAndGet = 1;
            while (!this.f147262p) {
                if (this.f147255i.get() != null) {
                    c69718i.clear();
                    m114189f();
                    m114191h(interfaceC80856x);
                    return;
                }
                boolean z14 = this.f147259m.get() == 0;
                Integer num = (Integer) c69718i.poll();
                boolean z15 = num == null;
                if (z14 && z15) {
                    this.f147253g.clear();
                    this.f147254h.clear();
                    this.f147252f.dispose();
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
                    if (num == f147246q) {
                        int i14 = this.f147260n;
                        this.f147260n = i14 + 1;
                        this.f147253g.put(Integer.valueOf(i14), objPoll);
                        try {
                            InterfaceC80854v interfaceC80854vApply = this.f147256j.apply(objPoll);
                            Objects.requireNonNull(interfaceC80854vApply, "The leftEnd returned a null ObservableSource");
                            InterfaceC80854v interfaceC80854v = interfaceC80854vApply;
                            C38070n1.c cVar = new C38070n1.c(this, true, i14);
                            this.f147252f.mo25118a(cVar);
                            interfaceC80854v.subscribe(cVar);
                            if (this.f147255i.get() != null) {
                                c69718i.clear();
                                m114189f();
                                m114191h(interfaceC80856x);
                                return;
                            }
                            Iterator<TRight> it = this.f147254h.values().iterator();
                            while (it.hasNext()) {
                                try {
                                    R rApply = this.f147258l.apply(objPoll, it.next());
                                    Objects.requireNonNull(rApply, "The resultSelector returned a null value");
                                    interfaceC80856x.onNext(rApply);
                                } catch (Throwable th4) {
                                    m114192j(th4, interfaceC80856x, c69718i);
                                    return;
                                }
                            }
                        } catch (Throwable th5) {
                            m114192j(th5, interfaceC80856x, c69718i);
                            return;
                        }
                    } else if (num == f147247r) {
                        int i15 = this.f147261o;
                        this.f147261o = i15 + 1;
                        this.f147254h.put(Integer.valueOf(i15), objPoll);
                        try {
                            InterfaceC80854v interfaceC80854vApply2 = this.f147257k.apply(objPoll);
                            Objects.requireNonNull(interfaceC80854vApply2, "The rightEnd returned a null ObservableSource");
                            InterfaceC80854v interfaceC80854v2 = interfaceC80854vApply2;
                            C38070n1.c cVar2 = new C38070n1.c(this, false, i15);
                            this.f147252f.mo25118a(cVar2);
                            interfaceC80854v2.subscribe(cVar2);
                            if (this.f147255i.get() != null) {
                                c69718i.clear();
                                m114189f();
                                m114191h(interfaceC80856x);
                                return;
                            }
                            Iterator<TLeft> it4 = this.f147253g.values().iterator();
                            while (it4.hasNext()) {
                                try {
                                    R rApply2 = this.f147258l.apply(it4.next(), objPoll);
                                    Objects.requireNonNull(rApply2, "The resultSelector returned a null value");
                                    interfaceC80856x.onNext(rApply2);
                                } catch (Throwable th6) {
                                    m114192j(th6, interfaceC80856x, c69718i);
                                    return;
                                }
                            }
                        } catch (Throwable th7) {
                            m114192j(th7, interfaceC80856x, c69718i);
                            return;
                        }
                    } else if (num == f147248s) {
                        C38070n1.c cVar3 = (C38070n1.c) objPoll;
                        this.f147253g.remove(Integer.valueOf(cVar3.f146883f));
                        this.f147252f.mo25119b(cVar3);
                    } else {
                        C38070n1.c cVar4 = (C38070n1.c) objPoll;
                        this.f147254h.remove(Integer.valueOf(cVar4.f146883f));
                        this.f147252f.mo25119b(cVar4);
                    }
                }
            }
            c69718i.clear();
        }

        /* renamed from: h */
        public void m114191h(InterfaceC80856x<?> interfaceC80856x) {
            Throwable thM190457e = C60986j.m190457e(this.f147255i);
            this.f147253g.clear();
            this.f147254h.clear();
            interfaceC80856x.onError(thM190457e);
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f147262p;
        }

        /* renamed from: j */
        public void m114192j(Throwable th4, InterfaceC80856x<?> interfaceC80856x, C69718i<?> c69718i) {
            C86095a.m270326b(th4);
            C60986j.m190453a(this.f147255i, th4);
            c69718i.clear();
            m114189f();
            m114191h(interfaceC80856x);
        }
    }

    public C38110u1(InterfaceC80854v<TLeft> interfaceC80854v, InterfaceC80854v<? extends TRight> interfaceC80854v2, InterfaceC88525o<? super TLeft, ? extends InterfaceC80854v<TLeftEnd>> interfaceC88525o, InterfaceC88525o<? super TRight, ? extends InterfaceC80854v<TRightEnd>> interfaceC88525o2, InterfaceC88513c<? super TLeft, ? super TRight, ? extends R> interfaceC88513c) {
        super(interfaceC80854v);
        this.f147242e = interfaceC80854v2;
        this.f147243f = interfaceC88525o;
        this.f147244g = interfaceC88525o2;
        this.f147245h = interfaceC88513c;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super R> interfaceC80856x) {
        a aVar = new a(interfaceC80856x, this.f147243f, this.f147244g, this.f147245h);
        interfaceC80856x.onSubscribe(aVar);
        C38070n1.d dVar = new C38070n1.d(aVar, true);
        aVar.f147252f.mo25118a(dVar);
        C38070n1.d dVar2 = new C38070n1.d(aVar, false);
        aVar.f147252f.mo25118a(dVar2);
        this.f146232d.subscribe(dVar);
        this.f147242e.subscribe(dVar2);
    }
}
