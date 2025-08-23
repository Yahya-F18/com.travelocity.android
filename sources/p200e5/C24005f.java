package p200e5;

/* compiled from: AuxEffectInfo.java */
/* renamed from: e5.f */
/* loaded from: classes.dex */
public final class C24005f {

    /* renamed from: a */
    public final int f84474a;

    /* renamed from: b */
    public final float f84475b;

    public C24005f(int i14, float f14) {
        this.f84474a = i14;
        this.f84475b = f14;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C24005f.class == obj.getClass()) {
            C24005f c24005f = (C24005f) obj;
            if (this.f84474a == c24005f.f84474a && Float.compare(c24005f.f84475b, this.f84475b) == 0) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + this.f84474a) * 31) + Float.floatToIntBits(this.f84475b);
    }
}
