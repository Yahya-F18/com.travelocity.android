package ol3;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import androidx.annotation.NonNull;
import com.google.android.material.C18818R;
import com.google.android.material.internal.C18975m;

/* compiled from: MaterialDialogs.java */
/* renamed from: ol3.c */
/* loaded from: classes10.dex */
public class C57928c {
    @NonNull
    /* renamed from: a */
    public static Rect m181152a(@NonNull Context context, int i14, int i15) {
        TypedArray typedArrayM51108i = C18975m.m51108i(context, null, C18818R.styleable.MaterialAlertDialog, i14, i15, new int[0]);
        int dimensionPixelSize = typedArrayM51108i.getDimensionPixelSize(C18818R.styleable.MaterialAlertDialog_backgroundInsetStart, context.getResources().getDimensionPixelSize(C18818R.dimen.mtrl_alert_dialog_background_inset_start));
        int dimensionPixelSize2 = typedArrayM51108i.getDimensionPixelSize(C18818R.styleable.MaterialAlertDialog_backgroundInsetTop, context.getResources().getDimensionPixelSize(C18818R.dimen.mtrl_alert_dialog_background_inset_top));
        int dimensionPixelSize3 = typedArrayM51108i.getDimensionPixelSize(C18818R.styleable.MaterialAlertDialog_backgroundInsetEnd, context.getResources().getDimensionPixelSize(C18818R.dimen.mtrl_alert_dialog_background_inset_end));
        int dimensionPixelSize4 = typedArrayM51108i.getDimensionPixelSize(C18818R.styleable.MaterialAlertDialog_backgroundInsetBottom, context.getResources().getDimensionPixelSize(C18818R.dimen.mtrl_alert_dialog_background_inset_bottom));
        typedArrayM51108i.recycle();
        if (context.getResources().getConfiguration().getLayoutDirection() == 1) {
            dimensionPixelSize3 = dimensionPixelSize;
            dimensionPixelSize = dimensionPixelSize3;
        }
        return new Rect(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize3, dimensionPixelSize4);
    }

    @NonNull
    /* renamed from: b */
    public static InsetDrawable m181153b(Drawable drawable, @NonNull Rect rect) {
        return new InsetDrawable(drawable, rect.left, rect.top, rect.right, rect.bottom);
    }
}
