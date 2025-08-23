package ps3;

import java.util.concurrent.atomic.AtomicReference;
import js3.AbstractC37961a;
import js3.AbstractC37964d;
import js3.InterfaceC37962b;
import js3.InterfaceC37963c;
import ks3.InterfaceC41706b;
import ns3.C56005e;
import ns3.EnumC56002b;

/* compiled from: CompletableSubscribeOn.java */
/* renamed from: ps3.c */
/* loaded from: classes11.dex */
public final class C60946c extends AbstractC37961a {

    /* renamed from: a */
    public final InterfaceC37963c f242561a;

    /* renamed from: b */
    public final AbstractC37964d f242562b;

    /* compiled from: CompletableSubscribeOn.java */
    /* renamed from: ps3.c$a */
    public static final class a extends AtomicReference<InterfaceC41706b> implements InterfaceC37962b, InterfaceC41706b, Runnable {
        private static final long serialVersionUID = 7000911171163930287L;

        /* renamed from: d */
        public final InterfaceC37962b f242563d;

        /* renamed from: e */
        public final C56005e f242564e = new C56005e();

        /* renamed from: f */
        public final InterfaceC37963c f242565f;

        public a(InterfaceC37962b interfaceC37962b, InterfaceC37963c interfaceC37963c) {
            this.f242563d = interfaceC37962b;
            this.f242565f = interfaceC37963c;
        }

        @Override // ks3.InterfaceC41706b
        public void dispose() {
            EnumC56002b.m174789a(this);
            this.f242564e.dispose();
        }

        @Override // ks3.InterfaceC41706b
        public boolean isDisposed() {
            return EnumC56002b.m174790b(get());
        }

        @Override // js3.InterfaceC37962b
        public void onComplete() {
            this.f242563d.onComplete();
        }

        @Override // js3.InterfaceC37962b
        public void onError(Throwable th4) {
            this.f242563d.onError(th4);
        }

        @Override // js3.InterfaceC37962b
        public void onSubscribe(InterfaceC41706b interfaceC41706b) {
            EnumC56002b.m174793m(this, interfaceC41706b);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f242565f.mo113791a(this);
        }
    }

    public C60946c(InterfaceC37963c interfaceC37963c, AbstractC37964d abstractC37964d) {
        this.f242561a = interfaceC37963c;
        this.f242562b = abstractC37964d;
    }

    @Override // js3.AbstractC37961a
    /* renamed from: d */
    public void mo113793d(InterfaceC37962b interfaceC37962b) {
        a aVar = new a(interfaceC37962b, this.f242561a);
        interfaceC37962b.onSubscribe(aVar);
        aVar.f242564e.m174795a(this.f242562b.mo113796b(aVar));
    }
}
