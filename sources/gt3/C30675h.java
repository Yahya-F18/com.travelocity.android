package gt3;

import java.util.Objects;
import nt3.AbstractC56028a;
import nt3.AbstractC56029b;
import rx3.InterfaceC66731b;
import st3.InterfaceC69710a;
import ws3.AbstractC80838f;
import zs3.InterfaceC88525o;

/* compiled from: FlowableMap.java */
/* renamed from: gt3.h */
/* loaded from: classes11.dex */
public final class C30675h<T, U> extends AbstractC30669b<T, U> {

    /* renamed from: f */
    public final InterfaceC88525o<? super T, ? extends U> f114652f;

    /* compiled from: FlowableMap.java */
    /* renamed from: gt3.h$a */
    public static final class a<T, U> extends AbstractC56028a<T, U> {

        /* renamed from: i */
        public final InterfaceC88525o<? super T, ? extends U> f114653i;

        public a(InterfaceC69710a<? super U> interfaceC69710a, InterfaceC88525o<? super T, ? extends U> interfaceC88525o) {
            super(interfaceC69710a);
            this.f114653i = interfaceC88525o;
        }

        @Override // st3.InterfaceC69712c
        /* renamed from: b */
        public int mo25117b(int i14) {
            return m174839f(i14);
        }

        @Override // rx3.InterfaceC66731b
        public void onNext(T t14) {
            if (this.f222458g) {
                return;
            }
            if (this.f222459h != 0) {
                this.f222455d.onNext(null);
                return;
            }
            try {
                U uApply = this.f114653i.apply(t14);
                Objects.requireNonNull(uApply, "The mapper function returned a null value.");
                this.f222455d.onNext(uApply);
            } catch (Throwable th4) {
                m174838e(th4);
            }
        }

        @Override // st3.InterfaceC69710a
        /* renamed from: p */
        public boolean mo91562p(T t14) {
            if (this.f222458g) {
                return true;
            }
            if (this.f222459h != 0) {
                this.f222455d.mo91562p(null);
                return true;
            }
            try {
                U uApply = this.f114653i.apply(t14);
                Objects.requireNonNull(uApply, "The mapper function returned a null value.");
                return this.f222455d.mo91562p(uApply);
            } catch (Throwable th4) {
                m174838e(th4);
                return true;
            }
        }

        @Override // st3.InterfaceC69716g
        public U poll() throws Throwable {
            T tPoll = this.f222457f.poll();
            if (tPoll == null) {
                return null;
            }
            U uApply = this.f114653i.apply(tPoll);
            Objects.requireNonNull(uApply, "The mapper function returned a null value.");
            return uApply;
        }
    }

    /* compiled from: FlowableMap.java */
    /* renamed from: gt3.h$b */
    public static final class b<T, U> extends AbstractC56029b<T, U> {

        /* renamed from: i */
        public final InterfaceC88525o<? super T, ? extends U> f114654i;

        public b(InterfaceC66731b<? super U> interfaceC66731b, InterfaceC88525o<? super T, ? extends U> interfaceC88525o) {
            super(interfaceC66731b);
            this.f114654i = interfaceC88525o;
        }

        @Override // st3.InterfaceC69712c
        /* renamed from: b */
        public int mo25117b(int i14) {
            return m174843f(i14);
        }

        @Override // rx3.InterfaceC66731b
        public void onNext(T t14) {
            if (this.f222463g) {
                return;
            }
            if (this.f222464h != 0) {
                this.f222460d.onNext(null);
                return;
            }
            try {
                U uApply = this.f114654i.apply(t14);
                Objects.requireNonNull(uApply, "The mapper function returned a null value.");
                this.f222460d.onNext(uApply);
            } catch (Throwable th4) {
                m174842e(th4);
            }
        }

        @Override // st3.InterfaceC69716g
        public U poll() throws Throwable {
            T tPoll = this.f222462f.poll();
            if (tPoll == null) {
                return null;
            }
            U uApply = this.f114654i.apply(tPoll);
            Objects.requireNonNull(uApply, "The mapper function returned a null value.");
            return uApply;
        }
    }

    public C30675h(AbstractC80838f<T> abstractC80838f, InterfaceC88525o<? super T, ? extends U> interfaceC88525o) {
        super(abstractC80838f);
        this.f114652f = interfaceC88525o;
    }

    @Override // ws3.AbstractC80838f
    /* renamed from: q */
    public void mo91543q(InterfaceC66731b<? super U> interfaceC66731b) {
        if (interfaceC66731b instanceof InterfaceC69710a) {
            this.f114617e.m255806p(new a((InterfaceC69710a) interfaceC66731b, this.f114652f));
        } else {
            this.f114617e.m255806p(new b(interfaceC66731b, this.f114652f));
        }
    }
}
