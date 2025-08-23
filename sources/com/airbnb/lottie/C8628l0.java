package com.airbnb.lottie;

import java.util.Arrays;

/* compiled from: LottieResult.java */
/* renamed from: com.airbnb.lottie.l0 */
/* loaded from: classes12.dex */
public final class C8628l0<V> {

    /* renamed from: a */
    public final V f43706a;

    /* renamed from: b */
    public final Throwable f43707b;

    public C8628l0(V v14) {
        this.f43706a = v14;
        this.f43707b = null;
    }

    /* renamed from: a */
    public Throwable m34873a() {
        return this.f43707b;
    }

    /* renamed from: b */
    public V m34874b() {
        return this.f43706a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8628l0)) {
            return false;
        }
        C8628l0 c8628l0 = (C8628l0) obj;
        if (m34874b() != null && m34874b().equals(c8628l0.m34874b())) {
            return true;
        }
        if (m34873a() == null || c8628l0.m34873a() == null) {
            return false;
        }
        return m34873a().toString().equals(m34873a().toString());
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{m34874b(), m34873a()});
    }

    public C8628l0(Throwable th4) {
        this.f43707b = th4;
        this.f43706a = null;
    }
}
