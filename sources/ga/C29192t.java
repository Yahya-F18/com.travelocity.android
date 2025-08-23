package ga;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.collection.C1742b1;
import com.airbnb.lottie.C8608c;
import com.airbnb.lottie.C8619h;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import java.io.IOException;
import java.lang.ref.WeakReference;
import p284ha.AbstractC31649c;
import p315ia.C33943g;
import p315ia.C33944h;
import p341ja.C36308a;
import p463o3.C56871a;

/* compiled from: KeyframeParser.java */
/* renamed from: ga.t */
/* loaded from: classes12.dex */
public class C29192t {

    /* renamed from: b */
    public static C1742b1<WeakReference<Interpolator>> f108337b;

    /* renamed from: a */
    public static final Interpolator f108336a = new LinearInterpolator();

    /* renamed from: c */
    public static AbstractC31649c.a f108338c = AbstractC31649c.a.m94031a("t", "s", "e", "o", "i", "h", UrlParamsAndKeys.destinationKey, "ti");

    /* renamed from: d */
    public static AbstractC31649c.a f108339d = AbstractC31649c.a.m94031a("x", "y");

    /* renamed from: a */
    public static WeakReference<Interpolator> m86881a(int i14) {
        WeakReference<Interpolator> weakReferenceM5994g;
        synchronized (C29192t.class) {
            weakReferenceM5994g = m86887g().m5994g(i14);
        }
        return weakReferenceM5994g;
    }

    /* renamed from: b */
    public static Interpolator m86882b(PointF pointF, PointF pointF2) {
        Interpolator interpolatorM177336a;
        pointF.x = C33943g.m100994b(pointF.x, -1.0f, 1.0f);
        pointF.y = C33943g.m100994b(pointF.y, -100.0f, 100.0f);
        pointF2.x = C33943g.m100994b(pointF2.x, -1.0f, 1.0f);
        float fM100994b = C33943g.m100994b(pointF2.y, -100.0f, 100.0f);
        pointF2.y = fM100994b;
        int iM101012i = C33944h.m101012i(pointF.x, pointF.y, pointF2.x, fM100994b);
        WeakReference<Interpolator> weakReferenceM86881a = C8608c.m34837c() ? null : m86881a(iM101012i);
        Interpolator interpolator = weakReferenceM86881a != null ? weakReferenceM86881a.get() : null;
        if (weakReferenceM86881a != null && interpolator != null) {
            return interpolator;
        }
        try {
            interpolatorM177336a = C56871a.m177336a(pointF.x, pointF.y, pointF2.x, pointF2.y);
        } catch (IllegalArgumentException e14) {
            interpolatorM177336a = "The Path cannot loop back on itself.".equals(e14.getMessage()) ? C56871a.m177336a(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y) : new LinearInterpolator();
        }
        if (!C8608c.m34837c()) {
            try {
                m86888h(iM101012i, new WeakReference(interpolatorM177336a));
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
        }
        return interpolatorM177336a;
    }

    /* renamed from: c */
    public static <T> C36308a<T> m86883c(AbstractC31649c abstractC31649c, C8619h c8619h, float f14, InterfaceC29186n0<T> interfaceC29186n0, boolean z14, boolean z15) throws IOException {
        return (z14 && z15) ? m86885e(c8619h, abstractC31649c, f14, interfaceC29186n0) : z14 ? m86884d(c8619h, abstractC31649c, f14, interfaceC29186n0) : m86886f(abstractC31649c, f14, interfaceC29186n0);
    }

    /* renamed from: d */
    public static <T> C36308a<T> m86884d(C8619h c8619h, AbstractC31649c abstractC31649c, float f14, InterfaceC29186n0<T> interfaceC29186n0) throws IOException {
        Interpolator interpolatorM86882b;
        T t14;
        abstractC31649c.mo94023c();
        PointF pointFM86878e = null;
        T tMo86816a = null;
        T tMo86816a2 = null;
        PointF pointFM86878e2 = null;
        PointF pointFM86878e3 = null;
        float fNextDouble = 0.0f;
        boolean z14 = false;
        PointF pointFM86878e4 = null;
        while (abstractC31649c.hasNext()) {
            switch (abstractC31649c.mo94028l(f108338c)) {
                case 0:
                    fNextDouble = (float) abstractC31649c.nextDouble();
                    break;
                case 1:
                    tMo86816a2 = interfaceC29186n0.mo86816a(abstractC31649c, f14);
                    break;
                case 2:
                    tMo86816a = interfaceC29186n0.mo86816a(abstractC31649c, f14);
                    break;
                case 3:
                    pointFM86878e = C29191s.m86878e(abstractC31649c, 1.0f);
                    break;
                case 4:
                    pointFM86878e4 = C29191s.m86878e(abstractC31649c, 1.0f);
                    break;
                case 5:
                    if (abstractC31649c.nextInt() != 1) {
                        z14 = false;
                        break;
                    } else {
                        z14 = true;
                        break;
                    }
                case 6:
                    pointFM86878e2 = C29191s.m86878e(abstractC31649c, f14);
                    break;
                case 7:
                    pointFM86878e3 = C29191s.m86878e(abstractC31649c, f14);
                    break;
                default:
                    abstractC31649c.skipValue();
                    break;
            }
        }
        abstractC31649c.mo94025e();
        if (z14) {
            interpolatorM86882b = f108336a;
            t14 = tMo86816a2;
        } else {
            interpolatorM86882b = (pointFM86878e == null || pointFM86878e4 == null) ? f108336a : m86882b(pointFM86878e, pointFM86878e4);
            t14 = tMo86816a;
        }
        C36308a<T> c36308a = new C36308a<>(c8619h, tMo86816a2, t14, interpolatorM86882b, fNextDouble, null);
        c36308a.f139369o = pointFM86878e2;
        c36308a.f139370p = pointFM86878e3;
        return c36308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x01e2  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static <T> p341ja.C36308a<T> m86885e(com.airbnb.lottie.C8619h r21, p284ha.AbstractC31649c r22, float r23, ga.InterfaceC29186n0<T> r24) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 520
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ga.C29192t.m86885e(com.airbnb.lottie.h, ha.c, float, ga.n0):ja.a");
    }

    /* renamed from: f */
    public static <T> C36308a<T> m86886f(AbstractC31649c abstractC31649c, float f14, InterfaceC29186n0<T> interfaceC29186n0) throws IOException {
        return new C36308a<>(interfaceC29186n0.mo86816a(abstractC31649c, f14));
    }

    /* renamed from: g */
    public static C1742b1<WeakReference<Interpolator>> m86887g() {
        if (f108337b == null) {
            f108337b = new C1742b1<>();
        }
        return f108337b;
    }

    /* renamed from: h */
    public static void m86888h(int i14, WeakReference<Interpolator> weakReference) {
        synchronized (C29192t.class) {
            f108337b.m5999l(i14, weakReference);
        }
    }
}
