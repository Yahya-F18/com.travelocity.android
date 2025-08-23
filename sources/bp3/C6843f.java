package bp3;

import android.os.Bundle;
import uo3.C76121a;

/* compiled from: ImmutableBundle.java */
/* renamed from: bp3.f */
/* loaded from: classes10.dex */
public final class C6843f {

    /* renamed from: b */
    public static final C76121a f35751b = C76121a.m238306e();

    /* renamed from: a */
    public final Bundle f35752a;

    public C6843f() {
        this(new Bundle());
    }

    /* renamed from: a */
    public boolean m29477a(String str) {
        return str != null && this.f35752a.containsKey(str);
    }

    /* renamed from: b */
    public C6844g<Boolean> m29478b(String str) {
        if (!m29477a(str)) {
            return C6844g.m29482a();
        }
        try {
            return C6844g.m29483b((Boolean) this.f35752a.get(str));
        } catch (ClassCastException e14) {
            f35751b.m238308b("Metadata key %s contains type other than boolean: %s", str, e14.getMessage());
            return C6844g.m29482a();
        }
    }

    /* renamed from: c */
    public C6844g<Double> m29479c(String str) {
        if (!m29477a(str)) {
            return C6844g.m29482a();
        }
        Object obj = this.f35752a.get(str);
        if (obj == null) {
            return C6844g.m29482a();
        }
        if (obj instanceof Float) {
            return C6844g.m29484e(Double.valueOf(((Float) obj).doubleValue()));
        }
        if (obj instanceof Double) {
            return C6844g.m29484e((Double) obj);
        }
        f35751b.m238308b("Metadata key %s contains type other than double: %s", str);
        return C6844g.m29482a();
    }

    /* renamed from: d */
    public final C6844g<Integer> m29480d(String str) {
        if (!m29477a(str)) {
            return C6844g.m29482a();
        }
        try {
            return C6844g.m29483b((Integer) this.f35752a.get(str));
        } catch (ClassCastException e14) {
            f35751b.m238308b("Metadata key %s contains type other than int: %s", str, e14.getMessage());
            return C6844g.m29482a();
        }
    }

    /* renamed from: e */
    public C6844g<Long> m29481e(String str) {
        return m29480d(str).m29486d() ? C6844g.m29484e(Long.valueOf(r0.m29485c().intValue())) : C6844g.m29482a();
    }

    public C6843f(Bundle bundle) {
        this.f35752a = (Bundle) bundle.clone();
    }
}
