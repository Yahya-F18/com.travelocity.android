package yl3;

import android.graphics.RectF;
import androidx.annotation.NonNull;
import java.util.Arrays;

/* compiled from: AdjustedCornerSize.java */
/* renamed from: yl3.b */
/* loaded from: classes10.dex */
public final class C85704b implements InterfaceC85705c {

    /* renamed from: a */
    public final InterfaceC85705c f353544a;

    /* renamed from: b */
    public final float f353545b;

    public C85704b(float f14, @NonNull InterfaceC85705c interfaceC85705c) {
        while (interfaceC85705c instanceof C85704b) {
            interfaceC85705c = ((C85704b) interfaceC85705c).f353544a;
            f14 += ((C85704b) interfaceC85705c).f353545b;
        }
        this.f353544a = interfaceC85705c;
        this.f353545b = f14;
    }

    @Override // yl3.InterfaceC85705c
    /* renamed from: a */
    public float mo269158a(@NonNull RectF rectF) {
        return Math.max(0.0f, this.f353544a.mo269158a(rectF) + this.f353545b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C85704b)) {
            return false;
        }
        C85704b c85704b = (C85704b) obj;
        return this.f353544a.equals(c85704b.f353544a) && this.f353545b == c85704b.f353545b;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f353544a, Float.valueOf(this.f353545b)});
    }
}
