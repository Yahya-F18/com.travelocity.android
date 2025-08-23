package com.google.firebase;

/* compiled from: AutoValue_StartupTime.java */
/* renamed from: com.google.firebase.a */
/* loaded from: classes10.dex */
public final class C19299a extends AbstractC19333m {

    /* renamed from: a */
    public final long f63809a;

    /* renamed from: b */
    public final long f63810b;

    /* renamed from: c */
    public final long f63811c;

    public C19299a(long j14, long j15, long j16) {
        this.f63809a = j14;
        this.f63810b = j15;
        this.f63811c = j16;
    }

    @Override // com.google.firebase.AbstractC19333m
    /* renamed from: b */
    public long mo53282b() {
        return this.f63810b;
    }

    @Override // com.google.firebase.AbstractC19333m
    /* renamed from: c */
    public long mo53283c() {
        return this.f63809a;
    }

    @Override // com.google.firebase.AbstractC19333m
    /* renamed from: d */
    public long mo53284d() {
        return this.f63811c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC19333m) {
            AbstractC19333m abstractC19333m = (AbstractC19333m) obj;
            if (this.f63809a == abstractC19333m.mo53283c() && this.f63810b == abstractC19333m.mo53282b() && this.f63811c == abstractC19333m.mo53284d()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j14 = this.f63809a;
        long j15 = this.f63810b;
        int i14 = (((((int) (j14 ^ (j14 >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j15 ^ (j15 >>> 32)))) * 1000003;
        long j16 = this.f63811c;
        return ((int) ((j16 >>> 32) ^ j16)) ^ i14;
    }

    public String toString() {
        return "StartupTime{epochMillis=" + this.f63809a + ", elapsedRealtime=" + this.f63810b + ", uptimeMillis=" + this.f63811c + "}";
    }
}
