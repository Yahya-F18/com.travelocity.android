package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.gestures.InterfaceC1951z;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutGridElement;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p396l2.C42759h;
import p396l2.InterfaceC42755d;

/* compiled from: LazyStaggeredGridDsl.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0083\u0001\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\b2\u0017\u0010\u0015\u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011¢\u0006\u0002\b\u0014H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001b"}, m122960d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/g0;", LayoutGridElement.JSON_PROPERTY_ROWS, "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "state", "Landroidx/compose/foundation/layout/f1;", "contentPadding", "", "reverseLayout", "Landroidx/compose/foundation/layout/g$m;", "verticalArrangement", "Ll2/h;", "horizontalItemSpacing", "Landroidx/compose/foundation/gestures/z;", "flingBehavior", "userScrollEnabled", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/staggeredgrid/y;", "", "Lkotlin/ExtensionFunctionType;", "content", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/lazy/staggeredgrid/g0;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;Landroidx/compose/foundation/layout/f1;ZLandroidx/compose/foundation/layout/g$m;FLandroidx/compose/foundation/gestures/z;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/foundation/lazy/staggeredgrid/a;", "b", "(Landroidx/compose/foundation/lazy/staggeredgrid/g0;Landroidx/compose/foundation/layout/g$m;Landroidx/compose/foundation/layout/f1;Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/lazy/staggeredgrid/a;", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.staggeredgrid.f */
/* loaded from: classes.dex */
public final class C2224f {

    /* compiled from: LazyStaggeredGridDsl.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.lazy.staggeredgrid.f$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ LazyStaggeredGridState $state;

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2227g0 f11137d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f11138e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC2006f1 f11139f;

        /* renamed from: g */
        public final /* synthetic */ boolean f11140g;

        /* renamed from: h */
        public final /* synthetic */ C2008g.m f11141h;

        /* renamed from: i */
        public final /* synthetic */ float f11142i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC1951z f11143j;

        /* renamed from: k */
        public final /* synthetic */ boolean f11144k;

        /* renamed from: l */
        public final /* synthetic */ Function1<InterfaceC2246y, Unit> f11145l;

        /* renamed from: m */
        public final /* synthetic */ int f11146m;

        /* renamed from: n */
        public final /* synthetic */ int f11147n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC2227g0 interfaceC2227g0, Modifier modifier, LazyStaggeredGridState lazyStaggeredGridState, InterfaceC2006f1 interfaceC2006f1, boolean z14, C2008g.m mVar, float f14, InterfaceC1951z interfaceC1951z, boolean z15, Function1<? super InterfaceC2246y, Unit> function1, int i14, int i15) {
            super(2);
            this.f11137d = interfaceC2227g0;
            this.f11138e = modifier;
            this.$state = lazyStaggeredGridState;
            this.f11139f = interfaceC2006f1;
            this.f11140g = z14;
            this.f11141h = mVar;
            this.f11142i = f14;
            this.f11143j = interfaceC1951z;
            this.f11144k = z15;
            this.f11145l = function1;
            this.f11146m = i14;
            this.f11147n = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2224f.m8305a(this.f11137d, this.f11138e, this.$state, this.f11139f, this.f11140g, this.f11141h, this.f11142i, this.f11143j, this.f11144k, this.f11145l, interfaceC3048a, C53512x1.m167679a(this.f11146m | 1), this.f11147n);
        }
    }

    /* compiled from: LazyStaggeredGridDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Ll2/d;", "Ll2/b;", "constraints", "Landroidx/compose/foundation/lazy/staggeredgrid/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll2/d;J)Landroidx/compose/foundation/lazy/staggeredgrid/c0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.lazy.staggeredgrid.f$b */
    public static final class b extends Lambda implements Function2<InterfaceC42755d, C42753b, C2219c0> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2006f1 f11148d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC2227g0 f11149e;

        /* renamed from: f */
        public final /* synthetic */ C2008g.m f11150f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC2006f1 interfaceC2006f1, InterfaceC2227g0 interfaceC2227g0, C2008g.m mVar) {
            super(2);
            this.f11148d = interfaceC2006f1;
            this.f11149e = interfaceC2227g0;
            this.f11150f = mVar;
        }

        @NotNull
        /* renamed from: a */
        public final C2219c0 m8307a(@NotNull InterfaceC42755d interfaceC42755d, long j14) {
            if (C42753b.m134726k(j14) == Integer.MAX_VALUE) {
                throw new IllegalArgumentException("LazyHorizontalStaggeredGrid's height should be bound by parent.");
            }
            int iM134726k = C42753b.m134726k(j14) - interfaceC42755d.mo6757S0(C42759h.m134762p(this.f11148d.getTop() + this.f11148d.getBottom()));
            InterfaceC2227g0 interfaceC2227g0 = this.f11149e;
            C2008g.m mVar = this.f11150f;
            int[] iArrMo8312a = interfaceC2227g0.mo8312a(interfaceC42755d, iM134726k, interfaceC42755d.mo6757S0(mVar.getSpacing()));
            int[] iArr = new int[iArrMo8312a.length];
            mVar.mo7443c(interfaceC42755d, iM134726k, iArrMo8312a, iArr);
            return new C2219c0(iArr, iArrMo8312a);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ C2219c0 invoke(InterfaceC42755d interfaceC42755d, C42753b c42753b) {
            return m8307a(interfaceC42755d, c42753b.getValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:163:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00f6  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m8305a(@org.jetbrains.annotations.NotNull androidx.compose.foundation.lazy.staggeredgrid.InterfaceC2227g0 r28, androidx.compose.p019ui.Modifier r29, androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r30, androidx.compose.foundation.layout.InterfaceC2006f1 r31, boolean r32, androidx.compose.foundation.layout.C2008g.m r33, float r34, androidx.compose.foundation.gestures.InterfaceC1951z r35, boolean r36, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super androidx.compose.foundation.lazy.staggeredgrid.InterfaceC2246y, kotlin.Unit> r37, androidx.compose.runtime.InterfaceC3048a r38, int r39, int r40) {
        /*
            Method dump skipped, instructions count: 602
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.staggeredgrid.C2224f.m8305a(androidx.compose.foundation.lazy.staggeredgrid.g0, androidx.compose.ui.Modifier, androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState, androidx.compose.foundation.layout.f1, boolean, androidx.compose.foundation.layout.g$m, float, androidx.compose.foundation.gestures.z, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: b */
    public static final InterfaceC2214a m8306b(InterfaceC2227g0 interfaceC2227g0, C2008g.m mVar, InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1532383053, i14, -1, "androidx.compose.foundation.lazy.staggeredgrid.rememberRowSlots (LazyStaggeredGridDsl.kt:184)");
        }
        boolean z14 = ((((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12268t(interfaceC2227g0)) || (i14 & 6) == 4) | ((((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12268t(mVar)) || (i14 & 48) == 32) | ((((i14 & 896) ^ 384) > 256 && interfaceC3048a.mo12268t(interfaceC2006f1)) || (i14 & 384) == 256);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new C2217b0(new b(interfaceC2006f1, interfaceC2227g0, mVar));
            interfaceC3048a.mo12187I(objMo12199O);
        }
        InterfaceC2214a interfaceC2214a = (InterfaceC2214a) objMo12199O;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return interfaceC2214a;
    }
}
