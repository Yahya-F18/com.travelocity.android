package ba;

import android.graphics.PointF;

/* compiled from: DocumentData.java */
/* renamed from: ba.b */
/* loaded from: classes12.dex */
public class C6259b {

    /* renamed from: a */
    public String f32534a;

    /* renamed from: b */
    public String f32535b;

    /* renamed from: c */
    public float f32536c;

    /* renamed from: d */
    public a f32537d;

    /* renamed from: e */
    public int f32538e;

    /* renamed from: f */
    public float f32539f;

    /* renamed from: g */
    public float f32540g;

    /* renamed from: h */
    public int f32541h;

    /* renamed from: i */
    public int f32542i;

    /* renamed from: j */
    public float f32543j;

    /* renamed from: k */
    public boolean f32544k;

    /* renamed from: l */
    public PointF f32545l;

    /* renamed from: m */
    public PointF f32546m;

    /* compiled from: DocumentData.java */
    /* renamed from: ba.b$a */
    public enum a {
        LEFT_ALIGN,
        RIGHT_ALIGN,
        CENTER
    }

    public C6259b(String str, String str2, float f14, a aVar, int i14, float f15, float f16, int i15, int i16, float f17, boolean z14, PointF pointF, PointF pointF2) {
        m27515a(str, str2, f14, aVar, i14, f15, f16, i15, i16, f17, z14, pointF, pointF2);
    }

    /* renamed from: a */
    public void m27515a(String str, String str2, float f14, a aVar, int i14, float f15, float f16, int i15, int i16, float f17, boolean z14, PointF pointF, PointF pointF2) {
        this.f32534a = str;
        this.f32535b = str2;
        this.f32536c = f14;
        this.f32537d = aVar;
        this.f32538e = i14;
        this.f32539f = f15;
        this.f32540g = f16;
        this.f32541h = i15;
        this.f32542i = i16;
        this.f32543j = f17;
        this.f32544k = z14;
        this.f32545l = pointF;
        this.f32546m = pointF2;
    }

    public int hashCode() {
        int iHashCode = (((((int) ((((this.f32534a.hashCode() * 31) + this.f32535b.hashCode()) * 31) + this.f32536c)) * 31) + this.f32537d.ordinal()) * 31) + this.f32538e;
        long jFloatToRawIntBits = Float.floatToRawIntBits(this.f32539f);
        return (((iHashCode * 31) + ((int) (jFloatToRawIntBits ^ (jFloatToRawIntBits >>> 32)))) * 31) + this.f32541h;
    }

    public C6259b() {
    }
}
