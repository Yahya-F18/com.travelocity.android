package to3;

import com.google.firebase.FirebaseApp;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* compiled from: FirebasePerformanceModule_ProvidesFirebaseAppFactory.java */
/* renamed from: to3.c */
/* loaded from: classes10.dex */
public final class C73829c implements InterfaceC86007c<FirebaseApp> {

    /* renamed from: a */
    public final C73827a f298296a;

    public C73829c(C73827a c73827a) {
        this.f298296a = c73827a;
    }

    /* renamed from: a */
    public static C73829c m232892a(C73827a c73827a) {
        return new C73829c(c73827a);
    }

    /* renamed from: c */
    public static FirebaseApp m232893c(C73827a c73827a) {
        return (FirebaseApp) C86010f.m270122e(c73827a.m232883b());
    }

    @Override // xt3.InterfaceC83974a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public FirebaseApp get() {
        return m232893c(this.f298296a);
    }
}
