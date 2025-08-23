package p632u5;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import p336j5.C36137f;

/* compiled from: LoadEventInfo.java */
/* renamed from: u5.n */
/* loaded from: classes.dex */
public final class C74793n {

    /* renamed from: h */
    public static final AtomicLong f302381h = new AtomicLong();

    /* renamed from: a */
    public final long f302382a;

    /* renamed from: b */
    public final C36137f f302383b;

    /* renamed from: c */
    public final Uri f302384c;

    /* renamed from: d */
    public final Map<String, List<String>> f302385d;

    /* renamed from: e */
    public final long f302386e;

    /* renamed from: f */
    public final long f302387f;

    /* renamed from: g */
    public final long f302388g;

    public C74793n(long j14, C36137f c36137f, long j15) {
        this(j14, c36137f, c36137f.f138663a, Collections.EMPTY_MAP, j15, 0L, 0L);
    }

    /* renamed from: a */
    public static long m235080a() {
        return f302381h.getAndIncrement();
    }

    public C74793n(long j14, C36137f c36137f, Uri uri, Map<String, List<String>> map, long j15, long j16, long j17) {
        this.f302382a = j14;
        this.f302383b = c36137f;
        this.f302384c = uri;
        this.f302385d = map;
        this.f302386e = j15;
        this.f302387f = j16;
        this.f302388g = j17;
    }
}
