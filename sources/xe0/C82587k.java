package xe0;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.Collection;

/* compiled from: Preconditions.java */
/* renamed from: xe0.k */
/* loaded from: classes17.dex */
public final class C82587k {
    /* renamed from: a */
    public static void m260873a(boolean z14, @NonNull String str) {
        if (!z14) {
            throw new IllegalArgumentException(str);
        }
    }

    @NonNull
    /* renamed from: b */
    public static String m260874b(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Must not be null or empty");
        }
        return str;
    }

    @NonNull
    /* renamed from: c */
    public static <T extends Collection<Y>, Y> T m260875c(@NonNull T t14) {
        if (t14.isEmpty()) {
            throw new IllegalArgumentException("Must not be empty.");
        }
        return t14;
    }

    @NonNull
    /* renamed from: d */
    public static <T> T m260876d(T t14) {
        return (T) m260877e(t14, "Argument must not be null");
    }

    @NonNull
    /* renamed from: e */
    public static <T> T m260877e(T t14, @NonNull String str) {
        if (t14 != null) {
            return t14;
        }
        throw new NullPointerException(str);
    }
}
