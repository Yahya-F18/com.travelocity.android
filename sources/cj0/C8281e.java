package cj0;

import java.math.BigInteger;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: ExtractedContext.java */
/* renamed from: cj0.e */
/* loaded from: classes17.dex */
public class C8281e extends C8285i {

    /* renamed from: c */
    public final BigInteger f42500c;

    /* renamed from: d */
    public final BigInteger f42501d;

    /* renamed from: e */
    public final int f42502e;

    /* renamed from: f */
    public final Map<String, String> f42503f;

    /* renamed from: g */
    public final AtomicBoolean f42504g;

    public C8281e(BigInteger bigInteger, BigInteger bigInteger2, int i14, String str, Map<String, String> map, Map<String, String> map2) {
        super(str, map2);
        this.f42504g = new AtomicBoolean(false);
        this.f42500c = bigInteger;
        this.f42501d = bigInteger2;
        this.f42502e = i14;
        this.f42503f = map;
    }

    /* renamed from: e */
    public Map<String, String> m33961e() {
        return this.f42503f;
    }

    /* renamed from: f */
    public int m33962f() {
        return this.f42502e;
    }

    /* renamed from: g */
    public BigInteger m33963g() {
        return this.f42501d;
    }

    /* renamed from: h */
    public BigInteger m33964h() {
        return this.f42500c;
    }

    /* renamed from: i */
    public void m33965i() {
        this.f42504g.set(true);
    }
}
