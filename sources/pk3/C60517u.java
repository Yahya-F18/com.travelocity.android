package pk3;

import android.content.Context;
import java.util.Collections;
import java.util.Set;
import mk3.C52410c;
import mk3.InterfaceC52417j;
import mk3.InterfaceC52418k;
import pk3.AbstractC60505i;
import vk3.InterfaceC78009e;
import wk3.C80014r;
import wk3.C80018v;
import zk3.InterfaceC87970a;

/* compiled from: TransportRuntime.java */
/* renamed from: pk3.u */
/* loaded from: classes10.dex */
public class C60517u implements InterfaceC60516t {

    /* renamed from: e */
    public static volatile AbstractC60518v f240625e;

    /* renamed from: a */
    public final InterfaceC87970a f240626a;

    /* renamed from: b */
    public final InterfaceC87970a f240627b;

    /* renamed from: c */
    public final InterfaceC78009e f240628c;

    /* renamed from: d */
    public final C80014r f240629d;

    public C60517u(InterfaceC87970a interfaceC87970a, InterfaceC87970a interfaceC87970a2, InterfaceC78009e interfaceC78009e, C80014r c80014r, C80018v c80018v) {
        this.f240626a = interfaceC87970a;
        this.f240627b = interfaceC87970a2;
        this.f240628c = interfaceC78009e;
        this.f240629d = c80014r;
        c80018v.m252384c();
    }

    /* renamed from: c */
    public static C60517u m189060c() {
        AbstractC60518v abstractC60518v = f240625e;
        if (abstractC60518v != null) {
            return abstractC60518v.mo189031b();
        }
        throw new IllegalStateException("Not initialized!");
    }

    /* renamed from: d */
    public static Set<C52410c> m189061d(InterfaceC60502f interfaceC60502f) {
        return interfaceC60502f instanceof InterfaceC60503g ? Collections.unmodifiableSet(((InterfaceC60503g) interfaceC60502f).mo172485a()) : Collections.singleton(C52410c.m164858b("proto"));
    }

    /* renamed from: f */
    public static void m189062f(Context context) {
        if (f240625e == null) {
            synchronized (C60517u.class) {
                try {
                    if (f240625e == null) {
                        f240625e = C60501e.m189027a().mo189028a(context).build();
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    @Override // pk3.InterfaceC60516t
    /* renamed from: a */
    public void mo189059a(AbstractC60511o abstractC60511o, InterfaceC52418k interfaceC52418k) {
        this.f240628c.mo245157a(abstractC60511o.mo189012f().m189056f(abstractC60511o.mo189010c().mo164855d()), m189063b(abstractC60511o), interfaceC52418k);
    }

    /* renamed from: b */
    public final AbstractC60505i m189063b(AbstractC60511o abstractC60511o) {
        AbstractC60505i.a aVarMo189000g = AbstractC60505i.m189035a().mo189002i(this.f240626a.mo276702i()).mo189008o(this.f240627b.mo276702i()).mo189007n(abstractC60511o.mo189013g()).mo189001h(new C60504h(abstractC60511o.mo189009b(), abstractC60511o.m189053d())).mo189000g(abstractC60511o.mo189010c().mo164852a());
        if (abstractC60511o.mo189010c().mo164856e() != null && abstractC60511o.mo189010c().mo164856e().mo164857a() != null) {
            aVarMo189000g.mo189005l(abstractC60511o.mo189010c().mo164856e().mo164857a());
        }
        abstractC60511o.mo189010c().mo164853b();
        return aVarMo189000g.mo188997d();
    }

    /* renamed from: e */
    public C80014r m189064e() {
        return this.f240629d;
    }

    @Deprecated
    /* renamed from: g */
    public InterfaceC52417j m189065g(String str) {
        return new C60513q(m189061d(null), AbstractC60512p.m189054a().mo189024b(str).mo189023a(), this);
    }

    /* renamed from: h */
    public InterfaceC52417j m189066h(InterfaceC60502f interfaceC60502f) {
        return new C60513q(m189061d(interfaceC60502f), AbstractC60512p.m189054a().mo189024b(interfaceC60502f.getName()).mo189025c(interfaceC60502f.getExtras()).mo189023a(), this);
    }
}
