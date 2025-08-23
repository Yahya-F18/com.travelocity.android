package le0;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import fe0.InterfaceC27041d;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: TransformationUtils.java */
/* renamed from: le0.y */
/* loaded from: classes17.dex */
public final class C43708y {

    /* renamed from: a */
    public static final Paint f174990a = new Paint(6);

    /* renamed from: b */
    public static final Paint f174991b = new Paint(7);

    /* renamed from: c */
    public static final Paint f174992c;

    /* renamed from: d */
    public static final Set<String> f174993d;

    /* renamed from: e */
    public static final Lock f174994e;

    /* compiled from: TransformationUtils.java */
    /* renamed from: le0.y$a */
    public static final class a implements Lock {
        @Override // java.util.concurrent.locks.Lock
        @NonNull
        public Condition newCondition() {
            throw new UnsupportedOperationException("Should not be called");
        }

        @Override // java.util.concurrent.locks.Lock
        public boolean tryLock() {
            return true;
        }

        @Override // java.util.concurrent.locks.Lock
        public boolean tryLock(long j14, @NonNull TimeUnit timeUnit) throws InterruptedException {
            return true;
        }

        @Override // java.util.concurrent.locks.Lock
        public void lock() {
        }

        @Override // java.util.concurrent.locks.Lock
        public void lockInterruptibly() throws InterruptedException {
        }

        @Override // java.util.concurrent.locks.Lock
        public void unlock() {
        }
    }

    static {
        HashSet hashSet = new HashSet(Arrays.asList("XT1085", "XT1092", "XT1093", "XT1094", "XT1095", "XT1096", "XT1097", "XT1098", "XT1031", "XT1028", "XT937C", "XT1032", "XT1008", "XT1033", "XT1035", "XT1034", "XT939G", "XT1039", "XT1040", "XT1042", "XT1045", "XT1063", "XT1064", "XT1068", "XT1069", "XT1072", "XT1077", "XT1078", "XT1079"));
        f174993d = hashSet;
        f174994e = hashSet.contains(Build.MODEL) ? new ReentrantLock() : new a();
        Paint paint = new Paint(7);
        f174992c = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    /* renamed from: a */
    public static void m137216a(@NonNull Bitmap bitmap, @NonNull Bitmap bitmap2, Matrix matrix) {
        Lock lock = f174994e;
        lock.lock();
        try {
            Canvas canvas = new Canvas(bitmap2);
            canvas.drawBitmap(bitmap, matrix, f174990a);
            m137219d(canvas);
            lock.unlock();
        } catch (Throwable th4) {
            f174994e.unlock();
            throw th4;
        }
    }

    /* renamed from: b */
    public static Bitmap m137217b(@NonNull InterfaceC27041d interfaceC27041d, @NonNull Bitmap bitmap, int i14, int i15) {
        float width;
        float height;
        if (bitmap.getWidth() == i14 && bitmap.getHeight() == i15) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        float width2 = 0.0f;
        if (bitmap.getWidth() * i15 > bitmap.getHeight() * i14) {
            width = i15 / bitmap.getHeight();
            width2 = (i14 - (bitmap.getWidth() * width)) * 0.5f;
            height = 0.0f;
        } else {
            width = i14 / bitmap.getWidth();
            height = (i15 - (bitmap.getHeight() * width)) * 0.5f;
        }
        matrix.setScale(width, width);
        matrix.postTranslate((int) (width2 + 0.5f), (int) (height + 0.5f));
        Bitmap bitmapMo80244d = interfaceC27041d.mo80244d(i14, i15, m137223h(bitmap));
        m137227l(bitmap, bitmapMo80244d);
        m137216a(bitmap, bitmapMo80244d, matrix);
        return bitmapMo80244d;
    }

    /* renamed from: c */
    public static Bitmap m137218c(@NonNull InterfaceC27041d interfaceC27041d, @NonNull Bitmap bitmap, int i14, int i15) {
        if (bitmap.getWidth() > i14 || bitmap.getHeight() > i15) {
            if (Log.isLoggable("TransformationUtils", 2)) {
                Log.v("TransformationUtils", "requested target size too big for input, fit centering instead");
            }
            return m137220e(interfaceC27041d, bitmap, i14, i15);
        }
        if (Log.isLoggable("TransformationUtils", 2)) {
            Log.v("TransformationUtils", "requested target size larger or equal to input, returning input");
        }
        return bitmap;
    }

    /* renamed from: d */
    public static void m137219d(Canvas canvas) {
        canvas.setBitmap(null);
    }

    /* renamed from: e */
    public static Bitmap m137220e(@NonNull InterfaceC27041d interfaceC27041d, @NonNull Bitmap bitmap, int i14, int i15) {
        if (bitmap.getWidth() != i14 || bitmap.getHeight() != i15) {
            float fMin = Math.min(i14 / bitmap.getWidth(), i15 / bitmap.getHeight());
            int iRound = Math.round(bitmap.getWidth() * fMin);
            int iRound2 = Math.round(bitmap.getHeight() * fMin);
            if (bitmap.getWidth() != iRound || bitmap.getHeight() != iRound2) {
                Bitmap bitmapMo80244d = interfaceC27041d.mo80244d((int) (bitmap.getWidth() * fMin), (int) (bitmap.getHeight() * fMin), m137223h(bitmap));
                m137227l(bitmap, bitmapMo80244d);
                if (Log.isLoggable("TransformationUtils", 2)) {
                    Log.v("TransformationUtils", "request: " + i14 + "x" + i15);
                    Log.v("TransformationUtils", "toFit:   " + bitmap.getWidth() + "x" + bitmap.getHeight());
                    Log.v("TransformationUtils", "toReuse: " + bitmapMo80244d.getWidth() + "x" + bitmapMo80244d.getHeight());
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("minPct:   ");
                    sb4.append(fMin);
                    Log.v("TransformationUtils", sb4.toString());
                }
                Matrix matrix = new Matrix();
                matrix.setScale(fMin, fMin);
                m137216a(bitmap, bitmapMo80244d, matrix);
                return bitmapMo80244d;
            }
            if (Log.isLoggable("TransformationUtils", 2)) {
                Log.v("TransformationUtils", "adjusted target size matches input, returning input");
            }
        } else if (Log.isLoggable("TransformationUtils", 2)) {
            Log.v("TransformationUtils", "requested target size matches input, returning input");
            return bitmap;
        }
        return bitmap;
    }

    /* renamed from: f */
    public static Lock m137221f() {
        return f174994e;
    }

    /* renamed from: g */
    public static int m137222g(int i14) {
        switch (i14) {
            case 3:
            case 4:
                return 180;
            case 5:
            case 6:
                return 90;
            case 7:
            case 8:
                return 270;
            default:
                return 0;
        }
    }

    @NonNull
    /* renamed from: h */
    public static Bitmap.Config m137223h(@NonNull Bitmap bitmap) {
        return bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888;
    }

    /* renamed from: i */
    public static void m137224i(int i14, Matrix matrix) {
        switch (i14) {
            case 2:
                matrix.setScale(-1.0f, 1.0f);
                break;
            case 3:
                matrix.setRotate(180.0f);
                break;
            case 4:
                matrix.setRotate(180.0f);
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 5:
                matrix.setRotate(90.0f);
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 6:
                matrix.setRotate(90.0f);
                break;
            case 7:
                matrix.setRotate(-90.0f);
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 8:
                matrix.setRotate(-90.0f);
                break;
        }
    }

    /* renamed from: j */
    public static boolean m137225j(int i14) {
        switch (i14) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                return true;
            default:
                return false;
        }
    }

    /* renamed from: k */
    public static Bitmap m137226k(@NonNull InterfaceC27041d interfaceC27041d, @NonNull Bitmap bitmap, int i14) {
        if (!m137225j(i14)) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        m137224i(i14, matrix);
        RectF rectF = new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight());
        matrix.mapRect(rectF);
        Bitmap bitmapMo80244d = interfaceC27041d.mo80244d(Math.round(rectF.width()), Math.round(rectF.height()), m137223h(bitmap));
        matrix.postTranslate(-rectF.left, -rectF.top);
        bitmapMo80244d.setHasAlpha(bitmap.hasAlpha());
        m137216a(bitmap, bitmapMo80244d, matrix);
        return bitmapMo80244d;
    }

    /* renamed from: l */
    public static void m137227l(Bitmap bitmap, Bitmap bitmap2) {
        bitmap2.setHasAlpha(bitmap.hasAlpha());
    }
}
