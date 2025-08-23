package p315ia;

import com.expedia.bookings.data.SuggestionResultType;

/* compiled from: GammaEvaluator.java */
/* renamed from: ia.b */
/* loaded from: classes12.dex */
public class C33938b {
    /* renamed from: a */
    public static float m100960a(float f14) {
        return f14 <= 0.04045f ? f14 / 12.92f : (float) Math.pow((f14 + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    /* renamed from: b */
    public static float m100961b(float f14) {
        return f14 <= 0.0031308f ? f14 * 12.92f : (float) ((Math.pow(f14, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    /* renamed from: c */
    public static int m100962c(float f14, int i14, int i15) {
        if (i14 == i15) {
            return i14;
        }
        float f15 = ((i14 >> 24) & SuggestionResultType.REGION) / 255.0f;
        float f16 = ((i14 >> 16) & SuggestionResultType.REGION) / 255.0f;
        float f17 = ((i14 >> 8) & SuggestionResultType.REGION) / 255.0f;
        float f18 = ((i15 >> 24) & SuggestionResultType.REGION) / 255.0f;
        float f19 = ((i15 >> 16) & SuggestionResultType.REGION) / 255.0f;
        float f24 = ((i15 >> 8) & SuggestionResultType.REGION) / 255.0f;
        float fM100960a = m100960a(f16);
        float fM100960a2 = m100960a(f17);
        float fM100960a3 = m100960a((i14 & SuggestionResultType.REGION) / 255.0f);
        float fM100960a4 = m100960a(f19);
        float f25 = f15 + ((f18 - f15) * f14);
        float fM100960a5 = fM100960a2 + ((m100960a(f24) - fM100960a2) * f14);
        float fM100960a6 = fM100960a3 + (f14 * (m100960a((i15 & SuggestionResultType.REGION) / 255.0f) - fM100960a3));
        return (Math.round(m100961b(fM100960a + ((fM100960a4 - fM100960a) * f14)) * 255.0f) << 16) | (Math.round(f25 * 255.0f) << 24) | (Math.round(m100961b(fM100960a5) * 255.0f) << 8) | Math.round(m100961b(fM100960a6) * 255.0f);
    }
}
