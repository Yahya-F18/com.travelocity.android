package androidx.compose.material3;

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
import cu3.C20692c;
import java.util.ArrayList;
import java.util.List;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C76914j;
import kotlin.C76927m0;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC76910i;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p396l2.C42759h;
import p658v0.C76975c;
import xv3.InterfaceC84103o0;

/* compiled from: TabRow.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a\u0081\u0001\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042)\b\u0002\u0010\u000e\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\t0\b¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u00072\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u008b\u0001\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0015\u001a\u00020\u00142)\b\u0002\u0010\u000e\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\t0\b¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u00072\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001ao\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042'\u0010\u000e\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\t0\b¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u00072\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH\u0003ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0091\u0001\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002'\u0010\u000e\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\t0\b¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u00072\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0003ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001d\"\u0014\u0010\u001f\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001e\"\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020!0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\"\"\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00140 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\"\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006%"}, m122960d2 = {"", "selectedTabIndex", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/graphics/Color;", "containerColor", "contentColor", "Lkotlin/Function1;", "", "Landroidx/compose/material3/l1;", "Lkotlin/ParameterName;", "name", "tabPositions", "", "indicator", "Lkotlin/Function0;", TabsElement.JSON_PROPERTY_DIVIDER, "tabs", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ILandroidx/compose/ui/Modifier;JJLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Ll2/h;", "edgePadding", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ILandroidx/compose/ui/Modifier;JJFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "d", "(Landroidx/compose/ui/Modifier;JJLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/foundation/ScrollState;", "scrollState", "b", "(ILkotlin/jvm/functions/Function3;Landroidx/compose/ui/Modifier;JJFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/ScrollState;Landroidx/compose/runtime/a;II)V", "F", "ScrollableTabRowMinimumTabWidth", "Lv/i;", "", "Lv/i;", "ScrollableTabRowScrollSpec", "TabRowIndicatorSpec", "material3_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material3.n1 */
/* loaded from: classes.dex */
public final class C2983n1 {

    /* renamed from: a */
    public static final float f17169a = C42759h.m134762p(90);

    /* renamed from: b */
    @NotNull
    public static final InterfaceC76910i<Float> f17170b = C76914j.m240974n(Constants.SWIPE_THRESHOLD_VELOCITY, 0, C76927m0.m241042d(), 2, null);

    /* renamed from: c */
    @NotNull
    public static final InterfaceC76910i<C42759h> f17171c = C76914j.m240974n(Constants.SWIPE_THRESHOLD_VELOCITY, 0, C76927m0.m241042d(), 2, null);

    /* compiled from: TabRow.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.n1$a */
    public static final class a extends Lambda implements Function3<List<? extends TabPosition>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f17172d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i14) {
            super(3);
            this.f17172d = i14;
        }

        /* renamed from: a */
        public final void m11990a(@NotNull List<TabPosition> list, InterfaceC3048a interfaceC3048a, int i14) {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-913748678, i14, -1, "androidx.compose.material3.ScrollableTabRow.<anonymous> (TabRow.kt:501)");
            }
            C2980m1 c2980m1 = C2980m1.f17145a;
            c2980m1.m11966a(c2980m1.m11970e(Modifier.INSTANCE, list.get(this.f17172d)), 0.0f, 0L, interfaceC3048a, 3072, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends TabPosition> list, InterfaceC3048a interfaceC3048a, Integer num) {
            m11990a(list, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TabRow.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.n1$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f17173d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f17174e;

        /* renamed from: f */
        public final /* synthetic */ long f17175f;

        /* renamed from: g */
        public final /* synthetic */ long f17176g;

        /* renamed from: h */
        public final /* synthetic */ float f17177h;

        /* renamed from: i */
        public final /* synthetic */ Function3<List<TabPosition>, InterfaceC3048a, Integer, Unit> f17178i;

        /* renamed from: j */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f17179j;

        /* renamed from: k */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f17180k;

        /* renamed from: l */
        public final /* synthetic */ int f17181l;

        /* renamed from: m */
        public final /* synthetic */ int f17182m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(int i14, Modifier modifier, long j14, long j15, float f14, Function3<? super List<TabPosition>, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, int i15, int i16) {
            super(2);
            this.f17173d = i14;
            this.f17174e = modifier;
            this.f17175f = j14;
            this.f17176g = j15;
            this.f17177h = f14;
            this.f17178i = function3;
            this.f17179j = function2;
            this.f17180k = function22;
            this.f17181l = i15;
            this.f17182m = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2983n1.m11981a(this.f17173d, this.f17174e, this.f17175f, this.f17176g, this.f17177h, this.f17178i, this.f17179j, this.f17180k, interfaceC3048a, C53512x1.m167679a(this.f17181l | 1), this.f17182m);
        }
    }

    /* compiled from: TabRow.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.material3.n1$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ScrollState f17183d;

        /* renamed from: e */
        public final /* synthetic */ float f17184e;

        /* renamed from: f */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f17185f;

        /* renamed from: g */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f17186g;

        /* renamed from: h */
        public final /* synthetic */ Function3<List<TabPosition>, InterfaceC3048a, Integer, Unit> f17187h;

        /* renamed from: i */
        public final /* synthetic */ int f17188i;

        /* compiled from: TabRow.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/ui/layout/m1;", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/m1;J)Landroidx/compose/ui/layout/l0;"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: androidx.compose.material3.n1$c$a */
        public static final class a extends Lambda implements Function2<InterfaceC3328m1, C42753b, InterfaceC3324l0> {

            /* renamed from: d */
            public final /* synthetic */ float f17189d;

            /* renamed from: e */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f17190e;

            /* renamed from: f */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f17191f;

            /* renamed from: g */
            public final /* synthetic */ C2996s0 f17192g;

            /* renamed from: h */
            public final /* synthetic */ int f17193h;

            /* renamed from: i */
            public final /* synthetic */ Function3<List<TabPosition>, InterfaceC3048a, Integer, Unit> f17194i;

            /* compiled from: TabRow.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @SourceDebugExtension
            /* renamed from: androidx.compose.material3.n1$c$a$a, reason: collision with other inner class name */
            public static final class C89215a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

                /* renamed from: d */
                public final /* synthetic */ int f17195d;

                /* renamed from: e */
                public final /* synthetic */ List<AbstractC3298c1> f17196e;

                /* renamed from: f */
                public final /* synthetic */ InterfaceC3328m1 f17197f;

                /* renamed from: g */
                public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f17198g;

                /* renamed from: h */
                public final /* synthetic */ C2996s0 f17199h;

                /* renamed from: i */
                public final /* synthetic */ int f17200i;

                /* renamed from: j */
                public final /* synthetic */ List<C42759h> f17201j;

                /* renamed from: k */
                public final /* synthetic */ long f17202k;

                /* renamed from: l */
                public final /* synthetic */ int f17203l;

                /* renamed from: m */
                public final /* synthetic */ int f17204m;

                /* renamed from: n */
                public final /* synthetic */ Function3<List<TabPosition>, InterfaceC3048a, Integer, Unit> f17205n;

                /* compiled from: TabRow.kt */
                @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
                /* renamed from: androidx.compose.material3.n1$c$a$a$a, reason: collision with other inner class name */
                public static final class C89216a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

                    /* renamed from: d */
                    public final /* synthetic */ Function3<List<TabPosition>, InterfaceC3048a, Integer, Unit> f17206d;

                    /* renamed from: e */
                    public final /* synthetic */ List<TabPosition> f17207e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C89216a(Function3<? super List<TabPosition>, ? super InterfaceC3048a, ? super Integer, Unit> function3, List<TabPosition> list) {
                        super(2);
                        this.f17206d = function3;
                        this.f17207e = list;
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
                            C3049b.m12472S(1734082948, i14, -1, "androidx.compose.material3.ScrollableTabRowWithSubcomposeImpl.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TabRow.kt:1100)");
                        }
                        this.f17206d.invoke(this.f17207e, interfaceC3048a, 0);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C89215a(int i14, List<AbstractC3298c1> list, InterfaceC3328m1 interfaceC3328m1, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, C2996s0 c2996s0, int i15, List<C42759h> list2, long j14, int i16, int i17, Function3<? super List<TabPosition>, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
                    super(1);
                    this.f17195d = i14;
                    this.f17196e = list;
                    this.f17197f = interfaceC3328m1;
                    this.f17198g = function2;
                    this.f17199h = c2996s0;
                    this.f17200i = i15;
                    this.f17201j = list2;
                    this.f17202k = j14;
                    this.f17203l = i16;
                    this.f17204m = i17;
                    this.f17205n = function3;
                }

                /* renamed from: a */
                public final void m11992a(@NotNull AbstractC3298c1.a aVar) {
                    ArrayList arrayList = new ArrayList();
                    int i14 = this.f17195d;
                    List<AbstractC3298c1> list = this.f17196e;
                    InterfaceC3328m1 interfaceC3328m1 = this.f17197f;
                    List<C42759h> list2 = this.f17201j;
                    int size = list.size();
                    int i15 = i14;
                    for (int i16 = 0; i16 < size; i16++) {
                        AbstractC3298c1 abstractC3298c1 = list.get(i16);
                        AbstractC3298c1.a.m14006m(aVar, abstractC3298c1, i15, 0, 0.0f, 4, null);
                        arrayList.add(new TabPosition(interfaceC3328m1.mo6764w(i15), interfaceC3328m1.mo6764w(abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()), list2.get(i16).m134769v(), null));
                        i15 += abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
                    }
                    List<InterfaceC3318j0> listMo13950C0 = this.f17197f.mo13950C0(EnumC2986o1.Divider, this.f17198g);
                    long j14 = this.f17202k;
                    int i17 = this.f17203l;
                    int i18 = this.f17204m;
                    int size2 = listMo13950C0.size();
                    for (int i19 = 0; i19 < size2; i19++) {
                        AbstractC3298c1 abstractC3298c1Mo14089Y0 = listMo13950C0.get(i19).mo14089Y0(C42753b.m134719d(j14, i17, i17, 0, 0, 8, null));
                        AbstractC3298c1.a.m14006m(aVar, abstractC3298c1Mo14089Y0, 0, i18 - abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), 0.0f, 4, null);
                    }
                    List<InterfaceC3318j0> listMo13950C02 = this.f17197f.mo13950C0(EnumC2986o1.Indicator, C76975c.m241306c(1734082948, true, new C89216a(this.f17205n, arrayList)));
                    int i24 = this.f17203l;
                    int i25 = this.f17204m;
                    int size3 = listMo13950C02.size();
                    for (int i26 = 0; i26 < size3; i26++) {
                        AbstractC3298c1.a.m14006m(aVar, listMo13950C02.get(i26).mo14089Y0(C42753b.INSTANCE.m134736c(i24, i25)), 0, 0, 0.0f, 4, null);
                    }
                    this.f17199h.m12035c(this.f17197f, this.f17195d, arrayList, this.f17200i);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
                    m11992a(aVar);
                    return Unit.f159932a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(float f14, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, C2996s0 c2996s0, int i14, Function3<? super List<TabPosition>, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
                super(2);
                this.f17189d = f14;
                this.f17190e = function2;
                this.f17191f = function22;
                this.f17192g = c2996s0;
                this.f17193h = i14;
                this.f17194i = function3;
            }

            @NotNull
            /* renamed from: a */
            public final InterfaceC3324l0 m11991a(@NotNull InterfaceC3328m1 interfaceC3328m1, long j14) {
                int iMo6757S0 = interfaceC3328m1.mo6757S0(C2983n1.f17169a);
                int iMo6757S02 = interfaceC3328m1.mo6757S0(this.f17189d);
                List<InterfaceC3318j0> listMo13950C0 = interfaceC3328m1.mo13950C0(EnumC2986o1.Tabs, this.f17190e);
                Integer numValueOf = 0;
                int size = listMo13950C0.size();
                for (int i14 = 0; i14 < size; i14++) {
                    numValueOf = Integer.valueOf(Math.max(numValueOf.intValue(), listMo13950C0.get(i14).mo14136o0(Integer.MAX_VALUE)));
                }
                int iIntValue = numValueOf.intValue();
                long jM134719d = C42753b.m134719d(j14, iMo6757S0, 0, iIntValue, iIntValue, 2, null);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                int size2 = listMo13950C0.size();
                for (int i15 = 0; i15 < size2; i15++) {
                    InterfaceC3318j0 interfaceC3318j0 = listMo13950C0.get(i15);
                    AbstractC3298c1 abstractC3298c1Mo14089Y0 = interfaceC3318j0.mo14089Y0(jM134719d);
                    float fM134762p = C42759h.m134762p(interfaceC3328m1.mo6764w(Math.min(interfaceC3318j0.mo14134W0(abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()), abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String())) - C42759h.m134762p(TabKt.m11501m() * 2));
                    arrayList.add(abstractC3298c1Mo14089Y0);
                    arrayList2.add(C42759h.m134760k(fM134762p));
                }
                Integer numValueOf2 = Integer.valueOf(iMo6757S02 * 2);
                int size3 = arrayList.size();
                for (int i16 = 0; i16 < size3; i16++) {
                    numValueOf2 = Integer.valueOf(numValueOf2.intValue() + ((AbstractC3298c1) arrayList.get(i16)).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String());
                }
                int iIntValue2 = numValueOf2.intValue();
                return InterfaceC3327m0.m14130T0(interfaceC3328m1, iIntValue2, iIntValue, null, new C89215a(iMo6757S02, arrayList, interfaceC3328m1, this.f17191f, this.f17192g, this.f17193h, arrayList2, j14, iIntValue2, iIntValue, this.f17194i), 4, null);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ InterfaceC3324l0 invoke(InterfaceC3328m1 interfaceC3328m1, C42753b c42753b) {
                return m11991a(interfaceC3328m1, c42753b.getValue());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(ScrollState scrollState, float f14, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, Function3<? super List<TabPosition>, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i14) {
            super(2);
            this.f17183d = scrollState;
            this.f17184e = f14;
            this.f17185f = function2;
            this.f17186g = function22;
            this.f17187h = function3;
            this.f17188i = i14;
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
                C3049b.m12472S(-1572959552, i14, -1, "androidx.compose.material3.ScrollableTabRowWithSubcomposeImpl.<anonymous> (TabRow.kt:1022)");
            }
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                Object c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048a));
                interfaceC3048a.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f17183d) | interfaceC3048a.mo12268t(coroutineScope);
            ScrollState scrollState = this.f17183d;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new C2996s0(scrollState, coroutineScope);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            C2996s0 c2996s0 = (C2996s0) objMo12199O2;
            Modifier modifierM12844b = C3080h.m12844b(C2319a.m8685a(ScrollKt.m6663b(C2043r1.m7563G(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), InterfaceC3070c.INSTANCE.m12805h(), false, 2, null), this.f17183d, false, null, false, 14, null)));
            boolean zMo12277w = interfaceC3048a.mo12277w(this.f17184e) | interfaceC3048a.mo12268t(this.f17185f) | interfaceC3048a.mo12268t(this.f17186g) | interfaceC3048a.mo12268t(this.f17187h) | interfaceC3048a.mo12203Q(c2996s0) | interfaceC3048a.mo12283y(this.f17188i);
            float f14 = this.f17184e;
            Function2<InterfaceC3048a, Integer, Unit> function2 = this.f17185f;
            Function2<InterfaceC3048a, Integer, Unit> function22 = this.f17186g;
            int i15 = this.f17188i;
            Function3<List<TabPosition>, InterfaceC3048a, Integer, Unit> function3 = this.f17187h;
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12277w || objMo12199O3 == companion.m12453a()) {
                Object aVar = new a(f14, function2, function22, c2996s0, i15, function3);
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
    /* renamed from: androidx.compose.material3.n1$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f17208d;

        /* renamed from: e */
        public final /* synthetic */ Function3<List<TabPosition>, InterfaceC3048a, Integer, Unit> f17209e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f17210f;

        /* renamed from: g */
        public final /* synthetic */ long f17211g;

        /* renamed from: h */
        public final /* synthetic */ long f17212h;

        /* renamed from: i */
        public final /* synthetic */ float f17213i;

        /* renamed from: j */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f17214j;

        /* renamed from: k */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f17215k;

        /* renamed from: l */
        public final /* synthetic */ ScrollState f17216l;

        /* renamed from: m */
        public final /* synthetic */ int f17217m;

        /* renamed from: n */
        public final /* synthetic */ int f17218n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(int i14, Function3<? super List<TabPosition>, ? super InterfaceC3048a, ? super Integer, Unit> function3, Modifier modifier, long j14, long j15, float f14, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, ScrollState scrollState, int i15, int i16) {
            super(2);
            this.f17208d = i14;
            this.f17209e = function3;
            this.f17210f = modifier;
            this.f17211g = j14;
            this.f17212h = j15;
            this.f17213i = f14;
            this.f17214j = function2;
            this.f17215k = function22;
            this.f17216l = scrollState;
            this.f17217m = i15;
            this.f17218n = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2983n1.m11982b(this.f17208d, this.f17209e, this.f17210f, this.f17211g, this.f17212h, this.f17213i, this.f17214j, this.f17215k, this.f17216l, interfaceC3048a, C53512x1.m167679a(this.f17217m | 1), this.f17218n);
        }
    }

    /* compiled from: TabRow.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.n1$e */
    public static final class e extends Lambda implements Function3<List<? extends TabPosition>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f17219d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(int i14) {
            super(3);
            this.f17219d = i14;
        }

        /* renamed from: a */
        public final void m11993a(@NotNull List<TabPosition> list, InterfaceC3048a interfaceC3048a, int i14) {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2052073983, i14, -1, "androidx.compose.material3.TabRow.<anonymous> (TabRow.kt:307)");
            }
            if (this.f17219d < list.size()) {
                C2980m1 c2980m1 = C2980m1.f17145a;
                c2980m1.m11966a(c2980m1.m11970e(Modifier.INSTANCE, list.get(this.f17219d)), 0.0f, 0L, interfaceC3048a, 3072, 6);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends TabPosition> list, InterfaceC3048a interfaceC3048a, Integer num) {
            m11993a(list, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TabRow.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.n1$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f17220d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f17221e;

        /* renamed from: f */
        public final /* synthetic */ long f17222f;

        /* renamed from: g */
        public final /* synthetic */ long f17223g;

        /* renamed from: h */
        public final /* synthetic */ Function3<List<TabPosition>, InterfaceC3048a, Integer, Unit> f17224h;

        /* renamed from: i */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f17225i;

        /* renamed from: j */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f17226j;

        /* renamed from: k */
        public final /* synthetic */ int f17227k;

        /* renamed from: l */
        public final /* synthetic */ int f17228l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(int i14, Modifier modifier, long j14, long j15, Function3<? super List<TabPosition>, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, int i15, int i16) {
            super(2);
            this.f17220d = i14;
            this.f17221e = modifier;
            this.f17222f = j14;
            this.f17223g = j15;
            this.f17224h = function3;
            this.f17225i = function2;
            this.f17226j = function22;
            this.f17227k = i15;
            this.f17228l = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2983n1.m11983c(this.f17220d, this.f17221e, this.f17222f, this.f17223g, this.f17224h, this.f17225i, this.f17226j, interfaceC3048a, C53512x1.m167679a(this.f17227k | 1), this.f17228l);
        }
    }

    /* compiled from: TabRow.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.material3.n1$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f17229d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f17230e;

        /* renamed from: f */
        public final /* synthetic */ Function3<List<TabPosition>, InterfaceC3048a, Integer, Unit> f17231f;

        /* compiled from: TabRow.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/ui/layout/m1;", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/m1;J)Landroidx/compose/ui/layout/l0;"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: androidx.compose.material3.n1$g$a */
        public static final class a extends Lambda implements Function2<InterfaceC3328m1, C42753b, InterfaceC3324l0> {

            /* renamed from: d */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f17232d;

            /* renamed from: e */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f17233e;

            /* renamed from: f */
            public final /* synthetic */ Function3<List<TabPosition>, InterfaceC3048a, Integer, Unit> f17234f;

            /* compiled from: TabRow.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @SourceDebugExtension
            /* renamed from: androidx.compose.material3.n1$g$a$a, reason: collision with other inner class name */
            public static final class C89217a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

                /* renamed from: d */
                public final /* synthetic */ List<AbstractC3298c1> f17235d;

                /* renamed from: e */
                public final /* synthetic */ InterfaceC3328m1 f17236e;

                /* renamed from: f */
                public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f17237f;

                /* renamed from: g */
                public final /* synthetic */ Ref.IntRef f17238g;

                /* renamed from: h */
                public final /* synthetic */ long f17239h;

                /* renamed from: i */
                public final /* synthetic */ int f17240i;

                /* renamed from: j */
                public final /* synthetic */ Function3<List<TabPosition>, InterfaceC3048a, Integer, Unit> f17241j;

                /* renamed from: k */
                public final /* synthetic */ List<TabPosition> f17242k;

                /* renamed from: l */
                public final /* synthetic */ int f17243l;

                /* compiled from: TabRow.kt */
                @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
                /* renamed from: androidx.compose.material3.n1$g$a$a$a, reason: collision with other inner class name */
                public static final class C89218a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

                    /* renamed from: d */
                    public final /* synthetic */ Function3<List<TabPosition>, InterfaceC3048a, Integer, Unit> f17244d;

                    /* renamed from: e */
                    public final /* synthetic */ List<TabPosition> f17245e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C89218a(Function3<? super List<TabPosition>, ? super InterfaceC3048a, ? super Integer, Unit> function3, List<TabPosition> list) {
                        super(2);
                        this.f17244d = function3;
                        this.f17245e = list;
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
                            C3049b.m12472S(1621992604, i14, -1, "androidx.compose.material3.TabRowWithSubcomposeImpl.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TabRow.kt:1000)");
                        }
                        this.f17244d.invoke(this.f17245e, interfaceC3048a, 0);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C89217a(List<? extends AbstractC3298c1> list, InterfaceC3328m1 interfaceC3328m1, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Ref.IntRef intRef, long j14, int i14, Function3<? super List<TabPosition>, ? super InterfaceC3048a, ? super Integer, Unit> function3, List<TabPosition> list2, int i15) {
                    super(1);
                    this.f17235d = list;
                    this.f17236e = interfaceC3328m1;
                    this.f17237f = function2;
                    this.f17238g = intRef;
                    this.f17239h = j14;
                    this.f17240i = i14;
                    this.f17241j = function3;
                    this.f17242k = list2;
                    this.f17243l = i15;
                }

                /* renamed from: a */
                public final void m11995a(@NotNull AbstractC3298c1.a aVar) {
                    List<AbstractC3298c1> list = this.f17235d;
                    Ref.IntRef intRef = this.f17238g;
                    int size = list.size();
                    for (int i14 = 0; i14 < size; i14++) {
                        AbstractC3298c1.a.m14006m(aVar, list.get(i14), i14 * intRef.f160326d, 0, 0.0f, 4, null);
                    }
                    List<InterfaceC3318j0> listMo13950C0 = this.f17236e.mo13950C0(EnumC2986o1.Divider, this.f17237f);
                    long j14 = this.f17239h;
                    int i15 = this.f17240i;
                    int size2 = listMo13950C0.size();
                    for (int i16 = 0; i16 < size2; i16++) {
                        AbstractC3298c1 abstractC3298c1Mo14089Y0 = listMo13950C0.get(i16).mo14089Y0(C42753b.m134719d(j14, 0, 0, 0, 0, 11, null));
                        AbstractC3298c1.a.m14006m(aVar, abstractC3298c1Mo14089Y0, 0, i15 - abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), 0.0f, 4, null);
                    }
                    List<InterfaceC3318j0> listMo13950C02 = this.f17236e.mo13950C0(EnumC2986o1.Indicator, C76975c.m241306c(1621992604, true, new C89218a(this.f17241j, this.f17242k)));
                    int i17 = this.f17243l;
                    int i18 = this.f17240i;
                    int size3 = listMo13950C02.size();
                    for (int i19 = 0; i19 < size3; i19++) {
                        AbstractC3298c1.a.m14006m(aVar, listMo13950C02.get(i19).mo14089Y0(C42753b.INSTANCE.m134736c(i17, i18)), 0, 0, 0.0f, 4, null);
                    }
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
                    m11995a(aVar);
                    return Unit.f159932a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, Function3<? super List<TabPosition>, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
                super(2);
                this.f17232d = function2;
                this.f17233e = function22;
                this.f17234f = function3;
            }

            @NotNull
            /* renamed from: a */
            public final InterfaceC3324l0 m11994a(@NotNull InterfaceC3328m1 interfaceC3328m1, long j14) {
                int iM134727l = C42753b.m134727l(j14);
                List<InterfaceC3318j0> listMo13950C0 = interfaceC3328m1.mo13950C0(EnumC2986o1.Tabs, this.f17232d);
                int size = listMo13950C0.size();
                Ref.IntRef intRef = new Ref.IntRef();
                if (size > 0) {
                    intRef.f160326d = iM134727l / size;
                }
                Integer numValueOf = 0;
                int size2 = listMo13950C0.size();
                for (int i14 = 0; i14 < size2; i14++) {
                    numValueOf = Integer.valueOf(Math.max(listMo13950C0.get(i14).mo14136o0(intRef.f160326d), numValueOf.intValue()));
                }
                int iIntValue = numValueOf.intValue();
                ArrayList arrayList = new ArrayList(listMo13950C0.size());
                int size3 = listMo13950C0.size();
                for (int i15 = 0; i15 < size3; i15++) {
                    InterfaceC3318j0 interfaceC3318j0 = listMo13950C0.get(i15);
                    int i16 = intRef.f160326d;
                    arrayList.add(interfaceC3318j0.mo14089Y0(C42753b.m134718c(j14, i16, i16, iIntValue, iIntValue)));
                }
                ArrayList arrayList2 = new ArrayList(size);
                for (int i17 = 0; i17 < size; i17++) {
                    arrayList2.add(new TabPosition(C42759h.m134762p(interfaceC3328m1.mo6764w(intRef.f160326d) * i17), interfaceC3328m1.mo6764w(intRef.f160326d), ((C42759h) C20692c.m60637j(C42759h.m134760k(C42759h.m134762p(interfaceC3328m1.mo6764w(Math.min(listMo13950C0.get(i17).mo14134W0(iIntValue), intRef.f160326d)) - C42759h.m134762p(TabKt.m11501m() * 2))), C42759h.m134760k(C42759h.m134762p(24)))).m134769v(), null));
                }
                return InterfaceC3327m0.m14130T0(interfaceC3328m1, iM134727l, iIntValue, null, new C89217a(arrayList, interfaceC3328m1, this.f17233e, intRef, j14, iIntValue, this.f17234f, arrayList2, iM134727l), 4, null);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ InterfaceC3324l0 invoke(InterfaceC3328m1 interfaceC3328m1, C42753b c42753b) {
                return m11994a(interfaceC3328m1, c42753b.getValue());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, Function3<? super List<TabPosition>, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            super(2);
            this.f17229d = function2;
            this.f17230e = function22;
            this.f17231f = function3;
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
                C3049b.m12472S(-1617702432, i14, -1, "androidx.compose.material3.TabRowWithSubcomposeImpl.<anonymous> (TabRow.kt:954)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f17229d) | interfaceC3048a.mo12268t(this.f17230e) | interfaceC3048a.mo12268t(this.f17231f);
            Function2<InterfaceC3048a, Integer, Unit> function2 = this.f17229d;
            Function2<InterfaceC3048a, Integer, Unit> function22 = this.f17230e;
            Function3<List<TabPosition>, InterfaceC3048a, Integer, Unit> function3 = this.f17231f;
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
    /* renamed from: androidx.compose.material3.n1$h */
    public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f17246d;

        /* renamed from: e */
        public final /* synthetic */ long f17247e;

        /* renamed from: f */
        public final /* synthetic */ long f17248f;

        /* renamed from: g */
        public final /* synthetic */ Function3<List<TabPosition>, InterfaceC3048a, Integer, Unit> f17249g;

        /* renamed from: h */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f17250h;

        /* renamed from: i */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f17251i;

        /* renamed from: j */
        public final /* synthetic */ int f17252j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(Modifier modifier, long j14, long j15, Function3<? super List<TabPosition>, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, int i14) {
            super(2);
            this.f17246d = modifier;
            this.f17247e = j14;
            this.f17248f = j15;
            this.f17249g = function3;
            this.f17250h = function2;
            this.f17251i = function22;
            this.f17252j = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2983n1.m11984d(this.f17246d, this.f17247e, this.f17248f, this.f17249g, this.f17250h, this.f17251i, interfaceC3048a, C53512x1.m167679a(this.f17252j | 1));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01ca  */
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
    /* JADX WARN: Removed duplicated region for block: B:95:0x0109  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m11981a(int r19, androidx.compose.p019ui.Modifier r20, long r21, long r23, float r25, kotlin.jvm.functions.Function3<? super java.util.List<androidx.compose.material3.TabPosition>, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r26, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r27, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r28, androidx.compose.runtime.InterfaceC3048a r29, int r30, int r31) {
        /*
            Method dump skipped, instructions count: 473
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.C2983n1.m11981a(int, androidx.compose.ui.Modifier, long, long, float, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00f9  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m11982b(int r27, kotlin.jvm.functions.Function3<? super java.util.List<androidx.compose.material3.TabPosition>, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r28, androidx.compose.p019ui.Modifier r29, long r30, long r32, float r34, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r35, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r36, androidx.compose.foundation.ScrollState r37, androidx.compose.runtime.InterfaceC3048a r38, int r39, int r40) {
        /*
            Method dump skipped, instructions count: 506
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.C2983n1.m11982b(int, kotlin.jvm.functions.Function3, androidx.compose.ui.Modifier, long, long, float, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.foundation.ScrollState, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0112  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m11983c(int r21, androidx.compose.p019ui.Modifier r22, long r23, long r25, kotlin.jvm.functions.Function3<? super java.util.List<androidx.compose.material3.TabPosition>, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r27, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r28, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r29, androidx.compose.runtime.InterfaceC3048a r30, int r31, int r32) {
        /*
            Method dump skipped, instructions count: 403
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.C2983n1.m11983c(int, androidx.compose.ui.Modifier, long, long, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final void m11984d(Modifier modifier, long j14, long j15, Function3<? super List<TabPosition>, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, InterfaceC3048a interfaceC3048a, int i14) {
        Modifier modifier2;
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-160898917);
        if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12286z(j14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12286z(j15) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function3) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function22) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-160898917, i15, -1, "androidx.compose.material3.TabRowWithSubcomposeImpl (TabRow.kt:948)");
            }
            int i16 = i15 << 3;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2948i1.m11785a(C2319a.m8685a(modifier2), null, j14, j15, 0.0f, 0.0f, null, C76975c.m241308e(-1617702432, true, new g(function22, function2, function3), interfaceC3048aMo12172C, 54), interfaceC3048a2, (i16 & 896) | 12582912 | (i16 & 7168), 114);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new h(modifier2, j14, j15, function3, function2, function22, i14));
        }
    }
}
