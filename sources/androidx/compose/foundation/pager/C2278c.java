package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.C1900a0;
import androidx.compose.foundation.gestures.EnumC1906c0;
import androidx.compose.foundation.gestures.InterfaceC1936r0;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.lazy.layout.C2178o0;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.input.nestedscroll.InterfaceC3261a;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.referral.ShortJourneyConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import du3.C23268a;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty0;
import org.jetbrains.annotations.NotNull;
import p421m1.C45869m0;
import p421m1.InterfaceC45848c;
import p421m1.InterfaceC45853e0;
import p794z.InterfaceC86420k;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: LazyLayoutPager.kt */
@Metadata(m122959d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aÙ\u0001\u0010'\u001a\u00020$2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132#\u0010\u001a\u001a\u001f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00152\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2,\u0010&\u001a(\u0012\u0004\u0012\u00020\"\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020$0!¢\u0006\u0002\b%H\u0001ø\u0001\u0000¢\u0006\u0004\b'\u0010(\u001a~\u0010,\u001a\b\u0012\u0004\u0012\u00020+0)2\u0006\u0010\u0003\u001a\u00020\u00022,\u0010&\u001a(\u0012\u0004\u0012\u00020\"\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020$0!¢\u0006\u0002\b%2#\u0010\u001a\u001a\u001f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00152\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\r0)H\u0003¢\u0006\u0004\b,\u0010-\u001a\u001b\u0010.\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b.\u0010/\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00060"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/foundation/pager/PagerState;", "state", "Landroidx/compose/foundation/layout/f1;", "contentPadding", "", "reverseLayout", "Landroidx/compose/foundation/gestures/c0;", ListElement.JSON_PROPERTY_ORIENTATION, "Landroidx/compose/foundation/gestures/r0;", "flingBehavior", "userScrollEnabled", "", "beyondViewportPageCount", "Ll2/h;", "pageSpacing", "Landroidx/compose/foundation/pager/f;", "pageSize", "Landroidx/compose/ui/input/nestedscroll/a;", "pageNestedScrollConnection", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", Element.JSON_PROPERTY_KEY, "Landroidx/compose/ui/c$b;", "horizontalAlignment", "Landroidx/compose/ui/c$c;", "verticalAlignment", "Lz/k;", "snapPosition", "Lkotlin/Function2;", "Landroidx/compose/foundation/pager/u;", ShortJourneyConstants.SHORT_JOURNEY_PAGE_TITLE, "", "Lkotlin/ExtensionFunctionType;", "pageContent", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/foundation/layout/f1;ZLandroidx/compose/foundation/gestures/c0;Landroidx/compose/foundation/gestures/r0;ZIFLandroidx/compose/foundation/pager/f;Landroidx/compose/ui/input/nestedscroll/a;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/c$b;Landroidx/compose/ui/c$c;Lz/k;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/a;III)V", "Lkotlin/Function0;", "pageCount", "Landroidx/compose/foundation/pager/q;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/foundation/pager/PagerState;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)Lkotlin/jvm/functions/Function0;", "b", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/pager/PagerState;)Landroidx/compose/ui/Modifier;", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.pager.c */
/* loaded from: classes.dex */
public final class C2278c {

    /* compiled from: LazyLayoutPager.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.pager.c$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f11432d;

        /* renamed from: e */
        public final /* synthetic */ PagerState f11433e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC2006f1 f11434f;

        /* renamed from: g */
        public final /* synthetic */ boolean f11435g;

        /* renamed from: h */
        public final /* synthetic */ EnumC1906c0 f11436h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC1936r0 f11437i;

        /* renamed from: j */
        public final /* synthetic */ boolean f11438j;

        /* renamed from: k */
        public final /* synthetic */ int f11439k;

        /* renamed from: l */
        public final /* synthetic */ float f11440l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC2281f f11441m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC3261a f11442n;

        /* renamed from: o */
        public final /* synthetic */ Function1<Integer, Object> f11443o;

        /* renamed from: p */
        public final /* synthetic */ InterfaceC3070c.b f11444p;

        /* renamed from: q */
        public final /* synthetic */ InterfaceC3070c.c f11445q;

        /* renamed from: r */
        public final /* synthetic */ InterfaceC86420k f11446r;

        /* renamed from: s */
        public final /* synthetic */ Function4<InterfaceC2296u, Integer, InterfaceC3048a, Integer, Unit> f11447s;

        /* renamed from: t */
        public final /* synthetic */ int f11448t;

        /* renamed from: u */
        public final /* synthetic */ int f11449u;

        /* renamed from: v */
        public final /* synthetic */ int f11450v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Modifier modifier, PagerState pagerState, InterfaceC2006f1 interfaceC2006f1, boolean z14, EnumC1906c0 enumC1906c0, InterfaceC1936r0 interfaceC1936r0, boolean z15, int i14, float f14, InterfaceC2281f interfaceC2281f, InterfaceC3261a interfaceC3261a, Function1<? super Integer, ? extends Object> function1, InterfaceC3070c.b bVar, InterfaceC3070c.c cVar, InterfaceC86420k interfaceC86420k, Function4<? super InterfaceC2296u, ? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function4, int i15, int i16, int i17) {
            super(2);
            this.f11432d = modifier;
            this.f11433e = pagerState;
            this.f11434f = interfaceC2006f1;
            this.f11435g = z14;
            this.f11436h = enumC1906c0;
            this.f11437i = interfaceC1936r0;
            this.f11438j = z15;
            this.f11439k = i14;
            this.f11440l = f14;
            this.f11441m = interfaceC2281f;
            this.f11442n = interfaceC3261a;
            this.f11443o = function1;
            this.f11444p = bVar;
            this.f11445q = cVar;
            this.f11446r = interfaceC86420k;
            this.f11447s = function4;
            this.f11448t = i15;
            this.f11449u = i16;
            this.f11450v = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2278c.m8544a(this.f11432d, this.f11433e, this.f11434f, this.f11435g, this.f11436h, this.f11437i, this.f11438j, this.f11439k, this.f11440l, this.f11441m, this.f11442n, this.f11443o, this.f11444p, this.f11445q, this.f11446r, this.f11447s, interfaceC3048a, C53512x1.m167679a(this.f11448t | 1), C53512x1.m167679a(this.f11449u), this.f11450v);
        }
    }

    /* compiled from: LazyLayoutPager.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "g", "()Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.pager.c$b */
    public static final class b extends Lambda implements Function0<Integer> {

        /* renamed from: d */
        public final /* synthetic */ PagerState f11451d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(PagerState pagerState) {
            super(0);
            this.f11451d = pagerState;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            return Integer.valueOf(this.f11451d.getPageCount());
        }
    }

    /* compiled from: LazyLayoutPager.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "g", "()Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.pager.c$c */
    public static final class c extends Lambda implements Function0<Integer> {

        /* renamed from: d */
        public final /* synthetic */ PagerState f11452d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(PagerState pagerState) {
            super(0);
            this.f11452d = pagerState;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            return Integer.valueOf(this.f11452d.getPageCount());
        }
    }

    /* compiled from: LazyLayoutPager.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.pager.LazyLayoutPagerKt$dragDirectionDetector$1", m123675f = "LazyLayoutPager.kt", m123676l = {284}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.pager.c$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f11453d;

        /* renamed from: e */
        public /* synthetic */ Object f11454e;

        /* renamed from: f */
        public final /* synthetic */ PagerState f11455f;

        /* compiled from: LazyLayoutPager.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.foundation.pager.LazyLayoutPagerKt$dragDirectionDetector$1$1", m123675f = "LazyLayoutPager.kt", m123676l = {285}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.foundation.pager.c$d$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f11456d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC45853e0 f11457e;

            /* renamed from: f */
            public final /* synthetic */ PagerState f11458f;

            /* compiled from: LazyLayoutPager.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/c;", "", "<anonymous>", "(Lm1/c;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @DebugMetadata(m123674c = "androidx.compose.foundation.pager.LazyLayoutPagerKt$dragDirectionDetector$1$1$1", m123675f = "LazyLayoutPager.kt", m123676l = {287, 291}, m123677m = "invokeSuspend")
            @SourceDebugExtension
            /* renamed from: androidx.compose.foundation.pager.c$d$a$a, reason: collision with other inner class name */
            public static final class C89105a extends RestrictedSuspendLambda implements Function2<InterfaceC45848c, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public Object f11459d;

                /* renamed from: e */
                public Object f11460e;

                /* renamed from: f */
                public int f11461f;

                /* renamed from: g */
                public /* synthetic */ Object f11462g;

                /* renamed from: h */
                public final /* synthetic */ PagerState f11463h;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89105a(PagerState pagerState, Continuation<? super C89105a> continuation) {
                    super(2, continuation);
                    this.f11463h = pagerState;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    C89105a c89105a = new C89105a(this.f11463h, continuation);
                    c89105a.f11462g = obj;
                    return c89105a;
                }

                /* JADX WARN: Code restructure failed: missing block: B:11:0x0041, code lost:
                
                    if (r11 == r0) goto L17;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:16:0x0065, code lost:
                
                    if (r11 == r0) goto L17;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:17:0x0067, code lost:
                
                    return r0;
                 */
                /* JADX WARN: Removed duplicated region for block: B:15:0x0057  */
                /* JADX WARN: Removed duplicated region for block: B:25:0x0091  */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0065 -> B:18:0x0068). Please report as a decompilation issue!!! */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r11) {
                    /*
                        r10 = this;
                        java.lang.Object r0 = du3.C23268a.m68194g()
                        int r1 = r10.f11461f
                        r2 = 2
                        r3 = 0
                        r4 = 1
                        if (r1 == 0) goto L2f
                        if (r1 == r4) goto L27
                        if (r1 != r2) goto L1f
                        java.lang.Object r1 = r10.f11460e
                        m1.x r1 = (p421m1.PointerInputChange) r1
                        java.lang.Object r4 = r10.f11459d
                        m1.x r4 = (p421m1.PointerInputChange) r4
                        java.lang.Object r5 = r10.f11462g
                        m1.c r5 = (p421m1.InterfaceC45848c) r5
                        kotlin.ResultKt.m122984b(r11)
                        goto L68
                    L1f:
                        java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                        java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                        r10.<init>(r11)
                        throw r10
                    L27:
                        java.lang.Object r1 = r10.f11462g
                        m1.c r1 = (p421m1.InterfaceC45848c) r1
                        kotlin.ResultKt.m122984b(r11)
                        goto L44
                    L2f:
                        kotlin.ResultKt.m122984b(r11)
                        java.lang.Object r11 = r10.f11462g
                        r1 = r11
                        m1.c r1 = (p421m1.InterfaceC45848c) r1
                        m1.o r11 = p421m1.EnumC45872o.Initial
                        r10.f11462g = r1
                        r10.f11461f = r4
                        java.lang.Object r11 = androidx.compose.foundation.gestures.C1934q0.m7063d(r1, r3, r11, r10)
                        if (r11 != r0) goto L44
                        goto L67
                    L44:
                        m1.x r11 = (p421m1.PointerInputChange) r11
                        androidx.compose.foundation.pager.PagerState r4 = r10.f11463h
                        d1.g$a r5 = p165d1.C21061g.INSTANCE
                        long r5 = r5.m61908c()
                        r4.m279748setUpDownDifferencek4lQ0M$foundation_release(r5)
                        r4 = 0
                        r5 = r1
                        r1 = r4
                        r4 = r11
                    L55:
                        if (r1 != 0) goto L91
                        m1.o r11 = p421m1.EnumC45872o.Initial
                        r10.f11462g = r5
                        r10.f11459d = r4
                        r10.f11460e = r1
                        r10.f11461f = r2
                        java.lang.Object r11 = r5.mo144396b0(r11, r10)
                        if (r11 != r0) goto L68
                    L67:
                        return r0
                    L68:
                        m1.m r11 = (p421m1.C45868m) r11
                        java.util.List r6 = r11.m144477c()
                        int r7 = r6.size()
                        r8 = r3
                    L73:
                        if (r8 >= r7) goto L85
                        java.lang.Object r9 = r6.get(r8)
                        m1.x r9 = (p421m1.PointerInputChange) r9
                        boolean r9 = p421m1.C45870n.m144489c(r9)
                        if (r9 != 0) goto L82
                        goto L55
                    L82:
                        int r8 = r8 + 1
                        goto L73
                    L85:
                        java.util.List r11 = r11.m144477c()
                        java.lang.Object r11 = r11.get(r3)
                        r1 = r11
                        m1.x r1 = (p421m1.PointerInputChange) r1
                        goto L55
                    L91:
                        androidx.compose.foundation.pager.PagerState r10 = r10.f11463h
                        long r0 = r1.getPosition()
                        long r2 = r4.getPosition()
                        long r0 = p165d1.C21061g.m61900q(r0, r2)
                        r10.m279748setUpDownDifferencek4lQ0M$foundation_release(r0)
                        kotlin.Unit r10 = kotlin.Unit.f159932a
                        return r10
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.pager.C2278c.d.a.C89105a.invokeSuspend(java.lang.Object):java.lang.Object");
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(@NotNull InterfaceC45848c interfaceC45848c, Continuation<? super Unit> continuation) {
                    return ((C89105a) create(interfaceC45848c, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC45853e0 interfaceC45853e0, PagerState pagerState, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f11457e = interfaceC45853e0;
                this.f11458f = pagerState;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new a(this.f11457e, this.f11458f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f11456d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC45853e0 interfaceC45853e0 = this.f11457e;
                    C89105a c89105a = new C89105a(this.f11458f, null);
                    this.f11456d = 1;
                    if (C1900a0.m6816d(interfaceC45853e0, c89105a, this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(PagerState pagerState, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f11455f = pagerState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            d dVar = new d(this.f11455f, continuation);
            dVar.f11454e = obj;
            return dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f11453d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                a aVar = new a((InterfaceC45853e0) this.f11454e, this.f11455f, null);
                this.f11453d = 1;
                if (C84107p0.m264718e(aVar, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC45853e0 interfaceC45853e0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LazyLayoutPager.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/foundation/pager/o;", "g", "()Landroidx/compose/foundation/pager/o;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.pager.c$f */
    public static final class f extends Lambda implements Function0<C2290o> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<Function4<InterfaceC2296u, Integer, InterfaceC3048a, Integer, Unit>> f11464d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<Function1<Integer, Object>> f11465e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Integer> f11466f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(InterfaceC53426d3<? extends Function4<? super InterfaceC2296u, ? super Integer, ? super InterfaceC3048a, ? super Integer, Unit>> interfaceC53426d3, InterfaceC53426d3<? extends Function1<? super Integer, ? extends Object>> interfaceC53426d32, Function0<Integer> function0) {
            super(0);
            this.f11464d = interfaceC53426d3;
            this.f11465e = interfaceC53426d32;
            this.f11466f = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C2290o invoke() {
            return new C2290o(this.f11464d.getValue(), this.f11465e.getValue(), this.f11466f.invoke().intValue());
        }
    }

    /* compiled from: LazyLayoutPager.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/foundation/pager/q;", "g", "()Landroidx/compose/foundation/pager/q;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.pager.c$g */
    public static final class g extends Lambda implements Function0<C2292q> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<C2290o> f11467d;

        /* renamed from: e */
        public final /* synthetic */ PagerState f11468e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(InterfaceC53426d3<C2290o> interfaceC53426d3, PagerState pagerState) {
            super(0);
            this.f11467d = interfaceC53426d3;
            this.f11468e = pagerState;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C2292q invoke() {
            C2290o value = this.f11467d.getValue();
            return new C2292q(this.f11468e, value, new C2178o0(this.f11468e.getNearestRange$foundation_release(), value));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:250:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011c  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m8544a(@org.jetbrains.annotations.NotNull androidx.compose.p019ui.Modifier r30, @org.jetbrains.annotations.NotNull androidx.compose.foundation.pager.PagerState r31, @org.jetbrains.annotations.NotNull androidx.compose.foundation.layout.InterfaceC2006f1 r32, boolean r33, @org.jetbrains.annotations.NotNull androidx.compose.foundation.gestures.EnumC1906c0 r34, @org.jetbrains.annotations.NotNull androidx.compose.foundation.gestures.InterfaceC1936r0 r35, boolean r36, int r37, float r38, @org.jetbrains.annotations.NotNull androidx.compose.foundation.pager.InterfaceC2281f r39, @org.jetbrains.annotations.NotNull androidx.compose.p019ui.input.nestedscroll.InterfaceC3261a r40, kotlin.jvm.functions.Function1<? super java.lang.Integer, ? extends java.lang.Object> r41, @org.jetbrains.annotations.NotNull androidx.compose.p019ui.InterfaceC3070c.b r42, @org.jetbrains.annotations.NotNull androidx.compose.p019ui.InterfaceC3070c.c r43, @org.jetbrains.annotations.NotNull p794z.InterfaceC86420k r44, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function4<? super androidx.compose.foundation.pager.InterfaceC2296u, ? super java.lang.Integer, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r45, androidx.compose.runtime.InterfaceC3048a r46, int r47, int r48, int r49) {
        /*
            Method dump skipped, instructions count: 1145
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.pager.C2278c.m8544a(androidx.compose.ui.Modifier, androidx.compose.foundation.pager.PagerState, androidx.compose.foundation.layout.f1, boolean, androidx.compose.foundation.gestures.c0, androidx.compose.foundation.gestures.r0, boolean, int, float, androidx.compose.foundation.pager.f, androidx.compose.ui.input.nestedscroll.a, kotlin.jvm.functions.Function1, androidx.compose.ui.c$b, androidx.compose.ui.c$c, z.k, kotlin.jvm.functions.Function4, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: b */
    public static final Modifier m8545b(Modifier modifier, PagerState pagerState) {
        return modifier.then(C45869m0.m144485d(Modifier.INSTANCE, pagerState, new d(pagerState, null)));
    }

    /* renamed from: c */
    public static final Function0<C2292q> m8546c(PagerState pagerState, Function4<? super InterfaceC2296u, ? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function4, Function1<? super Integer, ? extends Object> function1, Function0<Integer> function0, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1372505274, i14, -1, "androidx.compose.foundation.pager.rememberPagerItemProviderLambda (LazyLayoutPager.kt:258)");
        }
        InterfaceC53426d3 interfaceC53426d3M167631r = C53493s2.m167631r(function4, interfaceC3048a, (i14 >> 3) & 14);
        InterfaceC53426d3 interfaceC53426d3M167631r2 = C53493s2.m167631r(function1, interfaceC3048a, (i14 >> 6) & 14);
        boolean zMo12268t = ((((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12268t(pagerState)) || (i14 & 6) == 4) | interfaceC3048a.mo12268t(interfaceC53426d3M167631r) | interfaceC3048a.mo12268t(interfaceC53426d3M167631r2) | ((((i14 & 7168) ^ 3072) > 2048 && interfaceC3048a.mo12268t(function0)) || (i14 & 3072) == 2048);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new PropertyReference0Impl(C53493s2.m167618e(C53493s2.m167630q(), new g(C53493s2.m167618e(C53493s2.m167630q(), new f(interfaceC53426d3M167631r, interfaceC53426d3M167631r2, function0)), pagerState))) { // from class: androidx.compose.foundation.pager.c.e
                @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((InterfaceC53426d3) this.receiver).getValue();
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        KProperty0 kProperty0 = (KProperty0) objMo12199O;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return kProperty0;
    }
}
