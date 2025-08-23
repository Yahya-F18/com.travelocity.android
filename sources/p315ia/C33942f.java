package p315ia;

/* compiled from: MeanCalculator.java */
/* renamed from: ia.f */
/* loaded from: classes12.dex */
public class C33942f {

    /* renamed from: a */
    public float f128747a;

    /* renamed from: b */
    public int f128748b;

    /* renamed from: a */
    public void m100992a(float f14) {
        float f15 = this.f128747a + f14;
        this.f128747a = f15;
        int i14 = this.f128748b + 1;
        this.f128748b = i14;
        if (i14 == Integer.MAX_VALUE) {
            this.f128747a = f15 / 2.0f;
            this.f128748b = i14 / 2;
        }
    }
}
