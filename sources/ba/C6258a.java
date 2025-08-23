package ba;

import android.annotation.SuppressLint;
import android.graphics.PointF;
import androidx.annotation.NonNull;

/* compiled from: CubicCurveData.java */
/* renamed from: ba.a */
/* loaded from: classes12.dex */
public class C6258a {

    /* renamed from: a */
    public final PointF f32531a;

    /* renamed from: b */
    public final PointF f32532b;

    /* renamed from: c */
    public final PointF f32533c;

    public C6258a() {
        this.f32531a = new PointF();
        this.f32532b = new PointF();
        this.f32533c = new PointF();
    }

    /* renamed from: a */
    public PointF m27509a() {
        return this.f32531a;
    }

    /* renamed from: b */
    public PointF m27510b() {
        return this.f32532b;
    }

    /* renamed from: c */
    public PointF m27511c() {
        return this.f32533c;
    }

    /* renamed from: d */
    public void m27512d(float f14, float f15) {
        this.f32531a.set(f14, f15);
    }

    /* renamed from: e */
    public void m27513e(float f14, float f15) {
        this.f32532b.set(f14, f15);
    }

    /* renamed from: f */
    public void m27514f(float f14, float f15) {
        this.f32533c.set(f14, f15);
    }

    @NonNull
    @SuppressLint({"DefaultLocale"})
    public String toString() {
        return String.format("v=%.2f,%.2f cp1=%.2f,%.2f cp2=%.2f,%.2f", Float.valueOf(this.f32533c.x), Float.valueOf(this.f32533c.y), Float.valueOf(this.f32531a.x), Float.valueOf(this.f32531a.y), Float.valueOf(this.f32532b.x), Float.valueOf(this.f32532b.y));
    }

    public C6258a(PointF pointF, PointF pointF2, PointF pointF3) {
        this.f32531a = pointF;
        this.f32532b = pointF2;
        this.f32533c = pointF3;
    }
}
