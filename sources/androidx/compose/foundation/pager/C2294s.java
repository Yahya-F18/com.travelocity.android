package androidx.compose.foundation.pager;

import androidx.compose.foundation.C2255m;
import androidx.compose.foundation.gestures.EnumC1906c0;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.lazy.layout.C2171l;
import androidx.compose.foundation.lazy.layout.C2182q0;
import androidx.compose.foundation.lazy.layout.InterfaceC2195x;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import com.appsflyer.AdRevenueScheme;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p396l2.C42754c;
import p396l2.C42766o;
import p760y0.AbstractC84454k;
import p794z.InterfaceC86420k;
import xv3.InterfaceC84103o0;

/* compiled from: PagerMeasurePolicy.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a¡\u0001\u0010\u001f\u001a\u0019\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001a¢\u0006\u0002\b\u001e2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0000H\u0001ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 \u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006!"}, m122960d2 = {"Lkotlin/Function0;", "Landroidx/compose/foundation/pager/q;", "itemProviderLambda", "Landroidx/compose/foundation/pager/PagerState;", "state", "Landroidx/compose/foundation/layout/f1;", "contentPadding", "", "reverseLayout", "Landroidx/compose/foundation/gestures/c0;", ListElement.JSON_PROPERTY_ORIENTATION, "", "beyondViewportPageCount", "Ll2/h;", "pageSpacing", "Landroidx/compose/foundation/pager/f;", "pageSize", "Landroidx/compose/ui/c$b;", "horizontalAlignment", "Landroidx/compose/ui/c$c;", "verticalAlignment", "Lz/k;", "snapPosition", "Lxv3/o0;", "coroutineScope", "pageCount", "Lkotlin/Function2;", "Landroidx/compose/foundation/lazy/layout/x;", "Ll2/b;", "Landroidx/compose/ui/layout/l0;", "Lkotlin/ExtensionFunctionType;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/foundation/layout/f1;ZLandroidx/compose/foundation/gestures/c0;IFLandroidx/compose/foundation/pager/f;Landroidx/compose/ui/c$b;Landroidx/compose/ui/c$c;Lz/k;Lxv3/o0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)Lkotlin/jvm/functions/Function2;", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.pager.s */
/* loaded from: classes.dex */
public final class C2294s {

    /* compiled from: PagerMeasurePolicy.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/foundation/lazy/layout/x;", "Ll2/b;", "containerConstraints", "Landroidx/compose/foundation/pager/t;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/lazy/layout/x;J)Landroidx/compose/foundation/pager/t;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.pager.s$a */
    public static final class a extends Lambda implements Function2<InterfaceC2195x, C42753b, C2295t> {

        /* renamed from: d */
        public final /* synthetic */ PagerState f11582d;

        /* renamed from: e */
        public final /* synthetic */ EnumC1906c0 f11583e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC2006f1 f11584f;

        /* renamed from: g */
        public final /* synthetic */ boolean f11585g;

        /* renamed from: h */
        public final /* synthetic */ float f11586h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC2281f f11587i;

        /* renamed from: j */
        public final /* synthetic */ Function0<C2292q> f11588j;

        /* renamed from: k */
        public final /* synthetic */ Function0<Integer> f11589k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC3070c.c f11590l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC3070c.b f11591m;

        /* renamed from: n */
        public final /* synthetic */ int f11592n;

        /* renamed from: o */
        public final /* synthetic */ InterfaceC86420k f11593o;

        /* renamed from: p */
        public final /* synthetic */ InterfaceC84103o0 f11594p;

        /* compiled from: PagerMeasurePolicy.kt */
        @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\n¢\u0006\u0004\b\t\u0010\n"}, m122960d2 = {"", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "Lkotlin/Function1;", "Landroidx/compose/ui/layout/c1$a;", "", "Lkotlin/ExtensionFunctionType;", AdRevenueScheme.PLACEMENT, "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(IILkotlin/jvm/functions/Function1;)Landroidx/compose/ui/layout/l0;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.pager.s$a$a, reason: collision with other inner class name */
        public static final class C89107a extends Lambda implements Function3<Integer, Integer, Function1<? super AbstractC3298c1.a, ? extends Unit>, InterfaceC3324l0> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC2195x f11595d;

            /* renamed from: e */
            public final /* synthetic */ long f11596e;

            /* renamed from: f */
            public final /* synthetic */ int f11597f;

            /* renamed from: g */
            public final /* synthetic */ int f11598g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89107a(InterfaceC2195x interfaceC2195x, long j14, int i14, int i15) {
                super(3);
                this.f11595d = interfaceC2195x;
                this.f11596e = j14;
                this.f11597f = i14;
                this.f11598g = i15;
            }

            @NotNull
            /* renamed from: a */
            public final InterfaceC3324l0 m8605a(int i14, int i15, @NotNull Function1<? super AbstractC3298c1.a, Unit> function1) {
                return this.f11595d.mo8221e1(C42754c.m134747i(this.f11596e, i14 + this.f11597f), C42754c.m134746h(this.f11596e, i15 + this.f11598g), C41077t.m123590j(), function1);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ InterfaceC3324l0 invoke(Integer num, Integer num2, Function1<? super AbstractC3298c1.a, ? extends Unit> function1) {
                return m8605a(num.intValue(), num2.intValue(), function1);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(PagerState pagerState, EnumC1906c0 enumC1906c0, InterfaceC2006f1 interfaceC2006f1, boolean z14, float f14, InterfaceC2281f interfaceC2281f, Function0<C2292q> function0, Function0<Integer> function02, InterfaceC3070c.c cVar, InterfaceC3070c.b bVar, int i14, InterfaceC86420k interfaceC86420k, InterfaceC84103o0 interfaceC84103o0) {
            super(2);
            this.f11582d = pagerState;
            this.f11583e = enumC1906c0;
            this.f11584f = interfaceC2006f1;
            this.f11585g = z14;
            this.f11586h = f14;
            this.f11587i = interfaceC2281f;
            this.f11588j = function0;
            this.f11589k = function02;
            this.f11590l = cVar;
            this.f11591m = bVar;
            this.f11592n = i14;
            this.f11593o = interfaceC86420k;
            this.f11594p = interfaceC84103o0;
        }

        @NotNull
        /* renamed from: a */
        public final C2295t m8604a(@NotNull InterfaceC2195x interfaceC2195x, long j14) {
            long jM134819a;
            C2182q0.m8179a(this.f11582d.m279743getMeasurementScopeInvalidatorzYiylxw$foundation_release());
            EnumC1906c0 enumC1906c0 = this.f11583e;
            EnumC1906c0 enumC1906c02 = EnumC1906c0.Vertical;
            boolean z14 = enumC1906c0 == enumC1906c02;
            C2255m.m8460a(j14, z14 ? enumC1906c02 : EnumC1906c0.Horizontal);
            int iMo6757S0 = z14 ? interfaceC2195x.mo6757S0(this.f11584f.mo7410b(interfaceC2195x.getLayoutDirection())) : interfaceC2195x.mo6757S0(C1998d1.m7346i(this.f11584f, interfaceC2195x.getLayoutDirection()));
            int iMo6757S02 = z14 ? interfaceC2195x.mo6757S0(this.f11584f.mo7411c(interfaceC2195x.getLayoutDirection())) : interfaceC2195x.mo6757S0(C1998d1.m7345h(this.f11584f, interfaceC2195x.getLayoutDirection()));
            int iMo6757S03 = interfaceC2195x.mo6757S0(this.f11584f.getTop());
            int iMo6757S04 = interfaceC2195x.mo6757S0(this.f11584f.getBottom());
            int i14 = iMo6757S03 + iMo6757S04;
            int i15 = iMo6757S0 + iMo6757S02;
            int i16 = z14 ? i14 : i15;
            int i17 = (!z14 || this.f11585g) ? (z14 && this.f11585g) ? iMo6757S04 : (z14 || this.f11585g) ? iMo6757S02 : iMo6757S0 : iMo6757S03;
            int i18 = i16 - i17;
            long jM134753o = C42754c.m134753o(j14, -i15, -i14);
            this.f11582d.setDensity$foundation_release(interfaceC2195x);
            int iMo6757S05 = interfaceC2195x.mo6757S0(this.f11586h);
            int iM134726k = z14 ? C42753b.m134726k(j14) - i14 : C42753b.m134727l(j14) - i15;
            if (!this.f11585g || iM134726k > 0) {
                jM134819a = C42766o.m134819a(iMo6757S0, iMo6757S03);
            } else {
                if (!z14) {
                    iMo6757S0 += iM134726k;
                }
                if (z14) {
                    iMo6757S03 += iM134726k;
                }
                jM134819a = C42766o.m134819a(iMo6757S0, iMo6757S03);
            }
            int iM123969g = C41123b.m123969g(this.f11587i.mo8559a(interfaceC2195x, iM134726k, iMo6757S05), 0);
            this.f11582d.m279747setPremeasureConstraintsBRTryo0$foundation_release(C42754c.m134740b(0, this.f11583e == enumC1906c02 ? C42753b.m134727l(jM134753o) : iM123969g, 0, this.f11583e != enumC1906c02 ? C42753b.m134726k(jM134753o) : iM123969g, 5, null));
            C2292q c2292qInvoke = this.f11588j.invoke();
            AbstractC84454k.Companion companion = AbstractC84454k.INSTANCE;
            PagerState pagerState = this.f11582d;
            InterfaceC86420k interfaceC86420k = this.f11593o;
            AbstractC84454k abstractC84454kM265768d = companion.m265768d();
            Function1<Object, Unit> function1Mo265717h = abstractC84454kM265768d != null ? abstractC84454kM265768d.mo265717h() : null;
            AbstractC84454k abstractC84454kM265770f = companion.m265770f(abstractC84454kM265768d);
            try {
                int iMatchScrollPositionWithKey$foundation_release = pagerState.matchScrollPositionWithKey$foundation_release(c2292qInvoke, pagerState.getCurrentPage());
                int iM8570e = C2287l.m8570e(interfaceC86420k, iM134726k, iM123969g, iMo6757S05, i17, i18, pagerState.getCurrentPage(), pagerState.getCurrentPageOffsetFraction(), pagerState.getPageCount());
                Unit unit = Unit.f159932a;
                companion.m265775m(abstractC84454kM265768d, abstractC84454kM265770f, function1Mo265717h);
                C2295t c2295tM8598h = C2293r.m8598h(interfaceC2195x, this.f11589k.invoke().intValue(), c2292qInvoke, iM134726k, i17, i18, iMo6757S05, iMatchScrollPositionWithKey$foundation_release, iM8570e, jM134753o, this.f11583e, this.f11590l, this.f11591m, this.f11585g, jM134819a, iM123969g, this.f11592n, C2171l.m8106a(c2292qInvoke, this.f11582d.getPinnedPages(), this.f11582d.getBeyondBoundsInfo()), this.f11593o, this.f11582d.m279744getPlacementScopeInvalidatorzYiylxw$foundation_release(), this.f11594p, new C89107a(interfaceC2195x, j14, i15, i14));
                PagerState.applyMeasureResult$foundation_release$default(this.f11582d, c2295tM8598h, false, 2, null);
                return c2295tM8598h;
            } catch (Throwable th4) {
                companion.m265775m(abstractC84454kM265768d, abstractC84454kM265770f, function1Mo265717h);
                throw th4;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ C2295t invoke(InterfaceC2195x interfaceC2195x, C42753b c42753b) {
            return m8604a(interfaceC2195x, c42753b.getValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0132 A[PHI: r3
  0x0132: PHI (r3v20 int) = (r3v18 int), (r3v21 int) binds: [B:104:0x0130, B:100:0x0128] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0074 A[PHI: r4
  0x0074: PHI (r4v17 androidx.compose.foundation.gestures.c0) = (r4v15 androidx.compose.foundation.gestures.c0), (r4v18 androidx.compose.foundation.gestures.c0) binds: [B:36:0x0072, B:32:0x006b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0090 A[PHI: r9
  0x0090: PHI (r9v11 androidx.compose.ui.c$b) = (r9v8 androidx.compose.ui.c$b), (r9v12 androidx.compose.ui.c$b) binds: [B:46:0x008e, B:42:0x0088] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ac A[PHI: r12
  0x00ac: PHI (r12v12 androidx.compose.ui.c$c) = (r12v9 androidx.compose.ui.c$c), (r12v13 androidx.compose.ui.c$c) binds: [B:56:0x00aa, B:52:0x00a4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c8 A[PHI: r13
  0x00c8: PHI (r13v12 float) = (r13v9 float), (r13v13 float) binds: [B:66:0x00c6, B:62:0x00c0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e4 A[PHI: r14
  0x00e4: PHI (r14v12 androidx.compose.foundation.pager.f) = (r14v9 androidx.compose.foundation.pager.f), (r14v13 androidx.compose.foundation.pager.f) binds: [B:76:0x00e2, B:72:0x00dc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00fe A[PHI: r5
  0x00fe: PHI (r5v8 z.k) = (r5v6 z.k), (r5v9 z.k) binds: [B:86:0x00fc, B:82:0x00f5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0122  */
    @org.jetbrains.annotations.NotNull
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.InterfaceC2195x, p396l2.C42753b, androidx.compose.p019ui.layout.InterfaceC3324l0> m8603a(@org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<androidx.compose.foundation.pager.C2292q> r21, @org.jetbrains.annotations.NotNull androidx.compose.foundation.pager.PagerState r22, @org.jetbrains.annotations.NotNull androidx.compose.foundation.layout.InterfaceC2006f1 r23, boolean r24, @org.jetbrains.annotations.NotNull androidx.compose.foundation.gestures.EnumC1906c0 r25, int r26, float r27, @org.jetbrains.annotations.NotNull androidx.compose.foundation.pager.InterfaceC2281f r28, androidx.compose.p019ui.InterfaceC3070c.b r29, androidx.compose.p019ui.InterfaceC3070c.c r30, @org.jetbrains.annotations.NotNull p794z.InterfaceC86420k r31, @org.jetbrains.annotations.NotNull xv3.InterfaceC84103o0 r32, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<java.lang.Integer> r33, androidx.compose.runtime.InterfaceC3048a r34, int r35, int r36) {
        /*
            Method dump skipped, instructions count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.pager.C2294s.m8603a(kotlin.jvm.functions.Function0, androidx.compose.foundation.pager.PagerState, androidx.compose.foundation.layout.f1, boolean, androidx.compose.foundation.gestures.c0, int, float, androidx.compose.foundation.pager.f, androidx.compose.ui.c$b, androidx.compose.ui.c$c, z.k, xv3.o0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):kotlin.jvm.functions.Function2");
    }
}
