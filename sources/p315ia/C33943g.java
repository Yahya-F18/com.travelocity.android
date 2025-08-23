package p315ia;

import android.graphics.Path;
import android.graphics.PointF;
import ba.C6258a;
import ba.C6262e;
import java.util.List;
import p174da.C21402n;
import p732x9.InterfaceC81838k;

/* compiled from: MiscUtils.java */
/* renamed from: ia.g */
/* loaded from: classes12.dex */
public class C33943g {

    /* renamed from: a */
    public static final PointF f128749a = new PointF();

    /* renamed from: a */
    public static PointF m100993a(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    /* renamed from: b */
    public static float m100994b(float f14, float f15, float f16) {
        return Math.max(f15, Math.min(f16, f14));
    }

    /* renamed from: c */
    public static int m100995c(int i14, int i15, int i16) {
        return Math.max(i15, Math.min(i16, i14));
    }

    /* renamed from: d */
    public static boolean m100996d(float f14, float f15, float f16) {
        return f14 >= f15 && f14 <= f16;
    }

    /* renamed from: e */
    public static int m100997e(int i14, int i15) {
        int i16 = i14 / i15;
        return (((i14 ^ i15) >= 0) || i14 % i15 == 0) ? i16 : i16 - 1;
    }

    /* renamed from: f */
    public static int m100998f(float f14, float f15) {
        return m100999g((int) f14, (int) f15);
    }

    /* renamed from: g */
    public static int m100999g(int i14, int i15) {
        return i14 - (i15 * m100997e(i14, i15));
    }

    /* renamed from: h */
    public static void m101000h(C21402n c21402n, Path path) {
        Path path2;
        path.reset();
        PointF pointFM62845b = c21402n.m62845b();
        path.moveTo(pointFM62845b.x, pointFM62845b.y);
        f128749a.set(pointFM62845b.x, pointFM62845b.y);
        int i14 = 0;
        while (i14 < c21402n.m62844a().size()) {
            C6258a c6258a = c21402n.m62844a().get(i14);
            PointF pointFM27509a = c6258a.m27509a();
            PointF pointFM27510b = c6258a.m27510b();
            PointF pointFM27511c = c6258a.m27511c();
            PointF pointF = f128749a;
            if (pointFM27509a.equals(pointF) && pointFM27510b.equals(pointFM27511c)) {
                path.lineTo(pointFM27511c.x, pointFM27511c.y);
                path2 = path;
            } else {
                path2 = path;
                path2.cubicTo(pointFM27509a.x, pointFM27509a.y, pointFM27510b.x, pointFM27510b.y, pointFM27511c.x, pointFM27511c.y);
            }
            pointF.set(pointFM27511c.x, pointFM27511c.y);
            i14++;
            path = path2;
        }
        Path path3 = path;
        if (c21402n.m62847d()) {
            path3.close();
        }
    }

    /* renamed from: i */
    public static float m101001i(float f14, float f15, float f16) {
        return f14 + (f16 * (f15 - f14));
    }

    /* renamed from: j */
    public static int m101002j(int i14, int i15, float f14) {
        return (int) (i14 + (f14 * (i15 - i14)));
    }

    /* renamed from: k */
    public static void m101003k(C6262e c6262e, int i14, List<C6262e> list, C6262e c6262e2, InterfaceC81838k interfaceC81838k) {
        if (c6262e.m27527c(interfaceC81838k.getName(), i14)) {
            list.add(c6262e2.m27525a(interfaceC81838k.getName()).m27533i(interfaceC81838k));
        }
    }
}
