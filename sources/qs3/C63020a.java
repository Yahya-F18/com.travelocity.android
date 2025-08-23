package qs3;

import java.util.concurrent.atomic.AtomicReference;
import js3.AbstractC37965e;
import js3.InterfaceC37966f;
import js3.InterfaceC37967g;
import js3.InterfaceC37968h;
import ks3.InterfaceC41706b;
import ls3.C45148a;
import ns3.EnumC56002b;
import ts3.C74126a;

/* compiled from: SingleCreate.java */
/* renamed from: qs3.a */
/* loaded from: classes11.dex */
public final class C63020a<T> extends AbstractC37965e<T> {

    /* renamed from: a */
    public final InterfaceC37968h<T> f251444a;

    /* compiled from: SingleCreate.java */
    /* renamed from: qs3.a$a */
    public static final class a<T> extends AtomicReference<InterfaceC41706b> implements InterfaceC37966f<T>, InterfaceC41706b {
        private static final long serialVersionUID = -2467358622224974244L;

        /* renamed from: d */
        public final InterfaceC37967g<? super T> f251445d;

        public a(InterfaceC37967g<? super T> interfaceC37967g) {
            this.f251445d = interfaceC37967g;
        }

        @Override // js3.InterfaceC37966f
        /* renamed from: a */
        public boolean mo113805a(Throwable th4) {
            InterfaceC41706b andSet;
            if (th4 == null) {
                th4 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            InterfaceC41706b interfaceC41706b = get();
            EnumC56002b enumC56002b = EnumC56002b.DISPOSED;
            if (interfaceC41706b == enumC56002b || (andSet = getAndSet(enumC56002b)) == enumC56002b) {
                return false;
            }
            try {
                this.f251445d.onError(th4);
            } finally {
                if (andSet != null) {
                    andSet.dispose();
                }
            }
        }

        /* renamed from: b */
        public void m196157b(Throwable th4) {
            if (mo113805a(th4)) {
                return;
            }
            C74126a.m233714k(th4);
        }

        @Override // ks3.InterfaceC41706b
        public void dispose() {
            EnumC56002b.m174789a(this);
        }

        @Override // ks3.InterfaceC41706b
        public boolean isDisposed() {
            return EnumC56002b.m174790b(get());
        }

        @Override // js3.InterfaceC37966f
        public void onSuccess(T t14) {
            InterfaceC41706b andSet;
            InterfaceC41706b interfaceC41706b = get();
            EnumC56002b enumC56002b = EnumC56002b.DISPOSED;
            if (interfaceC41706b == enumC56002b || (andSet = getAndSet(enumC56002b)) == enumC56002b) {
                return;
            }
            try {
                if (t14 == null) {
                    this.f251445d.onError(new NullPointerException("onSuccess called with null. Null values are generally not allowed in 2.x operators and sources."));
                } else {
                    this.f251445d.onSuccess(t14);
                }
                if (andSet != null) {
                    andSet.dispose();
                }
            } catch (Throwable th4) {
                if (andSet != null) {
                    andSet.dispose();
                }
                throw th4;
            }
        }

        @Override // java.util.concurrent.atomic.AtomicReference
        public String toString() {
            return String.format("%s{%s}", a.class.getSimpleName(), super.toString());
        }
    }

    public C63020a(InterfaceC37968h<T> interfaceC37968h) {
        this.f251444a = interfaceC37968h;
    }

    @Override // js3.AbstractC37965e
    /* renamed from: d */
    public void mo113803d(InterfaceC37967g<? super T> interfaceC37967g) {
        a aVar = new a(interfaceC37967g);
        interfaceC37967g.onSubscribe(aVar);
        try {
            this.f251444a.mo22717a(aVar);
        } catch (Throwable th4) {
            C45148a.m142528a(th4);
            aVar.m196157b(th4);
        }
    }
}
