package kn3;

import go3.InterfaceC30522a;
import go3.InterfaceC30523b;
import hp3.InterfaceC32710a;
import pn3.C60645p;

/* compiled from: RemoteConfigDeferredProxy.java */
/* renamed from: kn3.l */
/* loaded from: classes10.dex */
public class C40953l {

    /* renamed from: a */
    public final InterfaceC30522a<InterfaceC32710a> f159478a;

    public C40953l(InterfaceC30522a<InterfaceC32710a> interfaceC30522a) {
        this.f159478a = interfaceC30522a;
    }

    /* renamed from: a */
    public static /* synthetic */ void m122807a(C40946e c40946e, InterfaceC30523b interfaceC30523b) {
        ((InterfaceC32710a) interfaceC30523b.get()).mo75360a("firebase", c40946e);
        C40948g.m122788f().m122790b("Registering RemoteConfig Rollouts subscriber");
    }

    /* renamed from: b */
    public void m122808b(C60645p c60645p) {
        if (c60645p == null) {
            C40948g.m122788f().m122798k("Didn't successfully register with UserMetadata for rollouts listener");
        } else {
            final C40946e c40946e = new C40946e(c60645p);
            this.f159478a.mo91078a(new InterfaceC30522a.a() { // from class: kn3.k
                @Override // go3.InterfaceC30522a.a
                /* renamed from: a */
                public final void mo91079a(InterfaceC30523b interfaceC30523b) {
                    C40953l.m122807a(c40946e, interfaceC30523b);
                }
            });
        }
    }
}
