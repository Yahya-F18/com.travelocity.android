package tl3;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.TypedValue;
import android.view.animation.AnimationUtils;
import androidx.annotation.NonNull;
import p052c3.C7444e;
import p463o3.C56871a;
import vl3.C78027b;

/* compiled from: MotionUtils.java */
/* renamed from: tl3.a */
/* loaded from: classes10.dex */
public class C73236a {
    /* renamed from: a */
    public static float m230846a(String[] strArr, int i14) throws NumberFormatException {
        float f14 = Float.parseFloat(strArr[i14]);
        if (f14 >= 0.0f && f14 <= 1.0f) {
            return f14;
        }
        throw new IllegalArgumentException("Motion easing control point value must be between 0 and 1; instead got: " + f14);
    }

    /* renamed from: b */
    public static String m230847b(String str, String str2) {
        return str.substring(str2.length() + 1, str.length() - 1);
    }

    /* renamed from: c */
    public static TimeInterpolator m230848c(String str) {
        if (!m230850e(str, "cubic-bezier")) {
            if (m230850e(str, "path")) {
                return C56871a.m177337b(C7444e.m31292e(m230847b(str, "path")));
            }
            throw new IllegalArgumentException("Invalid motion easing type: " + str);
        }
        String[] strArrSplit = m230847b(str, "cubic-bezier").split(",");
        if (strArrSplit.length == 4) {
            return C56871a.m177336a(m230846a(strArrSplit, 0), m230846a(strArrSplit, 1), m230846a(strArrSplit, 2), m230846a(strArrSplit, 3));
        }
        throw new IllegalArgumentException("Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: " + strArrSplit.length);
    }

    /* renamed from: d */
    public static boolean m230849d(String str) {
        return m230850e(str, "cubic-bezier") || m230850e(str, "path");
    }

    /* renamed from: e */
    public static boolean m230850e(String str, String str2) {
        StringBuilder sb4 = new StringBuilder();
        sb4.append(str2);
        sb4.append("(");
        return str.startsWith(sb4.toString()) && str.endsWith(")");
    }

    /* renamed from: f */
    public static int m230851f(@NonNull Context context, int i14, int i15) {
        return C78027b.m245186c(context, i14, i15);
    }

    @NonNull
    /* renamed from: g */
    public static TimeInterpolator m230852g(@NonNull Context context, int i14, @NonNull TimeInterpolator timeInterpolator) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i14, typedValue, true)) {
            return timeInterpolator;
        }
        if (typedValue.type != 3) {
            throw new IllegalArgumentException("Motion easing theme attribute must be an @interpolator resource for ?attr/motionEasing*Interpolator attributes or a string for ?attr/motionEasing* attributes.");
        }
        String strValueOf = String.valueOf(typedValue.string);
        return m230849d(strValueOf) ? m230848c(strValueOf) : AnimationUtils.loadInterpolator(context, typedValue.resourceId);
    }
}
