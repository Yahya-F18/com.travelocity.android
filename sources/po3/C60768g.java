package po3;

import com.google.firebase.FirebaseApp;
import com.google.firebase.perf.config.RemoteConfigManager;
import com.google.firebase.perf.session.SessionManager;
import ep3.C25413o;
import go3.InterfaceC30523b;
import ho3.InterfaceC32558g;
import mk3.InterfaceC52417j;
import ro3.C65782a;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* compiled from: FirebasePerformance_Factory.java */
/* renamed from: po3.g */
/* loaded from: classes10.dex */
public final class C60768g implements InterfaceC86007c<C60766e> {

    /* renamed from: a */
    public final InterfaceC83974a<FirebaseApp> f241745a;

    /* renamed from: b */
    public final InterfaceC83974a<InterfaceC30523b<C25413o>> f241746b;

    /* renamed from: c */
    public final InterfaceC83974a<InterfaceC32558g> f241747c;

    /* renamed from: d */
    public final InterfaceC83974a<InterfaceC30523b<InterfaceC52417j>> f241748d;

    /* renamed from: e */
    public final InterfaceC83974a<RemoteConfigManager> f241749e;

    /* renamed from: f */
    public final InterfaceC83974a<C65782a> f241750f;

    /* renamed from: g */
    public final InterfaceC83974a<SessionManager> f241751g;

    public C60768g(InterfaceC83974a<FirebaseApp> interfaceC83974a, InterfaceC83974a<InterfaceC30523b<C25413o>> interfaceC83974a2, InterfaceC83974a<InterfaceC32558g> interfaceC83974a3, InterfaceC83974a<InterfaceC30523b<InterfaceC52417j>> interfaceC83974a4, InterfaceC83974a<RemoteConfigManager> interfaceC83974a5, InterfaceC83974a<C65782a> interfaceC83974a6, InterfaceC83974a<SessionManager> interfaceC83974a7) {
        this.f241745a = interfaceC83974a;
        this.f241746b = interfaceC83974a2;
        this.f241747c = interfaceC83974a3;
        this.f241748d = interfaceC83974a4;
        this.f241749e = interfaceC83974a5;
        this.f241750f = interfaceC83974a6;
        this.f241751g = interfaceC83974a7;
    }

    /* renamed from: a */
    public static C60768g m189718a(InterfaceC83974a<FirebaseApp> interfaceC83974a, InterfaceC83974a<InterfaceC30523b<C25413o>> interfaceC83974a2, InterfaceC83974a<InterfaceC32558g> interfaceC83974a3, InterfaceC83974a<InterfaceC30523b<InterfaceC52417j>> interfaceC83974a4, InterfaceC83974a<RemoteConfigManager> interfaceC83974a5, InterfaceC83974a<C65782a> interfaceC83974a6, InterfaceC83974a<SessionManager> interfaceC83974a7) {
        return new C60768g(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7);
    }

    /* renamed from: c */
    public static C60766e m189719c(FirebaseApp firebaseApp, InterfaceC30523b<C25413o> interfaceC30523b, InterfaceC32558g interfaceC32558g, InterfaceC30523b<InterfaceC52417j> interfaceC30523b2, RemoteConfigManager remoteConfigManager, C65782a c65782a, SessionManager sessionManager) {
        return new C60766e(firebaseApp, interfaceC30523b, interfaceC32558g, interfaceC30523b2, remoteConfigManager, c65782a, sessionManager);
    }

    @Override // xt3.InterfaceC83974a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C60766e get() {
        return m189719c(this.f241745a.get(), this.f241746b.get(), this.f241747c.get(), this.f241748d.get(), this.f241749e.get(), this.f241750f.get(), this.f241751g.get());
    }
}
