package yl3;

import androidx.annotation.NonNull;
import com.google.android.material.shape.C19008c;

/* compiled from: CutCornerTreatment.java */
/* renamed from: yl3.e */
/* loaded from: classes10.dex */
public class C85707e extends C85706d {

    /* renamed from: a */
    public float f353546a = -1.0f;

    @Override // yl3.C85706d
    /* renamed from: a */
    public void mo269160a(@NonNull C19008c c19008c, float f14, float f15, float f16) {
        c19008c.m51406o(0.0f, f16 * f15, 180.0f, 180.0f - f14);
        double d14 = f16;
        double d15 = f15;
        c19008c.m51404m((float) (Math.sin(Math.toRadians(f14)) * d14 * d15), (float) (Math.sin(Math.toRadians(90.0f - f14)) * d14 * d15));
    }
}
