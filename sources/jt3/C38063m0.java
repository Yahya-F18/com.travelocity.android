package jt3;

import at3.EnumC5403c;
import et3.AbstractC25662c;
import st3.InterfaceC69711b;
import tt3.C74134a;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88511a;

/* compiled from: ObservableDoFinally.java */
/* renamed from: jt3.m0 */
/* loaded from: classes11.dex */
public final class C38063m0<T> extends AbstractC37990a<T, T> {

    /* renamed from: e */
    public final InterfaceC88511a f146754e;

    /* compiled from: ObservableDoFinally.java */
    /* renamed from: jt3.m0$a */
    public static final class a<T> extends AbstractC25662c<T> implements InterfaceC80856x<T> {
        private static final long serialVersionUID = 4109457741734051389L;

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f146755d;

        /* renamed from: e */
        public final InterfaceC88511a f146756e;

        /* renamed from: f */
        public InterfaceC83962c f146757f;

        /* renamed from: g */
        public InterfaceC69711b<T> f146758g;

        /* renamed from: h */
        public boolean f146759h;

        public a(InterfaceC80856x<? super T> interfaceC80856x, InterfaceC88511a interfaceC88511a) {
            this.f146755d = interfaceC80856x;
            this.f146756e = interfaceC88511a;
        }

        /* renamed from: a */
        public void m114082a() {
            if (compareAndSet(0, 1)) {
                try {
                    this.f146756e.run();
                } catch (Throwable th4) {
                    C86095a.m270326b(th4);
                    C74134a.m233755t(th4);
                }
            }
        }

        @Override // st3.InterfaceC69712c
        /* renamed from: b */
        public int mo25117b(int i14) {
            InterfaceC69711b<T> interfaceC69711b = this.f146758g;
            if (interfaceC69711b == null || (i14 & 4) != 0) {
                return 0;
            }
            int iMo25117b = interfaceC69711b.mo25117b(i14);
            if (iMo25117b != 0) {
                this.f146759h = iMo25117b == 1;
            }
            return iMo25117b;
        }

        @Override // st3.InterfaceC69716g
        public void clear() {
            this.f146758g.clear();
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f146757f.dispose();
            m114082a();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f146757f.isDisposed();
        }

        @Override // st3.InterfaceC69716g
        public boolean isEmpty() {
            return this.f146758g.isEmpty();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f146755d.onComplete();
            m114082a();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            this.f146755d.onError(th4);
            m114082a();
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            this.f146755d.onNext(t14);
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f146757f, interfaceC83962c)) {
                this.f146757f = interfaceC83962c;
                if (interfaceC83962c instanceof InterfaceC69711b) {
                    this.f146758g = (InterfaceC69711b) interfaceC83962c;
                }
                this.f146755d.onSubscribe(this);
            }
        }

        @Override // st3.InterfaceC69716g
        public T poll() throws Throwable {
            T tPoll = this.f146758g.poll();
            if (tPoll == null && this.f146759h) {
                m114082a();
            }
            return tPoll;
        }
    }

    public C38063m0(InterfaceC80854v<T> interfaceC80854v, InterfaceC88511a interfaceC88511a) {
        super(interfaceC80854v);
        this.f146754e = interfaceC88511a;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        this.f146232d.subscribe(new a(interfaceC80856x, this.f146754e));
    }
}
