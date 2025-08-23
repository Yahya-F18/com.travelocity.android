package p196e1;

import androidx.collection.C1750e0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.p125lx.common.MapConstants;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p196e1.C23810b;
import p196e1.C23816h;

/* compiled from: ColorSpace.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u000e\u001a*\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a(\u0010\b\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0004\b\b\u0010\u0007\u001a%\u0010\r\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a?\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a?\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0017\u0010\u0016\u001aO\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001aO\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u001c\u0010\u001b\u001a?\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0011\u0010\u0016\u001a?\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0012\u0010\u0016\u001a\u001f\u0010\u0019\u001a\u00020\u001d2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0019\u0010\u001e\u001a\u001f\u0010\u0014\u001a\u00020\u001d2\u0006\u0010\u0011\u001a\u00020\u001f2\u0006\u0010\u0012\u001a\u00020\u001fH\u0000¢\u0006\u0004\b\u0014\u0010 \u001a\u0017\u0010\"\u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001fH\u0000¢\u0006\u0004\b\"\u0010#\u001a\u001f\u0010&\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020\u001fH\u0000¢\u0006\u0004\b&\u0010'\u001a\u001f\u0010(\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020\u001fH\u0000¢\u0006\u0004\b(\u0010'\u001a\u001f\u0010!\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020\u001fH\u0000¢\u0006\u0004\b!\u0010'\u001a'\u0010\u0018\u001a\u00020\u001f2\u0006\u0010)\u001a\u00020\u001f2\u0006\u0010*\u001a\u00020\u001f2\u0006\u0010+\u001a\u00020\u001fH\u0000¢\u0006\u0004\b\u0018\u0010,\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006-"}, m122960d2 = {"Le1/c;", "source", "destination", "Le1/n;", CancelUrlParams.intent, "Le1/h;", "j", "(Le1/c;Le1/c;I)Le1/h;", "h", "Le1/z;", "whitePoint", "Le1/a;", "adaptation", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Le1/c;Le1/z;Le1/a;)Le1/c;", "", "x", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "d", "g", "o", "(DDDDDD)D", "q", "e", PhoneLaunchActivity.TAG, "p", "(DDDDDDDD)D", "r", "", "(Le1/z;Le1/z;)Z", "", "([F[F)Z", "m", "k", "([F)[F", "lhs", "rhs", "l", "([F[F)[F", "n", "matrix", "srcWhitePoint", "dstWhitePoint", "([F[F[F)[F", "ui-graphics_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: e1.d */
/* loaded from: classes.dex */
public final class C23812d {
    /* renamed from: a */
    public static final double m69971a(double d14, double d15, double d16, double d17, double d18, double d19) {
        return Math.copySign(m69985o(d14 < MapConstants.DEFAULT_COORDINATE ? -d14 : d14, d15, d16, d17, d18, d19), d14);
    }

    /* renamed from: b */
    public static final double m69972b(double d14, double d15, double d16, double d17, double d18, double d19) {
        return Math.copySign(m69987q(d14 < MapConstants.DEFAULT_COORDINATE ? -d14 : d14, d15, d16, d17, d18, d19), d14);
    }

    @JvmOverloads
    @NotNull
    /* renamed from: c */
    public static final AbstractC23811c m69973c(@NotNull AbstractC23811c abstractC23811c, @NotNull WhitePoint c23834z, @NotNull AbstractC23808a abstractC23808a) {
        if (C23810b.m69957e(abstractC23811c.getModel(), C23810b.INSTANCE.m69962b())) {
            Intrinsics.m123813h(abstractC23811c, "null cannot be cast to non-null type androidx.compose.ui.graphics.colorspace.Rgb");
            C23832x c23832x = (C23832x) abstractC23811c;
            if (!m69976f(c23832x.getWhitePoint(), c23834z)) {
                return new C23832x(c23832x, m69982l(m69975e(abstractC23808a.getTransform(), c23832x.getWhitePoint().m70087c(), c23834z.m70087c()), c23832x.getTransform()), c23834z);
            }
        }
        return abstractC23811c;
    }

    /* renamed from: d */
    public static /* synthetic */ AbstractC23811c m69974d(AbstractC23811c abstractC23811c, WhitePoint c23834z, AbstractC23808a abstractC23808a, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            abstractC23808a = AbstractC23808a.INSTANCE.m69945a();
        }
        return m69973c(abstractC23811c, c23834z, abstractC23808a);
    }

    @NotNull
    /* renamed from: e */
    public static final float[] m69975e(@NotNull float[] fArr, @NotNull float[] fArr2, @NotNull float[] fArr3) {
        float[] fArrM69984n = m69984n(fArr, fArr2);
        float[] fArrM69984n2 = m69984n(fArr, fArr3);
        return m69982l(m69981k(fArr), m69983m(new float[]{fArrM69984n2[0] / fArrM69984n[0], fArrM69984n2[1] / fArrM69984n[1], fArrM69984n2[2] / fArrM69984n[2]}, fArr));
    }

    /* renamed from: f */
    public static final boolean m69976f(@NotNull WhitePoint c23834z, @NotNull WhitePoint c23834z2) {
        if (c23834z == c23834z2) {
            return true;
        }
        return Math.abs(c23834z.getX() - c23834z2.getX()) < 0.001f && Math.abs(c23834z.getY() - c23834z2.getY()) < 0.001f;
    }

    /* renamed from: g */
    public static final boolean m69977g(@NotNull float[] fArr, @NotNull float[] fArr2) {
        if (fArr == fArr2) {
            return true;
        }
        int length = fArr.length;
        for (int i14 = 0; i14 < length; i14++) {
            if (Float.compare(fArr[i14], fArr2[i14]) != 0 && Math.abs(fArr[i14] - fArr2[i14]) > 0.001f) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    /* renamed from: h */
    public static final C23816h m69978h(@NotNull AbstractC23811c abstractC23811c, @NotNull AbstractC23811c abstractC23811c2, int i14) {
        int iM69966d = abstractC23811c.getId();
        int iM69966d2 = abstractC23811c2.getId();
        if ((iM69966d | iM69966d2) < 0) {
            return m69980j(abstractC23811c, abstractC23811c2, i14);
        }
        C1750e0<C23816h> c1750e0M70019a = C23817i.m70019a();
        int i15 = iM69966d | (iM69966d2 << 6) | (i14 << 12);
        C23816h c23816hM6180c = c1750e0M70019a.m6180c(i15);
        if (c23816hM6180c == null) {
            c23816hM6180c = m69980j(abstractC23811c, abstractC23811c2, i14);
            c1750e0M70019a.m6050t(i15, c23816hM6180c);
        }
        return c23816hM6180c;
    }

    /* renamed from: i */
    public static /* synthetic */ C23816h m69979i(AbstractC23811c abstractC23811c, AbstractC23811c abstractC23811c2, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            abstractC23811c2 = C23815g.f83478a.m70011w();
        }
        if ((i15 & 2) != 0) {
            i14 = C23822n.INSTANCE.m70031b();
        }
        return m69978h(abstractC23811c, abstractC23811c2, i14);
    }

    /* renamed from: j */
    public static final C23816h m69980j(AbstractC23811c abstractC23811c, AbstractC23811c abstractC23811c2, int i14) {
        if (abstractC23811c == abstractC23811c2) {
            return C23816h.INSTANCE.m70017c(abstractC23811c);
        }
        long jM69967g = abstractC23811c.getModel();
        C23810b.Companion aVar = C23810b.INSTANCE;
        DefaultConstructorMarker defaultConstructorMarker = null;
        if (!C23810b.m69957e(jM69967g, aVar.m69962b()) || !C23810b.m69957e(abstractC23811c2.getModel(), aVar.m69962b())) {
            return new C23816h(abstractC23811c, abstractC23811c2, i14, defaultConstructorMarker);
        }
        Intrinsics.m123813h(abstractC23811c, "null cannot be cast to non-null type androidx.compose.ui.graphics.colorspace.Rgb");
        Intrinsics.m123813h(abstractC23811c2, "null cannot be cast to non-null type androidx.compose.ui.graphics.colorspace.Rgb");
        return new C23816h.b((C23832x) abstractC23811c, (C23832x) abstractC23811c2, i14, defaultConstructorMarker);
    }

    @NotNull
    /* renamed from: k */
    public static final float[] m69981k(@NotNull float[] fArr) {
        float f14 = fArr[0];
        float f15 = fArr[3];
        float f16 = fArr[6];
        float f17 = fArr[1];
        float f18 = fArr[4];
        float f19 = fArr[7];
        float f24 = fArr[2];
        float f25 = fArr[5];
        float f26 = fArr[8];
        float f27 = (f18 * f26) - (f19 * f25);
        float f28 = (f19 * f24) - (f17 * f26);
        float f29 = (f17 * f25) - (f18 * f24);
        float f34 = (f14 * f27) + (f15 * f28) + (f16 * f29);
        float[] fArr2 = new float[fArr.length];
        fArr2[0] = f27 / f34;
        fArr2[1] = f28 / f34;
        fArr2[2] = f29 / f34;
        fArr2[3] = ((f16 * f25) - (f15 * f26)) / f34;
        fArr2[4] = ((f26 * f14) - (f16 * f24)) / f34;
        fArr2[5] = ((f24 * f15) - (f25 * f14)) / f34;
        fArr2[6] = ((f15 * f19) - (f16 * f18)) / f34;
        fArr2[7] = ((f16 * f17) - (f19 * f14)) / f34;
        fArr2[8] = ((f14 * f18) - (f15 * f17)) / f34;
        return fArr2;
    }

    @NotNull
    /* renamed from: l */
    public static final float[] m69982l(@NotNull float[] fArr, @NotNull float[] fArr2) {
        float f14 = fArr[0];
        float f15 = fArr2[0];
        float f16 = fArr[3];
        float f17 = fArr2[1];
        float f18 = fArr[6];
        float f19 = fArr2[2];
        float f24 = (f14 * f15) + (f16 * f17) + (f18 * f19);
        float f25 = fArr[1];
        float f26 = fArr[4];
        float f27 = fArr[7];
        float f28 = (f25 * f15) + (f26 * f17) + (f27 * f19);
        float f29 = fArr[2];
        float f34 = fArr[5];
        float f35 = fArr[8];
        float f36 = (f15 * f29) + (f17 * f34) + (f19 * f35);
        float f37 = fArr2[3];
        float f38 = fArr2[4];
        float f39 = fArr2[5];
        float f44 = (f14 * f37) + (f16 * f38) + (f18 * f39);
        float f45 = (f25 * f37) + (f26 * f38) + (f27 * f39);
        float f46 = (f37 * f29) + (f38 * f34) + (f39 * f35);
        float f47 = fArr2[6];
        float f48 = fArr2[7];
        float f49 = (f14 * f47) + (f16 * f48);
        float f54 = fArr2[8];
        return new float[]{f24, f28, f36, f44, f45, f46, f49 + (f18 * f54), (f25 * f47) + (f26 * f48) + (f27 * f54), (f29 * f47) + (f34 * f48) + (f35 * f54)};
    }

    @NotNull
    /* renamed from: m */
    public static final float[] m69983m(@NotNull float[] fArr, @NotNull float[] fArr2) {
        float f14 = fArr[0];
        float f15 = fArr2[0] * f14;
        float f16 = fArr[1];
        float f17 = fArr2[1] * f16;
        float f18 = fArr[2];
        return new float[]{f15, f17, fArr2[2] * f18, fArr2[3] * f14, fArr2[4] * f16, fArr2[5] * f18, f14 * fArr2[6], f16 * fArr2[7], f18 * fArr2[8]};
    }

    @NotNull
    /* renamed from: n */
    public static final float[] m69984n(@NotNull float[] fArr, @NotNull float[] fArr2) {
        float f14 = fArr2[0];
        float f15 = fArr2[1];
        float f16 = fArr2[2];
        fArr2[0] = (fArr[0] * f14) + (fArr[3] * f15) + (fArr[6] * f16);
        fArr2[1] = (fArr[1] * f14) + (fArr[4] * f15) + (fArr[7] * f16);
        fArr2[2] = (fArr[2] * f14) + (fArr[5] * f15) + (fArr[8] * f16);
        return fArr2;
    }

    /* renamed from: o */
    public static final double m69985o(double d14, double d15, double d16, double d17, double d18, double d19) {
        return d14 >= d18 * d17 ? (Math.pow(d14, 1.0d / d19) - d16) / d15 : d14 / d17;
    }

    /* renamed from: p */
    public static final double m69986p(double d14, double d15, double d16, double d17, double d18, double d19, double d24, double d25) {
        return d14 >= d18 * d17 ? (Math.pow(d14 - d19, 1.0d / d25) - d16) / d15 : (d14 - d24) / d17;
    }

    /* renamed from: q */
    public static final double m69987q(double d14, double d15, double d16, double d17, double d18, double d19) {
        return d14 >= d18 ? Math.pow((d15 * d14) + d16, d19) : d17 * d14;
    }

    /* renamed from: r */
    public static final double m69988r(double d14, double d15, double d16, double d17, double d18, double d19, double d24, double d25) {
        return d14 >= d18 ? Math.pow((d15 * d14) + d16, d25) + d19 : (d17 * d14) + d24;
    }
}
