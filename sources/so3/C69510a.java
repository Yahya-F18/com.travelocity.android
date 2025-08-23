package so3;

import com.google.firebase.FirebaseApp;
import com.google.firebase.perf.config.RemoteConfigManager;
import com.google.firebase.perf.session.SessionManager;
import ep3.C25413o;
import go3.InterfaceC30523b;
import ho3.InterfaceC32558g;
import mk3.InterfaceC52417j;
import po3.C60766e;
import po3.C60768g;
import ro3.C65782a;
import to3.C73827a;
import to3.C73828b;
import to3.C73829c;
import to3.C73830d;
import to3.C73831e;
import to3.C73832f;
import to3.C73833g;
import to3.C73834h;
import xt3.InterfaceC83974a;
import yr3.C86006b;
import yr3.C86010f;

/* compiled from: DaggerFirebasePerformanceComponent.java */
/* renamed from: so3.a */
/* loaded from: classes10.dex */
public final class C69510a {

    /* compiled from: DaggerFirebasePerformanceComponent.java */
    /* renamed from: so3.a$b */
    public static final class b {

        /* renamed from: a */
        public C73827a f278592a;

        /* renamed from: a */
        public InterfaceC69511b m217126a() {
            C86010f.m270118a(this.f278592a, C73827a.class);
            return new c(this.f278592a);
        }

        /* renamed from: b */
        public b m217127b(C73827a c73827a) {
            this.f278592a = (C73827a) C86010f.m270119b(c73827a);
            return this;
        }

        public b() {
        }
    }

    /* compiled from: DaggerFirebasePerformanceComponent.java */
    /* renamed from: so3.a$c */
    public static final class c implements InterfaceC69511b {

        /* renamed from: a */
        public final c f278593a;

        /* renamed from: b */
        public InterfaceC83974a<FirebaseApp> f278594b;

        /* renamed from: c */
        public InterfaceC83974a<InterfaceC30523b<C25413o>> f278595c;

        /* renamed from: d */
        public InterfaceC83974a<InterfaceC32558g> f278596d;

        /* renamed from: e */
        public InterfaceC83974a<InterfaceC30523b<InterfaceC52417j>> f278597e;

        /* renamed from: f */
        public InterfaceC83974a<RemoteConfigManager> f278598f;

        /* renamed from: g */
        public InterfaceC83974a<C65782a> f278599g;

        /* renamed from: h */
        public InterfaceC83974a<SessionManager> f278600h;

        /* renamed from: i */
        public InterfaceC83974a<C60766e> f278601i;

        @Override // so3.InterfaceC69511b
        /* renamed from: a */
        public C60766e mo217128a() {
            return this.f278601i.get();
        }

        /* renamed from: b */
        public final void m217129b(C73827a c73827a) {
            this.f278594b = C73829c.m232892a(c73827a);
            this.f278595c = C73831e.m232898a(c73827a);
            this.f278596d = C73830d.m232895a(c73827a);
            this.f278597e = C73834h.m232907a(c73827a);
            this.f278598f = C73832f.m232901a(c73827a);
            this.f278599g = C73828b.m232889a(c73827a);
            C73833g c73833gM232904a = C73833g.m232904a(c73827a);
            this.f278600h = c73833gM232904a;
            this.f278601i = C86006b.m270110c(C60768g.m189718a(this.f278594b, this.f278595c, this.f278596d, this.f278597e, this.f278598f, this.f278599g, c73833gM232904a));
        }

        public c(C73827a c73827a) {
            this.f278593a = this;
            m217129b(c73827a);
        }
    }

    /* renamed from: a */
    public static b m217125a() {
        return new b();
    }
}
