package it3;

import at3.EnumC5403c;
import java.util.concurrent.atomic.AtomicReference;
import pt3.EnumC60985i;
import ws3.AbstractC80849q;
import ws3.InterfaceC80832a0;
import ws3.InterfaceC80834b0;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88525o;

/* compiled from: ObservableConcatMapSingle.java */
/* renamed from: it3.d */
/* loaded from: classes11.dex */
public final class C35578d<T, R> extends AbstractC80849q<R> {

    /* renamed from: d */
    public final InterfaceC80854v<T> f135959d;

    /* renamed from: e */
    public final InterfaceC88525o<? super T, ? extends InterfaceC80834b0<? extends R>> f135960e;

    /* renamed from: f */
    public final EnumC60985i f135961f;

    /* renamed from: g */
    public final int f135962g;

    /* compiled from: ObservableConcatMapSingle.java */
    /* renamed from: it3.d$a */
    public static final class a<T, R> extends AbstractC35575a<T> {
        private static final long serialVersionUID = -9140123220065488293L;

        /* renamed from: k */
        public final InterfaceC80856x<? super R> f135963k;

        /* renamed from: l */
        public final InterfaceC88525o<? super T, ? extends InterfaceC80834b0<? extends R>> f135964l;

        /* renamed from: m */
        public final C89812a<R> f135965m;

        /* renamed from: n */
        public R f135966n;

        /* renamed from: o */
        public volatile int f135967o;

        /* compiled from: ObservableConcatMapSingle.java */
        /* renamed from: it3.d$a$a, reason: collision with other inner class name */
        public static final class C89812a<R> extends AtomicReference<InterfaceC83962c> implements InterfaceC80832a0<R> {
            private static final long serialVersionUID = -3051469169682093892L;

            /* renamed from: d */
            public final a<?, R> f135968d;

            public C89812a(a<?, R> aVar) {
                this.f135968d = aVar;
            }

            /* renamed from: a */
            public void m106219a() {
                EnumC5403c.m25104a(this);
            }

            @Override // ws3.InterfaceC80832a0
            public void onError(Throwable th4) {
                this.f135968d.m106217e(th4);
            }

            @Override // ws3.InterfaceC80832a0
            public void onSubscribe(InterfaceC83962c interfaceC83962c) {
                EnumC5403c.m25106p(this, interfaceC83962c);
            }

            @Override // ws3.InterfaceC80832a0
            public void onSuccess(R r14) {
                this.f135968d.m106218f(r14);
            }
        }

        public a(InterfaceC80856x<? super R> interfaceC80856x, InterfaceC88525o<? super T, ? extends InterfaceC80834b0<? extends R>> interfaceC88525o, int i14, EnumC60985i enumC60985i) {
            super(i14, enumC60985i);
            this.f135963k = interfaceC80856x;
            this.f135964l = interfaceC88525o;
            this.f135965m = new C89812a<>(this);
        }

        @Override // it3.AbstractC35575a
        /* renamed from: a */
        public void mo106206a() {
            this.f135966n = null;
        }

        @Override // it3.AbstractC35575a
        /* renamed from: b */
        public void mo106207b() {
            this.f135965m.m106219a();
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0030, code lost:
        
            r2.clear();
            r10.f135966n = null;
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
                ws3.x<? super R> r0 = r10.f135963k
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
                r10.f135966n = r7
                goto L98
            L1e:
                int r6 = r10.f135967o
                java.lang.Object r8 = r3.get()
                if (r8 == 0) goto L39
                pt3.i r8 = pt3.EnumC60985i.IMMEDIATE
                if (r1 == r8) goto L30
                pt3.i r8 = pt3.EnumC60985i.BOUNDARY
                if (r1 != r8) goto L39
                if (r6 != 0) goto L39
            L30:
                r2.clear()
                r10.f135966n = r7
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
                zs3.o<? super T, ? extends ws3.b0<? extends R>> r6 = r10.f135964l     // Catch: java.lang.Throwable -> L65
                java.lang.Object r6 = r6.apply(r7)     // Catch: java.lang.Throwable -> L65
                java.lang.String r7 = "The mapper returned a null SingleSource"
                java.util.Objects.requireNonNull(r6, r7)     // Catch: java.lang.Throwable -> L65
                ws3.b0 r6 = (ws3.InterfaceC80834b0) r6     // Catch: java.lang.Throwable -> L65
                r10.f135967o = r4
                it3.d$a$a<R> r7 = r10.f135965m
                r6.mo255791a(r7)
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
                R r6 = r10.f135966n
                r10.f135966n = r7
                r0.onNext(r6)
                r10.f135967o = r8
                goto L12
            L98:
                int r5 = -r5
                int r5 = r10.addAndGet(r5)
                if (r5 != 0) goto L12
            L9f:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: it3.C35578d.a.mo106208c():void");
        }

        @Override // it3.AbstractC35575a
        /* renamed from: d */
        public void mo106209d() {
            this.f135963k.onSubscribe(this);
        }

        /* renamed from: e */
        public void m106217e(Throwable th4) {
            if (this.f135933d.m190437c(th4)) {
                if (this.f135935f != EnumC60985i.END) {
                    this.f135937h.dispose();
                }
                this.f135967o = 0;
                mo106208c();
            }
        }

        /* renamed from: f */
        public void m106218f(R r14) {
            this.f135966n = r14;
            this.f135967o = 2;
            mo106208c();
        }
    }

    public C35578d(InterfaceC80854v<T> interfaceC80854v, InterfaceC88525o<? super T, ? extends InterfaceC80834b0<? extends R>> interfaceC88525o, EnumC60985i enumC60985i, int i14) {
        this.f135959d = interfaceC80854v;
        this.f135960e = interfaceC88525o;
        this.f135961f = enumC60985i;
        this.f135962g = i14;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super R> interfaceC80856x) {
        if (C35582h.m106235c(this.f135959d, this.f135960e, interfaceC80856x)) {
            return;
        }
        this.f135959d.subscribe(new a(interfaceC80856x, this.f135960e, this.f135962g, this.f135961f));
    }
}
