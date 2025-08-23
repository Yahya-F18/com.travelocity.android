package po3;

import qo3.C62835a;
import uo3.C76121a;

/* compiled from: FirebasePerformanceInitializer.java */
/* renamed from: po3.f */
/* loaded from: classes10.dex */
public final class C60767f implements C62835a.a {

    /* renamed from: a */
    public static final C76121a f241744a = C76121a.m238306e();

    @Override // qo3.C62835a.a
    /* renamed from: a */
    public void mo189717a() {
        try {
            C60766e.m189711c();
        } catch (IllegalStateException e14) {
            f241744a.m238316k("FirebaseApp is not initialized. Firebase Performance will not be collecting any performance metrics until initialized. %s", e14);
        }
    }
}
