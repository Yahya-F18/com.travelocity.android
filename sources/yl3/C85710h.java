package yl3;

import android.graphics.RectF;
import androidx.annotation.NonNull;
import java.util.Arrays;

/* compiled from: RelativeCornerSize.java */
/* renamed from: yl3.h */
/* loaded from: classes10.dex */
public final class C85710h implements InterfaceC85705c {

    /* renamed from: a */
    public final float f353547a;

    public C85710h(float f14) {
        this.f353547a = f14;
    }

    /* renamed from: b */
    public static float m269169b(@NonNull RectF rectF) {
        return Math.min(rectF.width(), rectF.height());
    }

    @Override // yl3.InterfaceC85705c
    /* renamed from: a */
    public float mo269158a(@NonNull RectF rectF) {
        return this.f353547a * m269169b(rectF);
    }

    /* renamed from: c */
    public float m269170c() {
        return this.f353547a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C85710h) && this.f353547a == ((C85710h) obj).f353547a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f353547a)});
    }
}
