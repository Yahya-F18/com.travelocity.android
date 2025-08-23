package to3;

import ho3.InterfaceC32558g;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* compiled from: FirebasePerformanceModule_ProvidesFirebaseInstallationsFactory.java */
/* renamed from: to3.d */
/* loaded from: classes10.dex */
public final class C73830d implements InterfaceC86007c<InterfaceC32558g> {

    /* renamed from: a */
    public final C73827a f298297a;

    public C73830d(C73827a c73827a) {
        this.f298297a = c73827a;
    }

    /* renamed from: a */
    public static C73830d m232895a(C73827a c73827a) {
        return new C73830d(c73827a);
    }

    /* renamed from: c */
    public static InterfaceC32558g m232896c(C73827a c73827a) {
        return (InterfaceC32558g) C86010f.m270122e(c73827a.m232884c());
    }

    @Override // xt3.InterfaceC83974a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC32558g get() {
        return m232896c(this.f298297a);
    }
}
