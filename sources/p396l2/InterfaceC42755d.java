package p396l2;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import p165d1.C21067m;
import p165d1.C21068n;

/* compiled from: Density.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0017ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0007\u001a\u00020\u0006*\u00020\u0002H\u0017ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\n\u001a\u00020\u0003*\u00020\tH\u0017ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\f\u001a\u00020\u0006*\u00020\tH\u0017ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u00020\u0002*\u00020\u0006H\u0017ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u00020\u0002*\u00020\u0003H\u0017ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0005J\u0019\u0010\u0011\u001a\u00020\t*\u00020\u0003H\u0017ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0016\u0010\u0015\u001a\u00020\u0014*\u00020\u0013H\u0017ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0016\u0010\u0017\u001a\u00020\u0013*\u00020\u0014H\u0017ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0016R\u001a\u0010\u001c\u001a\u00020\u00038&X§\u0004¢\u0006\f\u0012\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019ø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001¨\u0006\u001dÀ\u0006\u0003"}, m122960d2 = {"Ll2/d;", "Ll2/l;", "Ll2/h;", "", "w1", "(F)F", "", "S0", "(F)I", "Ll2/v;", "X0", "(J)F", "B1", "(J)I", "w", "(I)F", "x", "q", "(F)J", "Ll2/k;", "Ld1/m;", "A", "(J)J", "n", "getDensity", "()F", "getDensity$annotations", "()V", "density", "ui-unit_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l2.d */
/* loaded from: classes.dex */
public interface InterfaceC42755d extends InterfaceC42763l {
    /* renamed from: A */
    default long mo6753A(long j14) {
        return j14 != 9205357640488583168L ? C21068n.m61976a(mo6765w1(C42762k.m134793j(j14)), mo6765w1(C42762k.m134792i(j14))) : C21067m.INSTANCE.m61974a();
    }

    /* renamed from: B1 */
    default int mo6755B1(long j14) {
        return Math.round(mo6758X0(j14));
    }

    /* renamed from: S0 */
    default int mo6757S0(float f14) {
        float fMo6765w1 = mo6765w1(f14);
        if (Float.isInfinite(fMo6765w1)) {
            return Integer.MAX_VALUE;
        }
        return Math.round(fMo6765w1);
    }

    /* renamed from: X0 */
    default float mo6758X0(long j14) {
        if (C42775x.m134886g(C42773v.m134865g(j14), C42775x.INSTANCE.m134891b())) {
            return mo6765w1(mo6761o(j14));
        }
        throw new IllegalStateException("Only Sp can convert to Px");
    }

    float getDensity();

    /* renamed from: n */
    default long mo6760n(long j14) {
        return j14 != 9205357640488583168L ? C42760i.m134774b(mo6766x(C21067m.m61968i(j14)), mo6766x(C21067m.m61966g(j14))) : C42762k.INSTANCE.m134797a();
    }

    /* renamed from: q */
    default long mo6762q(float f14) {
        return mo6754B(mo6766x(f14));
    }

    /* renamed from: w */
    default float mo6764w(int i14) {
        return C42759h.m134762p(i14 / getDensity());
    }

    /* renamed from: w1 */
    default float mo6765w1(float f14) {
        return f14 * getDensity();
    }

    /* renamed from: x */
    default float mo6766x(float f14) {
        return C42759h.m134762p(f14 / getDensity());
    }
}
