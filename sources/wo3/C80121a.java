package wo3;

import cp3.C20430c;
import uo3.C76121a;

/* compiled from: FirebasePerfApplicationInfoValidator.java */
/* renamed from: wo3.a */
/* loaded from: classes10.dex */
public class C80121a extends AbstractC80125e {

    /* renamed from: b */
    public static final C76121a f330979b = C76121a.m238306e();

    /* renamed from: a */
    public final C20430c f330980a;

    public C80121a(C20430c c20430c) {
        this.f330980a = c20430c;
    }

    @Override // wo3.AbstractC80125e
    /* renamed from: c */
    public boolean mo253110c() {
        if (m253111g()) {
            return true;
        }
        f330979b.m238315j("ApplicationInfo is invalid");
        return false;
    }

    /* renamed from: g */
    public final boolean m253111g() {
        C20430c c20430c = this.f330980a;
        if (c20430c == null) {
            f330979b.m238315j("ApplicationInfo is null");
            return false;
        }
        if (!c20430c.m59429s()) {
            f330979b.m238315j("GoogleAppId is null");
            return false;
        }
        if (!this.f330980a.m59427q()) {
            f330979b.m238315j("AppInstanceId is null");
            return false;
        }
        if (!this.f330980a.m59428r()) {
            f330979b.m238315j("ApplicationProcessState is null");
            return false;
        }
        if (!this.f330980a.m59426p()) {
            return true;
        }
        if (!this.f330980a.m59424m().m59400l()) {
            f330979b.m238315j("AndroidAppInfo.packageName is null");
            return false;
        }
        if (this.f330980a.m59424m().m59401m()) {
            return true;
        }
        f330979b.m238315j("AndroidAppInfo.sdkVersion is null");
        return false;
    }
}
