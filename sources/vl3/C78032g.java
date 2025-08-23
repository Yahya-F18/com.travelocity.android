package vl3;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Typeface;
import android.os.Build;
import androidx.annotation.NonNull;
import p259g3.C28834a;

/* compiled from: TypefaceUtils.java */
/* renamed from: vl3.g */
/* loaded from: classes10.dex */
public class C78032g {
    /* renamed from: a */
    public static Typeface m245217a(@NonNull Context context, @NonNull Typeface typeface) {
        return m245218b(context.getResources().getConfiguration(), typeface);
    }

    /* renamed from: b */
    public static Typeface m245218b(@NonNull Configuration configuration, @NonNull Typeface typeface) {
        if (Build.VERSION.SDK_INT < 31 || configuration.fontWeightAdjustment == Integer.MAX_VALUE || configuration.fontWeightAdjustment == 0 || typeface == null) {
            return null;
        }
        return Typeface.create(typeface, C28834a.m85883b(typeface.getWeight() + configuration.fontWeightAdjustment, 1, 1000), typeface.isItalic());
    }
}
