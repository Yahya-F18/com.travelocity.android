package p423m3;

import android.view.ViewGroup;
import androidx.annotation.NonNull;

/* compiled from: ViewGroupCompat.java */
/* renamed from: m3.h1 */
/* loaded from: classes.dex */
public final class C46043h1 {

    /* compiled from: ViewGroupCompat.java */
    /* renamed from: m3.h1$a */
    public static class a {
        /* renamed from: a */
        public static int m145288a(ViewGroup viewGroup) {
            return viewGroup.getNestedScrollAxes();
        }

        /* renamed from: b */
        public static boolean m145289b(ViewGroup viewGroup) {
            return viewGroup.isTransitionGroup();
        }

        /* renamed from: c */
        public static void m145290c(ViewGroup viewGroup, boolean z14) {
            viewGroup.setTransitionGroup(z14);
        }
    }

    /* renamed from: a */
    public static int m145286a(@NonNull ViewGroup viewGroup) {
        return viewGroup.getLayoutMode();
    }

    /* renamed from: b */
    public static boolean m145287b(@NonNull ViewGroup viewGroup) {
        return a.m145289b(viewGroup);
    }
}
