package vl3;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.C1689f0;
import com.google.android.material.C18818R;
import p273h.C31123a;

/* compiled from: MaterialResources.java */
/* renamed from: vl3.c */
/* loaded from: classes10.dex */
public class C78028c {
    /* renamed from: a */
    public static ColorStateList m245190a(@NonNull Context context, @NonNull TypedArray typedArray, int i14) {
        int resourceId;
        ColorStateList colorStateListM92801a;
        return (!typedArray.hasValue(i14) || (resourceId = typedArray.getResourceId(i14, 0)) == 0 || (colorStateListM92801a = C31123a.m92801a(context, resourceId)) == null) ? typedArray.getColorStateList(i14) : colorStateListM92801a;
    }

    /* renamed from: b */
    public static ColorStateList m245191b(@NonNull Context context, @NonNull C1689f0 c1689f0, int i14) {
        int iM5671n;
        ColorStateList colorStateListM92801a;
        return (!c1689f0.m5676s(i14) || (iM5671n = c1689f0.m5671n(i14, 0)) == 0 || (colorStateListM92801a = C31123a.m92801a(context, iM5671n)) == null) ? c1689f0.m5660c(i14) : colorStateListM92801a;
    }

    /* renamed from: c */
    public static int m245192c(TypedValue typedValue) {
        return typedValue.getComplexUnit();
    }

    /* renamed from: d */
    public static int m245193d(@NonNull Context context, @NonNull TypedArray typedArray, int i14, int i15) {
        TypedValue typedValue = new TypedValue();
        if (!typedArray.getValue(i14, typedValue) || typedValue.type != 2) {
            return typedArray.getDimensionPixelSize(i14, i15);
        }
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{typedValue.data});
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, i15);
        typedArrayObtainStyledAttributes.recycle();
        return dimensionPixelSize;
    }

    /* renamed from: e */
    public static Drawable m245194e(@NonNull Context context, @NonNull TypedArray typedArray, int i14) {
        int resourceId;
        Drawable drawableM92802b;
        return (!typedArray.hasValue(i14) || (resourceId = typedArray.getResourceId(i14, 0)) == 0 || (drawableM92802b = C31123a.m92802b(context, resourceId)) == null) ? typedArray.getDrawable(i14) : drawableM92802b;
    }

    /* renamed from: f */
    public static int m245195f(@NonNull TypedArray typedArray, int i14, int i15) {
        return typedArray.hasValue(i14) ? i14 : i15;
    }

    /* renamed from: g */
    public static C78029d m245196g(@NonNull Context context, @NonNull TypedArray typedArray, int i14) {
        int resourceId;
        if (!typedArray.hasValue(i14) || (resourceId = typedArray.getResourceId(i14, 0)) == 0) {
            return null;
        }
        return new C78029d(context, resourceId);
    }

    /* renamed from: h */
    public static int m245197h(@NonNull Context context, int i14, int i15) throws Resources.NotFoundException {
        if (i14 != 0) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i14, C18818R.styleable.TextAppearance);
            TypedValue typedValue = new TypedValue();
            boolean value = typedArrayObtainStyledAttributes.getValue(C18818R.styleable.TextAppearance_android_textSize, typedValue);
            typedArrayObtainStyledAttributes.recycle();
            if (value) {
                return m245192c(typedValue) == 2 ? Math.round(TypedValue.complexToFloat(typedValue.data) * context.getResources().getDisplayMetrics().density) : TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics());
            }
        }
        return i15;
    }

    /* renamed from: i */
    public static boolean m245198i(@NonNull Context context) {
        return context.getResources().getConfiguration().fontScale >= 1.3f;
    }

    /* renamed from: j */
    public static boolean m245199j(@NonNull Context context) {
        return context.getResources().getConfiguration().fontScale >= 2.0f;
    }
}
