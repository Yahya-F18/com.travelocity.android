package kotlin.jvm.internal;

import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.util.Arrays;
import kotlin.SinceKotlin;
import kotlin.UninitializedPropertyAccessException;

/* loaded from: classes11.dex */
public class Intrinsics {

    @SinceKotlin
    public static class Kotlin {
        private Kotlin() {
        }
    }

    private Intrinsics() {
    }

    @SinceKotlin
    /* renamed from: a */
    public static boolean m123806a(float f14, Float f15) {
        return f15 != null && f14 == f15.floatValue();
    }

    @SinceKotlin
    /* renamed from: b */
    public static boolean m123807b(Double d14, double d15) {
        return d14 != null && d14.doubleValue() == d15;
    }

    @SinceKotlin
    /* renamed from: c */
    public static boolean m123808c(Float f14, float f15) {
        return f14 != null && f14.floatValue() == f15;
    }

    public static void checkNotNullExpressionValue(Object obj, String str) {
        if (obj != null) {
            return;
        }
        throw ((NullPointerException) m123819n(new NullPointerException(str + " must not be null")));
    }

    public static void checkNotNullParameter(Object obj, String str) {
        if (obj == null) {
            m123824s(str);
        }
    }

    @SinceKotlin
    /* renamed from: d */
    public static boolean m123809d(Float f14, Float f15) {
        return f14 == null ? f15 == null : f15 != null && f14.floatValue() == f15.floatValue();
    }

    /* renamed from: e */
    public static boolean m123810e(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    /* renamed from: f */
    public static void m123811f(Object obj, String str) {
        if (obj != null) {
            return;
        }
        throw ((IllegalStateException) m123819n(new IllegalStateException(str + " must not be null")));
    }

    /* renamed from: g */
    public static void m123812g(Object obj) {
        if (obj == null) {
            m123822q();
        }
    }

    /* renamed from: h */
    public static void m123813h(Object obj, String str) {
        if (obj == null) {
            m123823r(str);
        }
    }

    /* renamed from: i */
    public static int m123814i(int i14, int i15) {
        if (i14 < i15) {
            return -1;
        }
        return i14 == i15 ? 0 : 1;
    }

    /* renamed from: j */
    public static int m123815j(long j14, long j15) {
        if (j14 < j15) {
            return -1;
        }
        return j14 == j15 ? 0 : 1;
    }

    /* renamed from: k */
    public static String m123816k(String str) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        String name = Intrinsics.class.getName();
        int i14 = 0;
        while (!stackTrace[i14].getClassName().equals(name)) {
            i14++;
        }
        while (stackTrace[i14].getClassName().equals(name)) {
            i14++;
        }
        StackTraceElement stackTraceElement = stackTrace[i14];
        return "Parameter specified as non-null is null: method " + stackTraceElement.getClassName() + TypeaheadConstants.DOT_VALUE + stackTraceElement.getMethodName() + ", parameter " + str;
    }

    /* renamed from: l */
    public static void m123817l() {
        m123825t();
    }

    /* renamed from: m */
    public static void m123818m(int i14, String str) {
        m123825t();
    }

    /* renamed from: n */
    public static <T extends Throwable> T m123819n(T t14) {
        return (T) m123820o(t14, Intrinsics.class.getName());
    }

    /* renamed from: o */
    public static <T extends Throwable> T m123820o(T t14, String str) {
        StackTraceElement[] stackTrace = t14.getStackTrace();
        int length = stackTrace.length;
        int i14 = -1;
        for (int i15 = 0; i15 < length; i15++) {
            if (str.equals(stackTrace[i15].getClassName())) {
                i14 = i15;
            }
        }
        t14.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i14 + 1, length));
        return t14;
    }

    /* renamed from: p */
    public static String m123821p(String str, Object obj) {
        return str + obj;
    }

    @SinceKotlin
    /* renamed from: q */
    public static void m123822q() {
        throw ((NullPointerException) m123819n(new NullPointerException()));
    }

    @SinceKotlin
    /* renamed from: r */
    public static void m123823r(String str) {
        throw ((NullPointerException) m123819n(new NullPointerException(str)));
    }

    /* renamed from: s */
    public static void m123824s(String str) {
        throw ((NullPointerException) m123819n(new NullPointerException(m123816k(str))));
    }

    /* renamed from: t */
    public static void m123825t() {
        m123826u("This function has a reified type parameter and thus can only be inlined at compilation time, not called directly.");
    }

    /* renamed from: u */
    public static void m123826u(String str) {
        throw new UnsupportedOperationException(str);
    }

    /* renamed from: v */
    public static void m123827v(String str) {
        throw ((UninitializedPropertyAccessException) m123819n(new UninitializedPropertyAccessException(str)));
    }

    /* renamed from: w */
    public static void m123828w(String str) {
        m123827v("lateinit property " + str + " has not been initialized");
    }
}
