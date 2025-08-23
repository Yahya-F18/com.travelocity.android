package androidx.media3.exoplayer.video.spherical;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import android.view.Display;
import p008a6.C0278c;

/* compiled from: OrientationListener.java */
/* renamed from: androidx.media3.exoplayer.video.spherical.a */
/* loaded from: classes.dex */
public final class C4479a implements SensorEventListener {

    /* renamed from: d */
    public final float[] f24999d = new float[16];

    /* renamed from: e */
    public final float[] f25000e = new float[16];

    /* renamed from: f */
    public final float[] f25001f = new float[16];

    /* renamed from: g */
    public final float[] f25002g = new float[3];

    /* renamed from: h */
    public final Display f25003h;

    /* renamed from: i */
    public final a[] f25004i;

    /* renamed from: j */
    public boolean f25005j;

    /* compiled from: OrientationListener.java */
    /* renamed from: androidx.media3.exoplayer.video.spherical.a$a */
    public interface a {
        /* renamed from: a */
        void mo21581a(float[] fArr, float f14);
    }

    public C4479a(Display display, a... aVarArr) {
        this.f25003h = display;
        this.f25004i = aVarArr;
    }

    /* renamed from: e */
    public static void m21585e(float[] fArr) {
        Matrix.rotateM(fArr, 0, 90.0f, 1.0f, 0.0f, 0.0f);
    }

    /* renamed from: a */
    public final float m21586a(float[] fArr) {
        SensorManager.remapCoordinateSystem(fArr, 1, 131, this.f25000e);
        SensorManager.getOrientation(this.f25000e, this.f25002g);
        return this.f25002g[2];
    }

    /* renamed from: b */
    public final void m21587b(float[] fArr, float f14) {
        for (a aVar : this.f25004i) {
            aVar.mo21581a(fArr, f14);
        }
    }

    /* renamed from: c */
    public final void m21588c(float[] fArr) {
        if (!this.f25005j) {
            C0278c.m793a(this.f25001f, fArr);
            this.f25005j = true;
        }
        float[] fArr2 = this.f25000e;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        Matrix.multiplyMM(fArr, 0, this.f25000e, 0, this.f25001f, 0);
    }

    /* renamed from: d */
    public final void m21589d(float[] fArr, int i14) {
        if (i14 != 0) {
            int i15 = 129;
            int i16 = 1;
            if (i14 == 1) {
                i16 = 129;
                i15 = 2;
            } else if (i14 == 2) {
                i16 = 130;
            } else {
                if (i14 != 3) {
                    throw new IllegalStateException();
                }
                i15 = 130;
            }
            float[] fArr2 = this.f25000e;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            SensorManager.remapCoordinateSystem(this.f25000e, i15, i16, fArr);
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        SensorManager.getRotationMatrixFromVector(this.f24999d, sensorEvent.values);
        m21589d(this.f24999d, this.f25003h.getRotation());
        float fM21586a = m21586a(this.f24999d);
        m21585e(this.f24999d);
        m21588c(this.f24999d);
        m21587b(this.f24999d, fM21586a);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i14) {
    }
}
