package nl3;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.NonNull;
import com.expedia.bookings.data.SuggestionResultType;
import p005a3.C0149a;
import p052c3.C7441b;
import vl3.C78027b;

/* compiled from: MaterialColors.java */
/* renamed from: nl3.a */
/* loaded from: classes10.dex */
public class C55414a {
    /* renamed from: a */
    public static int m172598a(int i14, int i15) {
        return C7441b.m31279q(i14, (Color.alpha(i14) * i15) / SuggestionResultType.REGION);
    }

    /* renamed from: b */
    public static int m172599b(@NonNull Context context, int i14, int i15) {
        TypedValue typedValueM245184a = C78027b.m245184a(context, i14);
        return typedValueM245184a != null ? m172608k(context, typedValueM245184a) : i15;
    }

    /* renamed from: c */
    public static int m172600c(Context context, int i14, String str) {
        return m172608k(context, C78027b.m245188e(context, i14, str));
    }

    /* renamed from: d */
    public static int m172601d(@NonNull View view, int i14) {
        return m172608k(view.getContext(), C78027b.m245189f(view, i14));
    }

    /* renamed from: e */
    public static int m172602e(@NonNull View view, int i14, int i15) {
        return m172599b(view.getContext(), i14, i15);
    }

    /* renamed from: f */
    public static ColorStateList m172603f(@NonNull Context context, int i14) {
        TypedValue typedValueM245184a = C78027b.m245184a(context, i14);
        if (typedValueM245184a == null) {
            return null;
        }
        int i15 = typedValueM245184a.resourceId;
        if (i15 != 0) {
            return C0149a.getColorStateList(context, i15);
        }
        int i16 = typedValueM245184a.data;
        if (i16 != 0) {
            return ColorStateList.valueOf(i16);
        }
        return null;
    }

    /* renamed from: g */
    public static boolean m172604g(int i14) {
        return i14 != 0 && C7441b.m31269g(i14) > 0.5d;
    }

    /* renamed from: h */
    public static int m172605h(int i14, int i15) {
        return C7441b.m31274l(i15, i14);
    }

    /* renamed from: i */
    public static int m172606i(int i14, int i15, float f14) {
        return m172605h(i14, C7441b.m31279q(i15, Math.round(Color.alpha(i15) * f14)));
    }

    /* renamed from: j */
    public static int m172607j(@NonNull View view, int i14, int i15, float f14) {
        return m172606i(m172601d(view, i14), m172601d(view, i15), f14);
    }

    /* renamed from: k */
    public static int m172608k(@NonNull Context context, @NonNull TypedValue typedValue) {
        int i14 = typedValue.resourceId;
        return i14 != 0 ? C0149a.getColor(context, i14) : typedValue.data;
    }
}
