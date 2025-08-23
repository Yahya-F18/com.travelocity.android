package ge0;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;
import com.expedia.bookings.utils.Constants;

/* compiled from: MemorySizeCalculator.java */
/* renamed from: ge0.i */
/* loaded from: classes17.dex */
public final class C29718i {

    /* renamed from: a */
    public final int f110864a;

    /* renamed from: b */
    public final int f110865b;

    /* renamed from: c */
    public final Context f110866c;

    /* renamed from: d */
    public final int f110867d;

    /* compiled from: MemorySizeCalculator.java */
    /* renamed from: ge0.i$a */
    public static final class a {

        /* renamed from: i */
        public static final int f110868i = 1;

        /* renamed from: a */
        public final Context f110869a;

        /* renamed from: b */
        public ActivityManager f110870b;

        /* renamed from: c */
        public c f110871c;

        /* renamed from: e */
        public float f110873e;

        /* renamed from: d */
        public float f110872d = 2.0f;

        /* renamed from: f */
        public float f110874f = 0.4f;

        /* renamed from: g */
        public float f110875g = 0.33f;

        /* renamed from: h */
        public int f110876h = 4194304;

        public a(Context context) {
            this.f110873e = f110868i;
            this.f110869a = context;
            this.f110870b = (ActivityManager) context.getSystemService("activity");
            this.f110871c = new b(context.getResources().getDisplayMetrics());
            if (C29718i.m88610e(this.f110870b)) {
                this.f110873e = 0.0f;
            }
        }

        /* renamed from: a */
        public C29718i m88615a() {
            return new C29718i(this);
        }
    }

    /* compiled from: MemorySizeCalculator.java */
    /* renamed from: ge0.i$b */
    public static final class b implements c {

        /* renamed from: a */
        public final DisplayMetrics f110877a;

        public b(DisplayMetrics displayMetrics) {
            this.f110877a = displayMetrics;
        }

        @Override // ge0.C29718i.c
        /* renamed from: a */
        public int mo88616a() {
            return this.f110877a.heightPixels;
        }

        @Override // ge0.C29718i.c
        /* renamed from: b */
        public int mo88617b() {
            return this.f110877a.widthPixels;
        }
    }

    /* compiled from: MemorySizeCalculator.java */
    /* renamed from: ge0.i$c */
    public interface c {
        /* renamed from: a */
        int mo88616a();

        /* renamed from: b */
        int mo88617b();
    }

    public C29718i(a aVar) {
        this.f110866c = aVar.f110869a;
        int i14 = m88610e(aVar.f110870b) ? aVar.f110876h / 2 : aVar.f110876h;
        this.f110867d = i14;
        int iM88609c = m88609c(aVar.f110870b, aVar.f110874f, aVar.f110875g);
        float fMo88617b = aVar.f110871c.mo88617b() * aVar.f110871c.mo88616a() * 4;
        int iRound = Math.round(aVar.f110873e * fMo88617b);
        int iRound2 = Math.round(fMo88617b * aVar.f110872d);
        int i15 = iM88609c - i14;
        int i16 = iRound2 + iRound;
        if (i16 <= i15) {
            this.f110865b = iRound2;
            this.f110864a = iRound;
        } else {
            float f14 = i15;
            float f15 = aVar.f110873e;
            float f16 = aVar.f110872d;
            float f17 = f14 / (f15 + f16);
            this.f110865b = Math.round(f16 * f17);
            this.f110864a = Math.round(f17 * aVar.f110873e);
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append("Calculation complete, Calculated memory cache size: ");
            sb4.append(m88614f(this.f110865b));
            sb4.append(", pool size: ");
            sb4.append(m88614f(this.f110864a));
            sb4.append(", byte array size: ");
            sb4.append(m88614f(i14));
            sb4.append(", memory class limited? ");
            sb4.append(i16 > iM88609c);
            sb4.append(", max size: ");
            sb4.append(m88614f(iM88609c));
            sb4.append(", memoryClass: ");
            sb4.append(aVar.f110870b.getMemoryClass());
            sb4.append(", isLowMemoryDevice: ");
            sb4.append(m88610e(aVar.f110870b));
            Log.d("MemorySizeCalculator", sb4.toString());
        }
    }

    /* renamed from: c */
    public static int m88609c(ActivityManager activityManager, float f14, float f15) {
        float memoryClass = activityManager.getMemoryClass() * Constants.DEFAULT_MAX_CACHE_SIZE;
        if (m88610e(activityManager)) {
            f14 = f15;
        }
        return Math.round(memoryClass * f14);
    }

    @TargetApi(19)
    /* renamed from: e */
    public static boolean m88610e(ActivityManager activityManager) {
        return activityManager.isLowRamDevice();
    }

    /* renamed from: a */
    public int m88611a() {
        return this.f110867d;
    }

    /* renamed from: b */
    public int m88612b() {
        return this.f110864a;
    }

    /* renamed from: d */
    public int m88613d() {
        return this.f110865b;
    }

    /* renamed from: f */
    public final String m88614f(int i14) {
        return Formatter.formatFileSize(this.f110866c, i14);
    }
}
