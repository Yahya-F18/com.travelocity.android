package p423m3;

import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import androidx.annotation.NonNull;

/* compiled from: ViewParentCompat.java */
/* renamed from: m3.k1 */
/* loaded from: classes.dex */
public final class C46055k1 {

    /* compiled from: ViewParentCompat.java */
    /* renamed from: m3.k1$a */
    public static class a {
        /* renamed from: a */
        public static boolean m145317a(ViewParent viewParent, View view, float f14, float f15, boolean z14) {
            return viewParent.onNestedFling(view, f14, f15, z14);
        }

        /* renamed from: b */
        public static boolean m145318b(ViewParent viewParent, View view, float f14, float f15) {
            return viewParent.onNestedPreFling(view, f14, f15);
        }

        /* renamed from: c */
        public static void m145319c(ViewParent viewParent, View view, int i14, int i15, int[] iArr) {
            viewParent.onNestedPreScroll(view, i14, i15, iArr);
        }

        /* renamed from: d */
        public static void m145320d(ViewParent viewParent, View view, int i14, int i15, int i16, int i17) {
            viewParent.onNestedScroll(view, i14, i15, i16, i17);
        }

        /* renamed from: e */
        public static void m145321e(ViewParent viewParent, View view, View view2, int i14) {
            viewParent.onNestedScrollAccepted(view, view2, i14);
        }

        /* renamed from: f */
        public static boolean m145322f(ViewParent viewParent, View view, View view2, int i14) {
            return viewParent.onStartNestedScroll(view, view2, i14);
        }

        /* renamed from: g */
        public static void m145323g(ViewParent viewParent, View view) {
            viewParent.onStopNestedScroll(view);
        }
    }

    /* renamed from: a */
    public static boolean m145310a(@NonNull ViewParent viewParent, @NonNull View view, float f14, float f15, boolean z14) {
        try {
            return a.m145317a(viewParent, view, f14, f15, z14);
        } catch (AbstractMethodError e14) {
            Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedFling", e14);
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m145311b(@NonNull ViewParent viewParent, @NonNull View view, float f14, float f15) {
        try {
            return a.m145318b(viewParent, view, f14, f15);
        } catch (AbstractMethodError e14) {
            Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedPreFling", e14);
            return false;
        }
    }

    /* renamed from: c */
    public static void m145312c(@NonNull ViewParent viewParent, @NonNull View view, int i14, int i15, @NonNull int[] iArr, int i16) {
        if (viewParent instanceof InterfaceC46038g0) {
            ((InterfaceC46038g0) viewParent).onNestedPreScroll(view, i14, i15, iArr, i16);
            return;
        }
        if (i16 == 0) {
            try {
                a.m145319c(viewParent, view, i14, i15, iArr);
            } catch (AbstractMethodError e14) {
                Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedPreScroll", e14);
            }
        }
    }

    /* renamed from: d */
    public static void m145313d(@NonNull ViewParent viewParent, @NonNull View view, int i14, int i15, int i16, int i17, int i18, @NonNull int[] iArr) {
        if (viewParent instanceof InterfaceC46042h0) {
            ((InterfaceC46042h0) viewParent).onNestedScroll(view, i14, i15, i16, i17, i18, iArr);
            return;
        }
        iArr[0] = iArr[0] + i16;
        iArr[1] = iArr[1] + i17;
        if (viewParent instanceof InterfaceC46038g0) {
            ((InterfaceC46038g0) viewParent).onNestedScroll(view, i14, i15, i16, i17, i18);
            return;
        }
        if (i18 == 0) {
            try {
                a.m145320d(viewParent, view, i14, i15, i16, i17);
            } catch (AbstractMethodError e14) {
                Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedScroll", e14);
            }
        }
    }

    /* renamed from: e */
    public static void m145314e(@NonNull ViewParent viewParent, @NonNull View view, @NonNull View view2, int i14, int i15) {
        if (viewParent instanceof InterfaceC46038g0) {
            ((InterfaceC46038g0) viewParent).onNestedScrollAccepted(view, view2, i14, i15);
            return;
        }
        if (i15 == 0) {
            try {
                a.m145321e(viewParent, view, view2, i14);
            } catch (AbstractMethodError e14) {
                Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedScrollAccepted", e14);
            }
        }
    }

    /* renamed from: f */
    public static boolean m145315f(@NonNull ViewParent viewParent, @NonNull View view, @NonNull View view2, int i14, int i15) {
        if (viewParent instanceof InterfaceC46038g0) {
            return ((InterfaceC46038g0) viewParent).onStartNestedScroll(view, view2, i14, i15);
        }
        if (i15 != 0) {
            return false;
        }
        try {
            return a.m145322f(viewParent, view, view2, i14);
        } catch (AbstractMethodError e14) {
            Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onStartNestedScroll", e14);
            return false;
        }
    }

    /* renamed from: g */
    public static void m145316g(@NonNull ViewParent viewParent, @NonNull View view, int i14) {
        if (viewParent instanceof InterfaceC46038g0) {
            ((InterfaceC46038g0) viewParent).onStopNestedScroll(view, i14);
            return;
        }
        if (i14 == 0) {
            try {
                a.m145323g(viewParent, view);
            } catch (AbstractMethodError e14) {
                Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onStopNestedScroll", e14);
            }
        }
    }
}
