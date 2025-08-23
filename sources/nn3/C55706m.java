package nn3;

import androidx.annotation.NonNull;
import kn3.C40948g;
import kp3.InterfaceC41543b;
import tn3.C73795g;

/* compiled from: CrashlyticsAppQualitySessionsSubscriber.java */
/* renamed from: nn3.m */
/* loaded from: classes10.dex */
public class C55706m implements InterfaceC41543b {

    /* renamed from: a */
    public final C55693f0 f220806a;

    /* renamed from: b */
    public final C55704l f220807b;

    public C55706m(C55693f0 c55693f0, C73795g c73795g) {
        this.f220806a = c55693f0;
        this.f220807b = new C55704l(c73795g);
    }

    @Override // kp3.InterfaceC41543b
    /* renamed from: a */
    public boolean mo130911a() {
        return this.f220806a.m173706d();
    }

    @Override // kp3.InterfaceC41543b
    @NonNull
    /* renamed from: b */
    public InterfaceC41543b.a mo130912b() {
        return InterfaceC41543b.a.CRASHLYTICS;
    }

    @Override // kp3.InterfaceC41543b
    /* renamed from: c */
    public void mo130913c(@NonNull InterfaceC41543b.SessionDetails sessionDetails) {
        C40948g.m122788f().m122790b("App Quality Sessions session changed: " + sessionDetails);
        this.f220807b.m173782f(sessionDetails.getSessionId());
    }

    /* renamed from: d */
    public String m173786d(@NonNull String str) {
        return this.f220807b.m173781c(str);
    }

    /* renamed from: e */
    public void m173787e(String str) {
        this.f220807b.m173783g(str);
    }
}
