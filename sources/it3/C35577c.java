package it3;

import at3.EnumC5403c;
import java.util.concurrent.atomic.AtomicReference;
import pt3.EnumC60985i;
import ws3.AbstractC80849q;
import ws3.InterfaceC80843k;
import ws3.InterfaceC80844l;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88525o;

/* compiled from: ObservableConcatMapMaybe.java */
/* renamed from: it3.c */
/* loaded from: classes11.dex */
public final class C35577c<T, R> extends AbstractC80849q<R> {

    /* renamed from: d */
    public final AbstractC80849q<T> f135949d;

    /* renamed from: e */
    public final InterfaceC88525o<? super T, ? extends InterfaceC80844l<? extends R>> f135950e;

    /* renamed from: f */
    public final EnumC60985i f135951f;

    /* renamed from: g */
    public final int f135952g;

    /* compiled from: ObservableConcatMapMaybe.java */
    /* renamed from: it3.c$a */
    public static final class a<T, R> extends AbstractC35575a<T> {
        private static final long serialVersionUID = -9140123220065488293L;

        /* renamed from: k */
        public final InterfaceC80856x<? super R> f135953k;

        /* renamed from: l */
        public final InterfaceC88525o<? super T, ? extends InterfaceC80844l<? extends R>> f135954l;

        /* renamed from: m */
        public final C89811a<R> f135955m;

        /* renamed from: n */
        public R f135956n;

        /* renamed from: o */
        public volatile int f135957o;

        /* compiled from: ObservableConcatMapMaybe.java */
        /* renamed from: it3.c$a$a, reason: collision with other inner class name */
        public static final class C89811a<R> extends AtomicReference<InterfaceC83962c> implements InterfaceC80843k<R> {
            private static final long serialVersionUID = -3051469169682093892L;

            /* renamed from: d */
            public final a<?, R> f135958d;

            public C89811a(a<?, R> aVar) {
                this.f135958d = aVar;
            }

            /* renamed from: a */
            public void m106216a() {
                EnumC5403c.m25104a(this);
            }

            @Override // ws3.InterfaceC80843k
            public void onComplete() {
                this.f135958d.m106213e();
            }

            @Override // ws3.InterfaceC80843k
            public void onError(Throwable th4) {
                this.f135958d.m106214f(th4);
            }

            @Override // ws3.InterfaceC80843k
            public void onSubscribe(InterfaceC83962c interfaceC83962c) {
                EnumC5403c.m25106p(this, interfaceC83962c);
            }

            @Override // ws3.InterfaceC80843k
            public void onSuccess(R r14) {
                this.f135958d.m106215g(r14);
            }
        }

        public a(InterfaceC80856x<? super R> interfaceC80856x, InterfaceC88525o<? super T, ? extends InterfaceC80844l<? extends R>> interfaceC88525o, int i14, EnumC60985i enumC60985i) {
            super(i14, enumC60985i);
            this.f135953k = interfaceC80856x;
            this.f135954l = interfaceC88525o;
            this.f135955m = new C89811a<>(this);
        }

        @Override // it3.AbstractC35575a
        /* renamed from: a */
        public void mo106206a() {
            this.f135956n = null;
        }

        @Override // it3.AbstractC35575a
        /* renamed from: b */
        public void mo106207b() {
            this.f135955m.m106216a();
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0030, code lost:
        
            r2.clear();
            r10.f135956n = null;
            r3.m190441g(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0038, code lost:
        
            return;
         */
        @Override // it3.AbstractC35575a
        /* renamed from: c */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void mo106208c() {
            /*
                r10 = this;
                int r0 = r10.getAndIncrement()
                if (r0 == 0) goto L8
                goto L9f
            L8:
                ws3.x<? super R> r0 = r10.f135953k
                pt3.i r1 = r10.f135935f
                st3.g<T> r2 = r10.f135936g
                pt3.c r3 = r10.f135933d
                r4 = 1
                r5 = r4
            L12:
                boolean r6 = r10.f135939j
                r7 = 0
                if (r6 == 0) goto L1e
                r2.clear()
                r10.f135956n = r7
                goto L98
            L1e:
                int r6 = r10.f135957o
                java.lang.Object r8 = r3.get()
                if (r8 == 0) goto L39
                pt3.i r8 = pt3.EnumC60985i.IMMEDIATE
                if (r1 == r8) goto L30
                pt3.i r8 = pt3.EnumC60985i.BOUNDARY
                if (r1 != r8) goto L39
                if (r6 != 0) goto L39
            L30:
                r2.clear()
                r10.f135956n = r7
                r3.m190441g(r0)
                return
            L39:
                r8 = 0
                if (r6 != 0) goto L8a
                boolean r6 = r10.f135938i
                java.lang.Object r7 = r2.poll()     // Catch: java.lang.Throwable -> L78
                if (r7 != 0) goto L45
                r8 = r4
            L45:
                if (r6 == 0) goto L4d
                if (r8 == 0) goto L4d
                r3.m190441g(r0)
                return
            L4d:
                if (r8 == 0) goto L50
                goto L98
            L50:
                zs3.o<? super T, ? extends ws3.l<? extends R>> r6 = r10.f135954l     // Catch: java.lang.Throwable -> L65
                java.lang.Object r6 = r6.apply(r7)     // Catch: java.lang.Throwable -> L65
                java.lang.String r7 = "The mapper returned a null MaybeSource"
                java.util.Objects.requireNonNull(r6, r7)     // Catch: java.lang.Throwable -> L65
                ws3.l r6 = (ws3.InterfaceC80844l) r6     // Catch: java.lang.Throwable -> L65
                r10.f135957o = r4
                it3.c$a$a<R> r7 = r10.f135955m
                r6.mo255813a(r7)
                goto L98
            L65:
                r1 = move-exception
                ys3.C86095a.m270326b(r1)
                xs3.c r10 = r10.f135937h
                r10.dispose()
                r2.clear()
                r3.m190437c(r1)
                r3.m190441g(r0)
                return
            L78:
                r1 = move-exception
                ys3.C86095a.m270326b(r1)
                r10.f135939j = r4
                xs3.c r10 = r10.f135937h
                r10.dispose()
                r3.m190437c(r1)
                r3.m190441g(r0)
                return
            L8a:
                r9 = 2
                if (r6 != r9) goto L98
                R r6 = r10.f135956n
                r10.f135956n = r7
                r0.onNext(r6)
                r10.f135957o = r8
                goto L12
            L98:
                int r5 = -r5
                int r5 = r10.addAndGet(r5)
                if (r5 != 0) goto L12
            L9f:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: it3.C35577c.a.mo106208c():void");
        }

        @Override // it3.AbstractC35575a
        /* renamed from: d */
        public void mo106209d() {
            this.f135953k.onSubscribe(this);
        }

        /* renamed from: e */
        public void m106213e() {
            this.f135957o = 0;
            mo106208c();
        }

        /* renamed from: f */
        public void m106214f(Throwable th4) {
            if (this.f135933d.m190437c(th4)) {
                if (this.f135935f != EnumC60985i.END) {
                    this.f135937h.dispose();
                }
                this.f135957o = 0;
                mo106208c();
            }
        }

        /* renamed from: g */
        public void m106215g(R r14) {
            this.f135956n = r14;
            this.f135957o = 2;
            mo106208c();
        }
    }

    public C35577c(AbstractC80849q<T> abstractC80849q, InterfaceC88525o<? super T, ? extends InterfaceC80844l<? extends R>> interfaceC88525o, EnumC60985i enumC60985i, int i14) {
        this.f135949d = abstractC80849q;
        this.f135950e = interfaceC88525o;
        this.f135951f = enumC60985i;
        this.f135952g = i14;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super R> interfaceC80856x) {
        if (C35582h.m106234b(this.f135949d, this.f135950e, interfaceC80856x)) {
            return;
        }
        this.f135949d.subscribe(new a(interfaceC80856x, this.f135950e, this.f135952g, this.f135951f));
    }
}
