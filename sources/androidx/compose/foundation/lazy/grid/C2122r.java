package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.C2255m;
import androidx.compose.foundation.gestures.EnumC1906c0;
import androidx.compose.foundation.gestures.InterfaceC1951z;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.lazy.grid.C2110h0;
import androidx.compose.foundation.lazy.layout.C2171l;
import androidx.compose.foundation.lazy.layout.C2182q0;
import androidx.compose.foundation.lazy.layout.InterfaceC2195x;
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
import java.util.ArrayList;
import java.util.List;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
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

/* compiled from: LazyGrid.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0080\u0001\u0010\u0017\u001a\u00020\u00142\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0017\u0010\u0016\u001a\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012¢\u0006\u0002\b\u0015H\u0001¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0080\u0001\u0010$\u001a\u0019\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#0 ¢\u0006\u0002\b\u00152\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0003¢\u0006\u0004\b$\u0010%¨\u0006&"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "state", "Landroidx/compose/foundation/lazy/grid/f0;", "slots", "Landroidx/compose/foundation/layout/f1;", "contentPadding", "", "reverseLayout", "isVertical", "Landroidx/compose/foundation/gestures/z;", "flingBehavior", "userScrollEnabled", "Landroidx/compose/foundation/layout/g$m;", "verticalArrangement", "Landroidx/compose/foundation/layout/g$e;", "horizontalArrangement", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/grid/c0;", "", "Lkotlin/ExtensionFunctionType;", "content", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/grid/LazyGridState;Landroidx/compose/foundation/lazy/grid/f0;Landroidx/compose/foundation/layout/f1;ZZLandroidx/compose/foundation/gestures/z;ZLandroidx/compose/foundation/layout/g$m;Landroidx/compose/foundation/layout/g$e;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "Lkotlin/Function0;", "Landroidx/compose/foundation/lazy/grid/l;", "itemProviderLambda", "Lxv3/o0;", "coroutineScope", "Landroidx/compose/ui/graphics/x0;", "graphicsContext", "Lkotlin/Function2;", "Landroidx/compose/foundation/lazy/layout/x;", "Ll2/b;", "Landroidx/compose/ui/layout/l0;", "b", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/lazy/grid/LazyGridState;Landroidx/compose/foundation/lazy/grid/f0;Landroidx/compose/foundation/layout/f1;ZZLandroidx/compose/foundation/layout/g$e;Landroidx/compose/foundation/layout/g$m;Lxv3/o0;Landroidx/compose/ui/graphics/x0;Landroidx/compose/runtime/a;I)Lkotlin/jvm/functions/Function2;", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.grid.r */
/* loaded from: classes.dex */
public final class C2122r {

    /* compiled from: LazyGrid.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.lazy.grid.r$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ LazyGridState $state;

        /* renamed from: d */
        public final /* synthetic */ Modifier f10604d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC2106f0 f10605e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC2006f1 f10606f;

        /* renamed from: g */
        public final /* synthetic */ boolean f10607g;

        /* renamed from: h */
        public final /* synthetic */ boolean f10608h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC1951z f10609i;

        /* renamed from: j */
        public final /* synthetic */ boolean f10610j;

        /* renamed from: k */
        public final /* synthetic */ C2008g.m f10611k;

        /* renamed from: l */
        public final /* synthetic */ C2008g.e f10612l;

        /* renamed from: m */
        public final /* synthetic */ Function1<InterfaceC2100c0, Unit> f10613m;

        /* renamed from: n */
        public final /* synthetic */ int f10614n;

        /* renamed from: o */
        public final /* synthetic */ int f10615o;

        /* renamed from: p */
        public final /* synthetic */ int f10616p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Modifier modifier, LazyGridState lazyGridState, InterfaceC2106f0 interfaceC2106f0, InterfaceC2006f1 interfaceC2006f1, boolean z14, boolean z15, InterfaceC1951z interfaceC1951z, boolean z16, C2008g.m mVar, C2008g.e eVar, Function1<? super InterfaceC2100c0, Unit> function1, int i14, int i15, int i16) {
            super(2);
            this.f10604d = modifier;
            this.$state = lazyGridState;
            this.f10605e = interfaceC2106f0;
            this.f10606f = interfaceC2006f1;
            this.f10607g = z14;
            this.f10608h = z15;
            this.f10609i = interfaceC1951z;
            this.f10610j = z16;
            this.f10611k = mVar;
            this.f10612l = eVar;
            this.f10613m = function1;
            this.f10614n = i14;
            this.f10615o = i15;
            this.f10616p = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2122r.m7902a(this.f10604d, this.$state, this.f10605e, this.f10606f, this.f10607g, this.f10608h, this.f10609i, this.f10610j, this.f10611k, this.f10612l, this.f10613m, interfaceC3048a, C53512x1.m167679a(this.f10614n | 1), C53512x1.m167679a(this.f10615o), this.f10616p);
        }
    }

    /* compiled from: LazyGrid.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/foundation/lazy/layout/x;", "Ll2/b;", "containerConstraints", "Landroidx/compose/foundation/lazy/grid/u;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/lazy/layout/x;J)Landroidx/compose/foundation/lazy/grid/u;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.lazy.grid.r$b */
    public static final class b extends Lambda implements Function2<InterfaceC2195x, C42753b, C2125u> {
        final /* synthetic */ LazyGridState $state;

        /* renamed from: d */
        public final /* synthetic */ boolean f10617d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC2006f1 f10618e;

        /* renamed from: f */
        public final /* synthetic */ boolean f10619f;

        /* renamed from: g */
        public final /* synthetic */ Function0<InterfaceC2116l> f10620g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC2106f0 f10621h;

        /* renamed from: i */
        public final /* synthetic */ C2008g.m f10622i;

        /* renamed from: j */
        public final /* synthetic */ C2008g.e f10623j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC84103o0 f10624k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC3241x0 f10625l;

        /* compiled from: LazyGrid.kt */
        @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\n¢\u0006\u0004\b\t\u0010\n"}, m122960d2 = {"", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "Lkotlin/Function1;", "Landroidx/compose/ui/layout/c1$a;", "", "Lkotlin/ExtensionFunctionType;", AdRevenueScheme.PLACEMENT, "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(IILkotlin/jvm/functions/Function1;)Landroidx/compose/ui/layout/l0;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.lazy.grid.r$b$a */
        public static final class a extends Lambda implements Function3<Integer, Integer, Function1<? super AbstractC3298c1.a, ? extends Unit>, InterfaceC3324l0> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC2195x f10626d;

            /* renamed from: e */
            public final /* synthetic */ long f10627e;

            /* renamed from: f */
            public final /* synthetic */ int f10628f;

            /* renamed from: g */
            public final /* synthetic */ int f10629g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC2195x interfaceC2195x, long j14, int i14, int i15) {
                super(3);
                this.f10626d = interfaceC2195x;
                this.f10627e = j14;
                this.f10628f = i14;
                this.f10629g = i15;
            }

            @NotNull
            /* renamed from: a */
            public final InterfaceC3324l0 m7905a(int i14, int i15, @NotNull Function1<? super AbstractC3298c1.a, Unit> function1) {
                return this.f10626d.mo8221e1(C42754c.m134747i(this.f10627e, i14 + this.f10628f), C42754c.m134746h(this.f10627e, i15 + this.f10629g), C41077t.m123590j(), function1);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ InterfaceC3324l0 invoke(Integer num, Integer num2, Function1<? super AbstractC3298c1.a, ? extends Unit> function1) {
                return m7905a(num.intValue(), num2.intValue(), function1);
            }
        }

        /* compiled from: LazyGrid.kt */
        @Metadata(m122959d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001Jb\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0013"}, m122960d2 = {"androidx/compose/foundation/lazy/grid/r$b$b", "Landroidx/compose/foundation/lazy/grid/w;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", Element.JSON_PROPERTY_KEY, "contentType", "crossAxisSize", "mainAxisSpacing", "", "Landroidx/compose/ui/layout/c1;", "placeables", "Ll2/b;", "constraints", "lane", "span", "Landroidx/compose/foundation/lazy/grid/v;", "b", "(ILjava/lang/Object;Ljava/lang/Object;IILjava/util/List;JII)Landroidx/compose/foundation/lazy/grid/v;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.foundation.lazy.grid.r$b$b, reason: collision with other inner class name */
        public static final class C89092b extends AbstractC2127w {
            final /* synthetic */ LazyGridState $state;

            /* renamed from: d */
            public final /* synthetic */ InterfaceC2195x f10630d;

            /* renamed from: e */
            public final /* synthetic */ boolean f10631e;

            /* renamed from: f */
            public final /* synthetic */ boolean f10632f;

            /* renamed from: g */
            public final /* synthetic */ int f10633g;

            /* renamed from: h */
            public final /* synthetic */ int f10634h;

            /* renamed from: i */
            public final /* synthetic */ long f10635i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89092b(InterfaceC2116l interfaceC2116l, InterfaceC2195x interfaceC2195x, int i14, LazyGridState lazyGridState, boolean z14, boolean z15, int i15, int i16, long j14) {
                super(interfaceC2116l, interfaceC2195x, i14);
                this.f10630d = interfaceC2195x;
                this.$state = lazyGridState;
                this.f10631e = z14;
                this.f10632f = z15;
                this.f10633g = i15;
                this.f10634h = i16;
                this.f10635i = j14;
            }

            @Override // androidx.compose.foundation.lazy.grid.AbstractC2127w
            @NotNull
            /* renamed from: b */
            public C2126v mo7906b(int index, @NotNull Object key, Object contentType, int crossAxisSize, int mainAxisSpacing, @NotNull List<? extends AbstractC3298c1> placeables, long constraints, int lane, int span) {
                return new C2126v(index, key, this.f10631e, crossAxisSize, mainAxisSpacing, this.f10632f, this.f10630d.getLayoutDirection(), this.f10633g, this.f10634h, placeables, this.f10635i, contentType, this.$state.m7791o(), constraints, lane, span, null);
            }
        }

        /* compiled from: LazyGrid.kt */
        @Metadata(m122959d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J;\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"androidx/compose/foundation/lazy/grid/r$b$c", "Landroidx/compose/foundation/lazy/grid/y;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "Landroidx/compose/foundation/lazy/grid/v;", "items", "", "Landroidx/compose/foundation/lazy/grid/c;", "spans", "mainAxisSpacing", "Landroidx/compose/foundation/lazy/grid/x;", "b", "(I[Landroidx/compose/foundation/lazy/grid/v;Ljava/util/List;I)Landroidx/compose/foundation/lazy/grid/x;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.foundation.lazy.grid.r$b$c */
        public static final class c extends AbstractC2129y {

            /* renamed from: g */
            public final /* synthetic */ boolean f10636g;

            /* renamed from: h */
            public final /* synthetic */ C2104e0 f10637h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(boolean z14, C2104e0 c2104e0, int i14, int i15, C89092b c89092b, C2110h0 c2110h0) {
                super(z14, c2104e0, i14, i15, c89092b, c2110h0);
                this.f10636g = z14;
                this.f10637h = c2104e0;
            }

            @Override // androidx.compose.foundation.lazy.grid.AbstractC2129y
            @NotNull
            /* renamed from: b */
            public C2128x mo7907b(int index, @NotNull C2126v[] items, @NotNull List<C2099c> spans, int mainAxisSpacing) {
                return new C2128x(index, items, this.f10637h, spans, this.f10636g, mainAxisSpacing);
            }
        }

        /* compiled from: LazyGrid.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a*\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u00030\u0002j\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003`\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"", "line", "Ljava/util/ArrayList;", "Lkotlin/Pair;", "Ll2/b;", "Lkotlin/collections/ArrayList;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Ljava/util/ArrayList;"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: androidx.compose.foundation.lazy.grid.r$b$d */
        public static final class d extends Lambda implements Function1<Integer, ArrayList<Pair<? extends Integer, ? extends C42753b>>> {

            /* renamed from: d */
            public final /* synthetic */ C2110h0 f10638d;

            /* renamed from: e */
            public final /* synthetic */ c f10639e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(C2110h0 c2110h0, c cVar) {
                super(1);
                this.f10638d = c2110h0;
                this.f10639e = cVar;
            }

            @NotNull
            /* renamed from: a */
            public final ArrayList<Pair<Integer, C42753b>> m7908a(int i14) {
                C2110h0.c cVarM7857c = this.f10638d.m7857c(i14);
                int firstItemIndex = cVarM7857c.getFirstItemIndex();
                ArrayList<Pair<Integer, C42753b>> arrayList = new ArrayList<>(cVarM7857c.m7870b().size());
                List<C2099c> listM7870b = cVarM7857c.m7870b();
                c cVar = this.f10639e;
                int size = listM7870b.size();
                int i15 = 0;
                for (int i16 = 0; i16 < size; i16++) {
                    int iM7820d = C2099c.m7820d(listM7870b.get(i16).getPackedValue());
                    arrayList.add(TuplesKt.m122991a(Integer.valueOf(firstItemIndex), C42753b.m134716a(cVar.m7961a(i15, iM7820d))));
                    firstItemIndex++;
                    i15 += iM7820d;
                }
                return arrayList;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ ArrayList<Pair<? extends Integer, ? extends C42753b>> invoke(Integer num) {
                return m7908a(num.intValue());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(LazyGridState lazyGridState, boolean z14, InterfaceC2006f1 interfaceC2006f1, boolean z15, Function0<? extends InterfaceC2116l> function0, InterfaceC2106f0 interfaceC2106f0, C2008g.m mVar, C2008g.e eVar, InterfaceC84103o0 interfaceC84103o0, InterfaceC3241x0 interfaceC3241x0) {
            super(2);
            this.$state = lazyGridState;
            this.f10617d = z14;
            this.f10618e = interfaceC2006f1;
            this.f10619f = z15;
            this.f10620g = function0;
            this.f10621h = interfaceC2106f0;
            this.f10622i = mVar;
            this.f10623j = eVar;
            this.f10624k = interfaceC84103o0;
            this.f10625l = interfaceC3241x0;
        }

        @NotNull
        /* renamed from: a */
        public final C2125u m7904a(@NotNull InterfaceC2195x interfaceC2195x, long j14) {
            float spacing;
            long jM134819a;
            int iM7858d;
            boolean z14;
            C2182q0.m8179a(this.$state.m7793q());
            C2255m.m8460a(j14, this.f10617d ? EnumC1906c0.Vertical : EnumC1906c0.Horizontal);
            int iMo6757S0 = this.f10617d ? interfaceC2195x.mo6757S0(this.f10618e.mo7410b(interfaceC2195x.getLayoutDirection())) : interfaceC2195x.mo6757S0(C1998d1.m7346i(this.f10618e, interfaceC2195x.getLayoutDirection()));
            int iMo6757S02 = this.f10617d ? interfaceC2195x.mo6757S0(this.f10618e.mo7411c(interfaceC2195x.getLayoutDirection())) : interfaceC2195x.mo6757S0(C1998d1.m7345h(this.f10618e, interfaceC2195x.getLayoutDirection()));
            int iMo6757S03 = interfaceC2195x.mo6757S0(this.f10618e.getTop());
            int iMo6757S04 = interfaceC2195x.mo6757S0(this.f10618e.getBottom());
            int i14 = iMo6757S03 + iMo6757S04;
            int i15 = iMo6757S0 + iMo6757S02;
            boolean z15 = this.f10617d;
            int i16 = z15 ? i14 : i15;
            int i17 = (!z15 || this.f10619f) ? (z15 && this.f10619f) ? iMo6757S04 : (z15 || this.f10619f) ? iMo6757S02 : iMo6757S0 : iMo6757S03;
            int i18 = i16 - i17;
            long jM134753o = C42754c.m134753o(j14, -i15, -i14);
            InterfaceC2116l interfaceC2116lInvoke = this.f10620g.invoke();
            C2110h0 c2110h0Mo7891i = interfaceC2116lInvoke.mo7891i();
            C2104e0 c2104e0Mo7829a = this.f10621h.mo7829a(interfaceC2195x, j14);
            int length = c2104e0Mo7829a.getSizes().length;
            c2110h0Mo7891i.m7862h(length);
            if (this.f10617d) {
                C2008g.m mVar = this.f10622i;
                if (mVar == null) {
                    throw new IllegalArgumentException("null verticalArrangement when isVertical == true");
                }
                spacing = mVar.getSpacing();
            } else {
                C2008g.e eVar = this.f10623j;
                if (eVar == null) {
                    throw new IllegalArgumentException("null horizontalArrangement when isVertical == false");
                }
                spacing = eVar.getSpacing();
            }
            int iMo6757S05 = interfaceC2195x.mo6757S0(spacing);
            int itemCount = interfaceC2116lInvoke.getItemCount();
            int iM134726k = this.f10617d ? C42753b.m134726k(j14) - i14 : C42753b.m134727l(j14) - i15;
            if (!this.f10619f || iM134726k > 0) {
                jM134819a = C42766o.m134819a(iMo6757S0, iMo6757S03);
            } else {
                boolean z16 = this.f10617d;
                if (!z16) {
                    iMo6757S0 += iM134726k;
                }
                if (z16) {
                    iMo6757S03 += iM134726k;
                }
                jM134819a = C42766o.m134819a(iMo6757S0, iMo6757S03);
            }
            int i19 = i17;
            C89092b c89092b = new C89092b(interfaceC2116lInvoke, interfaceC2195x, iMo6757S05, this.$state, this.f10617d, this.f10619f, i19, i18, jM134819a);
            c cVar = new c(this.f10617d, c2104e0Mo7829a, itemCount, iMo6757S05, c89092b, c2110h0Mo7891i);
            d dVar = new d(c2110h0Mo7891i, cVar);
            AbstractC84454k.Companion companion = AbstractC84454k.INSTANCE;
            LazyGridState lazyGridState = this.$state;
            AbstractC84454k abstractC84454kM265768d = companion.m265768d();
            Function1<Object, Unit> function1Mo265717h = abstractC84454kM265768d != null ? abstractC84454kM265768d.mo265717h() : null;
            AbstractC84454k abstractC84454kM265770f = companion.m265770f(abstractC84454kM265768d);
            try {
                int iM7782H = lazyGridState.m7782H(interfaceC2116lInvoke, lazyGridState.m7788l());
                int iM7789m = 0;
                if (iM7782H < itemCount || itemCount <= 0) {
                    iM7858d = c2110h0Mo7891i.m7858d(iM7782H);
                    z14 = false;
                    iM7789m = lazyGridState.m7789m();
                } else {
                    iM7858d = c2110h0Mo7891i.m7858d(itemCount - 1);
                    z14 = false;
                }
                int i24 = iM7858d;
                Unit unit = Unit.f159932a;
                companion.m265775m(abstractC84454kM265768d, abstractC84454kM265770f, function1Mo265717h);
                C2125u c2125uM7921d = C2124t.m7921d(itemCount, cVar, c89092b, iM134726k, i19, i18, iMo6757S05, i24, iM7789m, this.$state.getScrollToBeConsumed(), jM134753o, this.f10617d, this.f10622i, this.f10623j, this.f10619f, interfaceC2195x, this.$state.m7791o(), length, C2171l.m8106a(interfaceC2116lInvoke, this.$state.getPinnedItems(), this.$state.getBeyondBoundsInfo()), this.f10624k, this.$state.m7797u(), this.f10625l, dVar, new a(interfaceC2195x, j14, i15, i14));
                LazyGridState.m7777h(this.$state, c2125uM7921d, z14, 2, null);
                return c2125uM7921d;
            } catch (Throwable th4) {
                companion.m265775m(abstractC84454kM265768d, abstractC84454kM265770f, function1Mo265717h);
                throw th4;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ C2125u invoke(InterfaceC2195x interfaceC2195x, C42753b c42753b) {
            return m7904a(interfaceC2195x, c42753b.getValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:169:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0100  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m7902a(androidx.compose.p019ui.Modifier r24, @org.jetbrains.annotations.NotNull androidx.compose.foundation.lazy.grid.LazyGridState r25, @org.jetbrains.annotations.NotNull androidx.compose.foundation.lazy.grid.InterfaceC2106f0 r26, androidx.compose.foundation.layout.InterfaceC2006f1 r27, boolean r28, boolean r29, androidx.compose.foundation.gestures.InterfaceC1951z r30, boolean r31, @org.jetbrains.annotations.NotNull androidx.compose.foundation.layout.C2008g.m r32, @org.jetbrains.annotations.NotNull androidx.compose.foundation.layout.C2008g.e r33, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super androidx.compose.foundation.lazy.grid.InterfaceC2100c0, kotlin.Unit> r34, androidx.compose.runtime.InterfaceC3048a r35, int r36, int r37, int r38) {
        /*
            Method dump skipped, instructions count: 777
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.grid.C2122r.m7902a(androidx.compose.ui.Modifier, androidx.compose.foundation.lazy.grid.LazyGridState, androidx.compose.foundation.lazy.grid.f0, androidx.compose.foundation.layout.f1, boolean, boolean, androidx.compose.foundation.gestures.z, boolean, androidx.compose.foundation.layout.g$m, androidx.compose.foundation.layout.g$e, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x008e A[PHI: r3
  0x008e: PHI (r3v23 boolean) = (r3v21 boolean), (r3v24 boolean) binds: [B:44:0x008c, B:40:0x0086] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00f1  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.InterfaceC2195x, p396l2.C42753b, androidx.compose.p019ui.layout.InterfaceC3324l0> m7903b(kotlin.jvm.functions.Function0<? extends androidx.compose.foundation.lazy.grid.InterfaceC2116l> r17, androidx.compose.foundation.lazy.grid.LazyGridState r18, androidx.compose.foundation.lazy.grid.InterfaceC2106f0 r19, androidx.compose.foundation.layout.InterfaceC2006f1 r20, boolean r21, boolean r22, androidx.compose.foundation.layout.C2008g.e r23, androidx.compose.foundation.layout.C2008g.m r24, xv3.InterfaceC84103o0 r25, androidx.compose.p019ui.graphics.InterfaceC3241x0 r26, androidx.compose.runtime.InterfaceC3048a r27, int r28) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.grid.C2122r.m7903b(kotlin.jvm.functions.Function0, androidx.compose.foundation.lazy.grid.LazyGridState, androidx.compose.foundation.lazy.grid.f0, androidx.compose.foundation.layout.f1, boolean, boolean, androidx.compose.foundation.layout.g$e, androidx.compose.foundation.layout.g$m, xv3.o0, androidx.compose.ui.graphics.x0, androidx.compose.runtime.a, int):kotlin.jvm.functions.Function2");
    }
}
