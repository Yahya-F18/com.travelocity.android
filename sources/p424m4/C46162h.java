package p424m4;

import android.graphics.Rect;
import android.text.method.TransformationMethod;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.emoji2.text.C3948c;

/* compiled from: EmojiTransformationMethod.java */
/* renamed from: m4.h */
/* loaded from: classes.dex */
public class C46162h implements TransformationMethod {

    /* renamed from: d */
    public final TransformationMethod f185348d;

    public C46162h(TransformationMethod transformationMethod) {
        this.f185348d = transformationMethod;
    }

    /* renamed from: a */
    public TransformationMethod m145595a() {
        return this.f185348d;
    }

    @Override // android.text.method.TransformationMethod
    public CharSequence getTransformation(CharSequence charSequence, @NonNull View view) {
        if (view.isInEditMode()) {
            return charSequence;
        }
        TransformationMethod transformationMethod = this.f185348d;
        if (transformationMethod != null) {
            charSequence = transformationMethod.getTransformation(charSequence, view);
        }
        return (charSequence == null || C3948c.m17954c().m17962g() != 1) ? charSequence : C3948c.m17954c().m17969r(charSequence);
    }

    @Override // android.text.method.TransformationMethod
    public void onFocusChanged(View view, CharSequence charSequence, boolean z14, int i14, Rect rect) {
        TransformationMethod transformationMethod = this.f185348d;
        if (transformationMethod != null) {
            transformationMethod.onFocusChanged(view, charSequence, z14, i14, rect);
        }
    }
}
