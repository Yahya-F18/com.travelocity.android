package dp3;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: GlobalLibraryVersionRegistrar.java */
/* renamed from: dp3.d */
/* loaded from: classes10.dex */
public class C22891d {

    /* renamed from: b */
    public static volatile C22891d f79258b;

    /* renamed from: a */
    public final Set<AbstractC22893f> f79259a = new HashSet();

    /* renamed from: a */
    public static C22891d m67055a() {
        C22891d c22891d;
        C22891d c22891d2 = f79258b;
        if (c22891d2 != null) {
            return c22891d2;
        }
        synchronized (C22891d.class) {
            try {
                c22891d = f79258b;
                if (c22891d == null) {
                    c22891d = new C22891d();
                    f79258b = c22891d;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return c22891d;
    }

    /* renamed from: b */
    public Set<AbstractC22893f> m67056b() {
        Set<AbstractC22893f> setUnmodifiableSet;
        synchronized (this.f79259a) {
            setUnmodifiableSet = Collections.unmodifiableSet(this.f79259a);
        }
        return setUnmodifiableSet;
    }
}
