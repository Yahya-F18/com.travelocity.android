package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.C2255m;
import androidx.compose.foundation.gestures.EnumC1906c0;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.lazy.layout.C2171l;
import androidx.compose.foundation.lazy.layout.C2182q0;
import androidx.compose.foundation.lazy.layout.InterfaceC2195x;
import androidx.compose.p019ui.graphics.InterfaceC3241x0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p396l2.C42754c;
import p396l2.C42759h;
import p396l2.C42766o;
import p396l2.EnumC42771t;
import xv3.InterfaceC84103o0;

/* compiled from: LazyStaggeredGridMeasurePolicy.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u007f\u0010\u0019\u001a\u0019\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0014¢\u0006\u0002\b\u00182\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a#\u0010\u001d\u001a\u00020\u000b*\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a+\u0010\u001f\u001a\u00020\u000b*\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001f\u0010 \u001a+\u0010!\u001a\u00020\u000b*\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b!\u0010 \u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\""}, m122960d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "state", "Lkotlin/Function0;", "Landroidx/compose/foundation/lazy/staggeredgrid/j;", "itemProviderLambda", "Landroidx/compose/foundation/layout/f1;", "contentPadding", "", "reverseLayout", "Landroidx/compose/foundation/gestures/c0;", ListElement.JSON_PROPERTY_ORIENTATION, "Ll2/h;", "mainAxisSpacing", "crossAxisSpacing", "Lxv3/o0;", "coroutineScope", "Landroidx/compose/foundation/lazy/staggeredgrid/a;", "slots", "Landroidx/compose/ui/graphics/x0;", "graphicsContext", "Lkotlin/Function2;", "Landroidx/compose/foundation/lazy/layout/x;", "Ll2/b;", "Landroidx/compose/foundation/lazy/staggeredgrid/v;", "Lkotlin/ExtensionFunctionType;", PhoneLaunchActivity.TAG, "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/layout/f1;ZLandroidx/compose/foundation/gestures/c0;FFLxv3/o0;Landroidx/compose/foundation/lazy/staggeredgrid/a;Landroidx/compose/ui/graphics/x0;Landroidx/compose/runtime/a;I)Lkotlin/jvm/functions/Function2;", "Ll2/t;", "layoutDirection", "g", "(Landroidx/compose/foundation/layout/f1;Landroidx/compose/foundation/gestures/c0;Ll2/t;)F", "e", "(Landroidx/compose/foundation/layout/f1;Landroidx/compose/foundation/gestures/c0;ZLl2/t;)F", "d", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.staggeredgrid.t */
/* loaded from: classes.dex */
public final class C2241t {

    /* compiled from: LazyStaggeredGridMeasurePolicy.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.lazy.staggeredgrid.t$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f11218a;

        static {
            int[] iArr = new int[EnumC1906c0.values().length];
            try {
                iArr[EnumC1906c0.Vertical.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1906c0.Horizontal.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f11218a = iArr;
        }
    }

    /* compiled from: LazyStaggeredGridMeasurePolicy.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/foundation/lazy/layout/x;", "Ll2/b;", "constraints", "Landroidx/compose/foundation/lazy/staggeredgrid/v;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/lazy/layout/x;J)Landroidx/compose/foundation/lazy/staggeredgrid/v;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.lazy.staggeredgrid.t$b */
    public static final class b extends Lambda implements Function2<InterfaceC2195x, C42753b, C2243v> {
        final /* synthetic */ LazyStaggeredGridState $state;

        /* renamed from: d */
        public final /* synthetic */ EnumC1906c0 f11219d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC2214a f11220e;

        /* renamed from: f */
        public final /* synthetic */ Function0<InterfaceC2231j> f11221f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC2006f1 f11222g;

        /* renamed from: h */
        public final /* synthetic */ boolean f11223h;

        /* renamed from: i */
        public final /* synthetic */ float f11224i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC84103o0 f11225j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC3241x0 f11226k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(LazyStaggeredGridState lazyStaggeredGridState, EnumC1906c0 enumC1906c0, InterfaceC2214a interfaceC2214a, Function0<? extends InterfaceC2231j> function0, InterfaceC2006f1 interfaceC2006f1, boolean z14, float f14, InterfaceC84103o0 interfaceC84103o0, InterfaceC3241x0 interfaceC3241x0) {
            super(2);
            this.$state = lazyStaggeredGridState;
            this.f11219d = enumC1906c0;
            this.f11220e = interfaceC2214a;
            this.f11221f = function0;
            this.f11222g = interfaceC2006f1;
            this.f11223h = z14;
            this.f11224i = f14;
            this.f11225j = interfaceC84103o0;
            this.f11226k = interfaceC3241x0;
        }

        @NotNull
        /* renamed from: a */
        public final C2243v m8394a(@NotNull InterfaceC2195x interfaceC2195x, long j14) {
            C2182q0.m8179a(this.$state.m8280s());
            C2255m.m8460a(j14, this.f11219d);
            C2219c0 c2219c0Mo8294a = this.f11220e.mo8294a(interfaceC2195x, j14);
            boolean z14 = this.f11219d == EnumC1906c0.Vertical;
            InterfaceC2231j interfaceC2231jInvoke = this.f11221f.invoke();
            int iMo6757S0 = interfaceC2195x.mo6757S0(C2241t.m8391e(this.f11222g, this.f11219d, this.f11223h, interfaceC2195x.getLayoutDirection()));
            int iMo6757S02 = interfaceC2195x.mo6757S0(C2241t.m8390d(this.f11222g, this.f11219d, this.f11223h, interfaceC2195x.getLayoutDirection()));
            int iMo6757S03 = interfaceC2195x.mo6757S0(C2241t.m8393g(this.f11222g, this.f11219d, interfaceC2195x.getLayoutDirection()));
            int iM134726k = ((z14 ? C42753b.m134726k(j14) : C42753b.m134727l(j14)) - iMo6757S0) - iMo6757S02;
            long jM134819a = z14 ? C42766o.m134819a(iMo6757S03, iMo6757S0) : C42766o.m134819a(iMo6757S0, iMo6757S03);
            InterfaceC2006f1 interfaceC2006f1 = this.f11222g;
            int iMo6757S04 = interfaceC2195x.mo6757S0(C42759h.m134762p(C1998d1.m7346i(interfaceC2006f1, interfaceC2195x.getLayoutDirection()) + C1998d1.m7345h(interfaceC2006f1, interfaceC2195x.getLayoutDirection())));
            InterfaceC2006f1 interfaceC2006f12 = this.f11222g;
            boolean z15 = z14;
            C2243v c2243vM8383k = C2240s.m8383k(interfaceC2195x, this.$state, C2171l.m8106a(interfaceC2231jInvoke, this.$state.getPinnedItems(), this.$state.getBeyondBoundsInfo()), interfaceC2231jInvoke, c2219c0Mo8294a, C42753b.m134719d(j14, C42754c.m134747i(j14, iMo6757S04), 0, C42754c.m134746h(j14, interfaceC2195x.mo6757S0(C42759h.m134762p(interfaceC2006f12.getTop() + interfaceC2006f12.getBottom()))), 0, 10, null), z15, this.f11223h, jM134819a, iM134726k, interfaceC2195x.mo6757S0(this.f11224i), iMo6757S0, iMo6757S02, this.f11225j, this.f11226k);
            LazyStaggeredGridState.m8260g(this.$state, c2243vM8383k, false, 2, null);
            return c2243vM8383k;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ C2243v invoke(InterfaceC2195x interfaceC2195x, C42753b c42753b) {
            return m8394a(interfaceC2195x, c42753b.getValue());
        }
    }

    /* renamed from: d */
    public static final float m8390d(InterfaceC2006f1 interfaceC2006f1, EnumC1906c0 enumC1906c0, boolean z14, EnumC42771t enumC42771t) {
        int i14 = a.f11218a[enumC1906c0.ordinal()];
        if (i14 == 1) {
            return z14 ? interfaceC2006f1.getTop() : interfaceC2006f1.getBottom();
        }
        if (i14 == 2) {
            return z14 ? C1998d1.m7346i(interfaceC2006f1, enumC42771t) : C1998d1.m7345h(interfaceC2006f1, enumC42771t);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: e */
    public static final float m8391e(InterfaceC2006f1 interfaceC2006f1, EnumC1906c0 enumC1906c0, boolean z14, EnumC42771t enumC42771t) {
        int i14 = a.f11218a[enumC1906c0.ordinal()];
        if (i14 == 1) {
            return z14 ? interfaceC2006f1.getBottom() : interfaceC2006f1.getTop();
        }
        if (i14 == 2) {
            return z14 ? C1998d1.m7345h(interfaceC2006f1, enumC42771t) : C1998d1.m7346i(interfaceC2006f1, enumC42771t);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x007a A[PHI: r3
  0x007a: PHI (r3v21 androidx.compose.foundation.gestures.c0) = (r3v19 androidx.compose.foundation.gestures.c0), (r3v22 androidx.compose.foundation.gestures.c0) binds: [B:36:0x0078, B:32:0x0071] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0096 A[PHI: r4
  0x0096: PHI (r4v12 float) = (r4v10 float), (r4v13 float) binds: [B:46:0x0094, B:42:0x008e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00cc A[PHI: r8
  0x00cc: PHI (r8v17 androidx.compose.foundation.lazy.staggeredgrid.a) = (r8v15 androidx.compose.foundation.lazy.staggeredgrid.a), (r8v18 androidx.compose.foundation.lazy.staggeredgrid.a) binds: [B:64:0x00ca, B:60:0x00c4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00fa  */
    @org.jetbrains.annotations.NotNull
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.InterfaceC2195x, p396l2.C42753b, androidx.compose.foundation.lazy.staggeredgrid.C2243v> m8392f(@org.jetbrains.annotations.NotNull androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r15, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<? extends androidx.compose.foundation.lazy.staggeredgrid.InterfaceC2231j> r16, @org.jetbrains.annotations.NotNull androidx.compose.foundation.layout.InterfaceC2006f1 r17, boolean r18, @org.jetbrains.annotations.NotNull androidx.compose.foundation.gestures.EnumC1906c0 r19, float r20, float r21, @org.jetbrains.annotations.NotNull xv3.InterfaceC84103o0 r22, @org.jetbrains.annotations.NotNull androidx.compose.foundation.lazy.staggeredgrid.InterfaceC2214a r23, @org.jetbrains.annotations.NotNull androidx.compose.p019ui.graphics.InterfaceC3241x0 r24, androidx.compose.runtime.InterfaceC3048a r25, int r26) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.staggeredgrid.C2241t.m8392f(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState, kotlin.jvm.functions.Function0, androidx.compose.foundation.layout.f1, boolean, androidx.compose.foundation.gestures.c0, float, float, xv3.o0, androidx.compose.foundation.lazy.staggeredgrid.a, androidx.compose.ui.graphics.x0, androidx.compose.runtime.a, int):kotlin.jvm.functions.Function2");
    }

    /* renamed from: g */
    public static final float m8393g(InterfaceC2006f1 interfaceC2006f1, EnumC1906c0 enumC1906c0, EnumC42771t enumC42771t) {
        int i14 = a.f11218a[enumC1906c0.ordinal()];
        if (i14 == 1) {
            return C1998d1.m7346i(interfaceC2006f1, enumC42771t);
        }
        if (i14 == 2) {
            return interfaceC2006f1.getTop();
        }
        throw new NoWhenBranchMatchedException();
    }
}
