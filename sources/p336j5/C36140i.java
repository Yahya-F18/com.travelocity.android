package p336j5;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: HttpDataSource.java */
/* renamed from: j5.i */
/* loaded from: classes.dex */
public final class C36140i {

    /* renamed from: a */
    public final Map<String, String> f138684a = new HashMap();

    /* renamed from: b */
    public Map<String, String> f138685b;

    /* renamed from: a */
    public synchronized Map<String, String> m108202a() {
        try {
            if (this.f138685b == null) {
                this.f138685b = Collections.unmodifiableMap(new HashMap(this.f138684a));
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return this.f138685b;
    }
}
