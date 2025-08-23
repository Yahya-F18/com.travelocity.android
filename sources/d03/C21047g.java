package d03;

import c03.InterfaceC7325b;
import e03.InterfaceC23807c;
import v03.InterfaceC77012r;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;
import z03.InterfaceC86436a;

/* compiled from: UniversalLoginModule_ProvidesEventMediatorFactory.java */
/* renamed from: d03.g */
/* loaded from: classes15.dex */
public final class C21047g implements InterfaceC86007c<InterfaceC23807c> {

    /* renamed from: a */
    public final C21044d f72724a;

    /* renamed from: b */
    public final InterfaceC83974a<InterfaceC7325b> f72725b;

    /* renamed from: c */
    public final InterfaceC83974a<InterfaceC77012r> f72726c;

    /* renamed from: d */
    public final InterfaceC83974a<InterfaceC86436a> f72727d;

    public C21047g(C21044d c21044d, InterfaceC83974a<InterfaceC7325b> interfaceC83974a, InterfaceC83974a<InterfaceC77012r> interfaceC83974a2, InterfaceC83974a<InterfaceC86436a> interfaceC83974a3) {
        this.f72724a = c21044d;
        this.f72725b = interfaceC83974a;
        this.f72726c = interfaceC83974a2;
        this.f72727d = interfaceC83974a3;
    }

    /* renamed from: a */
    public static C21047g m61835a(C21044d c21044d, InterfaceC83974a<InterfaceC7325b> interfaceC83974a, InterfaceC83974a<InterfaceC77012r> interfaceC83974a2, InterfaceC83974a<InterfaceC86436a> interfaceC83974a3) {
        return new C21047g(c21044d, interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    /* renamed from: c */
    public static InterfaceC23807c m61836c(C21044d c21044d, InterfaceC7325b interfaceC7325b, InterfaceC77012r interfaceC77012r, InterfaceC86436a interfaceC86436a) {
        return (InterfaceC23807c) C86010f.m270122e(c21044d.m61823c(interfaceC7325b, interfaceC77012r, interfaceC86436a));
    }

    @Override // xt3.InterfaceC83974a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC23807c get() {
        return m61836c(this.f72724a, this.f72725b.get(), this.f72726c.get(), this.f72727d.get());
    }
}
