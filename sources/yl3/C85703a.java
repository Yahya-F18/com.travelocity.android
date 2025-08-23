package yl3;

import android.graphics.RectF;
import androidx.annotation.NonNull;
import java.util.Arrays;

/* compiled from: AbsoluteCornerSize.java */
/* renamed from: yl3.a */
/* loaded from: classes10.dex */
public final class C85703a implements InterfaceC85705c {

    /* renamed from: a */
    public final float f353543a;

    public C85703a(float f14) {
        this.f353543a = f14;
    }

    @Override // yl3.InterfaceC85705c
    /* renamed from: a */
    public float mo269158a(@NonNull RectF rectF) {
        return this.f353543a;
    }

    /* renamed from: b */
    public float m269159b() {
        return this.f353543a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C85703a) && this.f353543a == ((C85703a) obj).f353543a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f353543a)});
    }
}
