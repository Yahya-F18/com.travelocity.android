package p370k4;

import android.annotation.SuppressLint;
import android.os.Build;
import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* compiled from: EmojiExclusions.java */
/* renamed from: k4.d */
/* loaded from: classes.dex */
public class C38672d {

    /* compiled from: EmojiExclusions.java */
    /* renamed from: k4.d$a */
    public static class a {
        @NonNull
        /* renamed from: a */
        public static Set<int[]> m115600a() {
            return b.m115601a();
        }
    }

    /* compiled from: EmojiExclusions.java */
    /* renamed from: k4.d$b */
    public static class b {
        @NonNull
        @SuppressLint({"BanUncheckedReflection"})
        /* renamed from: a */
        public static Set<int[]> m115601a() {
            try {
                Object objInvoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", null).invoke(null, null);
                if (objInvoke == null) {
                    return Collections.EMPTY_SET;
                }
                Set<int[]> set = (Set) objInvoke;
                Iterator<int[]> it = set.iterator();
                while (it.hasNext()) {
                    if (!(it.next() instanceof int[])) {
                        return Collections.EMPTY_SET;
                    }
                }
                return set;
            } catch (Throwable unused) {
                return Collections.EMPTY_SET;
            }
        }
    }

    @NonNull
    /* renamed from: a */
    public static Set<int[]> m115599a() {
        return Build.VERSION.SDK_INT >= 34 ? a.m115600a() : b.m115601a();
    }
}
