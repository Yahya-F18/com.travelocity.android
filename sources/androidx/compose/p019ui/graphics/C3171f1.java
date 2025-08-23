package androidx.compose.p019ui.graphics;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41399e;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;
import p165d1.MutableRect;

/* compiled from: Matrix.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u0000 \u00042\u00020\u0001:\u0001*B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0000H\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001b\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001c\u0010\u001aJ+\u0010 \u001a\u00020\f2\b\b\u0002\u0010\u001d\u001a\u00020\u00172\b\b\u0002\u0010\u001e\u001a\u00020\u00172\b\b\u0002\u0010\u001f\u001a\u00020\u0017¢\u0006\u0004\b \u0010!J+\u0010\"\u001a\u00020\f2\b\b\u0002\u0010\u001d\u001a\u00020\u00172\b\b\u0002\u0010\u001e\u001a\u00020\u00172\b\b\u0002\u0010\u001f\u001a\u00020\u0017¢\u0006\u0004\b\"\u0010!J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\u0088\u0001\u0003\u0092\u0001\u00020\u0002\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006."}, m122960d2 = {"Landroidx/compose/ui/graphics/f1;", "", "", "values", "b", "([F)[F", "Ld1/g;", "point", PhoneLaunchActivity.TAG, "([FJ)J", "Ld1/e;", "rect", "", "g", "([FLd1/e;)V", "m", "n", "([F[F)V", "", "o", "([F)Ljava/lang/String;", "h", "([F)V", "", "degrees", "i", "([FF)V", "j", "k", "x", "y", "z", "l", "([FFFF)V", "p", "", "e", "([F)I", "other", "", "d", "([FLjava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "[F", "getValues", "()[F", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmInline
@SourceDebugExtension
/* renamed from: androidx.compose.ui.graphics.f1 */
/* loaded from: classes.dex */
public final class C3171f1 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final float[] values;

    public /* synthetic */ C3171f1(float[] fArr) {
        this.values = fArr;
    }

    /* renamed from: a */
    public static final /* synthetic */ C3171f1 m13280a(float[] fArr) {
        return new C3171f1(fArr);
    }

    /* renamed from: c */
    public static /* synthetic */ float[] m13282c(float[] fArr, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i14 & 1) != 0) {
            fArr = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        }
        return m13281b(fArr);
    }

    /* renamed from: d */
    public static boolean m13283d(float[] fArr, Object obj) {
        return (obj instanceof C3171f1) && Intrinsics.m123810e(fArr, ((C3171f1) obj).getValues());
    }

    /* renamed from: e */
    public static int m13284e(float[] fArr) {
        return Arrays.hashCode(fArr);
    }

    /* renamed from: f */
    public static final long m13285f(float[] fArr, long j14) {
        float fM61896m = C21061g.m61896m(j14);
        float fM61897n = C21061g.m61897n(j14);
        float f14 = 1 / (((fArr[3] * fM61896m) + (fArr[7] * fM61897n)) + fArr[15]);
        if (Float.isInfinite(f14) || Float.isNaN(f14)) {
            f14 = 0.0f;
        }
        return C21062h.m61909a(((fArr[0] * fM61896m) + (fArr[4] * fM61897n) + fArr[12]) * f14, f14 * ((fArr[1] * fM61896m) + (fArr[5] * fM61897n) + fArr[13]));
    }

    /* renamed from: g */
    public static final void m13286g(float[] fArr, @NotNull MutableRect mutableRect) {
        long jM13285f = m13285f(fArr, C21062h.m61909a(mutableRect.getLeft(), mutableRect.getTop()));
        long jM13285f2 = m13285f(fArr, C21062h.m61909a(mutableRect.getLeft(), mutableRect.getBottom()));
        long jM13285f3 = m13285f(fArr, C21062h.m61909a(mutableRect.getRight(), mutableRect.getTop()));
        long jM13285f4 = m13285f(fArr, C21062h.m61909a(mutableRect.getRight(), mutableRect.getBottom()));
        mutableRect.m61880i(Math.min(Math.min(C21061g.m61896m(jM13285f), C21061g.m61896m(jM13285f2)), Math.min(C21061g.m61896m(jM13285f3), C21061g.m61896m(jM13285f4))));
        mutableRect.m61882k(Math.min(Math.min(C21061g.m61897n(jM13285f), C21061g.m61897n(jM13285f2)), Math.min(C21061g.m61897n(jM13285f3), C21061g.m61897n(jM13285f4))));
        mutableRect.m61881j(Math.max(Math.max(C21061g.m61896m(jM13285f), C21061g.m61896m(jM13285f2)), Math.max(C21061g.m61896m(jM13285f3), C21061g.m61896m(jM13285f4))));
        mutableRect.m61879h(Math.max(Math.max(C21061g.m61897n(jM13285f), C21061g.m61897n(jM13285f2)), Math.max(C21061g.m61897n(jM13285f3), C21061g.m61897n(jM13285f4))));
    }

    /* renamed from: h */
    public static final void m13287h(float[] fArr) {
        int i14 = 0;
        while (i14 < 4) {
            int i15 = 0;
            while (i15 < 4) {
                fArr[(i15 * 4) + i14] = i14 == i15 ? 1.0f : 0.0f;
                i15++;
            }
            i14++;
        }
    }

    /* renamed from: i */
    public static final void m13288i(float[] fArr, float f14) {
        double d14 = (f14 * 3.141592653589793d) / 180.0d;
        float fCos = (float) Math.cos(d14);
        float fSin = (float) Math.sin(d14);
        float f15 = fArr[1];
        float f16 = fArr[2];
        float f17 = fArr[5];
        float f18 = fArr[6];
        float f19 = fArr[9];
        float f24 = fArr[10];
        float f25 = fArr[13];
        float f26 = fArr[14];
        fArr[1] = (f15 * fCos) - (f16 * fSin);
        fArr[2] = (f15 * fSin) + (f16 * fCos);
        fArr[5] = (f17 * fCos) - (f18 * fSin);
        fArr[6] = (f17 * fSin) + (f18 * fCos);
        fArr[9] = (f19 * fCos) - (f24 * fSin);
        fArr[10] = (f19 * fSin) + (f24 * fCos);
        fArr[13] = (f25 * fCos) - (f26 * fSin);
        fArr[14] = (f25 * fSin) + (f26 * fCos);
    }

    /* renamed from: j */
    public static final void m13289j(float[] fArr, float f14) {
        double d14 = (f14 * 3.141592653589793d) / 180.0d;
        float fCos = (float) Math.cos(d14);
        float fSin = (float) Math.sin(d14);
        float f15 = fArr[0];
        float f16 = fArr[2];
        float f17 = fArr[4];
        float f18 = fArr[6];
        float f19 = fArr[8];
        float f24 = fArr[10];
        float f25 = fArr[12];
        float f26 = fArr[14];
        fArr[0] = (f15 * fCos) + (f16 * fSin);
        fArr[2] = ((-f15) * fSin) + (f16 * fCos);
        fArr[4] = (f17 * fCos) + (f18 * fSin);
        fArr[6] = ((-f17) * fSin) + (f18 * fCos);
        fArr[8] = (f19 * fCos) + (f24 * fSin);
        fArr[10] = ((-f19) * fSin) + (f24 * fCos);
        fArr[12] = (f25 * fCos) + (f26 * fSin);
        fArr[14] = ((-f25) * fSin) + (f26 * fCos);
    }

    /* renamed from: k */
    public static final void m13290k(float[] fArr, float f14) {
        double d14 = (f14 * 3.141592653589793d) / 180.0d;
        float fCos = (float) Math.cos(d14);
        float fSin = (float) Math.sin(d14);
        float f15 = fArr[0];
        float f16 = fArr[4];
        float f17 = -fSin;
        float f18 = fArr[1];
        float f19 = fArr[5];
        float f24 = fArr[2];
        float f25 = fArr[6];
        float f26 = fArr[3];
        float f27 = fArr[7];
        fArr[0] = (fCos * f15) + (fSin * f16);
        fArr[1] = (fCos * f18) + (fSin * f19);
        fArr[2] = (fCos * f24) + (fSin * f25);
        fArr[3] = (fCos * f26) + (fSin * f27);
        fArr[4] = (f15 * f17) + (f16 * fCos);
        fArr[5] = (f18 * f17) + (f19 * fCos);
        fArr[6] = (f24 * f17) + (f25 * fCos);
        fArr[7] = (f17 * f26) + (fCos * f27);
    }

    /* renamed from: l */
    public static final void m13291l(float[] fArr, float f14, float f15, float f16) {
        fArr[0] = fArr[0] * f14;
        fArr[1] = fArr[1] * f14;
        fArr[2] = fArr[2] * f14;
        fArr[3] = fArr[3] * f14;
        fArr[4] = fArr[4] * f15;
        fArr[5] = fArr[5] * f15;
        fArr[6] = fArr[6] * f15;
        fArr[7] = fArr[7] * f15;
        fArr[8] = fArr[8] * f16;
        fArr[9] = fArr[9] * f16;
        fArr[10] = fArr[10] * f16;
        fArr[11] = fArr[11] * f16;
    }

    /* renamed from: m */
    public static /* synthetic */ void m13292m(float[] fArr, float f14, float f15, float f16, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            f14 = 1.0f;
        }
        if ((i14 & 2) != 0) {
            f15 = 1.0f;
        }
        if ((i14 & 4) != 0) {
            f16 = 1.0f;
        }
        m13291l(fArr, f14, f15, f16);
    }

    /* renamed from: n */
    public static final void m13293n(float[] fArr, @NotNull float[] fArr2) {
        float fM13301b = C3175g1.m13301b(fArr, 0, fArr2, 0);
        float fM13301b2 = C3175g1.m13301b(fArr, 0, fArr2, 1);
        float fM13301b3 = C3175g1.m13301b(fArr, 0, fArr2, 2);
        float fM13301b4 = C3175g1.m13301b(fArr, 0, fArr2, 3);
        float fM13301b5 = C3175g1.m13301b(fArr, 1, fArr2, 0);
        float fM13301b6 = C3175g1.m13301b(fArr, 1, fArr2, 1);
        float fM13301b7 = C3175g1.m13301b(fArr, 1, fArr2, 2);
        float fM13301b8 = C3175g1.m13301b(fArr, 1, fArr2, 3);
        float fM13301b9 = C3175g1.m13301b(fArr, 2, fArr2, 0);
        float fM13301b10 = C3175g1.m13301b(fArr, 2, fArr2, 1);
        float fM13301b11 = C3175g1.m13301b(fArr, 2, fArr2, 2);
        float fM13301b12 = C3175g1.m13301b(fArr, 2, fArr2, 3);
        float fM13301b13 = C3175g1.m13301b(fArr, 3, fArr2, 0);
        float fM13301b14 = C3175g1.m13301b(fArr, 3, fArr2, 1);
        float fM13301b15 = C3175g1.m13301b(fArr, 3, fArr2, 2);
        float fM13301b16 = C3175g1.m13301b(fArr, 3, fArr2, 3);
        fArr[0] = fM13301b;
        fArr[1] = fM13301b2;
        fArr[2] = fM13301b3;
        fArr[3] = fM13301b4;
        fArr[4] = fM13301b5;
        fArr[5] = fM13301b6;
        fArr[6] = fM13301b7;
        fArr[7] = fM13301b8;
        fArr[8] = fM13301b9;
        fArr[9] = fM13301b10;
        fArr[10] = fM13301b11;
        fArr[11] = fM13301b12;
        fArr[12] = fM13301b13;
        fArr[13] = fM13301b14;
        fArr[14] = fM13301b15;
        fArr[15] = fM13301b16;
    }

    @NotNull
    /* renamed from: o */
    public static String m13294o(float[] fArr) {
        return C41399e.m130387f("\n            |" + fArr[0] + ' ' + fArr[1] + ' ' + fArr[2] + ' ' + fArr[3] + "|\n            |" + fArr[4] + ' ' + fArr[5] + ' ' + fArr[6] + ' ' + fArr[7] + "|\n            |" + fArr[8] + ' ' + fArr[9] + ' ' + fArr[10] + ' ' + fArr[11] + "|\n            |" + fArr[12] + ' ' + fArr[13] + ' ' + fArr[14] + ' ' + fArr[15] + "|\n        ");
    }

    /* renamed from: p */
    public static final void m13295p(float[] fArr, float f14, float f15, float f16) {
        float f17 = (fArr[0] * f14) + (fArr[4] * f15) + (fArr[8] * f16) + fArr[12];
        float f18 = (fArr[1] * f14) + (fArr[5] * f15) + (fArr[9] * f16) + fArr[13];
        float f19 = (fArr[2] * f14) + (fArr[6] * f15) + (fArr[10] * f16) + fArr[14];
        float f24 = (fArr[3] * f14) + (fArr[7] * f15) + (fArr[11] * f16) + fArr[15];
        fArr[12] = f17;
        fArr[13] = f18;
        fArr[14] = f19;
        fArr[15] = f24;
    }

    /* renamed from: q */
    public static /* synthetic */ void m13296q(float[] fArr, float f14, float f15, float f16, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            f14 = 0.0f;
        }
        if ((i14 & 2) != 0) {
            f15 = 0.0f;
        }
        if ((i14 & 4) != 0) {
            f16 = 0.0f;
        }
        m13295p(fArr, f14, f15, f16);
    }

    public boolean equals(Object obj) {
        return m13283d(this.values, obj);
    }

    public int hashCode() {
        return m13284e(this.values);
    }

    /* renamed from: r, reason: from getter */
    public final /* synthetic */ float[] getValues() {
        return this.values;
    }

    @NotNull
    public String toString() {
        return m13294o(this.values);
    }

    @NotNull
    /* renamed from: b */
    public static float[] m13281b(@NotNull float[] fArr) {
        return fArr;
    }
}
