package p423m3;

import android.view.MotionEvent;
import androidx.annotation.NonNull;

/* compiled from: VelocityTrackerFallback.java */
/* renamed from: m3.a1 */
/* loaded from: classes.dex */
public class C46015a1 {

    /* renamed from: a */
    public final float[] f184939a = new float[20];

    /* renamed from: b */
    public final long[] f184940b = new long[20];

    /* renamed from: c */
    public float f184941c = 0.0f;

    /* renamed from: d */
    public int f184942d = 0;

    /* renamed from: e */
    public int f184943e = 0;

    /* renamed from: f */
    public static float m144924f(float f14) {
        return (f14 < 0.0f ? -1.0f : 1.0f) * ((float) Math.sqrt(Math.abs(f14) * 2.0f));
    }

    /* renamed from: a */
    public void m144925a(@NonNull MotionEvent motionEvent) {
        long eventTime = motionEvent.getEventTime();
        if (this.f184942d != 0 && eventTime - this.f184940b[this.f184943e] > 40) {
            m144926b();
        }
        int i14 = (this.f184943e + 1) % 20;
        this.f184943e = i14;
        int i15 = this.f184942d;
        if (i15 != 20) {
            this.f184942d = i15 + 1;
        }
        this.f184939a[i14] = motionEvent.getAxisValue(26);
        this.f184940b[this.f184943e] = eventTime;
    }

    /* renamed from: b */
    public final void m144926b() {
        this.f184942d = 0;
        this.f184941c = 0.0f;
    }

    /* renamed from: c */
    public void m144927c(int i14, float f14) {
        float fM144929e = m144929e() * i14;
        this.f184941c = fM144929e;
        if (fM144929e < (-Math.abs(f14))) {
            this.f184941c = -Math.abs(f14);
        } else if (this.f184941c > Math.abs(f14)) {
            this.f184941c = Math.abs(f14);
        }
    }

    /* renamed from: d */
    public float m144928d(int i14) {
        if (i14 != 26) {
            return 0.0f;
        }
        return this.f184941c;
    }

    /* renamed from: e */
    public final float m144929e() {
        long[] jArr;
        long j14;
        int i14 = this.f184942d;
        if (i14 < 2) {
            return 0.0f;
        }
        int i15 = this.f184943e;
        int i16 = ((i15 + 20) - (i14 - 1)) % 20;
        long j15 = this.f184940b[i15];
        while (true) {
            jArr = this.f184940b;
            j14 = jArr[i16];
            if (j15 - j14 <= 100) {
                break;
            }
            this.f184942d--;
            i16 = (i16 + 1) % 20;
        }
        int i17 = this.f184942d;
        if (i17 < 2) {
            return 0.0f;
        }
        if (i17 == 2) {
            int i18 = (i16 + 1) % 20;
            if (j14 == jArr[i18]) {
                return 0.0f;
            }
            return this.f184939a[i18] / (r2 - j14);
        }
        float fAbs = 0.0f;
        int i19 = 0;
        for (int i24 = 0; i24 < this.f184942d - 1; i24++) {
            int i25 = i24 + i16;
            long[] jArr2 = this.f184940b;
            long j16 = jArr2[i25 % 20];
            int i26 = (i25 + 1) % 20;
            if (jArr2[i26] != j16) {
                i19++;
                float fM144924f = m144924f(fAbs);
                float f14 = this.f184939a[i26] / (this.f184940b[i26] - j16);
                fAbs += (f14 - fM144924f) * Math.abs(f14);
                if (i19 == 1) {
                    fAbs *= 0.5f;
                }
            }
        }
        return m144924f(fAbs);
    }
}
