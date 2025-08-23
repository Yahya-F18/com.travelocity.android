package qn3;

import qn3.AbstractC62698g0;

/* compiled from: AutoValue_StaticSessionData_DeviceData.java */
/* renamed from: qn3.d0 */
/* loaded from: classes10.dex */
public final class C62692d0 extends AbstractC62698g0.b {

    /* renamed from: a */
    public final int f249838a;

    /* renamed from: b */
    public final String f249839b;

    /* renamed from: c */
    public final int f249840c;

    /* renamed from: d */
    public final long f249841d;

    /* renamed from: e */
    public final long f249842e;

    /* renamed from: f */
    public final boolean f249843f;

    /* renamed from: g */
    public final int f249844g;

    /* renamed from: h */
    public final String f249845h;

    /* renamed from: i */
    public final String f249846i;

    public C62692d0(int i14, String str, int i15, long j14, long j15, boolean z14, int i16, String str2, String str3) {
        this.f249838a = i14;
        if (str == null) {
            throw new NullPointerException("Null model");
        }
        this.f249839b = str;
        this.f249840c = i15;
        this.f249841d = j14;
        this.f249842e = j15;
        this.f249843f = z14;
        this.f249844g = i16;
        if (str2 == null) {
            throw new NullPointerException("Null manufacturer");
        }
        this.f249845h = str2;
        if (str3 == null) {
            throw new NullPointerException("Null modelClass");
        }
        this.f249846i = str3;
    }

    @Override // qn3.AbstractC62698g0.b
    /* renamed from: a */
    public int mo195145a() {
        return this.f249838a;
    }

    @Override // qn3.AbstractC62698g0.b
    /* renamed from: b */
    public int mo195146b() {
        return this.f249840c;
    }

    @Override // qn3.AbstractC62698g0.b
    /* renamed from: d */
    public long mo195147d() {
        return this.f249842e;
    }

    @Override // qn3.AbstractC62698g0.b
    /* renamed from: e */
    public boolean mo195148e() {
        return this.f249843f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC62698g0.b) {
            AbstractC62698g0.b bVar = (AbstractC62698g0.b) obj;
            if (this.f249838a == bVar.mo195145a() && this.f249839b.equals(bVar.mo195150g()) && this.f249840c == bVar.mo195146b() && this.f249841d == bVar.mo195153j() && this.f249842e == bVar.mo195147d() && this.f249843f == bVar.mo195148e() && this.f249844g == bVar.mo195152i() && this.f249845h.equals(bVar.mo195149f()) && this.f249846i.equals(bVar.mo195151h())) {
                return true;
            }
        }
        return false;
    }

    @Override // qn3.AbstractC62698g0.b
    /* renamed from: f */
    public String mo195149f() {
        return this.f249845h;
    }

    @Override // qn3.AbstractC62698g0.b
    /* renamed from: g */
    public String mo195150g() {
        return this.f249839b;
    }

    @Override // qn3.AbstractC62698g0.b
    /* renamed from: h */
    public String mo195151h() {
        return this.f249846i;
    }

    public int hashCode() {
        int iHashCode = (((((this.f249838a ^ 1000003) * 1000003) ^ this.f249839b.hashCode()) * 1000003) ^ this.f249840c) * 1000003;
        long j14 = this.f249841d;
        int i14 = (iHashCode ^ ((int) (j14 ^ (j14 >>> 32)))) * 1000003;
        long j15 = this.f249842e;
        return this.f249846i.hashCode() ^ ((((((((i14 ^ ((int) (j15 ^ (j15 >>> 32)))) * 1000003) ^ (this.f249843f ? 1231 : 1237)) * 1000003) ^ this.f249844g) * 1000003) ^ this.f249845h.hashCode()) * 1000003);
    }

    @Override // qn3.AbstractC62698g0.b
    /* renamed from: i */
    public int mo195152i() {
        return this.f249844g;
    }

    @Override // qn3.AbstractC62698g0.b
    /* renamed from: j */
    public long mo195153j() {
        return this.f249841d;
    }

    public String toString() {
        return "DeviceData{arch=" + this.f249838a + ", model=" + this.f249839b + ", availableProcessors=" + this.f249840c + ", totalRam=" + this.f249841d + ", diskSpace=" + this.f249842e + ", isEmulator=" + this.f249843f + ", state=" + this.f249844g + ", manufacturer=" + this.f249845h + ", modelClass=" + this.f249846i + "}";
    }
}
