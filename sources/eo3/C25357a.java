package eo3;

import java.util.List;

/* compiled from: AutoValue_HeartBeatResult.java */
/* renamed from: eo3.a */
/* loaded from: classes10.dex */
public final class C25357a extends AbstractC25368l {

    /* renamed from: a */
    public final String f91407a;

    /* renamed from: b */
    public final List<String> f91408b;

    public C25357a(String str, List<String> list) {
        if (str == null) {
            throw new NullPointerException("Null userAgent");
        }
        this.f91407a = str;
        if (list == null) {
            throw new NullPointerException("Null usedDates");
        }
        this.f91408b = list;
    }

    @Override // eo3.AbstractC25368l
    /* renamed from: b */
    public List<String> mo75233b() {
        return this.f91408b;
    }

    @Override // eo3.AbstractC25368l
    /* renamed from: c */
    public String mo75234c() {
        return this.f91407a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC25368l) {
            AbstractC25368l abstractC25368l = (AbstractC25368l) obj;
            if (this.f91407a.equals(abstractC25368l.mo75234c()) && this.f91408b.equals(abstractC25368l.mo75233b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f91408b.hashCode() ^ ((this.f91407a.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        return "HeartBeatResult{userAgent=" + this.f91407a + ", usedDates=" + this.f91408b + "}";
    }
}
