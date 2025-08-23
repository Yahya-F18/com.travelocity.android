package d03;

import c03.InterfaceC7325b;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* compiled from: UniversalLoginModule_ProvidesAuthenticationMonitorFactory.java */
/* renamed from: d03.f */
/* loaded from: classes15.dex */
public final class C21046f implements InterfaceC86007c<InterfaceC7325b> {

    /* renamed from: a */
    public final C21044d f72723a;

    public C21046f(C21044d c21044d) {
        this.f72723a = c21044d;
    }

    /* renamed from: a */
    public static C21046f m61832a(C21044d c21044d) {
        return new C21046f(c21044d);
    }

    /* renamed from: c */
    public static InterfaceC7325b m61833c(C21044d c21044d) {
        return (InterfaceC7325b) C86010f.m270122e(c21044d.m61821a());
    }

    @Override // xt3.InterfaceC83974a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC7325b get() {
        return m61833c(this.f72723a);
    }
}
