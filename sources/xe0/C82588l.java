package xe0;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import ie0.InterfaceC34160l;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Queue;

/* compiled from: Util.java */
/* renamed from: xe0.l */
/* loaded from: classes17.dex */
public final class C82588l {

    /* renamed from: a */
    public static final char[] f340889a = "0123456789abcdef".toCharArray();

    /* renamed from: b */
    public static final char[] f340890b = new char[64];

    /* renamed from: c */
    public static volatile Handler f340891c;

    /* compiled from: Util.java */
    /* renamed from: xe0.l$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f340892a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f340892a = iArr;
            try {
                iArr[Bitmap.Config.ALPHA_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f340892a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f340892a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f340892a[Bitmap.Config.RGBA_F16.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f340892a[Bitmap.Config.ARGB_8888.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: a */
    public static void m260878a() {
        if (!m260894q()) {
            throw new IllegalArgumentException("You must call this method on the main thread");
        }
    }

    /* renamed from: b */
    public static boolean m260879b(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj instanceof InterfaceC34160l ? ((InterfaceC34160l) obj).m101786a(obj2) : obj.equals(obj2);
    }

    /* renamed from: c */
    public static boolean m260880c(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    @NonNull
    /* renamed from: d */
    public static String m260881d(@NonNull byte[] bArr, @NonNull char[] cArr) {
        for (int i14 = 0; i14 < bArr.length; i14++) {
            byte b14 = bArr[i14];
            int i15 = i14 * 2;
            char[] cArr2 = f340889a;
            cArr[i15] = cArr2[(b14 & 255) >>> 4];
            cArr[i15 + 1] = cArr2[b14 & 15];
        }
        return new String(cArr);
    }

    @NonNull
    /* renamed from: e */
    public static <T> Queue<T> m260882e(int i14) {
        return new ArrayDeque(i14);
    }

    /* renamed from: f */
    public static int m260883f(int i14, int i15, Bitmap.Config config) {
        return i14 * i15 * m260885h(config);
    }

    @TargetApi(19)
    /* renamed from: g */
    public static int m260884g(@NonNull Bitmap bitmap) {
        if (!bitmap.isRecycled()) {
            try {
                return bitmap.getAllocationByteCount();
            } catch (NullPointerException unused) {
                return bitmap.getHeight() * bitmap.getRowBytes();
            }
        }
        throw new IllegalStateException("Cannot obtain size for recycled Bitmap: " + bitmap + "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig());
    }

    /* renamed from: h */
    public static int m260885h(Bitmap.Config config) {
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        int i14 = a.f340892a[config.ordinal()];
        int i15 = 1;
        if (i14 != 1) {
            i15 = 2;
            if (i14 != 2 && i14 != 3) {
                return i14 != 4 ? 4 : 8;
            }
        }
        return i15;
    }

    @NonNull
    /* renamed from: i */
    public static <T> List<T> m260886i(@NonNull Collection<T> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (T t14 : collection) {
            if (t14 != null) {
                arrayList.add(t14);
            }
        }
        return arrayList;
    }

    /* renamed from: j */
    public static Handler m260887j() {
        if (f340891c == null) {
            synchronized (C82588l.class) {
                try {
                    if (f340891c == null) {
                        f340891c = new Handler(Looper.getMainLooper());
                    }
                } finally {
                }
            }
        }
        return f340891c;
    }

    /* renamed from: k */
    public static int m260888k(float f14) {
        return m260889l(f14, 17);
    }

    /* renamed from: l */
    public static int m260889l(float f14, int i14) {
        return m260890m(Float.floatToIntBits(f14), i14);
    }

    /* renamed from: m */
    public static int m260890m(int i14, int i15) {
        return (i15 * 31) + i14;
    }

    /* renamed from: n */
    public static int m260891n(Object obj, int i14) {
        return m260890m(obj == null ? 0 : obj.hashCode(), i14);
    }

    /* renamed from: o */
    public static int m260892o(boolean z14, int i14) {
        return m260890m(z14 ? 1 : 0, i14);
    }

    /* renamed from: p */
    public static boolean m260893p() {
        return !m260894q();
    }

    /* renamed from: q */
    public static boolean m260894q() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    /* renamed from: r */
    public static boolean m260895r(int i14) {
        return i14 > 0 || i14 == Integer.MIN_VALUE;
    }

    /* renamed from: s */
    public static boolean m260896s(int i14, int i15) {
        return m260895r(i14) && m260895r(i15);
    }

    /* renamed from: t */
    public static void m260897t(Runnable runnable) {
        m260887j().post(runnable);
    }

    /* renamed from: u */
    public static void m260898u(Runnable runnable) {
        m260887j().removeCallbacks(runnable);
    }

    @NonNull
    /* renamed from: v */
    public static String m260899v(@NonNull byte[] bArr) {
        String strM260881d;
        char[] cArr = f340890b;
        synchronized (cArr) {
            strM260881d = m260881d(bArr, cArr);
        }
        return strM260881d;
    }
}
