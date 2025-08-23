package wl3;

import android.R;
import android.annotation.TargetApi;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.StateSet;
import androidx.annotation.NonNull;
import com.expedia.bookings.data.SuggestionResultType;
import p052c3.C7441b;

/* compiled from: RippleUtils.java */
/* renamed from: wl3.a */
/* loaded from: classes10.dex */
public class C80033a {

    /* renamed from: a */
    public static final boolean f330257a = true;

    /* renamed from: b */
    public static final int[] f330258b = {R.attr.state_pressed};

    /* renamed from: c */
    public static final int[] f330259c = {R.attr.state_hovered, R.attr.state_focused};

    /* renamed from: d */
    public static final int[] f330260d = {R.attr.state_focused};

    /* renamed from: e */
    public static final int[] f330261e = {R.attr.state_hovered};

    /* renamed from: f */
    public static final int[] f330262f = {R.attr.state_selected, R.attr.state_pressed};

    /* renamed from: g */
    public static final int[] f330263g = {R.attr.state_selected, R.attr.state_hovered, R.attr.state_focused};

    /* renamed from: h */
    public static final int[] f330264h = {R.attr.state_selected, R.attr.state_focused};

    /* renamed from: i */
    public static final int[] f330265i = {R.attr.state_selected, R.attr.state_hovered};

    /* renamed from: j */
    public static final int[] f330266j = {R.attr.state_selected};

    /* renamed from: k */
    public static final int[] f330267k = {R.attr.state_enabled, R.attr.state_pressed};

    /* renamed from: l */
    public static final String f330268l = C80033a.class.getSimpleName();

    @NonNull
    /* renamed from: a */
    public static ColorStateList m252418a(ColorStateList colorStateList) {
        if (f330257a) {
            int[] iArr = f330260d;
            return new ColorStateList(new int[][]{f330266j, iArr, StateSet.NOTHING}, new int[]{m252420c(colorStateList, f330262f), m252420c(colorStateList, iArr), m252420c(colorStateList, f330258b)});
        }
        int[] iArr2 = f330262f;
        int[] iArr3 = f330263g;
        int[] iArr4 = f330264h;
        int[] iArr5 = f330265i;
        int[] iArr6 = f330258b;
        int[] iArr7 = f330259c;
        int[] iArr8 = f330260d;
        int[] iArr9 = f330261e;
        return new ColorStateList(new int[][]{iArr2, iArr3, iArr4, iArr5, f330266j, iArr6, iArr7, iArr8, iArr9, StateSet.NOTHING}, new int[]{m252420c(colorStateList, iArr2), m252420c(colorStateList, iArr3), m252420c(colorStateList, iArr4), m252420c(colorStateList, iArr5), 0, m252420c(colorStateList, iArr6), m252420c(colorStateList, iArr7), m252420c(colorStateList, iArr8), m252420c(colorStateList, iArr9), 0});
    }

    @TargetApi(21)
    /* renamed from: b */
    public static int m252419b(int i14) {
        return C7441b.m31279q(i14, Math.min(Color.alpha(i14) * 2, SuggestionResultType.REGION));
    }

    /* renamed from: c */
    public static int m252420c(ColorStateList colorStateList, int[] iArr) {
        int colorForState = colorStateList != null ? colorStateList.getColorForState(iArr, colorStateList.getDefaultColor()) : 0;
        return f330257a ? m252419b(colorForState) : colorForState;
    }

    @NonNull
    /* renamed from: d */
    public static ColorStateList m252421d(ColorStateList colorStateList) {
        return colorStateList != null ? colorStateList : ColorStateList.valueOf(0);
    }

    /* renamed from: e */
    public static boolean m252422e(@NonNull int[] iArr) {
        boolean z14 = false;
        boolean z15 = false;
        for (int i14 : iArr) {
            if (i14 == 16842910) {
                z14 = true;
            } else if (i14 == 16842908 || i14 == 16842919 || i14 == 16843623) {
                z15 = true;
            }
        }
        return z14 && z15;
    }
}
