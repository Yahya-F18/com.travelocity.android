package androidx.customview.widget;

import android.graphics.Rect;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* compiled from: FocusStrategy.java */
/* renamed from: androidx.customview.widget.b */
/* loaded from: classes.dex */
public class C3857b {

    /* compiled from: FocusStrategy.java */
    /* renamed from: androidx.customview.widget.b$a */
    public interface a<T> {
        /* renamed from: a */
        void mo16874a(T t14, Rect rect);
    }

    /* compiled from: FocusStrategy.java */
    /* renamed from: androidx.customview.widget.b$b */
    public interface b<T, V> {
        /* renamed from: a */
        V mo16876a(T t14, int i14);

        /* renamed from: b */
        int mo16877b(T t14);
    }

    /* compiled from: FocusStrategy.java */
    /* renamed from: androidx.customview.widget.b$c */
    public static class c<T> implements Comparator<T> {

        /* renamed from: d */
        public final Rect f21427d = new Rect();

        /* renamed from: e */
        public final Rect f21428e = new Rect();

        /* renamed from: f */
        public final boolean f21429f;

        /* renamed from: g */
        public final a<T> f21430g;

        public c(boolean z14, a<T> aVar) {
            this.f21429f = z14;
            this.f21430g = aVar;
        }

        @Override // java.util.Comparator
        public int compare(T t14, T t15) {
            Rect rect = this.f21427d;
            Rect rect2 = this.f21428e;
            this.f21430g.mo16874a(t14, rect);
            this.f21430g.mo16874a(t15, rect2);
            int i14 = rect.top;
            int i15 = rect2.top;
            if (i14 < i15) {
                return -1;
            }
            if (i14 > i15) {
                return 1;
            }
            int i16 = rect.left;
            int i17 = rect2.left;
            if (i16 < i17) {
                return this.f21429f ? 1 : -1;
            }
            if (i16 > i17) {
                return this.f21429f ? -1 : 1;
            }
            int i18 = rect.bottom;
            int i19 = rect2.bottom;
            if (i18 < i19) {
                return -1;
            }
            if (i18 > i19) {
                return 1;
            }
            int i24 = rect.right;
            int i25 = rect2.right;
            if (i24 < i25) {
                return this.f21429f ? 1 : -1;
            }
            if (i24 > i25) {
                return this.f21429f ? -1 : 1;
            }
            return 0;
        }
    }

    /* renamed from: a */
    public static boolean m16880a(int i14, @NonNull Rect rect, @NonNull Rect rect2, @NonNull Rect rect3) {
        boolean zM16881b = m16881b(i14, rect, rect2);
        if (m16881b(i14, rect, rect3) || !zM16881b) {
            return false;
        }
        return !m16889j(i14, rect, rect3) || i14 == 17 || i14 == 66 || m16890k(i14, rect, rect2) < m16892m(i14, rect, rect3);
    }

    /* renamed from: b */
    public static boolean m16881b(int i14, @NonNull Rect rect, @NonNull Rect rect2) {
        if (i14 != 17) {
            if (i14 != 33) {
                if (i14 != 66) {
                    if (i14 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return rect2.right >= rect.left && rect2.left <= rect.right;
        }
        return rect2.bottom >= rect.top && rect2.top <= rect.bottom;
    }

    /* renamed from: c */
    public static <L, T> T m16882c(@NonNull L l14, @NonNull b<L, T> bVar, @NonNull a<T> aVar, T t14, @NonNull Rect rect, int i14) {
        Rect rect2 = new Rect(rect);
        if (i14 == 17) {
            rect2.offset(rect.width() + 1, 0);
        } else if (i14 == 33) {
            rect2.offset(0, rect.height() + 1);
        } else if (i14 == 66) {
            rect2.offset(-(rect.width() + 1), 0);
        } else {
            if (i14 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            rect2.offset(0, -(rect.height() + 1));
        }
        int iMo16877b = bVar.mo16877b(l14);
        Rect rect3 = new Rect();
        T t15 = null;
        for (int i15 = 0; i15 < iMo16877b; i15++) {
            T tMo16876a = bVar.mo16876a(l14, i15);
            if (tMo16876a != t14) {
                aVar.mo16874a(tMo16876a, rect3);
                if (m16887h(i14, rect, rect3, rect2)) {
                    rect2.set(rect3);
                    t15 = tMo16876a;
                }
            }
        }
        return t15;
    }

    /* renamed from: d */
    public static <L, T> T m16883d(@NonNull L l14, @NonNull b<L, T> bVar, @NonNull a<T> aVar, T t14, int i14, boolean z14, boolean z15) {
        int iMo16877b = bVar.mo16877b(l14);
        ArrayList arrayList = new ArrayList(iMo16877b);
        for (int i15 = 0; i15 < iMo16877b; i15++) {
            arrayList.add(bVar.mo16876a(l14, i15));
        }
        Collections.sort(arrayList, new c(z14, aVar));
        if (i14 == 1) {
            return (T) m16885f(t14, arrayList, z15);
        }
        if (i14 == 2) {
            return (T) m16884e(t14, arrayList, z15);
        }
        throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.");
    }

    /* renamed from: e */
    public static <T> T m16884e(T t14, ArrayList<T> arrayList, boolean z14) {
        int size = arrayList.size();
        int iLastIndexOf = (t14 == null ? -1 : arrayList.lastIndexOf(t14)) + 1;
        if (iLastIndexOf < size) {
            return arrayList.get(iLastIndexOf);
        }
        if (!z14 || size <= 0) {
            return null;
        }
        return arrayList.get(0);
    }

    /* renamed from: f */
    public static <T> T m16885f(T t14, ArrayList<T> arrayList, boolean z14) {
        int size = arrayList.size();
        int iIndexOf = (t14 == null ? size : arrayList.indexOf(t14)) - 1;
        if (iIndexOf >= 0) {
            return arrayList.get(iIndexOf);
        }
        if (!z14 || size <= 0) {
            return null;
        }
        return arrayList.get(size - 1);
    }

    /* renamed from: g */
    public static int m16886g(int i14, int i15) {
        return (i14 * 13 * i14) + (i15 * i15);
    }

    /* renamed from: h */
    public static boolean m16887h(int i14, @NonNull Rect rect, @NonNull Rect rect2, @NonNull Rect rect3) {
        if (!m16888i(rect, rect2, i14)) {
            return false;
        }
        if (m16888i(rect, rect3, i14) && !m16880a(i14, rect, rect2, rect3)) {
            return !m16880a(i14, rect, rect3, rect2) && m16886g(m16890k(i14, rect, rect2), m16894o(i14, rect, rect2)) < m16886g(m16890k(i14, rect, rect3), m16894o(i14, rect, rect3));
        }
        return true;
    }

    /* renamed from: i */
    public static boolean m16888i(@NonNull Rect rect, @NonNull Rect rect2, int i14) {
        if (i14 == 17) {
            int i15 = rect.right;
            int i16 = rect2.right;
            return (i15 > i16 || rect.left >= i16) && rect.left > rect2.left;
        }
        if (i14 == 33) {
            int i17 = rect.bottom;
            int i18 = rect2.bottom;
            return (i17 > i18 || rect.top >= i18) && rect.top > rect2.top;
        }
        if (i14 == 66) {
            int i19 = rect.left;
            int i24 = rect2.left;
            return (i19 < i24 || rect.right <= i24) && rect.right < rect2.right;
        }
        if (i14 != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        int i25 = rect.top;
        int i26 = rect2.top;
        return (i25 < i26 || rect.bottom <= i26) && rect.bottom < rect2.bottom;
    }

    /* renamed from: j */
    public static boolean m16889j(int i14, @NonNull Rect rect, @NonNull Rect rect2) {
        if (i14 == 17) {
            return rect.left >= rect2.right;
        }
        if (i14 == 33) {
            return rect.top >= rect2.bottom;
        }
        if (i14 == 66) {
            return rect.right <= rect2.left;
        }
        if (i14 == 130) {
            return rect.bottom <= rect2.top;
        }
        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
    }

    /* renamed from: k */
    public static int m16890k(int i14, @NonNull Rect rect, @NonNull Rect rect2) {
        return Math.max(0, m16891l(i14, rect, rect2));
    }

    /* renamed from: l */
    public static int m16891l(int i14, @NonNull Rect rect, @NonNull Rect rect2) {
        int i15;
        int i16;
        if (i14 == 17) {
            i15 = rect.left;
            i16 = rect2.right;
        } else if (i14 == 33) {
            i15 = rect.top;
            i16 = rect2.bottom;
        } else if (i14 == 66) {
            i15 = rect2.left;
            i16 = rect.right;
        } else {
            if (i14 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            i15 = rect2.top;
            i16 = rect.bottom;
        }
        return i15 - i16;
    }

    /* renamed from: m */
    public static int m16892m(int i14, @NonNull Rect rect, @NonNull Rect rect2) {
        return Math.max(1, m16893n(i14, rect, rect2));
    }

    /* renamed from: n */
    public static int m16893n(int i14, @NonNull Rect rect, @NonNull Rect rect2) {
        int i15;
        int i16;
        if (i14 == 17) {
            i15 = rect.left;
            i16 = rect2.left;
        } else if (i14 == 33) {
            i15 = rect.top;
            i16 = rect2.top;
        } else if (i14 == 66) {
            i15 = rect2.right;
            i16 = rect.right;
        } else {
            if (i14 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            i15 = rect2.bottom;
            i16 = rect.bottom;
        }
        return i15 - i16;
    }

    /* renamed from: o */
    public static int m16894o(int i14, @NonNull Rect rect, @NonNull Rect rect2) {
        if (i14 != 17) {
            if (i14 != 33) {
                if (i14 != 66) {
                    if (i14 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return Math.abs((rect.left + (rect.width() / 2)) - (rect2.left + (rect2.width() / 2)));
        }
        return Math.abs((rect.top + (rect.height() / 2)) - (rect2.top + (rect2.height() / 2)));
    }
}
