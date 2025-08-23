package androidx.compose.foundation.lazy;

import androidx.compose.foundation.C2255m;
import androidx.compose.foundation.gestures.EnumC1906c0;
import androidx.compose.foundation.gestures.InterfaceC1951z;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.lazy.layout.C2171l;
import androidx.compose.foundation.lazy.layout.C2182q0;
import androidx.compose.foundation.lazy.layout.InterfaceC2195x;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.InterfaceC3241x0;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.runtime.InterfaceC3048a;
import com.appsflyer.AdRevenueScheme;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p396l2.C42754c;
import p396l2.C42766o;
import p760y0.AbstractC84454k;
import xv3.InterfaceC84103o0;

/* compiled from: LazyList.kt */
@Metadata(m122959d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u009a\u0001\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0017\u0010\u001a\u001a\u0013\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u0016¢\u0006\u0002\b\u0019H\u0001¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u009c\u0001\u0010)\u001a\u0019\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020(0%¢\u0006\u0002\b\u00192\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u0006H\u0003¢\u0006\u0004\b)\u0010*¨\u0006+"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/foundation/lazy/LazyListState;", "state", "Landroidx/compose/foundation/layout/f1;", "contentPadding", "", "reverseLayout", "isVertical", "Landroidx/compose/foundation/gestures/z;", "flingBehavior", "userScrollEnabled", "", "beyondBoundsItemCount", "Landroidx/compose/ui/c$b;", "horizontalAlignment", "Landroidx/compose/foundation/layout/g$m;", "verticalArrangement", "Landroidx/compose/ui/c$c;", "verticalAlignment", "Landroidx/compose/foundation/layout/g$e;", "horizontalArrangement", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/x;", "", "Lkotlin/ExtensionFunctionType;", "content", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/layout/f1;ZZLandroidx/compose/foundation/gestures/z;ZILandroidx/compose/ui/c$b;Landroidx/compose/foundation/layout/g$m;Landroidx/compose/ui/c$c;Landroidx/compose/foundation/layout/g$e;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "Lkotlin/Function0;", "Landroidx/compose/foundation/lazy/m;", "itemProviderLambda", "Lxv3/o0;", "coroutineScope", "Landroidx/compose/ui/graphics/x0;", "graphicsContext", "stickyHeadersEnabled", "Lkotlin/Function2;", "Landroidx/compose/foundation/lazy/layout/x;", "Ll2/b;", "Landroidx/compose/ui/layout/l0;", "b", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/layout/f1;ZZILandroidx/compose/ui/c$b;Landroidx/compose/ui/c$c;Landroidx/compose/foundation/layout/g$e;Landroidx/compose/foundation/layout/g$m;Lxv3/o0;Landroidx/compose/ui/graphics/x0;ZLandroidx/compose/runtime/a;II)Lkotlin/jvm/functions/Function2;", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.p */
/* loaded from: classes.dex */
public final class C2203p {

    /* compiled from: LazyList.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.lazy.p$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ LazyListState $state;

        /* renamed from: d */
        public final /* synthetic */ Modifier f11016d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC2006f1 f11017e;

        /* renamed from: f */
        public final /* synthetic */ boolean f11018f;

        /* renamed from: g */
        public final /* synthetic */ boolean f11019g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC1951z f11020h;

        /* renamed from: i */
        public final /* synthetic */ boolean f11021i;

        /* renamed from: j */
        public final /* synthetic */ int f11022j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC3070c.b f11023k;

        /* renamed from: l */
        public final /* synthetic */ C2008g.m f11024l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC3070c.c f11025m;

        /* renamed from: n */
        public final /* synthetic */ C2008g.e f11026n;

        /* renamed from: o */
        public final /* synthetic */ Function1<InterfaceC2252x, Unit> f11027o;

        /* renamed from: p */
        public final /* synthetic */ int f11028p;

        /* renamed from: q */
        public final /* synthetic */ int f11029q;

        /* renamed from: r */
        public final /* synthetic */ int f11030r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Modifier modifier, LazyListState lazyListState, InterfaceC2006f1 interfaceC2006f1, boolean z14, boolean z15, InterfaceC1951z interfaceC1951z, boolean z16, int i14, InterfaceC3070c.b bVar, C2008g.m mVar, InterfaceC3070c.c cVar, C2008g.e eVar, Function1<? super InterfaceC2252x, Unit> function1, int i15, int i16, int i17) {
            super(2);
            this.f11016d = modifier;
            this.$state = lazyListState;
            this.f11017e = interfaceC2006f1;
            this.f11018f = z14;
            this.f11019g = z15;
            this.f11020h = interfaceC1951z;
            this.f11021i = z16;
            this.f11022j = i14;
            this.f11023k = bVar;
            this.f11024l = mVar;
            this.f11025m = cVar;
            this.f11026n = eVar;
            this.f11027o = function1;
            this.f11028p = i15;
            this.f11029q = i16;
            this.f11030r = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2203p.m8232a(this.f11016d, this.$state, this.f11017e, this.f11018f, this.f11019g, this.f11020h, this.f11021i, this.f11022j, this.f11023k, this.f11024l, this.f11025m, this.f11026n, this.f11027o, interfaceC3048a, C53512x1.m167679a(this.f11028p | 1), C53512x1.m167679a(this.f11029q), this.f11030r);
        }
    }

    /* compiled from: LazyList.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/foundation/lazy/layout/x;", "Ll2/b;", "containerConstraints", "Landroidx/compose/foundation/lazy/LazyListMeasureResult;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/lazy/layout/x;J)Landroidx/compose/foundation/lazy/LazyListMeasureResult;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.lazy.p$b */
    public static final class b extends Lambda implements Function2<InterfaceC2195x, C42753b, LazyListMeasureResult> {
        final /* synthetic */ LazyListState $state;

        /* renamed from: d */
        public final /* synthetic */ boolean f11031d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC2006f1 f11032e;

        /* renamed from: f */
        public final /* synthetic */ boolean f11033f;

        /* renamed from: g */
        public final /* synthetic */ Function0<InterfaceC2200m> f11034g;

        /* renamed from: h */
        public final /* synthetic */ C2008g.m f11035h;

        /* renamed from: i */
        public final /* synthetic */ C2008g.e f11036i;

        /* renamed from: j */
        public final /* synthetic */ boolean f11037j;

        /* renamed from: k */
        public final /* synthetic */ int f11038k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC84103o0 f11039l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC3241x0 f11040m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC3070c.b f11041n;

        /* renamed from: o */
        public final /* synthetic */ InterfaceC3070c.c f11042o;

        /* compiled from: LazyList.kt */
        @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\n¢\u0006\u0004\b\t\u0010\n"}, m122960d2 = {"", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "Lkotlin/Function1;", "Landroidx/compose/ui/layout/c1$a;", "", "Lkotlin/ExtensionFunctionType;", AdRevenueScheme.PLACEMENT, "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(IILkotlin/jvm/functions/Function1;)Landroidx/compose/ui/layout/l0;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.lazy.p$b$a */
        public static final class a extends Lambda implements Function3<Integer, Integer, Function1<? super AbstractC3298c1.a, ? extends Unit>, InterfaceC3324l0> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC2195x f11043d;

            /* renamed from: e */
            public final /* synthetic */ long f11044e;

            /* renamed from: f */
            public final /* synthetic */ int f11045f;

            /* renamed from: g */
            public final /* synthetic */ int f11046g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC2195x interfaceC2195x, long j14, int i14, int i15) {
                super(3);
                this.f11043d = interfaceC2195x;
                this.f11044e = j14;
                this.f11045f = i14;
                this.f11046g = i15;
            }

            @NotNull
            /* renamed from: a */
            public final InterfaceC3324l0 m8235a(int i14, int i15, @NotNull Function1<? super AbstractC3298c1.a, Unit> function1) {
                return this.f11043d.mo8221e1(C42754c.m134747i(this.f11044e, i14 + this.f11045f), C42754c.m134746h(this.f11044e, i15 + this.f11046g), C41077t.m123590j(), function1);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ InterfaceC3324l0 invoke(Integer num, Integer num2, Function1<? super AbstractC3298c1.a, ? extends Unit> function1) {
                return m8235a(num.intValue(), num2.intValue(), function1);
            }
        }

        /* compiled from: LazyList.kt */
        @Metadata(m122959d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JB\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000f"}, m122960d2 = {"androidx/compose/foundation/lazy/p$b$b", "Landroidx/compose/foundation/lazy/t;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", Element.JSON_PROPERTY_KEY, "contentType", "", "Landroidx/compose/ui/layout/c1;", "placeables", "Ll2/b;", "constraints", "Landroidx/compose/foundation/lazy/s;", "b", "(ILjava/lang/Object;Ljava/lang/Object;Ljava/util/List;J)Landroidx/compose/foundation/lazy/s;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.foundation.lazy.p$b$b, reason: collision with other inner class name */
        public static final class C89103b extends AbstractC2248t {
            final /* synthetic */ LazyListState $state;

            /* renamed from: d */
            public final /* synthetic */ boolean f11047d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC2195x f11048e;

            /* renamed from: f */
            public final /* synthetic */ int f11049f;

            /* renamed from: g */
            public final /* synthetic */ int f11050g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC3070c.b f11051h;

            /* renamed from: i */
            public final /* synthetic */ InterfaceC3070c.c f11052i;

            /* renamed from: j */
            public final /* synthetic */ boolean f11053j;

            /* renamed from: k */
            public final /* synthetic */ int f11054k;

            /* renamed from: l */
            public final /* synthetic */ int f11055l;

            /* renamed from: m */
            public final /* synthetic */ long f11056m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89103b(long j14, boolean z14, InterfaceC2200m interfaceC2200m, InterfaceC2195x interfaceC2195x, int i14, int i15, InterfaceC3070c.b bVar, InterfaceC3070c.c cVar, boolean z15, int i16, int i17, long j15, LazyListState lazyListState) {
                super(j14, z14, interfaceC2200m, interfaceC2195x, null);
                this.f11047d = z14;
                this.f11048e = interfaceC2195x;
                this.f11049f = i14;
                this.f11050g = i15;
                this.f11051h = bVar;
                this.f11052i = cVar;
                this.f11053j = z15;
                this.f11054k = i16;
                this.f11055l = i17;
                this.f11056m = j15;
                this.$state = lazyListState;
            }

            @Override // androidx.compose.foundation.lazy.AbstractC2248t
            @NotNull
            /* renamed from: b */
            public C2206s mo8236b(int index, @NotNull Object key, Object contentType, @NotNull List<? extends AbstractC3298c1> placeables, long constraints) {
                return new C2206s(index, placeables, this.f11047d, this.f11051h, this.f11052i, this.f11048e.getLayoutDirection(), this.f11053j, this.f11054k, this.f11055l, index == this.f11049f + (-1) ? 0 : this.f11050g, this.f11056m, key, contentType, this.$state.m7717s(), constraints, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(LazyListState lazyListState, boolean z14, InterfaceC2006f1 interfaceC2006f1, boolean z15, Function0<? extends InterfaceC2200m> function0, C2008g.m mVar, C2008g.e eVar, boolean z16, int i14, InterfaceC84103o0 interfaceC84103o0, InterfaceC3241x0 interfaceC3241x0, InterfaceC3070c.b bVar, InterfaceC3070c.c cVar) {
            super(2);
            this.$state = lazyListState;
            this.f11031d = z14;
            this.f11032e = interfaceC2006f1;
            this.f11033f = z15;
            this.f11034g = function0;
            this.f11035h = mVar;
            this.f11036i = eVar;
            this.f11037j = z16;
            this.f11038k = i14;
            this.f11039l = interfaceC84103o0;
            this.f11040m = interfaceC3241x0;
            this.f11041n = bVar;
            this.f11042o = cVar;
        }

        @NotNull
        /* renamed from: a */
        public final LazyListMeasureResult m8234a(@NotNull InterfaceC2195x interfaceC2195x, long j14) {
            float spacing;
            long jM134819a;
            C2182q0.m8179a(this.$state.m7719u());
            boolean z14 = this.$state.getHasLookaheadPassOccurred() || interfaceC2195x.mo8220N0();
            C2255m.m8460a(j14, this.f11031d ? EnumC1906c0.Vertical : EnumC1906c0.Horizontal);
            int iMo6757S0 = this.f11031d ? interfaceC2195x.mo6757S0(this.f11032e.mo7410b(interfaceC2195x.getLayoutDirection())) : interfaceC2195x.mo6757S0(C1998d1.m7346i(this.f11032e, interfaceC2195x.getLayoutDirection()));
            int iMo6757S02 = this.f11031d ? interfaceC2195x.mo6757S0(this.f11032e.mo7411c(interfaceC2195x.getLayoutDirection())) : interfaceC2195x.mo6757S0(C1998d1.m7345h(this.f11032e, interfaceC2195x.getLayoutDirection()));
            int iMo6757S03 = interfaceC2195x.mo6757S0(this.f11032e.getTop());
            int iMo6757S04 = interfaceC2195x.mo6757S0(this.f11032e.getBottom());
            int i14 = iMo6757S03 + iMo6757S04;
            int i15 = iMo6757S0 + iMo6757S02;
            boolean z15 = this.f11031d;
            int i16 = z15 ? i14 : i15;
            int i17 = (!z15 || this.f11033f) ? (z15 && this.f11033f) ? iMo6757S04 : (z15 || this.f11033f) ? iMo6757S02 : iMo6757S0 : iMo6757S03;
            int i18 = i16 - i17;
            long jM134753o = C42754c.m134753o(j14, -i15, -i14);
            InterfaceC2200m interfaceC2200mInvoke = this.f11034g.invoke();
            interfaceC2200mInvoke.getItemScope().m7755k(C42753b.m134727l(jM134753o), C42753b.m134726k(jM134753o));
            if (this.f11031d) {
                C2008g.m mVar = this.f11035h;
                if (mVar == null) {
                    throw new IllegalArgumentException("null verticalArrangement when isVertical == true");
                }
                spacing = mVar.getSpacing();
            } else {
                C2008g.e eVar = this.f11036i;
                if (eVar == null) {
                    throw new IllegalArgumentException("null horizontalAlignment when isVertical == false");
                }
                spacing = eVar.getSpacing();
            }
            int iMo6757S05 = interfaceC2195x.mo6757S0(spacing);
            int itemCount = interfaceC2200mInvoke.getItemCount();
            int iM134726k = this.f11031d ? C42753b.m134726k(j14) - i14 : C42753b.m134727l(j14) - i15;
            if (!this.f11033f || iM134726k > 0) {
                jM134819a = C42766o.m134819a(iMo6757S0, iMo6757S03);
            } else {
                boolean z16 = this.f11031d;
                if (!z16) {
                    iMo6757S0 += iM134726k;
                }
                if (z16) {
                    iMo6757S03 += iM134726k;
                }
                jM134819a = C42766o.m134819a(iMo6757S0, iMo6757S03);
            }
            C89103b c89103b = new C89103b(jM134753o, this.f11031d, interfaceC2200mInvoke, interfaceC2195x, itemCount, iMo6757S05, this.f11041n, this.f11042o, this.f11033f, i17, i18, jM134819a, this.$state);
            AbstractC84454k.Companion companion = AbstractC84454k.INSTANCE;
            LazyListState lazyListState = this.$state;
            AbstractC84454k abstractC84454kM265768d = companion.m265768d();
            Function1<Object, Unit> function1Mo265717h = abstractC84454kM265768d != null ? abstractC84454kM265768d.mo265717h() : null;
            AbstractC84454k abstractC84454kM265770f = companion.m265770f(abstractC84454kM265768d);
            try {
                int iM7706M = lazyListState.m7706M(interfaceC2200mInvoke, lazyListState.m7712n());
                int iM7713o = lazyListState.m7713o();
                Unit unit = Unit.f159932a;
                companion.m265775m(abstractC84454kM265768d, abstractC84454kM265770f, function1Mo265717h);
                LazyListMeasureResult lazyListMeasureResultM8241e = C2205r.m8241e(itemCount, c89103b, iM134726k, i17, i18, iMo6757S05, iM7706M, iM7713o, (interfaceC2195x.mo8220N0() || !z14) ? this.$state.getScrollToBeConsumed() : this.$state.m7697C(), jM134753o, this.f11031d, this.f11037j ? interfaceC2200mInvoke.mo8227g() : C41063f.m123527n(), this.f11035h, this.f11036i, this.f11033f, interfaceC2195x, this.$state.m7717s(), this.f11038k, C2171l.m8106a(interfaceC2200mInvoke, this.$state.getPinnedItems(), this.$state.getBeyondBoundsInfo()), z14, interfaceC2195x.mo8220N0(), this.$state.getPostLookaheadLayoutInfo(), this.f11039l, this.$state.m7722x(), this.f11040m, new a(interfaceC2195x, j14, i15, i14));
                LazyListState.m7694j(this.$state, lazyListMeasureResultM8241e, interfaceC2195x.mo8220N0(), false, 4, null);
                return lazyListMeasureResultM8241e;
            } catch (Throwable th4) {
                companion.m265775m(abstractC84454kM265768d, abstractC84454kM265770f, function1Mo265717h);
                throw th4;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ LazyListMeasureResult invoke(InterfaceC2195x interfaceC2195x, C42753b c42753b) {
            return m8234a(interfaceC2195x, c42753b.getValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:182:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0114  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m8232a(@org.jetbrains.annotations.NotNull androidx.compose.p019ui.Modifier r29, @org.jetbrains.annotations.NotNull androidx.compose.foundation.lazy.LazyListState r30, @org.jetbrains.annotations.NotNull androidx.compose.foundation.layout.InterfaceC2006f1 r31, boolean r32, boolean r33, @org.jetbrains.annotations.NotNull androidx.compose.foundation.gestures.InterfaceC1951z r34, boolean r35, int r36, androidx.compose.p019ui.InterfaceC3070c.b r37, androidx.compose.foundation.layout.C2008g.m r38, androidx.compose.p019ui.InterfaceC3070c.c r39, androidx.compose.foundation.layout.C2008g.e r40, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super androidx.compose.foundation.lazy.InterfaceC2252x, kotlin.Unit> r41, androidx.compose.runtime.InterfaceC3048a r42, int r43, int r44, int r45) {
        /*
            Method dump skipped, instructions count: 874
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.C2203p.m8232a(androidx.compose.ui.Modifier, androidx.compose.foundation.lazy.LazyListState, androidx.compose.foundation.layout.f1, boolean, boolean, androidx.compose.foundation.gestures.z, boolean, int, androidx.compose.ui.c$b, androidx.compose.foundation.layout.g$m, androidx.compose.ui.c$c, androidx.compose.foundation.layout.g$e, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0075 A[PHI: r4
  0x0075: PHI (r4v17 boolean) = (r4v15 boolean), (r4v18 boolean) binds: [B:36:0x0073, B:32:0x006c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0091 A[PHI: r9
  0x0091: PHI (r9v11 androidx.compose.ui.c$b) = (r9v8 androidx.compose.ui.c$b), (r9v12 androidx.compose.ui.c$b) binds: [B:46:0x008f, B:42:0x0089] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ad A[PHI: r12
  0x00ad: PHI (r12v12 androidx.compose.ui.c$c) = (r12v9 androidx.compose.ui.c$c), (r12v13 androidx.compose.ui.c$c) binds: [B:56:0x00ab, B:52:0x00a5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c9 A[PHI: r13
  0x00c9: PHI (r13v12 androidx.compose.foundation.layout.g$e) = (r13v9 androidx.compose.foundation.layout.g$e), (r13v13 androidx.compose.foundation.layout.g$e) binds: [B:66:0x00c7, B:62:0x00c1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e5 A[PHI: r14
  0x00e5: PHI (r14v12 androidx.compose.foundation.layout.g$m) = (r14v9 androidx.compose.foundation.layout.g$m), (r14v13 androidx.compose.foundation.layout.g$m) binds: [B:76:0x00e3, B:72:0x00dd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0137  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.InterfaceC2195x, p396l2.C42753b, androidx.compose.p019ui.layout.InterfaceC3324l0> m8233b(kotlin.jvm.functions.Function0<? extends androidx.compose.foundation.lazy.InterfaceC2200m> r21, androidx.compose.foundation.lazy.LazyListState r22, androidx.compose.foundation.layout.InterfaceC2006f1 r23, boolean r24, boolean r25, int r26, androidx.compose.p019ui.InterfaceC3070c.b r27, androidx.compose.p019ui.InterfaceC3070c.c r28, androidx.compose.foundation.layout.C2008g.e r29, androidx.compose.foundation.layout.C2008g.m r30, xv3.InterfaceC84103o0 r31, androidx.compose.p019ui.graphics.InterfaceC3241x0 r32, boolean r33, androidx.compose.runtime.InterfaceC3048a r34, int r35, int r36) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.C2203p.m8233b(kotlin.jvm.functions.Function0, androidx.compose.foundation.lazy.LazyListState, androidx.compose.foundation.layout.f1, boolean, boolean, int, androidx.compose.ui.c$b, androidx.compose.ui.c$c, androidx.compose.foundation.layout.g$e, androidx.compose.foundation.layout.g$m, xv3.o0, androidx.compose.ui.graphics.x0, boolean, androidx.compose.runtime.a, int, int):kotlin.jvm.functions.Function2");
    }
}
