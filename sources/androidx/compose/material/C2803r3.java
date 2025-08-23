package androidx.compose.material;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.selection.C2319a;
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
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p396l2.C42759h;
import p658v0.C76975c;
import xv3.InterfaceC84103o0;

/* compiled from: TabRow.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a\u0081\u0001\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042)\b\u0002\u0010\u000e\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\t0\b¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u00072\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u008b\u0001\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0015\u001a\u00020\u00142)\b\u0002\u0010\u000e\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\t0\b¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u00072\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\"\u0014\u0010\u0019\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018\"\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001c\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001e"}, m122960d2 = {"", "selectedTabIndex", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/graphics/Color;", "backgroundColor", "contentColor", "Lkotlin/Function1;", "", "Landroidx/compose/material/p3;", "Lkotlin/ParameterName;", "name", "tabPositions", "", "indicator", "Lkotlin/Function0;", TabsElement.JSON_PROPERTY_DIVIDER, "tabs", "b", "(ILandroidx/compose/ui/Modifier;JJLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Ll2/h;", "edgePadding", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ILandroidx/compose/ui/Modifier;JJFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "F", "ScrollableTabRowMinimumTabWidth", "Lv/i;", "", "Lv/i;", "ScrollableTabRowScrollSpec", "material_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material.r3 */
/* loaded from: classes.dex */
public final class C2803r3 {

    /* renamed from: a */
    public static final float f15358a = C42759h.m134762p(90);

    /* renamed from: b */
    @NotNull
    public static final InterfaceC76910i<Float> f15359b = C76914j.m240974n(Constants.SWIPE_THRESHOLD_VELOCITY, 0, C76927m0.m241042d(), 2, null);

    /* compiled from: TabRow.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.r3$a */
    public static final class a extends Lambda implements Function3<List<? extends TabPosition>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f15360d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i14) {
            super(3);
            this.f15360d = i14;
        }

        /* renamed from: a */
        public final void m11149a(@NotNull List<TabPosition> list, InterfaceC3048a interfaceC3048a, int i14) {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-655609869, i14, -1, "androidx.compose.material.ScrollableTabRow.<anonymous> (TabRow.kt:235)");
            }
            C2799q3 c2799q3 = C2799q3.f15321a;
            c2799q3.m11122b(c2799q3.m11125e(Modifier.INSTANCE, list.get(this.f15360d)), 0.0f, 0L, interfaceC3048a, 3072, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends TabPosition> list, InterfaceC3048a interfaceC3048a, Integer num) {
            m11149a(list, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TabRow.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.material.r3$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f15361d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15362e;

        /* renamed from: f */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15363f;

        /* renamed from: g */
        public final /* synthetic */ Function3<List<TabPosition>, InterfaceC3048a, Integer, Unit> f15364g;

        /* renamed from: h */
        public final /* synthetic */ int f15365h;

        /* compiled from: TabRow.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/ui/layout/m1;", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/m1;J)Landroidx/compose/ui/layout/l0;"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: androidx.compose.material.r3$b$a */
        public static final class a extends Lambda implements Function2<InterfaceC3328m1, C42753b, InterfaceC3324l0> {

            /* renamed from: d */
            public final /* synthetic */ float f15366d;

            /* renamed from: e */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15367e;

            /* renamed from: f */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15368f;

            /* renamed from: g */
            public final /* synthetic */ C2836x2 f15369g;

            /* renamed from: h */
            public final /* synthetic */ int f15370h;

            /* renamed from: i */
            public final /* synthetic */ Function3<List<TabPosition>, InterfaceC3048a, Integer, Unit> f15371i;

            /* compiled from: TabRow.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @SourceDebugExtension
            /* renamed from: androidx.compose.material.r3$b$a$a, reason: collision with other inner class name */
            public static final class C89186a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

                /* renamed from: d */
                public final /* synthetic */ int f15372d;

                /* renamed from: e */
                public final /* synthetic */ List<AbstractC3298c1> f15373e;

                /* renamed from: f */
                public final /* synthetic */ InterfaceC3328m1 f15374f;

                /* renamed from: g */
                public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15375g;

                /* renamed from: h */
                public final /* synthetic */ C2836x2 f15376h;

                /* renamed from: i */
                public final /* synthetic */ int f15377i;

                /* renamed from: j */
                public final /* synthetic */ long f15378j;

                /* renamed from: k */
                public final /* synthetic */ Ref.IntRef f15379k;

                /* renamed from: l */
                public final /* synthetic */ Ref.IntRef f15380l;

                /* renamed from: m */
                public final /* synthetic */ Function3<List<TabPosition>, InterfaceC3048a, Integer, Unit> f15381m;

                /* compiled from: TabRow.kt */
                @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
                /* renamed from: androidx.compose.material.r3$b$a$a$a, reason: collision with other inner class name */
                public static final class C89187a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

                    /* renamed from: d */
                    public final /* synthetic */ Function3<List<TabPosition>, InterfaceC3048a, Integer, Unit> f15382d;

                    /* renamed from: e */
                    public final /* synthetic */ List<TabPosition> f15383e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C89187a(Function3<? super List<TabPosition>, ? super InterfaceC3048a, ? super Integer, Unit> function3, List<TabPosition> list) {
                        super(2);
                        this.f15382d = function3;
                        this.f15383e = list;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                        invoke(interfaceC3048a, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                        if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                            interfaceC3048a.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(-411868839, i14, -1, "androidx.compose.material.ScrollableTabRow.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TabRow.kt:306)");
                        }
                        this.f15382d.invoke(this.f15383e, interfaceC3048a, 0);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C89186a(int i14, List<? extends AbstractC3298c1> list, InterfaceC3328m1 interfaceC3328m1, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, C2836x2 c2836x2, int i15, long j14, Ref.IntRef intRef, Ref.IntRef intRef2, Function3<? super List<TabPosition>, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
                    super(1);
                    this.f15372d = i14;
                    this.f15373e = list;
                    this.f15374f = interfaceC3328m1;
                    this.f15375g = function2;
                    this.f15376h = c2836x2;
                    this.f15377i = i15;
                    this.f15378j = j14;
                    this.f15379k = intRef;
                    this.f15380l = intRef2;
                    this.f15381m = function3;
                }

                /* renamed from: a */
                public final void m11151a(@NotNull AbstractC3298c1.a aVar) {
                    ArrayList arrayList = new ArrayList();
                    int i14 = this.f15372d;
                    List<AbstractC3298c1> list = this.f15373e;
                    InterfaceC3328m1 interfaceC3328m1 = this.f15374f;
                    int size = list.size();
                    int i15 = i14;
                    for (int i16 = 0; i16 < size; i16++) {
                        AbstractC3298c1 abstractC3298c1 = list.get(i16);
                        AbstractC3298c1.a.m14006m(aVar, abstractC3298c1, i15, 0, 0.0f, 4, null);
                        arrayList.add(new TabPosition(interfaceC3328m1.mo6764w(i15), interfaceC3328m1.mo6764w(abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()), null));
                        i15 += abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
                    }
                    List<InterfaceC3318j0> listMo13950C0 = this.f15374f.mo13950C0(EnumC2812s3.Divider, this.f15375g);
                    long j14 = this.f15378j;
                    Ref.IntRef intRef = this.f15379k;
                    Ref.IntRef intRef2 = this.f15380l;
                    int size2 = listMo13950C0.size();
                    for (int i17 = 0; i17 < size2; i17++) {
                        InterfaceC3318j0 interfaceC3318j0 = listMo13950C0.get(i17);
                        int i18 = intRef.f160326d;
                        AbstractC3298c1 abstractC3298c1Mo14089Y0 = interfaceC3318j0.mo14089Y0(C42753b.m134719d(j14, i18, i18, 0, 0, 8, null));
                        AbstractC3298c1.a.m14006m(aVar, abstractC3298c1Mo14089Y0, 0, intRef2.f160326d - abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), 0.0f, 4, null);
                    }
                    List<InterfaceC3318j0> listMo13950C02 = this.f15374f.mo13950C0(EnumC2812s3.Indicator, C76975c.m241306c(-411868839, true, new C89187a(this.f15381m, arrayList)));
                    Ref.IntRef intRef3 = this.f15379k;
                    Ref.IntRef intRef4 = this.f15380l;
                    int size3 = listMo13950C02.size();
                    for (int i19 = 0; i19 < size3; i19++) {
                        AbstractC3298c1.a.m14006m(aVar, listMo13950C02.get(i19).mo14089Y0(C42753b.INSTANCE.m134736c(intRef3.f160326d, intRef4.f160326d)), 0, 0, 0.0f, 4, null);
                    }
                    this.f15376h.m11310c(this.f15374f, this.f15372d, arrayList, this.f15377i);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
                    m11151a(aVar);
                    return Unit.f159932a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(float f14, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, C2836x2 c2836x2, int i14, Function3<? super List<TabPosition>, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
                super(2);
                this.f15366d = f14;
                this.f15367e = function2;
                this.f15368f = function22;
                this.f15369g = c2836x2;
                this.f15370h = i14;
                this.f15371i = function3;
            }

            @NotNull
            /* renamed from: a */
            public final InterfaceC3324l0 m11150a(@NotNull InterfaceC3328m1 interfaceC3328m1, long j14) {
                int iMo6757S0 = interfaceC3328m1.mo6757S0(C2803r3.f15358a);
                int iMo6757S02 = interfaceC3328m1.mo6757S0(this.f15366d);
                long jM134719d = C42753b.m134719d(j14, iMo6757S0, 0, 0, 0, 14, null);
                List<InterfaceC3318j0> listMo13950C0 = interfaceC3328m1.mo13950C0(EnumC2812s3.Tabs, this.f15367e);
                ArrayList arrayList = new ArrayList(listMo13950C0.size());
                int size = listMo13950C0.size();
                for (int i14 = 0; i14 < size; i14++) {
                    arrayList.add(listMo13950C0.get(i14).mo14089Y0(jM134719d));
                }
                Ref.IntRef intRef = new Ref.IntRef();
                intRef.f160326d = iMo6757S02 * 2;
                Ref.IntRef intRef2 = new Ref.IntRef();
                int size2 = arrayList.size();
                for (int i15 = 0; i15 < size2; i15++) {
                    AbstractC3298c1 abstractC3298c1 = (AbstractC3298c1) arrayList.get(i15);
                    intRef.f160326d += abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
                    intRef2.f160326d = Math.max(intRef2.f160326d, abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String());
                }
                return InterfaceC3327m0.m14130T0(interfaceC3328m1, intRef.f160326d, intRef2.f160326d, null, new C89186a(iMo6757S02, arrayList, interfaceC3328m1, this.f15368f, this.f15369g, this.f15370h, j14, intRef, intRef2, this.f15371i), 4, null);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ InterfaceC3324l0 invoke(InterfaceC3328m1 interfaceC3328m1, C42753b c42753b) {
                return m11150a(interfaceC3328m1, c42753b.getValue());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(float f14, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, Function3<? super List<TabPosition>, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i14) {
            super(2);
            this.f15361d = f14;
            this.f15362e = function2;
            this.f15363f = function22;
            this.f15364g = function3;
            this.f15365h = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1455860572, i14, -1, "androidx.compose.material.ScrollableTabRow.<anonymous> (TabRow.kt:250)");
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
            boolean zMo12268t = interfaceC3048a.mo12268t(scrollStateM6664c) | interfaceC3048a.mo12268t(coroutineScope);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new C2836x2(scrollStateM6664c, coroutineScope);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            C2836x2 c2836x2 = (C2836x2) objMo12199O2;
            Modifier modifierM12844b = C3080h.m12844b(C2319a.m8685a(ScrollKt.m6663b(C2043r1.m7563G(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), InterfaceC3070c.INSTANCE.m12805h(), false, 2, null), scrollStateM6664c, false, null, false, 14, null)));
            boolean zMo12277w = interfaceC3048a.mo12277w(this.f15361d) | interfaceC3048a.mo12268t(this.f15362e) | interfaceC3048a.mo12268t(this.f15363f) | interfaceC3048a.mo12268t(this.f15364g) | interfaceC3048a.mo12203Q(c2836x2) | interfaceC3048a.mo12283y(this.f15365h);
            float f14 = this.f15361d;
            Function2<InterfaceC3048a, Integer, Unit> function2 = this.f15362e;
            Function2<InterfaceC3048a, Integer, Unit> function22 = this.f15363f;
            int i15 = this.f15365h;
            Function3<List<TabPosition>, InterfaceC3048a, Integer, Unit> function3 = this.f15364g;
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12277w || objMo12199O3 == companion.m12453a()) {
                Object aVar = new a(f14, function2, function22, c2836x2, i15, function3);
                interfaceC3048a.mo12187I(aVar);
                objMo12199O3 = aVar;
            }
            C3322k1.m14099a(modifierM12844b, (Function2) objMo12199O3, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: TabRow.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.r3$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f15384d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f15385e;

        /* renamed from: f */
        public final /* synthetic */ long f15386f;

        /* renamed from: g */
        public final /* synthetic */ long f15387g;

        /* renamed from: h */
        public final /* synthetic */ float f15388h;

        /* renamed from: i */
        public final /* synthetic */ Function3<List<TabPosition>, InterfaceC3048a, Integer, Unit> f15389i;

        /* renamed from: j */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15390j;

        /* renamed from: k */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15391k;

        /* renamed from: l */
        public final /* synthetic */ int f15392l;

        /* renamed from: m */
        public final /* synthetic */ int f15393m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(int i14, Modifier modifier, long j14, long j15, float f14, Function3<? super List<TabPosition>, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, int i15, int i16) {
            super(2);
            this.f15384d = i14;
            this.f15385e = modifier;
            this.f15386f = j14;
            this.f15387g = j15;
            this.f15388h = f14;
            this.f15389i = function3;
            this.f15390j = function2;
            this.f15391k = function22;
            this.f15392l = i15;
            this.f15393m = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2803r3.m11145a(this.f15384d, this.f15385e, this.f15386f, this.f15387g, this.f15388h, this.f15389i, this.f15390j, this.f15391k, interfaceC3048a, C53512x1.m167679a(this.f15392l | 1), this.f15393m);
        }
    }

    /* compiled from: TabRow.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.r3$d */
    public static final class d extends Lambda implements Function3<List<? extends TabPosition>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f15394d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i14) {
            super(3);
            this.f15394d = i14;
        }

        /* renamed from: a */
        public final void m11152a(@NotNull List<TabPosition> list, InterfaceC3048a interfaceC3048a, int i14) {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-553782708, i14, -1, "androidx.compose.material.TabRow.<anonymous> (TabRow.kt:140)");
            }
            C2799q3 c2799q3 = C2799q3.f15321a;
            c2799q3.m11122b(c2799q3.m11125e(Modifier.INSTANCE, list.get(this.f15394d)), 0.0f, 0L, interfaceC3048a, 3072, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends TabPosition> list, InterfaceC3048a interfaceC3048a, Integer num) {
            m11152a(list, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TabRow.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.material.r3$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15395d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15396e;

        /* renamed from: f */
        public final /* synthetic */ Function3<List<TabPosition>, InterfaceC3048a, Integer, Unit> f15397f;

        /* compiled from: TabRow.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/ui/layout/m1;", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/m1;J)Landroidx/compose/ui/layout/l0;"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: androidx.compose.material.r3$e$a */
        public static final class a extends Lambda implements Function2<InterfaceC3328m1, C42753b, InterfaceC3324l0> {

            /* renamed from: d */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15398d;

            /* renamed from: e */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15399e;

            /* renamed from: f */
            public final /* synthetic */ Function3<List<TabPosition>, InterfaceC3048a, Integer, Unit> f15400f;

            /* compiled from: TabRow.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @SourceDebugExtension
            /* renamed from: androidx.compose.material.r3$e$a$a, reason: collision with other inner class name */
            public static final class C89188a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

                /* renamed from: d */
                public final /* synthetic */ List<AbstractC3298c1> f15401d;

                /* renamed from: e */
                public final /* synthetic */ InterfaceC3328m1 f15402e;

                /* renamed from: f */
                public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15403f;

                /* renamed from: g */
                public final /* synthetic */ int f15404g;

                /* renamed from: h */
                public final /* synthetic */ long f15405h;

                /* renamed from: i */
                public final /* synthetic */ int f15406i;

                /* renamed from: j */
                public final /* synthetic */ Function3<List<TabPosition>, InterfaceC3048a, Integer, Unit> f15407j;

                /* renamed from: k */
                public final /* synthetic */ List<TabPosition> f15408k;

                /* renamed from: l */
                public final /* synthetic */ int f15409l;

                /* compiled from: TabRow.kt */
                @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
                /* renamed from: androidx.compose.material.r3$e$a$a$a, reason: collision with other inner class name */
                public static final class C89189a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

                    /* renamed from: d */
                    public final /* synthetic */ Function3<List<TabPosition>, InterfaceC3048a, Integer, Unit> f15410d;

                    /* renamed from: e */
                    public final /* synthetic */ List<TabPosition> f15411e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C89189a(Function3<? super List<TabPosition>, ? super InterfaceC3048a, ? super Integer, Unit> function3, List<TabPosition> list) {
                        super(2);
                        this.f15410d = function3;
                        this.f15411e = list;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                        invoke(interfaceC3048a, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                        if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                            interfaceC3048a.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(-641946361, i14, -1, "androidx.compose.material.TabRow.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TabRow.kt:181)");
                        }
                        this.f15410d.invoke(this.f15411e, interfaceC3048a, 0);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C89188a(List<? extends AbstractC3298c1> list, InterfaceC3328m1 interfaceC3328m1, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, long j14, int i15, Function3<? super List<TabPosition>, ? super InterfaceC3048a, ? super Integer, Unit> function3, List<TabPosition> list2, int i16) {
                    super(1);
                    this.f15401d = list;
                    this.f15402e = interfaceC3328m1;
                    this.f15403f = function2;
                    this.f15404g = i14;
                    this.f15405h = j14;
                    this.f15406i = i15;
                    this.f15407j = function3;
                    this.f15408k = list2;
                    this.f15409l = i16;
                }

                /* renamed from: a */
                public final void m11154a(@NotNull AbstractC3298c1.a aVar) {
                    List<AbstractC3298c1> list = this.f15401d;
                    int i14 = this.f15404g;
                    int size = list.size();
                    for (int i15 = 0; i15 < size; i15++) {
                        AbstractC3298c1.a.m14006m(aVar, list.get(i15), i15 * i14, 0, 0.0f, 4, null);
                    }
                    List<InterfaceC3318j0> listMo13950C0 = this.f15402e.mo13950C0(EnumC2812s3.Divider, this.f15403f);
                    long j14 = this.f15405h;
                    int i16 = this.f15406i;
                    int size2 = listMo13950C0.size();
                    for (int i17 = 0; i17 < size2; i17++) {
                        AbstractC3298c1 abstractC3298c1Mo14089Y0 = listMo13950C0.get(i17).mo14089Y0(C42753b.m134719d(j14, 0, 0, 0, 0, 11, null));
                        AbstractC3298c1.a.m14006m(aVar, abstractC3298c1Mo14089Y0, 0, i16 - abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), 0.0f, 4, null);
                    }
                    List<InterfaceC3318j0> listMo13950C02 = this.f15402e.mo13950C0(EnumC2812s3.Indicator, C76975c.m241306c(-641946361, true, new C89189a(this.f15407j, this.f15408k)));
                    int i18 = this.f15409l;
                    int i19 = this.f15406i;
                    int size3 = listMo13950C02.size();
                    for (int i24 = 0; i24 < size3; i24++) {
                        AbstractC3298c1.a.m14006m(aVar, listMo13950C02.get(i24).mo14089Y0(C42753b.INSTANCE.m134736c(i18, i19)), 0, 0, 0.0f, 4, null);
                    }
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
                    m11154a(aVar);
                    return Unit.f159932a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, Function3<? super List<TabPosition>, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
                super(2);
                this.f15398d = function2;
                this.f15399e = function22;
                this.f15400f = function3;
            }

            @NotNull
            /* renamed from: a */
            public final InterfaceC3324l0 m11153a(@NotNull InterfaceC3328m1 interfaceC3328m1, long j14) {
                int i14;
                Object obj;
                int iM134727l = C42753b.m134727l(j14);
                List<InterfaceC3318j0> listMo13950C0 = interfaceC3328m1.mo13950C0(EnumC2812s3.Tabs, this.f15398d);
                int size = listMo13950C0.size();
                int i15 = iM134727l / size;
                ArrayList arrayList = new ArrayList(listMo13950C0.size());
                int size2 = listMo13950C0.size();
                for (int i16 = 0; i16 < size2; i16++) {
                    arrayList.add(listMo13950C0.get(i16).mo14089Y0(C42753b.m134719d(j14, i15, i15, 0, 0, 12, null)));
                }
                if (arrayList.isEmpty()) {
                    obj = null;
                    i14 = 0;
                } else {
                    i14 = 0;
                    obj = arrayList.get(0);
                    int i17 = ((AbstractC3298c1) obj).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
                    int iM123529p = C41063f.m123529p(arrayList);
                    int i18 = 1;
                    if (1 <= iM123529p) {
                        while (true) {
                            Object obj2 = arrayList.get(i18);
                            int i19 = ((AbstractC3298c1) obj2).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
                            if (i17 < i19) {
                                obj = obj2;
                                i17 = i19;
                            }
                            if (i18 == iM123529p) {
                                break;
                            }
                            i18++;
                        }
                    }
                }
                AbstractC3298c1 abstractC3298c1 = (AbstractC3298c1) obj;
                int i24 = abstractC3298c1 != null ? abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() : i14;
                ArrayList arrayList2 = new ArrayList(size);
                for (int i25 = i14; i25 < size; i25++) {
                    arrayList2.add(new TabPosition(C42759h.m134762p(interfaceC3328m1.mo6764w(i15) * i25), interfaceC3328m1.mo6764w(i15), null));
                }
                int i26 = i24;
                return InterfaceC3327m0.m14130T0(interfaceC3328m1, iM134727l, i26, null, new C89188a(arrayList, interfaceC3328m1, this.f15399e, i15, j14, i26, this.f15400f, arrayList2, iM134727l), 4, null);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ InterfaceC3324l0 invoke(InterfaceC3328m1 interfaceC3328m1, C42753b c42753b) {
                return m11153a(interfaceC3328m1, c42753b.getValue());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, Function3<? super List<TabPosition>, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            super(2);
            this.f15395d = function2;
            this.f15396e = function22;
            this.f15397f = function3;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1961746365, i14, -1, "androidx.compose.material.TabRow.<anonymous> (TabRow.kt:155)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f15395d) | interfaceC3048a.mo12268t(this.f15396e) | interfaceC3048a.mo12268t(this.f15397f);
            Function2<InterfaceC3048a, Integer, Unit> function2 = this.f15395d;
            Function2<InterfaceC3048a, Integer, Unit> function22 = this.f15396e;
            Function3<List<TabPosition>, InterfaceC3048a, Integer, Unit> function3 = this.f15397f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(function2, function22, function3);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            C3322k1.m14099a(modifierM7573h, (Function2) objMo12199O, interfaceC3048a, 6, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: TabRow.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.r3$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f15412d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f15413e;

        /* renamed from: f */
        public final /* synthetic */ long f15414f;

        /* renamed from: g */
        public final /* synthetic */ long f15415g;

        /* renamed from: h */
        public final /* synthetic */ Function3<List<TabPosition>, InterfaceC3048a, Integer, Unit> f15416h;

        /* renamed from: i */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15417i;

        /* renamed from: j */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15418j;

        /* renamed from: k */
        public final /* synthetic */ int f15419k;

        /* renamed from: l */
        public final /* synthetic */ int f15420l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(int i14, Modifier modifier, long j14, long j15, Function3<? super List<TabPosition>, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, int i15, int i16) {
            super(2);
            this.f15412d = i14;
            this.f15413e = modifier;
            this.f15414f = j14;
            this.f15415g = j15;
            this.f15416h = function3;
            this.f15417i = function2;
            this.f15418j = function22;
            this.f15419k = i15;
            this.f15420l = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2803r3.m11146b(this.f15412d, this.f15413e, this.f15414f, this.f15415g, this.f15416h, this.f15417i, this.f15418j, interfaceC3048a, C53512x1.m167679a(this.f15419k | 1), this.f15420l);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x010b  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m11145a(int r27, androidx.compose.p019ui.Modifier r28, long r29, long r31, float r33, kotlin.jvm.functions.Function3<? super java.util.List<androidx.compose.material.TabPosition>, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r34, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r35, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r36, androidx.compose.runtime.InterfaceC3048a r37, int r38, int r39) {
        /*
            Method dump skipped, instructions count: 511
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C2803r3.m11145a(int, androidx.compose.ui.Modifier, long, long, float, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0114  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m11146b(int r23, androidx.compose.p019ui.Modifier r24, long r25, long r27, kotlin.jvm.functions.Function3<? super java.util.List<androidx.compose.material.TabPosition>, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r29, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r30, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r31, androidx.compose.runtime.InterfaceC3048a r32, int r33, int r34) {
        /*
            Method dump skipped, instructions count: 422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C2803r3.m11146b(int, androidx.compose.ui.Modifier, long, long, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }
}
