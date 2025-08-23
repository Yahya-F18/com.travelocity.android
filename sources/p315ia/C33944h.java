package p315ia;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.RectF;
import android.provider.Settings;
import com.airbnb.lottie.C8608c;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.nio.channels.ClosedChannelException;
import javax.net.ssl.SSLException;
import p732x9.C81848u;
import p769y9.C85096d;

/* compiled from: Utils.java */
/* renamed from: ia.h */
/* loaded from: classes12.dex */
public final class C33944h {

    /* renamed from: a */
    public static final ThreadLocal<PathMeasure> f128750a = new a();

    /* renamed from: b */
    public static final ThreadLocal<Path> f128751b = new b();

    /* renamed from: c */
    public static final ThreadLocal<Path> f128752c = new c();

    /* renamed from: d */
    public static final ThreadLocal<float[]> f128753d = new d();

    /* renamed from: e */
    public static final float f128754e = (float) (Math.sqrt(2.0d) / 2.0d);

    /* compiled from: Utils.java */
    /* renamed from: ia.h$a */
    public class a extends ThreadLocal<PathMeasure> {
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PathMeasure initialValue() {
            return new PathMeasure();
        }
    }

    /* compiled from: Utils.java */
    /* renamed from: ia.h$b */
    public class b extends ThreadLocal<Path> {
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Path initialValue() {
            return new Path();
        }
    }

    /* compiled from: Utils.java */
    /* renamed from: ia.h$c */
    public class c extends ThreadLocal<Path> {
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Path initialValue() {
            return new Path();
        }
    }

    /* compiled from: Utils.java */
    /* renamed from: ia.h$d */
    public class d extends ThreadLocal<float[]> {
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public float[] initialValue() {
            return new float[4];
        }
    }

    /* renamed from: a */
    public static void m101004a(Path path, float f14, float f15, float f16) {
        C8608c.m34835a("applyTrimPathIfNeeded");
        PathMeasure pathMeasure = f128750a.get();
        Path path2 = f128751b.get();
        Path path3 = f128752c.get();
        pathMeasure.setPath(path, false);
        float length = pathMeasure.getLength();
        if (f14 == 1.0f && f15 == 0.0f) {
            C8608c.m34836b("applyTrimPathIfNeeded");
            return;
        }
        if (length < 1.0f || Math.abs((f15 - f14) - 1.0f) < 0.01d) {
            C8608c.m34836b("applyTrimPathIfNeeded");
            return;
        }
        float f17 = f14 * length;
        float f18 = f15 * length;
        float f19 = f16 * length;
        float fMin = Math.min(f17, f18) + f19;
        float fMax = Math.max(f17, f18) + f19;
        if (fMin >= length && fMax >= length) {
            fMin = C33943g.m100998f(fMin, length);
            fMax = C33943g.m100998f(fMax, length);
        }
        if (fMin < 0.0f) {
            fMin = C33943g.m100998f(fMin, length);
        }
        if (fMax < 0.0f) {
            fMax = C33943g.m100998f(fMax, length);
        }
        if (fMin == fMax) {
            path.reset();
            C8608c.m34836b("applyTrimPathIfNeeded");
            return;
        }
        if (fMin >= fMax) {
            fMin -= length;
        }
        path2.reset();
        pathMeasure.getSegment(fMin, fMax, path2, true);
        if (fMax > length) {
            path3.reset();
            pathMeasure.getSegment(0.0f, fMax % length, path3, true);
            path2.addPath(path3);
        } else if (fMin < 0.0f) {
            path3.reset();
            pathMeasure.getSegment(fMin + length, length, path3, true);
            path2.addPath(path3);
        }
        path.set(path2);
        C8608c.m34836b("applyTrimPathIfNeeded");
    }

    /* renamed from: b */
    public static void m101005b(Path path, C81848u c81848u) {
        if (c81848u == null || c81848u.m259249k()) {
            return;
        }
        m101004a(path, ((C85096d) c81848u.m259247i()).m267575p() / 100.0f, ((C85096d) c81848u.m259245d()).m267575p() / 100.0f, ((C85096d) c81848u.m259246h()).m267575p() / 360.0f);
    }

    /* renamed from: c */
    public static void m101006c(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e14) {
                throw e14;
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: d */
    public static Path m101007d(PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4) {
        Path path = new Path();
        path.moveTo(pointF.x, pointF.y);
        if (pointF3 == null || pointF4 == null || (pointF3.length() == 0.0f && pointF4.length() == 0.0f)) {
            path.lineTo(pointF2.x, pointF2.y);
            return path;
        }
        float f14 = pointF.x + pointF3.x;
        float f15 = pointF.y + pointF3.y;
        float f16 = pointF2.x;
        float f17 = f16 + pointF4.x;
        float f18 = pointF2.y;
        path.cubicTo(f14, f15, f17, f18 + pointF4.y, f16, f18);
        return path;
    }

    /* renamed from: e */
    public static float m101008e() {
        return Resources.getSystem().getDisplayMetrics().density;
    }

    /* renamed from: f */
    public static float m101009f(Context context) {
        return Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
    }

    /* renamed from: g */
    public static float m101010g(Matrix matrix) {
        float[] fArr = f128753d.get();
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        float f14 = f128754e;
        fArr[2] = f14;
        fArr[3] = f14;
        matrix.mapPoints(fArr);
        return (float) Math.hypot(fArr[2] - fArr[0], fArr[3] - fArr[1]);
    }

    /* renamed from: h */
    public static boolean m101011h(Matrix matrix) {
        float[] fArr = f128753d.get();
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = 37394.73f;
        fArr[3] = 39575.234f;
        matrix.mapPoints(fArr);
        return fArr[0] == fArr[2] || fArr[1] == fArr[3];
    }

    /* renamed from: i */
    public static int m101012i(float f14, float f15, float f16, float f17) {
        int i14 = f14 != 0.0f ? (int) (527 * f14) : 17;
        if (f15 != 0.0f) {
            i14 = (int) (i14 * 31 * f15);
        }
        if (f16 != 0.0f) {
            i14 = (int) (i14 * 31 * f16);
        }
        return f17 != 0.0f ? (int) (i14 * 31 * f17) : i14;
    }

    /* renamed from: j */
    public static boolean m101013j(int i14, int i15, int i16, int i17, int i18, int i19) {
        if (i14 < i17) {
            return false;
        }
        if (i14 > i17) {
            return true;
        }
        if (i15 < i18) {
            return false;
        }
        return i15 > i18 || i16 >= i19;
    }

    /* renamed from: k */
    public static boolean m101014k(Throwable th4) {
        return (th4 instanceof SocketException) || (th4 instanceof ClosedChannelException) || (th4 instanceof InterruptedIOException) || (th4 instanceof ProtocolException) || (th4 instanceof SSLException) || (th4 instanceof UnknownHostException) || (th4 instanceof UnknownServiceException);
    }

    /* renamed from: l */
    public static Bitmap m101015l(Bitmap bitmap, int i14, int i15) {
        if (bitmap.getWidth() == i14 && bitmap.getHeight() == i15) {
            return bitmap;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i14, i15, true);
        bitmap.recycle();
        return bitmapCreateScaledBitmap;
    }

    /* renamed from: m */
    public static void m101016m(Canvas canvas, RectF rectF, Paint paint) {
        m101017n(canvas, rectF, paint, 31);
    }

    /* renamed from: n */
    public static void m101017n(Canvas canvas, RectF rectF, Paint paint, int i14) {
        C8608c.m34835a("Utils#saveLayer");
        canvas.saveLayer(rectF, paint);
        C8608c.m34836b("Utils#saveLayer");
    }
}
