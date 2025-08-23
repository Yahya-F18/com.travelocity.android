package p794z;

import androidx.compose.foundation.gestures.EnumC1906c0;
import androidx.compose.foundation.pager.C2289n;
import androidx.compose.foundation.pager.InterfaceC2280e;
import androidx.compose.foundation.pager.InterfaceC2288m;
import androidx.compose.foundation.pager.InterfaceC2300y;
import androidx.compose.foundation.pager.PagerState;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;

/* compiled from: PagerSnapLayoutInfoProvider.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u001a?\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u001e\u0010\u0006\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\u000b\u001a\u00020\n*\u00020\u0000H\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u0013\u0010\r\u001a\u00020\n*\u00020\u0000H\u0002¢\u0006\u0004\b\r\u0010\f\u001a\u0013\u0010\u000e\u001a\u00020\u0005*\u00020\u0000H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a?\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Landroidx/compose/foundation/pager/PagerState;", "pagerState", "Landroidx/compose/foundation/pager/y;", "pagerSnapDistance", "Lkotlin/Function3;", "", "calculateFinalSnappingBound", "Lz/j;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/foundation/pager/y;Lkotlin/jvm/functions/Function3;)Lz/j;", "", PhoneLaunchActivity.TAG, "(Landroidx/compose/foundation/pager/PagerState;)Z", "g", "e", "(Landroidx/compose/foundation/pager/PagerState;)F", "Ll2/t;", "layoutDirection", "snapPositionalThreshold", "flingVelocity", "lowerBoundOffset", "upperBoundOffset", "d", "(Landroidx/compose/foundation/pager/PagerState;Ll2/t;FFFF)F", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: z.g */
/* loaded from: classes.dex */
public final class C86416g {

    /* compiled from: PagerSnapLayoutInfoProvider.kt */
    @Metadata(m122959d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0011\u0010\u0004\u001a\u00020\u0003*\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\n\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0014\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"z/g$a", "Lz/j;", "", "", "d", "(F)Z", "velocity", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)F", "decayOffset", "b", "(FF)F", "Lz/k;", "snapPosition", "Lkotlin/Pair;", "e", "(Lz/k;)Lkotlin/Pair;", "Landroidx/compose/foundation/pager/m;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Landroidx/compose/foundation/pager/m;", "layoutInfo", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: z.g$a */
    public static final class a implements InterfaceC86419j {

        /* renamed from: a */
        public final /* synthetic */ PagerState f356614a;

        /* renamed from: b */
        public final /* synthetic */ Function3<Float, Float, Float, Float> f356615b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC2300y f356616c;

        /* JADX WARN: Multi-variable type inference failed */
        public a(PagerState pagerState, Function3<? super Float, ? super Float, ? super Float, Float> function3, InterfaceC2300y interfaceC2300y) {
            this.f356614a = pagerState;
            this.f356615b = function3;
            this.f356616c = interfaceC2300y;
        }

        @Override // p794z.InterfaceC86419j
        /* renamed from: a */
        public float mo271167a(float velocity) {
            Pair<Float, Float> pairM271180e = m271180e(this.f356614a.getLayoutInfo().getSnapPosition());
            float fFloatValue = pairM271180e.m122967a().floatValue();
            float fFloatValue2 = pairM271180e.m122968b().floatValue();
            float fFloatValue3 = this.f356615b.invoke(Float.valueOf(velocity), Float.valueOf(fFloatValue), Float.valueOf(fFloatValue2)).floatValue();
            if (fFloatValue3 == fFloatValue || fFloatValue3 == fFloatValue2 || fFloatValue3 == 0.0f) {
                if (m271179d(fFloatValue3)) {
                    return fFloatValue3;
                }
                return 0.0f;
            }
            throw new IllegalStateException(("Final Snapping Offset Should Be one of " + fFloatValue + ", " + fFloatValue2 + " or 0.0").toString());
        }

        @Override // p794z.InterfaceC86419j
        /* renamed from: b */
        public float mo271168b(float velocity, float decayOffset) {
            int pageSize$foundation_release = this.f356614a.getPageSize$foundation_release() + this.f356614a.getPageSpacing$foundation_release();
            if (pageSize$foundation_release == 0) {
                return 0.0f;
            }
            int firstVisiblePage = velocity < 0.0f ? this.f356614a.getFirstVisiblePage() + 1 : this.f356614a.getFirstVisiblePage();
            int iM123969g = C41123b.m123969g(Math.abs((C41123b.m123979q(this.f356616c.mo8616a(firstVisiblePage, C41123b.m123979q(((int) (decayOffset / pageSize$foundation_release)) + firstVisiblePage, 0, this.f356614a.getPageCount()), velocity, this.f356614a.getPageSize$foundation_release(), this.f356614a.getPageSpacing$foundation_release()), 0, this.f356614a.getPageCount()) - firstVisiblePage) * pageSize$foundation_release) - pageSize$foundation_release, 0);
            return iM123969g == 0 ? iM123969g : iM123969g * Math.signum(velocity);
        }

        @NotNull
        /* renamed from: c */
        public final InterfaceC2288m m271178c() {
            return this.f356614a.getLayoutInfo();
        }

        /* renamed from: d */
        public final boolean m271179d(float f14) {
            return (f14 == Float.POSITIVE_INFINITY || f14 == Float.NEGATIVE_INFINITY) ? false : true;
        }

        /* renamed from: e */
        public final Pair<Float, Float> m271180e(InterfaceC86420k snapPosition) {
            float f14;
            List<InterfaceC2280e> listMo8583j = m271178c().mo8583j();
            PagerState pagerState = this.f356614a;
            int size = listMo8583j.size();
            float f15 = Float.NEGATIVE_INFINITY;
            float f16 = Float.POSITIVE_INFINITY;
            int i14 = 0;
            while (true) {
                f14 = 0.0f;
                if (i14 >= size) {
                    break;
                }
                InterfaceC2280e interfaceC2280e = listMo8583j.get(i14);
                float fM271209a = C86421l.m271209a(C2289n.m8586a(m271178c()), m271178c().mo8577d(), m271178c().getAfterContentPadding(), m271178c().getPageSize(), interfaceC2280e.getOffset(), interfaceC2280e.getIndex(), snapPosition, pagerState.getPageCount());
                if (fM271209a <= 0.0f && fM271209a > f15) {
                    f15 = fM271209a;
                }
                if (fM271209a >= 0.0f && fM271209a < f16) {
                    f16 = fM271209a;
                }
                i14++;
            }
            if (f15 == Float.NEGATIVE_INFINITY) {
                f15 = f16;
            }
            if (f16 == Float.POSITIVE_INFINITY) {
                f16 = f15;
            }
            boolean z14 = C86416g.m271175e(this.f356614a) == 0.0f;
            if (!this.f356614a.getCanScrollForward()) {
                if (z14 || !C86416g.m271177g(this.f356614a)) {
                    f16 = 0.0f;
                } else {
                    f15 = 0.0f;
                    f16 = 0.0f;
                }
            }
            if (this.f356614a.getCanScrollBackward()) {
                f14 = f15;
            } else if (!z14 && !C86416g.m271177g(this.f356614a)) {
                f16 = 0.0f;
            }
            return TuplesKt.m122991a(Float.valueOf(f14), Float.valueOf(f16));
        }
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC86419j m271171a(@NotNull PagerState pagerState, @NotNull InterfaceC2300y interfaceC2300y, @NotNull Function3<? super Float, ? super Float, ? super Float, Float> function3) {
        return new a(pagerState, function3, interfaceC2300y);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008e A[RETURN] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final float m271174d(@org.jetbrains.annotations.NotNull androidx.compose.foundation.pager.PagerState r5, @org.jetbrains.annotations.NotNull p396l2.EnumC42771t r6, float r7, float r8, float r9, float r10) {
        /*
            androidx.compose.foundation.pager.m r0 = r5.getLayoutInfo()
            androidx.compose.foundation.gestures.c0 r0 = r0.getOrientation()
            androidx.compose.foundation.gestures.c0 r1 = androidx.compose.foundation.gestures.EnumC1906c0.Vertical
            if (r0 != r1) goto L11
            boolean r6 = m271177g(r5)
            goto L23
        L11:
            l2.t r0 = p396l2.EnumC42771t.Ltr
            if (r6 != r0) goto L1a
            boolean r6 = m271177g(r5)
            goto L23
        L1a:
            boolean r6 = m271177g(r5)
            if (r6 != 0) goto L22
            r6 = 1
            goto L23
        L22:
            r6 = 0
        L23:
            androidx.compose.foundation.pager.m r0 = r5.getLayoutInfo()
            int r0 = r0.getPageSize()
            r1 = 0
            if (r0 != 0) goto L30
            r2 = r1
            goto L36
        L30:
            float r2 = m271175e(r5)
            float r0 = (float) r0
            float r2 = r2 / r0
        L36:
            int r0 = (int) r2
            float r0 = (float) r0
            float r0 = r2 - r0
            l2.d r3 = r5.getDensity()
            int r8 = p794z.C86415f.m271164b(r3, r8)
            z.d$a r3 = p794z.C86413d.INSTANCE
            int r4 = r3.m271158a()
            boolean r4 = p794z.C86413d.m271157e(r8, r4)
            if (r4 == 0) goto L79
            float r8 = java.lang.Math.abs(r0)
            int r7 = (r8 > r7 ? 1 : (r8 == r7 ? 0 : -1))
            if (r7 <= 0) goto L59
            if (r6 == 0) goto L8e
            goto L83
        L59:
            float r7 = java.lang.Math.abs(r2)
            float r5 = r5.getPositionThresholdFraction$foundation_release()
            float r5 = java.lang.Math.abs(r5)
            int r5 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r5 < 0) goto L6c
            if (r6 == 0) goto L83
            goto L8e
        L6c:
            float r5 = java.lang.Math.abs(r9)
            float r6 = java.lang.Math.abs(r10)
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 >= 0) goto L83
            goto L8e
        L79:
            int r5 = r3.m271159b()
            boolean r5 = p794z.C86413d.m271157e(r8, r5)
            if (r5 == 0) goto L84
        L83:
            return r10
        L84:
            int r5 = r3.m271160c()
            boolean r5 = p794z.C86413d.m271157e(r8, r5)
            if (r5 == 0) goto L8f
        L8e:
            return r9
        L8f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p794z.C86416g.m271174d(androidx.compose.foundation.pager.PagerState, l2.t, float, float, float, float):float");
    }

    /* renamed from: e */
    public static final float m271175e(PagerState pagerState) {
        return pagerState.getLayoutInfo().getOrientation() == EnumC1906c0.Horizontal ? C21061g.m61896m(pagerState.m279746getUpDownDifferenceF1C5BW0$foundation_release()) : C21061g.m61897n(pagerState.m279746getUpDownDifferenceF1C5BW0$foundation_release());
    }

    /* renamed from: f */
    public static final boolean m271176f(PagerState pagerState) {
        return m271175e(pagerState) > 0.0f;
    }

    /* renamed from: g */
    public static final boolean m271177g(PagerState pagerState) {
        boolean reverseLayout = pagerState.getLayoutInfo().getReverseLayout();
        if (m271176f(pagerState) && reverseLayout) {
            return true;
        }
        return (m271176f(pagerState) || reverseLayout) ? false : true;
    }
}
