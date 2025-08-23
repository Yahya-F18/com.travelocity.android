package ql3;

import android.content.Context;
import android.graphics.Color;
import androidx.annotation.NonNull;
import com.expedia.bookings.data.SuggestionResultType;
import com.google.android.material.C18818R;
import nl3.C55414a;
import p052c3.C7441b;
import vl3.C78027b;

/* compiled from: ElevationOverlayProvider.java */
/* renamed from: ql3.a */
/* loaded from: classes10.dex */
public class C62640a {

    /* renamed from: f */
    public static final int f249451f = (int) Math.round(5.1000000000000005d);

    /* renamed from: a */
    public final boolean f249452a;

    /* renamed from: b */
    public final int f249453b;

    /* renamed from: c */
    public final int f249454c;

    /* renamed from: d */
    public final int f249455d;

    /* renamed from: e */
    public final float f249456e;

    public C62640a(@NonNull Context context) {
        this(C78027b.m245185b(context, C18818R.attr.elevationOverlayEnabled, false), C55414a.m172599b(context, C18818R.attr.elevationOverlayColor, 0), C55414a.m172599b(context, C18818R.attr.elevationOverlayAccentColor, 0), C55414a.m172599b(context, C18818R.attr.colorSurface, 0), context.getResources().getDisplayMetrics().density);
    }

    /* renamed from: a */
    public float m194958a(float f14) {
        if (this.f249456e <= 0.0f || f14 <= 0.0f) {
            return 0.0f;
        }
        return Math.min(((((float) Math.log1p(f14 / r2)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
    }

    /* renamed from: b */
    public int m194959b(int i14, float f14) {
        int i15;
        float fM194958a = m194958a(f14);
        int iAlpha = Color.alpha(i14);
        int iM172606i = C55414a.m172606i(C7441b.m31279q(i14, SuggestionResultType.REGION), this.f249453b, fM194958a);
        if (fM194958a > 0.0f && (i15 = this.f249454c) != 0) {
            iM172606i = C55414a.m172605h(iM172606i, C7441b.m31279q(i15, f249451f));
        }
        return C7441b.m31279q(iM172606i, iAlpha);
    }

    /* renamed from: c */
    public int m194960c(int i14, float f14) {
        return (this.f249452a && m194963f(i14)) ? m194959b(i14, f14) : i14;
    }

    /* renamed from: d */
    public int m194961d(float f14) {
        return m194960c(this.f249455d, f14);
    }

    /* renamed from: e */
    public boolean m194962e() {
        return this.f249452a;
    }

    /* renamed from: f */
    public final boolean m194963f(int i14) {
        return C7441b.m31279q(i14, SuggestionResultType.REGION) == this.f249455d;
    }

    public C62640a(boolean z14, int i14, int i15, int i16, float f14) {
        this.f249452a = z14;
        this.f249453b = i14;
        this.f249454c = i15;
        this.f249455d = i16;
        this.f249456e = f14;
    }
}
