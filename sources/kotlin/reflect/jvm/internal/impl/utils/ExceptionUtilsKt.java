package kotlin.reflect.jvm.internal.impl.utils;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: exceptionUtils.kt */
/* loaded from: classes11.dex */
public final class ExceptionUtilsKt {
    /* renamed from: a */
    public static final boolean m130041a(@NotNull Throwable th4) {
        Intrinsics.checkNotNullParameter(th4, "<this>");
        Class<?> superclass = th4.getClass();
        while (!Intrinsics.m123810e(superclass.getCanonicalName(), "com.intellij.openapi.progress.ProcessCanceledException")) {
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    /* renamed from: b */
    public static final RuntimeException m130042b(@NotNull Throwable e14) throws Throwable {
        Intrinsics.checkNotNullParameter(e14, "e");
        throw e14;
    }
}
