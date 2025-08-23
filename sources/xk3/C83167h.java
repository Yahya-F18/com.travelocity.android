package xk3;

import android.content.Context;
import rk3.C65662d;
import rk3.InterfaceC65660b;
import xt3.InterfaceC83974a;

/* compiled from: EventStoreModule_PackageNameFactory.java */
/* renamed from: xk3.h */
/* loaded from: classes10.dex */
public final class C83167h implements InterfaceC65660b<String> {

    /* renamed from: a */
    public final InterfaceC83974a<Context> f343296a;

    public C83167h(InterfaceC83974a<Context> interfaceC83974a) {
        this.f343296a = interfaceC83974a;
    }

    /* renamed from: a */
    public static C83167h m262460a(InterfaceC83974a<Context> interfaceC83974a) {
        return new C83167h(interfaceC83974a);
    }

    /* renamed from: c */
    public static String m262461c(Context context) {
        return (String) C65662d.m205330d(AbstractC83163f.m262453b(context));
    }

    @Override // xt3.InterfaceC83974a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return m262461c(this.f343296a.get());
    }
}
