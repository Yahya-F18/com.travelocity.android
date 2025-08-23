package to3;

import androidx.annotation.NonNull;
import com.google.firebase.FirebaseApp;
import com.google.firebase.perf.config.RemoteConfigManager;
import com.google.firebase.perf.session.SessionManager;
import ep3.C25413o;
import go3.InterfaceC30523b;
import ho3.InterfaceC32558g;
import mk3.InterfaceC52417j;
import ro3.C65782a;

/* compiled from: FirebasePerformanceModule.java */
/* renamed from: to3.a */
/* loaded from: classes10.dex */
public class C73827a {

    /* renamed from: a */
    public final FirebaseApp f298291a;

    /* renamed from: b */
    public final InterfaceC32558g f298292b;

    /* renamed from: c */
    public final InterfaceC30523b<C25413o> f298293c;

    /* renamed from: d */
    public final InterfaceC30523b<InterfaceC52417j> f298294d;

    public C73827a(@NonNull FirebaseApp firebaseApp, @NonNull InterfaceC32558g interfaceC32558g, @NonNull InterfaceC30523b<C25413o> interfaceC30523b, @NonNull InterfaceC30523b<InterfaceC52417j> interfaceC30523b2) {
        this.f298291a = firebaseApp;
        this.f298292b = interfaceC32558g;
        this.f298293c = interfaceC30523b;
        this.f298294d = interfaceC30523b2;
    }

    /* renamed from: a */
    public C65782a m232882a() {
        return C65782a.m206465g();
    }

    /* renamed from: b */
    public FirebaseApp m232883b() {
        return this.f298291a;
    }

    /* renamed from: c */
    public InterfaceC32558g m232884c() {
        return this.f298292b;
    }

    /* renamed from: d */
    public InterfaceC30523b<C25413o> m232885d() {
        return this.f298293c;
    }

    /* renamed from: e */
    public RemoteConfigManager m232886e() {
        return RemoteConfigManager.getInstance();
    }

    /* renamed from: f */
    public SessionManager m232887f() {
        return SessionManager.getInstance();
    }

    /* renamed from: g */
    public InterfaceC30523b<InterfaceC52417j> m232888g() {
        return this.f298294d;
    }
}
