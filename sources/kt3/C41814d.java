package kt3;

import at3.EnumC5404d;
import tt3.C74134a;
import ws3.AbstractC80858z;
import ws3.InterfaceC80832a0;
import ws3.InterfaceC80834b0;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88517g;

/* compiled from: SingleDoOnSubscribe.java */
/* renamed from: kt3.d */
/* loaded from: classes11.dex */
public final class C41814d<T> extends AbstractC80858z<T> {

    /* renamed from: d */
    public final InterfaceC80834b0<T> f166041d;

    /* renamed from: e */
    public final InterfaceC88517g<? super InterfaceC83962c> f166042e;

    /* compiled from: SingleDoOnSubscribe.java */
    /* renamed from: kt3.d$a */
    public static final class a<T> implements InterfaceC80832a0<T> {

        /* renamed from: d */
        public final InterfaceC80832a0<? super T> f166043d;

        /* renamed from: e */
        public final InterfaceC88517g<? super InterfaceC83962c> f166044e;

        /* renamed from: f */
        public boolean f166045f;

        public a(InterfaceC80832a0<? super T> interfaceC80832a0, InterfaceC88517g<? super InterfaceC83962c> interfaceC88517g) {
            this.f166043d = interfaceC80832a0;
            this.f166044e = interfaceC88517g;
        }

        @Override // ws3.InterfaceC80832a0
        public void onError(Throwable th4) {
            if (this.f166045f) {
                C74134a.m233755t(th4);
            } else {
                this.f166043d.onError(th4);
            }
        }

        @Override // ws3.InterfaceC80832a0
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            try {
                this.f166044e.accept(interfaceC83962c);
                this.f166043d.onSubscribe(interfaceC83962c);
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                this.f166045f = true;
                interfaceC83962c.dispose();
                EnumC5404d.m25116s(th4, this.f166043d);
            }
        }

        @Override // ws3.InterfaceC80832a0
        public void onSuccess(T t14) {
            if (this.f166045f) {
                return;
            }
            this.f166043d.onSuccess(t14);
        }
    }

    public C41814d(InterfaceC80834b0<T> interfaceC80834b0, InterfaceC88517g<? super InterfaceC83962c> interfaceC88517g) {
        this.f166041d = interfaceC80834b0;
        this.f166042e = interfaceC88517g;
    }

    @Override // ws3.AbstractC80858z
    /* renamed from: r */
    public void mo67811r(InterfaceC80832a0<? super T> interfaceC80832a0) {
        this.f166041d.mo255791a(new a(interfaceC80832a0, this.f166042e));
    }
}
