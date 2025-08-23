package vl3;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.NonNull;

/* compiled from: MaterialAttributes.java */
/* renamed from: vl3.b */
/* loaded from: classes10.dex */
public class C78027b {
    /* renamed from: a */
    public static TypedValue m245184a(@NonNull Context context, int i14) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i14, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    /* renamed from: b */
    public static boolean m245185b(@NonNull Context context, int i14, boolean z14) {
        TypedValue typedValueM245184a = m245184a(context, i14);
        return (typedValueM245184a == null || typedValueM245184a.type != 18) ? z14 : typedValueM245184a.data != 0;
    }

    /* renamed from: c */
    public static int m245186c(@NonNull Context context, int i14, int i15) {
        TypedValue typedValueM245184a = m245184a(context, i14);
        return (typedValueM245184a == null || typedValueM245184a.type != 16) ? i15 : typedValueM245184a.data;
    }

    /* renamed from: d */
    public static int m245187d(@NonNull Context context, int i14, @NonNull String str) {
        return m245188e(context, i14, str).data;
    }

    @NonNull
    /* renamed from: e */
    public static TypedValue m245188e(@NonNull Context context, int i14, @NonNull String str) {
        TypedValue typedValueM245184a = m245184a(context, i14);
        if (typedValueM245184a != null) {
            return typedValueM245184a;
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", str, context.getResources().getResourceName(i14)));
    }

    @NonNull
    /* renamed from: f */
    public static TypedValue m245189f(@NonNull View view, int i14) {
        return m245188e(view.getContext(), i14, view.getClass().getCanonicalName());
    }
}
