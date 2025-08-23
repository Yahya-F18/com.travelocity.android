package ps3;

import java.util.concurrent.atomic.AtomicReference;
import js3.AbstractC37961a;
import js3.AbstractC37964d;
import js3.InterfaceC37962b;
import js3.InterfaceC37963c;
import ks3.InterfaceC41706b;
import ns3.EnumC56002b;

/* compiled from: CompletableObserveOn.java */
/* renamed from: ps3.b */
/* loaded from: classes11.dex */
public final class C60945b extends AbstractC37961a {

    /* renamed from: a */
    public final InterfaceC37963c f242556a;

    /* renamed from: b */
    public final AbstractC37964d f242557b;

    /* compiled from: CompletableObserveOn.java */
    /* renamed from: ps3.b$a */
    public static final class a extends AtomicReference<InterfaceC41706b> implements InterfaceC37962b, InterfaceC41706b, Runnable {
        private static final long serialVersionUID = 8571289934935992137L;

        /* renamed from: d */
        public final InterfaceC37962b f242558d;

        /* renamed from: e */
        public final AbstractC37964d f242559e;

        /* renamed from: f */
        public Throwable f242560f;

        public a(InterfaceC37962b interfaceC37962b, AbstractC37964d abstractC37964d) {
            this.f242558d = interfaceC37962b;
            this.f242559e = abstractC37964d;
        }

        @Override // ks3.InterfaceC41706b
        public void dispose() {
            EnumC56002b.m174789a(this);
        }

        @Override // ks3.InterfaceC41706b
        public boolean isDisposed() {
            return EnumC56002b.m174790b(get());
        }

        @Override // js3.InterfaceC37962b
        public void onComplete() {
            EnumC56002b.m174791i(this, this.f242559e.mo113796b(this));
        }

        @Override // js3.InterfaceC37962b
        public void onError(Throwable th4) {
            this.f242560f = th4;
            EnumC56002b.m174791i(this, this.f242559e.mo113796b(this));
        }

        @Override // js3.InterfaceC37962b
        public void onSubscribe(InterfaceC41706b interfaceC41706b) {
            if (EnumC56002b.m174793m(this, interfaceC41706b)) {
                this.f242558d.onSubscribe(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th4 = this.f242560f;
            if (th4 == null) {
                this.f242558d.onComplete();
            } else {
                this.f242560f = null;
                this.f242558d.onError(th4);
            }
        }
    }

    public C60945b(InterfaceC37963c interfaceC37963c, AbstractC37964d abstractC37964d) {
        this.f242556a = interfaceC37963c;
        this.f242557b = abstractC37964d;
    }

    @Override // js3.AbstractC37961a
    /* renamed from: d */
    public void mo113793d(InterfaceC37962b interfaceC37962b) {
        this.f242556a.mo113791a(new a(interfaceC37962b, this.f242557b));
    }
}
