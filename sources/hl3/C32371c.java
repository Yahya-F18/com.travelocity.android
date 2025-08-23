package hl3;

import android.animation.TypeEvaluator;
import androidx.annotation.NonNull;
import com.expedia.bookings.data.SuggestionResultType;

/* compiled from: ArgbEvaluatorCompat.java */
/* renamed from: hl3.c */
/* loaded from: classes10.dex */
public class C32371c implements TypeEvaluator<Integer> {

    /* renamed from: a */
    public static final C32371c f121745a = new C32371c();

    @NonNull
    /* renamed from: b */
    public static C32371c m95832b() {
        return f121745a;
    }

    @Override // android.animation.TypeEvaluator
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer evaluate(float f14, Integer num, Integer num2) {
        int iIntValue = num.intValue();
        float f15 = ((iIntValue >> 24) & SuggestionResultType.REGION) / 255.0f;
        float f16 = ((iIntValue >> 16) & SuggestionResultType.REGION) / 255.0f;
        float f17 = ((iIntValue >> 8) & SuggestionResultType.REGION) / 255.0f;
        int iIntValue2 = num2.intValue();
        float f18 = ((iIntValue2 >> 24) & SuggestionResultType.REGION) / 255.0f;
        float f19 = ((iIntValue2 >> 16) & SuggestionResultType.REGION) / 255.0f;
        float f24 = ((iIntValue2 >> 8) & SuggestionResultType.REGION) / 255.0f;
        float fPow = (float) Math.pow(f16, 2.2d);
        float fPow2 = (float) Math.pow(f17, 2.2d);
        float fPow3 = (float) Math.pow((iIntValue & SuggestionResultType.REGION) / 255.0f, 2.2d);
        float fPow4 = (float) Math.pow(f19, 2.2d);
        float f25 = f15 + ((f18 - f15) * f14);
        float fPow5 = fPow2 + ((((float) Math.pow(f24, 2.2d)) - fPow2) * f14);
        float fPow6 = fPow3 + (f14 * (((float) Math.pow((iIntValue2 & SuggestionResultType.REGION) / 255.0f, 2.2d)) - fPow3));
        float fPow7 = ((float) Math.pow(fPow + ((fPow4 - fPow) * f14), 0.45454545454545453d)) * 255.0f;
        float fPow8 = ((float) Math.pow(fPow5, 0.45454545454545453d)) * 255.0f;
        return Integer.valueOf(Math.round(((float) Math.pow(fPow6, 0.45454545454545453d)) * 255.0f) | (Math.round(fPow7) << 16) | (Math.round(f25 * 255.0f) << 24) | (Math.round(fPow8) << 8));
    }
}
