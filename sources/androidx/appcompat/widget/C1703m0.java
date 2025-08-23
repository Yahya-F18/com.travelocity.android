package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.graphics.Insets;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import androidx.annotation.NonNull;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: ViewUtils.java */
/* renamed from: androidx.appcompat.widget.m0 */
/* loaded from: classes.dex */
public class C1703m0 {

    /* renamed from: a */
    public static final boolean f8339a = true;

    /* compiled from: ViewUtils.java */
    /* renamed from: androidx.appcompat.widget.m0$a */
    public static class a {
        /* renamed from: a */
        public static void m5754a(@NonNull View view, @NonNull Rect rect, @NonNull Rect rect2) {
            Insets systemWindowInsets = view.computeSystemWindowInsets(new WindowInsets.Builder().setSystemWindowInsets(Insets.of(rect)).build(), rect2).getSystemWindowInsets();
            rect.set(systemWindowInsets.left, systemWindowInsets.top, systemWindowInsets.right, systemWindowInsets.bottom);
        }
    }

    /* renamed from: a */
    public static void m5751a(@NonNull View view, @NonNull Rect rect, @NonNull Rect rect2) {
        a.m5754a(view, rect, rect2);
    }

    /* renamed from: b */
    public static boolean m5752b(View view) {
        return view.getLayoutDirection() == 1;
    }

    @SuppressLint({"BanUncheckedReflection"})
    /* renamed from: c */
    public static void m5753c(View view) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        try {
            Method method = view.getClass().getMethod("makeOptionalFitsSystemWindows", null);
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            method.invoke(view, null);
        } catch (IllegalAccessException e14) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e14);
        } catch (NoSuchMethodException unused) {
            Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
        } catch (InvocationTargetException e15) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e15);
        }
    }
}
