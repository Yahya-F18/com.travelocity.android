package p341ja;

/* compiled from: ScaleXY.java */
/* renamed from: ja.d */
/* loaded from: classes12.dex */
public class C36311d {

    /* renamed from: a */
    public float f139381a;

    /* renamed from: b */
    public float f139382b;

    public C36311d(float f14, float f15) {
        this.f139381a = f14;
        this.f139382b = f15;
    }

    /* renamed from: a */
    public boolean m108604a(float f14, float f15) {
        return this.f139381a == f14 && this.f139382b == f15;
    }

    /* renamed from: b */
    public float m108605b() {
        return this.f139381a;
    }

    /* renamed from: c */
    public float m108606c() {
        return this.f139382b;
    }

    /* renamed from: d */
    public void m108607d(float f14, float f15) {
        this.f139381a = f14;
        this.f139382b = f15;
    }

    public String toString() {
        return m108605b() + "x" + m108606c();
    }

    public C36311d() {
        this(1.0f, 1.0f);
    }
}
