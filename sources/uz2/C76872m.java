package uz2;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* compiled from: SharedUIRemoteDataSourceImpl_Factory.java */
/* renamed from: uz2.m */
/* loaded from: classes2.dex */
public final class C76872m implements InterfaceC86007c<C76871l> {

    /* renamed from: a */
    public final InterfaceC83974a<InterfaceC76867h> f311960a;

    public C76872m(InterfaceC83974a<InterfaceC76867h> interfaceC83974a) {
        this.f311960a = interfaceC83974a;
    }

    /* renamed from: a */
    public static C76872m m240792a(InterfaceC83974a<InterfaceC76867h> interfaceC83974a) {
        return new C76872m(interfaceC83974a);
    }

    /* renamed from: c */
    public static C76871l m240793c(InterfaceC76867h interfaceC76867h) {
        return new C76871l(interfaceC76867h);
    }

    @Override // xt3.InterfaceC83974a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C76871l get() {
        return m240793c(this.f311960a.get());
    }
}
