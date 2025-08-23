package p172d8;

import android.animation.TypeEvaluator;
import android.graphics.Rect;

/* compiled from: RectEvaluator.java */
/* renamed from: d8.f */
/* loaded from: classes12.dex */
public class C21339f implements TypeEvaluator<Rect> {

    /* renamed from: a */
    public Rect f73625a;

    @Override // android.animation.TypeEvaluator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Rect evaluate(float f14, Rect rect, Rect rect2) {
        int i14 = rect.left + ((int) ((rect2.left - r0) * f14));
        int i15 = rect.top + ((int) ((rect2.top - r1) * f14));
        int i16 = rect.right + ((int) ((rect2.right - r2) * f14));
        int i17 = rect.bottom + ((int) ((rect2.bottom - r6) * f14));
        Rect rect3 = this.f73625a;
        if (rect3 == null) {
            return new Rect(i14, i15, i16, i17);
        }
        rect3.set(i14, i15, i16, i17);
        return this.f73625a;
    }
}
