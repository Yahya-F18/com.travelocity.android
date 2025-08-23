package androidx.test.internal.util;

import androidx.test.internal.platform.ServiceLoaderWrapper;
import androidx.test.internal.platform.ThreadChecker;
import java.util.List;

/* loaded from: classes12.dex */
public final class Checks {

    /* renamed from: a */
    public static final ThreadChecker f26394a;

    static {
        List listM22917a = ServiceLoaderWrapper.m22917a(ThreadChecker.class);
        if (listM22917a.isEmpty()) {
            f26394a = new ThreadChecker() { // from class: androidx.test.internal.util.Checks.1
            };
        } else {
            if (listM22917a.size() != 1) {
                throw new IllegalStateException(String.format("Found more than one %s implementations.", ThreadChecker.class.getName()));
            }
            f26394a = (ThreadChecker) listM22917a.get(0);
        }
    }

    /* renamed from: a */
    public static <T> T m22918a(T t14) {
        t14.getClass();
        return t14;
    }
}
