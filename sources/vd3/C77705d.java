package vd3;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.selection.C2319a;
import androidx.compose.material.C2799q3;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3322k1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.layout.InterfaceC3328m1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TabsElement;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C76914j;
import kotlin.C76927m0;
import kotlin.C90423g0;
import kotlin.InterfaceC76910i;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p396l2.C42759h;
import p658v0.C76975c;
import xv3.InterfaceC84103o0;

/* compiled from: CustomTabRow.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a{\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072)\b\u0002\u0010\u0010\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\t2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011H\u0001ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u008b\u0001\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072)\b\u0002\u0010\u0010\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\t2\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011H\u0001ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\"\u0014\u0010\u0019\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0018\"\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001c\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001e"}, m122960d2 = {"", "selectedTabIndex", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/graphics/Color;", "backgroundColor", "contentColor", "Ll2/h;", "edgePadding", "Lkotlin/Function1;", "", "Lvd3/c;", "Lkotlin/ParameterName;", "name", "tabPositions", "", "indicator", "Lkotlin/Function0;", "tabs", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ILandroidx/compose/ui/Modifier;JJFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", TabsElement.JSON_PROPERTY_DIVIDER, "b", "(ILandroidx/compose/ui/Modifier;JJFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "F", "ScrollableTabRowMinimumTabWidth", "Lv/i;", "", "Lv/i;", "ScrollableTabRowScrollSpec", "flights-shopping_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vd3.d */
/* loaded from: classes8.dex */
public final class C77705d {

    /* renamed from: a */
    public static final float f316911a = C42759h.m134762p(90);

    /* renamed from: b */
    @NotNull
    public static final InterfaceC76910i<Float> f316912b = C76914j.m240974n(Constants.SWIPE_THRESHOLD_VELOCITY, 0, C76927m0.m241042d(), 2, null);

    /* compiled from: CustomTabRow.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: vd3.d$a */
    public static final class a extends Lambda implements Function3<List<? extends CustomTabPosition>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f316913d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i14) {
            super(3);
            this.f316913d = i14;
        }

        /* renamed from: a */
        public final void m243727a(@NotNull List<CustomTabPosition> tabPositions, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(tabPositions, "tabPositions");
            if (C3049b.m12463J()) {
                C3049b.m12472S(1468629571, i14, -1, "com.expediagroup.egds.components.flights_shopping.composables.tabsText.CustomScrollableTabRow.<anonymous> (CustomTabRow.kt:54)");
            }
            C2799q3.f15321a.m11122b(C77711j.f317065a.m243769a(Modifier.INSTANCE, tabPositions.get(this.f316913d)), 0.0f, 0L, interfaceC3048a, C2799q3.f15325e << 9, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends CustomTabPosition> list, InterfaceC3048a interfaceC3048a, Integer num) {
            m243727a(list, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CustomTabRow.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: vd3.d$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f316914d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f316915e;

        /* renamed from: f */
        public final /* synthetic */ int f316916f;

        /* renamed from: g */
        public final /* synthetic */ Function3<List<CustomTabPosition>, InterfaceC3048a, Integer, Unit> f316917g;

        /* compiled from: CustomTabRow.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/ui/layout/m1;", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/m1;J)Landroidx/compose/ui/layout/l0;"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: vd3.d$b$a */
        public static final class a extends Lambda implements Function2<InterfaceC3328m1, C42753b, InterfaceC3324l0> {

            /* renamed from: d */
            public final /* synthetic */ float f316918d;

            /* renamed from: e */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f316919e;

            /* renamed from: f */
            public final /* synthetic */ C77710i f316920f;

            /* renamed from: g */
            public final /* synthetic */ int f316921g;

            /* renamed from: h */
            public final /* synthetic */ Function3<List<CustomTabPosition>, InterfaceC3048a, Integer, Unit> f316922h;

            /* compiled from: CustomTabRow.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
            @SourceDebugExtension
            /* renamed from: vd3.d$b$a$a, reason: collision with other inner class name */
            public static final class C90239a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

                /* renamed from: d */
                public final /* synthetic */ int f316923d;

                /* renamed from: e */
                public final /* synthetic */ List<AbstractC3298c1> f316924e;

                /* renamed from: f */
                public final /* synthetic */ InterfaceC3328m1 f316925f;

                /* renamed from: g */
                public final /* synthetic */ C77710i f316926g;

                /* renamed from: h */
                public final /* synthetic */ int f316927h;

                /* renamed from: i */
                public final /* synthetic */ long f316928i;

                /* renamed from: j */
                public final /* synthetic */ Ref.IntRef f316929j;

                /* renamed from: k */
                public final /* synthetic */ Ref.IntRef f316930k;

                /* renamed from: l */
                public final /* synthetic */ Function3<List<CustomTabPosition>, InterfaceC3048a, Integer, Unit> f316931l;

                /* compiled from: CustomTabRow.kt */
                @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
                /* renamed from: vd3.d$b$a$a$a, reason: collision with other inner class name */
                public static final class C90240a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

                    /* renamed from: d */
                    public final /* synthetic */ Function3<List<CustomTabPosition>, InterfaceC3048a, Integer, Unit> f316932d;

                    /* renamed from: e */
                    public final /* synthetic */ List<CustomTabPosition> f316933e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C90240a(Function3<? super List<CustomTabPosition>, ? super InterfaceC3048a, ? super Integer, Unit> function3, List<CustomTabPosition> list) {
                        super(2);
                        this.f316932d = function3;
                        this.f316933e = list;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                        invoke(interfaceC3048a, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                        if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                            interfaceC3048a.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(-1324865631, i14, -1, "com.expediagroup.egds.components.flights_shopping.composables.tabsText.CustomScrollableTabRow.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CustomTabRow.kt:107)");
                        }
                        this.f316932d.invoke(this.f316933e, interfaceC3048a, 8);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C90239a(int i14, List<? extends AbstractC3298c1> list, InterfaceC3328m1 interfaceC3328m1, C77710i c77710i, int i15, long j14, Ref.IntRef intRef, Ref.IntRef intRef2, Function3<? super List<CustomTabPosition>, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
                    super(1);
                    this.f316923d = i14;
                    this.f316924e = list;
                    this.f316925f = interfaceC3328m1;
                    this.f316926g = c77710i;
                    this.f316927h = i15;
                    this.f316928i = j14;
                    this.f316929j = intRef;
                    this.f316930k = intRef2;
                    this.f316931l = function3;
                }

                /* renamed from: a */
                public final void m243729a(@NotNull AbstractC3298c1.a layout) {
                    Intrinsics.checkNotNullParameter(layout, "$this$layout");
                    ArrayList arrayList = new ArrayList();
                    int i14 = this.f316923d;
                    List<AbstractC3298c1> list = this.f316924e;
                    InterfaceC3328m1 interfaceC3328m1 = this.f316925f;
                    int i15 = i14;
                    for (AbstractC3298c1 abstractC3298c1 : list) {
                        AbstractC3298c1.a.m14006m(layout, abstractC3298c1, i15, 0, 0.0f, 4, null);
                        arrayList.add(new CustomTabPosition(interfaceC3328m1.mo6764w(i15), interfaceC3328m1.mo6764w(abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()), null));
                        i15 += abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
                    }
                    List<InterfaceC3318j0> listMo13950C0 = this.f316925f.mo13950C0(EnumC77706e.f316973e, C77702a.f316899a.m243716a());
                    long j14 = this.f316928i;
                    Ref.IntRef intRef = this.f316929j;
                    Ref.IntRef intRef2 = this.f316930k;
                    for (InterfaceC3318j0 interfaceC3318j0 : listMo13950C0) {
                        int i16 = intRef.f160326d;
                        long j15 = j14;
                        AbstractC3298c1 abstractC3298c1Mo14089Y0 = interfaceC3318j0.mo14089Y0(C42753b.m134719d(j14, i16, i16, 0, 0, 8, null));
                        AbstractC3298c1.a.m14006m(layout, abstractC3298c1Mo14089Y0, 0, intRef2.f160326d - abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), 0.0f, 4, null);
                        j14 = j15;
                    }
                    List<InterfaceC3318j0> listMo13950C02 = this.f316925f.mo13950C0(EnumC77706e.f316974f, C76975c.m241306c(-1324865631, true, new C90240a(this.f316931l, arrayList)));
                    Ref.IntRef intRef3 = this.f316929j;
                    Ref.IntRef intRef4 = this.f316930k;
                    Iterator<T> it = listMo13950C02.iterator();
                    while (it.hasNext()) {
                        AbstractC3298c1.a.m14006m(layout, ((InterfaceC3318j0) it.next()).mo14089Y0(C42753b.INSTANCE.m134736c(intRef3.f160326d, intRef4.f160326d)), 0, 0, 0.0f, 4, null);
                    }
                    this.f316926g.m243768c(this.f316925f, this.f316923d, arrayList, this.f316927h);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
                    m243729a(aVar);
                    return Unit.f159932a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(float f14, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, C77710i c77710i, int i14, Function3<? super List<CustomTabPosition>, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
                super(2);
                this.f316918d = f14;
                this.f316919e = function2;
                this.f316920f = c77710i;
                this.f316921g = i14;
                this.f316922h = function3;
            }

            @NotNull
            /* renamed from: a */
            public final InterfaceC3324l0 m243728a(@NotNull InterfaceC3328m1 SubcomposeLayout, long j14) {
                Intrinsics.checkNotNullParameter(SubcomposeLayout, "$this$SubcomposeLayout");
                int iMo6757S0 = SubcomposeLayout.mo6757S0(C77705d.f316911a);
                int iMo6757S02 = SubcomposeLayout.mo6757S0(this.f316918d);
                long jM134719d = C42753b.m134719d(j14, iMo6757S0, 0, 0, 0, 14, null);
                List<InterfaceC3318j0> listMo13950C0 = SubcomposeLayout.mo13950C0(EnumC77706e.f316972d, this.f316919e);
                ArrayList<AbstractC3298c1> arrayList = new ArrayList(C41064g.m123540y(listMo13950C0, 10));
                Iterator<T> it = listMo13950C0.iterator();
                while (it.hasNext()) {
                    arrayList.add(((InterfaceC3318j0) it.next()).mo14089Y0(jM134719d));
                }
                Ref.IntRef intRef = new Ref.IntRef();
                intRef.f160326d = iMo6757S02 * 2;
                Ref.IntRef intRef2 = new Ref.IntRef();
                for (AbstractC3298c1 abstractC3298c1 : arrayList) {
                    intRef.f160326d += abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
                    intRef2.f160326d = Math.max(intRef2.f160326d, abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String());
                }
                return InterfaceC3327m0.m14130T0(SubcomposeLayout, intRef.f160326d, intRef2.f160326d, null, new C90239a(iMo6757S02, arrayList, SubcomposeLayout, this.f316920f, this.f316921g, j14, intRef, intRef2, this.f316922h), 4, null);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ InterfaceC3324l0 invoke(InterfaceC3328m1 interfaceC3328m1, C42753b c42753b) {
                return m243728a(interfaceC3328m1, c42753b.getValue());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(float f14, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, Function3<? super List<CustomTabPosition>, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            super(2);
            this.f316914d = f14;
            this.f316915e = function2;
            this.f316916f = i14;
            this.f316917g = function3;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(575802298, i14, -1, "com.expediagroup.egds.components.flights_shopping.composables.tabsText.CustomScrollableTabRow.<anonymous> (CustomTabRow.kt:65)");
            }
            ScrollState scrollStateM6664c = ScrollKt.m6664c(0, interfaceC3048a, 0, 1);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                Object c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048a));
                interfaceC3048a.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            interfaceC3048a.mo12271u(-2013471703);
            boolean zMo12268t = interfaceC3048a.mo12268t(scrollStateM6664c) | interfaceC3048a.mo12268t(coroutineScope);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new C77710i(scrollStateM6664c, coroutineScope);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C3322k1.m14099a(C3080h.m12844b(C2319a.m8685a(ScrollKt.m6663b(C2043r1.m7563G(Modifier.INSTANCE, InterfaceC3070c.INSTANCE.m12805h(), false, 2, null), scrollStateM6664c, false, null, false, 14, null))), new a(this.f316914d, this.f316915e, (C77710i) objMo12199O2, this.f316916f, this.f316917g), interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: CustomTabRow.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: vd3.d$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f316934d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f316935e;

        /* renamed from: f */
        public final /* synthetic */ long f316936f;

        /* renamed from: g */
        public final /* synthetic */ long f316937g;

        /* renamed from: h */
        public final /* synthetic */ float f316938h;

        /* renamed from: i */
        public final /* synthetic */ Function3<List<CustomTabPosition>, InterfaceC3048a, Integer, Unit> f316939i;

        /* renamed from: j */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f316940j;

        /* renamed from: k */
        public final /* synthetic */ int f316941k;

        /* renamed from: l */
        public final /* synthetic */ int f316942l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(int i14, Modifier modifier, long j14, long j15, float f14, Function3<? super List<CustomTabPosition>, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i15, int i16) {
            super(2);
            this.f316934d = i14;
            this.f316935e = modifier;
            this.f316936f = j14;
            this.f316937g = j15;
            this.f316938h = f14;
            this.f316939i = function3;
            this.f316940j = function2;
            this.f316941k = i15;
            this.f316942l = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77705d.m243723a(this.f316934d, this.f316935e, this.f316936f, this.f316937g, this.f316938h, this.f316939i, this.f316940j, interfaceC3048a, C53512x1.m167679a(this.f316941k | 1), this.f316942l);
        }
    }

    /* compiled from: CustomTabRow.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: vd3.d$d */
    public static final class d extends Lambda implements Function3<List<? extends CustomTabPosition>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f316943d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i14) {
            super(3);
            this.f316943d = i14;
        }

        /* renamed from: a */
        public final void m243730a(@NotNull List<CustomTabPosition> tabPositions, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(tabPositions, "tabPositions");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1195942306, i14, -1, "com.expediagroup.egds.components.flights_shopping.composables.tabsText.CustomTabRow.<anonymous> (CustomTabRow.kt:130)");
            }
            C2799q3.f15321a.m11122b(C77711j.f317065a.m243769a(Modifier.INSTANCE, tabPositions.get(this.f316943d)), 0.0f, 0L, interfaceC3048a, C2799q3.f15325e << 9, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends CustomTabPosition> list, InterfaceC3048a interfaceC3048a, Integer num) {
            m243730a(list, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CustomTabRow.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: vd3.d$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f316944d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f316945e;

        /* renamed from: f */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f316946f;

        /* renamed from: g */
        public final /* synthetic */ Function3<List<CustomTabPosition>, InterfaceC3048a, Integer, Unit> f316947g;

        /* compiled from: CustomTabRow.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/ui/layout/m1;", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/m1;J)Landroidx/compose/ui/layout/l0;"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: vd3.d$e$a */
        public static final class a extends Lambda implements Function2<InterfaceC3328m1, C42753b, InterfaceC3324l0> {

            /* renamed from: d */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f316948d;

            /* renamed from: e */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f316949e;

            /* renamed from: f */
            public final /* synthetic */ Function3<List<CustomTabPosition>, InterfaceC3048a, Integer, Unit> f316950f;

            /* compiled from: CustomTabRow.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
            @SourceDebugExtension
            /* renamed from: vd3.d$e$a$a, reason: collision with other inner class name */
            public static final class C90241a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

                /* renamed from: d */
                public final /* synthetic */ List<AbstractC3298c1> f316951d;

                /* renamed from: e */
                public final /* synthetic */ InterfaceC3328m1 f316952e;

                /* renamed from: f */
                public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f316953f;

                /* renamed from: g */
                public final /* synthetic */ int f316954g;

                /* renamed from: h */
                public final /* synthetic */ int f316955h;

                /* renamed from: i */
                public final /* synthetic */ long f316956i;

                /* renamed from: j */
                public final /* synthetic */ Function3<List<CustomTabPosition>, InterfaceC3048a, Integer, Unit> f316957j;

                /* renamed from: k */
                public final /* synthetic */ List<CustomTabPosition> f316958k;

                /* renamed from: l */
                public final /* synthetic */ int f316959l;

                /* compiled from: CustomTabRow.kt */
                @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
                /* renamed from: vd3.d$e$a$a$a, reason: collision with other inner class name */
                public static final class C90242a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

                    /* renamed from: d */
                    public final /* synthetic */ Function3<List<CustomTabPosition>, InterfaceC3048a, Integer, Unit> f316960d;

                    /* renamed from: e */
                    public final /* synthetic */ List<CustomTabPosition> f316961e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C90242a(Function3<? super List<CustomTabPosition>, ? super InterfaceC3048a, ? super Integer, Unit> function3, List<CustomTabPosition> list) {
                        super(2);
                        this.f316960d = function3;
                        this.f316961e = list;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                        invoke(interfaceC3048a, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                        if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                            interfaceC3048a.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(2016202269, i14, -1, "com.expediagroup.egds.components.flights_shopping.composables.tabsText.CustomTabRow.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CustomTabRow.kt:170)");
                        }
                        this.f316960d.invoke(this.f316961e, interfaceC3048a, 8);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C90241a(List<? extends AbstractC3298c1> list, InterfaceC3328m1 interfaceC3328m1, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15, long j14, Function3<? super List<CustomTabPosition>, ? super InterfaceC3048a, ? super Integer, Unit> function3, List<CustomTabPosition> list2, int i16) {
                    super(1);
                    this.f316951d = list;
                    this.f316952e = interfaceC3328m1;
                    this.f316953f = function2;
                    this.f316954g = i14;
                    this.f316955h = i15;
                    this.f316956i = j14;
                    this.f316957j = function3;
                    this.f316958k = list2;
                    this.f316959l = i16;
                }

                /* renamed from: a */
                public final void m243732a(@NotNull AbstractC3298c1.a layout) {
                    Intrinsics.checkNotNullParameter(layout, "$this$layout");
                    List<AbstractC3298c1> list = this.f316951d;
                    int i14 = this.f316954g;
                    int i15 = this.f316955h;
                    int i16 = 0;
                    for (Object obj : list) {
                        int i17 = i16 + 1;
                        if (i16 < 0) {
                            C41063f.m123537x();
                        }
                        AbstractC3298c1 abstractC3298c1 = (AbstractC3298c1) obj;
                        AbstractC3298c1.a.m14006m(layout, abstractC3298c1, i16 * i14, (i15 - abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) / 2, 0.0f, 4, null);
                        i16 = i17;
                    }
                    List<InterfaceC3318j0> listMo13950C0 = this.f316952e.mo13950C0(EnumC77706e.f316973e, this.f316953f);
                    long j14 = this.f316956i;
                    int i18 = this.f316955h;
                    Iterator<T> it = listMo13950C0.iterator();
                    while (it.hasNext()) {
                        AbstractC3298c1 abstractC3298c1Mo14089Y0 = ((InterfaceC3318j0) it.next()).mo14089Y0(j14);
                        AbstractC3298c1.a.m14006m(layout, abstractC3298c1Mo14089Y0, 0, i18 - abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), 0.0f, 4, null);
                    }
                    List<InterfaceC3318j0> listMo13950C02 = this.f316952e.mo13950C0(EnumC77706e.f316974f, C76975c.m241306c(2016202269, true, new C90242a(this.f316957j, this.f316958k)));
                    int i19 = this.f316959l;
                    int i24 = this.f316955h;
                    Iterator<T> it4 = listMo13950C02.iterator();
                    while (it4.hasNext()) {
                        AbstractC3298c1.a.m14006m(layout, ((InterfaceC3318j0) it4.next()).mo14089Y0(C42753b.INSTANCE.m134736c(i19, i24)), 0, 0, 0.0f, 4, null);
                    }
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
                    m243732a(aVar);
                    return Unit.f159932a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, Function3<? super List<CustomTabPosition>, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
                super(2);
                this.f316948d = function2;
                this.f316949e = function22;
                this.f316950f = function3;
            }

            @NotNull
            /* renamed from: a */
            public final InterfaceC3324l0 m243731a(@NotNull InterfaceC3328m1 SubcomposeLayout, long j14) {
                Object next;
                Intrinsics.checkNotNullParameter(SubcomposeLayout, "$this$SubcomposeLayout");
                int iM134727l = C42753b.m134727l(j14);
                List<InterfaceC3318j0> listMo13950C0 = SubcomposeLayout.mo13950C0(EnumC77706e.f316972d, this.f316948d);
                int size = listMo13950C0.size();
                int i14 = iM134727l / size;
                List<InterfaceC3318j0> list = listMo13950C0;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
                for (InterfaceC3318j0 interfaceC3318j0 : list) {
                    int i15 = i14;
                    long jM134719d = C42753b.m134719d(j14, i15, i14, 0, 0, 12, null);
                    i14 = i15;
                    arrayList.add(interfaceC3318j0.mo14089Y0(jM134719d));
                }
                Iterator it = arrayList.iterator();
                if (it.hasNext()) {
                    next = it.next();
                    if (it.hasNext()) {
                        int i16 = ((AbstractC3298c1) next).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
                        do {
                            Object next2 = it.next();
                            int i17 = ((AbstractC3298c1) next2).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
                            if (i16 < i17) {
                                next = next2;
                                i16 = i17;
                            }
                        } while (it.hasNext());
                    }
                } else {
                    next = null;
                }
                AbstractC3298c1 abstractC3298c1 = (AbstractC3298c1) next;
                int i18 = abstractC3298c1 != null ? abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() : 0;
                ArrayList arrayList2 = new ArrayList(size);
                for (int i19 = 0; i19 < size; i19++) {
                    arrayList2.add(new CustomTabPosition(C42759h.m134762p(SubcomposeLayout.mo6764w(i14) * i19), SubcomposeLayout.mo6764w(i14), null));
                }
                return InterfaceC3327m0.m14130T0(SubcomposeLayout, iM134727l, i18, null, new C90241a(arrayList, SubcomposeLayout, this.f316949e, i14, i18, j14, this.f316950f, arrayList2, iM134727l), 4, null);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ InterfaceC3324l0 invoke(InterfaceC3328m1 interfaceC3328m1, C42753b c42753b) {
                return m243731a(interfaceC3328m1, c42753b.getValue());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(float f14, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, Function3<? super List<CustomTabPosition>, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            super(2);
            this.f316944d = f14;
            this.f316945e = function2;
            this.f316946f = function22;
            this.f316947g = function3;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2088769579, i14, -1, "com.expediagroup.egds.components.flights_shopping.composables.tabsText.CustomTabRow.<anonymous> (CustomTabRow.kt:144)");
            }
            Modifier modifierM7350m = C1998d1.m7350m(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), this.f316944d, 0.0f, 2, null);
            interfaceC3048a.mo12271u(1402951906);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f316945e) | interfaceC3048a.mo12268t(this.f316946f) | interfaceC3048a.mo12268t(this.f316947g);
            Function2<InterfaceC3048a, Integer, Unit> function2 = this.f316945e;
            Function2<InterfaceC3048a, Integer, Unit> function22 = this.f316946f;
            Function3<List<CustomTabPosition>, InterfaceC3048a, Integer, Unit> function3 = this.f316947g;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(function2, function22, function3);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C3322k1.m14099a(modifierM7350m, (Function2) objMo12199O, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: CustomTabRow.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: vd3.d$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f316962d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f316963e;

        /* renamed from: f */
        public final /* synthetic */ long f316964f;

        /* renamed from: g */
        public final /* synthetic */ long f316965g;

        /* renamed from: h */
        public final /* synthetic */ float f316966h;

        /* renamed from: i */
        public final /* synthetic */ Function3<List<CustomTabPosition>, InterfaceC3048a, Integer, Unit> f316967i;

        /* renamed from: j */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f316968j;

        /* renamed from: k */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f316969k;

        /* renamed from: l */
        public final /* synthetic */ int f316970l;

        /* renamed from: m */
        public final /* synthetic */ int f316971m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(int i14, Modifier modifier, long j14, long j15, float f14, Function3<? super List<CustomTabPosition>, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, int i15, int i16) {
            super(2);
            this.f316962d = i14;
            this.f316963e = modifier;
            this.f316964f = j14;
            this.f316965g = j15;
            this.f316966h = f14;
            this.f316967i = function3;
            this.f316968j = function2;
            this.f316969k = function22;
            this.f316970l = i15;
            this.f316971m = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77705d.m243724b(this.f316962d, this.f316963e, this.f316964f, this.f316965g, this.f316966h, this.f316967i, this.f316968j, this.f316969k, interfaceC3048a, C53512x1.m167679a(this.f316970l | 1), this.f316971m);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0118  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m243723a(int r23, androidx.compose.p019ui.Modifier r24, long r25, long r27, float r29, kotlin.jvm.functions.Function3<? super java.util.List<vd3.CustomTabPosition>, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r30, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r31, androidx.compose.runtime.InterfaceC3048a r32, int r33, int r34) {
        /*
            Method dump skipped, instructions count: 440
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vd3.C77705d.m243723a(int, androidx.compose.ui.Modifier, long, long, float, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0115  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m243724b(int r25, androidx.compose.p019ui.Modifier r26, long r27, long r29, float r31, kotlin.jvm.functions.Function3<? super java.util.List<vd3.CustomTabPosition>, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r32, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r33, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r34, androidx.compose.runtime.InterfaceC3048a r35, int r36, int r37) {
        /*
            Method dump skipped, instructions count: 510
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vd3.C77705d.m243724b(int, androidx.compose.ui.Modifier, long, long, float, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }
}
