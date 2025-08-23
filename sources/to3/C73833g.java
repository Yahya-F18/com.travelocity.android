package to3;

import com.google.firebase.perf.session.SessionManager;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* compiled from: FirebasePerformanceModule_ProvidesSessionManagerFactory.java */
/* renamed from: to3.g */
/* loaded from: classes10.dex */
public final class C73833g implements InterfaceC86007c<SessionManager> {

    /* renamed from: a */
    public final C73827a f298300a;

    public C73833g(C73827a c73827a) {
        this.f298300a = c73827a;
    }

    /* renamed from: a */
    public static C73833g m232904a(C73827a c73827a) {
        return new C73833g(c73827a);
    }

    /* renamed from: c */
    public static SessionManager m232905c(C73827a c73827a) {
        return (SessionManager) C86010f.m270122e(c73827a.m232887f());
    }

    @Override // xt3.InterfaceC83974a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public SessionManager get() {
        return m232905c(this.f298300a);
    }
}
