package androidx.work;

import android.util.Log;
import androidx.annotation.NonNull;

/* compiled from: Logger.java */
/* renamed from: androidx.work.v */
/* loaded from: classes12.dex */
public abstract class AbstractC4957v {

    /* renamed from: a */
    public static final Object f27054a = new Object();

    /* renamed from: b */
    public static volatile AbstractC4957v f27055b = null;

    /* renamed from: c */
    public static final int f27056c = 20;

    /* compiled from: Logger.java */
    /* renamed from: androidx.work.v$a */
    public static class a extends AbstractC4957v {

        /* renamed from: d */
        public final int f27057d;

        public a(int i14) {
            super(i14);
            this.f27057d = i14;
        }

        @Override // androidx.work.AbstractC4957v
        /* renamed from: a */
        public void mo23601a(@NonNull String str, @NonNull String str2) {
            if (this.f27057d <= 3) {
                Log.d(str, str2);
            }
        }

        @Override // androidx.work.AbstractC4957v
        /* renamed from: b */
        public void mo23602b(@NonNull String str, @NonNull String str2, @NonNull Throwable th4) {
            if (this.f27057d <= 3) {
                Log.d(str, str2, th4);
            }
        }

        @Override // androidx.work.AbstractC4957v
        /* renamed from: c */
        public void mo23603c(@NonNull String str, @NonNull String str2) {
            if (this.f27057d <= 6) {
                Log.e(str, str2);
            }
        }

        @Override // androidx.work.AbstractC4957v
        /* renamed from: d */
        public void mo23604d(@NonNull String str, @NonNull String str2, @NonNull Throwable th4) {
            if (this.f27057d <= 6) {
                Log.e(str, str2, th4);
            }
        }

        @Override // androidx.work.AbstractC4957v
        /* renamed from: f */
        public void mo23605f(@NonNull String str, @NonNull String str2) {
            if (this.f27057d <= 4) {
                Log.i(str, str2);
            }
        }

        @Override // androidx.work.AbstractC4957v
        /* renamed from: g */
        public void mo23606g(@NonNull String str, @NonNull String str2, @NonNull Throwable th4) {
            if (this.f27057d <= 4) {
                Log.i(str, str2, th4);
            }
        }

        @Override // androidx.work.AbstractC4957v
        /* renamed from: j */
        public void mo23607j(@NonNull String str, @NonNull String str2) {
            if (this.f27057d <= 2) {
                Log.v(str, str2);
            }
        }

        @Override // androidx.work.AbstractC4957v
        /* renamed from: k */
        public void mo23608k(@NonNull String str, @NonNull String str2) {
            if (this.f27057d <= 5) {
                Log.w(str, str2);
            }
        }

        @Override // androidx.work.AbstractC4957v
        /* renamed from: l */
        public void mo23609l(@NonNull String str, @NonNull String str2, @NonNull Throwable th4) {
            if (this.f27057d <= 5) {
                Log.w(str, str2, th4);
            }
        }
    }

    public AbstractC4957v(int i14) {
    }

    @NonNull
    /* renamed from: e */
    public static AbstractC4957v m23598e() {
        AbstractC4957v abstractC4957v;
        synchronized (f27054a) {
            try {
                if (f27055b == null) {
                    f27055b = new a(3);
                }
                abstractC4957v = f27055b;
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return abstractC4957v;
    }

    /* renamed from: h */
    public static void m23599h(@NonNull AbstractC4957v abstractC4957v) {
        synchronized (f27054a) {
            f27055b = abstractC4957v;
        }
    }

    @NonNull
    /* renamed from: i */
    public static String m23600i(@NonNull String str) {
        int length = str.length();
        StringBuilder sb4 = new StringBuilder(23);
        sb4.append("WM-");
        int i14 = f27056c;
        if (length >= i14) {
            sb4.append(str.substring(0, i14));
        } else {
            sb4.append(str);
        }
        return sb4.toString();
    }

    /* renamed from: a */
    public abstract void mo23601a(@NonNull String str, @NonNull String str2);

    /* renamed from: b */
    public abstract void mo23602b(@NonNull String str, @NonNull String str2, @NonNull Throwable th4);

    /* renamed from: c */
    public abstract void mo23603c(@NonNull String str, @NonNull String str2);

    /* renamed from: d */
    public abstract void mo23604d(@NonNull String str, @NonNull String str2, @NonNull Throwable th4);

    /* renamed from: f */
    public abstract void mo23605f(@NonNull String str, @NonNull String str2);

    /* renamed from: g */
    public abstract void mo23606g(@NonNull String str, @NonNull String str2, @NonNull Throwable th4);

    /* renamed from: j */
    public abstract void mo23607j(@NonNull String str, @NonNull String str2);

    /* renamed from: k */
    public abstract void mo23608k(@NonNull String str, @NonNull String str2);

    /* renamed from: l */
    public abstract void mo23609l(@NonNull String str, @NonNull String str2, @NonNull Throwable th4);
}
