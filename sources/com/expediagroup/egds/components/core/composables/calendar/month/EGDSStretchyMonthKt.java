package com.expediagroup.egds.components.core.composables.calendar.month;

import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.FigureElement;
import ec3.InterfaceC24583d;
import fc3.Week;
import java.time.YearMonth;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import nb3.C53925a;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pb3.C59849b;
import zb3.C87081q;
import zb3.EGDSCalendarAttributes;
import zb3.EGDSCalendarDates;
import zb3.InterfaceC87072h;

/* compiled from: EGDSStretchyMonth.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aC\u0010\r\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001d\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Ljava/time/YearMonth;", "currentMonth", "Lec3/d;", "selectionState", "Lzb3/e;", "calendarAttributes", "Lzb3/g;", "dates", "Landroidx/compose/ui/Modifier;", "modifier", "", "showMonthTitleBottomSpacer", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/time/YearMonth;Lec3/d;Lzb3/e;Lzb3/g;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/a;II)V", "", "weeksAmount", "Lzb3/h$b;", FigureElement.JSON_PROPERTY_RATIO, "Landroidx/compose/ui/layout/k0;", "b", "(ILzb3/h$b;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/layout/k0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ILzb3/h$b;)Landroidx/compose/ui/layout/k0;", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes7.dex */
public final class EGDSStretchyMonthKt {

    /* compiled from: EGDSStretchyMonth.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.calendar.month.EGDSStretchyMonthKt$a */
    public static final class C18414a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ YearMonth f56524d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18414a(YearMonth yearMonth) {
            super(1);
            this.f56524d = yearMonth;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C53925a.f216176a.m168937g(semantics, this.f56524d);
            C77035t.m241666u0(semantics, "Month");
            C77035t.m241598D0(semantics, true);
        }
    }

    /* compiled from: EGDSStretchyMonth.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.calendar.month.EGDSStretchyMonthKt$b */
    public static final class C18415b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ YearMonth f56525d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC24583d f56526e;

        /* renamed from: f */
        public final /* synthetic */ EGDSCalendarAttributes f56527f;

        /* renamed from: g */
        public final /* synthetic */ EGDSCalendarDates f56528g;

        /* renamed from: h */
        public final /* synthetic */ Modifier f56529h;

        /* renamed from: i */
        public final /* synthetic */ boolean f56530i;

        /* renamed from: j */
        public final /* synthetic */ int f56531j;

        /* renamed from: k */
        public final /* synthetic */ int f56532k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18415b(YearMonth yearMonth, InterfaceC24583d interfaceC24583d, EGDSCalendarAttributes eGDSCalendarAttributes, EGDSCalendarDates eGDSCalendarDates, Modifier modifier, boolean z14, int i14, int i15) {
            super(2);
            this.f56525d = yearMonth;
            this.f56526e = interfaceC24583d;
            this.f56527f = eGDSCalendarAttributes;
            this.f56528g = eGDSCalendarDates;
            this.f56529h = modifier;
            this.f56530i = z14;
            this.f56531j = i14;
            this.f56532k = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            EGDSStretchyMonthKt.m45818a(this.f56525d, this.f56526e, this.f56527f, this.f56528g, this.f56529h, this.f56530i, interfaceC3048a, C53512x1.m167679a(this.f56531j | 1), this.f56532k);
        }
    }

    /* renamed from: a */
    public static final void m45818a(@NotNull YearMonth currentMonth, @NotNull InterfaceC24583d selectionState, @NotNull EGDSCalendarAttributes calendarAttributes, @NotNull EGDSCalendarDates dates, Modifier modifier, boolean z14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(currentMonth, "currentMonth");
        Intrinsics.checkNotNullParameter(selectionState, "selectionState");
        Intrinsics.checkNotNullParameter(calendarAttributes, "calendarAttributes");
        Intrinsics.checkNotNullParameter(dates, "dates");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-392587965);
        Modifier modifier2 = (i15 & 16) != 0 ? Modifier.INSTANCE : modifier;
        boolean z15 = (i15 & 32) != 0 ? true : z14;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-392587965, i14, -1, "com.expediagroup.egds.components.core.composables.calendar.month.EGDSStretchyMonth (EGDSStretchyMonth.kt:28)");
        }
        if (!(calendarAttributes.getDayCell().getAspectRatio() instanceof InterfaceC87072h.b)) {
            throw new IllegalArgumentException("EGDSStretchyMonth should be used for Stretchy aspect ratio");
        }
        List<Week> listM187097c = C59849b.m187097c(currentMonth, calendarAttributes.getShowSiblingsMonths(), dates.getToday(), calendarAttributes.getHeader().getWeekdays().getFirstDayOfTheWeek(), interfaceC3048aMo12172C, 520);
        List<String> listM273324a = C87081q.m273324a(calendarAttributes.getHeader().getWeekdays(), interfaceC3048aMo12172C, 0);
        Modifier modifierM241498f = C77028m.m241498f(modifier2, false, new C18414a(currentMonth), 1, null);
        InterfaceC3321k0 interfaceC3321k0M45819b = m45819b(listM187097c.size(), (InterfaceC87072h.b) calendarAttributes.getDayCell().getAspectRatio(), interfaceC3048aMo12172C, 0);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241498f);
        InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
        if (interfaceC3048aMo12172C.mo12178E() == null) {
            C53447i.m167447c();
        }
        interfaceC3048aMo12172C.mo12250n();
        if (interfaceC3048aMo12172C.getInserting()) {
            interfaceC3048aMo12172C.mo12213V(function0M14357a);
        } else {
            interfaceC3048aMo12172C.mo12241j();
        }
        InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M45819b, companion.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
        int i16 = i14 >> 6;
        boolean z16 = z15;
        C18417a.m45824c(calendarAttributes.getHeader(), currentMonth, listM273324a, z16, interfaceC3048aMo12172C, (i16 & 7168) | 576, 0);
        C18417a.m45823b(calendarAttributes, listM187097c, selectionState, interfaceC3048aMo12172C, (i16 & 14) | 64 | ((i14 << 3) & 896));
        interfaceC3048aMo12172C.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new C18415b(currentMonth, selectionState, calendarAttributes, dates, modifier2, z16, i14, i15));
        }
    }

    @NotNull
    /* renamed from: b */
    public static final InterfaceC3321k0 m45819b(int i14, @NotNull InterfaceC87072h.b ratio, InterfaceC3048a interfaceC3048a, int i15) {
        Intrinsics.checkNotNullParameter(ratio, "ratio");
        interfaceC3048a.mo12271u(-1736586781);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1736586781, i15, -1, "com.expediagroup.egds.components.core.composables.calendar.month.rememberStretchyMonthMeasurePolicy (EGDSStretchyMonth.kt:72)");
        }
        interfaceC3048a.mo12271u(1597694692);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = m45820c(i14, ratio);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        InterfaceC3321k0 interfaceC3321k0 = (InterfaceC3321k0) objMo12199O;
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC3321k0;
    }

    @NotNull
    /* renamed from: c */
    public static final InterfaceC3321k0 m45820c(final int i14, @NotNull final InterfaceC87072h.b ratio) {
        Intrinsics.checkNotNullParameter(ratio, "ratio");
        return new InterfaceC3321k0() { // from class: com.expediagroup.egds.components.core.composables.calendar.month.EGDSStretchyMonthKt$stretchyMonthMeasurePolicy$1

            /* compiled from: EGDSStretchyMonth.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
            @SourceDebugExtension
            /* renamed from: com.expediagroup.egds.components.core.composables.calendar.month.EGDSStretchyMonthKt$stretchyMonthMeasurePolicy$1$a */
            public static final class C18416a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

                /* renamed from: d */
                public final /* synthetic */ List<AbstractC3298c1> f56535d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C18416a(List<? extends AbstractC3298c1> list) {
                    super(1);
                    this.f56535d = list;
                }

                /* renamed from: a */
                public final void m45821a(@NotNull AbstractC3298c1.a layout) {
                    Intrinsics.checkNotNullParameter(layout, "$this$layout");
                    int i14 = 0;
                    for (AbstractC3298c1 abstractC3298c1 : this.f56535d) {
                        AbstractC3298c1.a aVar = layout;
                        AbstractC3298c1.a.m14006m(aVar, abstractC3298c1, 0, i14, 0.0f, 4, null);
                        i14 += abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
                        layout = aVar;
                    }
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
                    m45821a(aVar);
                    return Unit.f159932a;
                }
            }

            @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
            @NotNull
            /* renamed from: c */
            public final InterfaceC3324l0 mo6306c(@NotNull InterfaceC3327m0 MeasurePolicy, @NotNull List<? extends InterfaceC3318j0> measurables, long j14) {
                Intrinsics.checkNotNullParameter(MeasurePolicy, "$this$MeasurePolicy");
                Intrinsics.checkNotNullParameter(measurables, "measurables");
                if (measurables.size() != 2) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                AbstractC3298c1 abstractC3298c1Mo14089Y0 = ((InterfaceC3318j0) CollectionsKt.m123361v0(measurables)).mo14089Y0(C42753b.m134719d(j14, 0, 0, 0, 0, 11, null));
                List listM123530q = C41063f.m123530q(abstractC3298c1Mo14089Y0, measurables.get(1).mo14089Y0(C42753b.m134719d(j14, 0, 0, Math.max(C42753b.m134728m(j14) - abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), MeasurePolicy.mo6757S0(ratio.getMinHeight()) * i14), 0, 11, null)));
                Iterator it = listM123530q.iterator();
                int i15 = 0;
                while (it.hasNext()) {
                    i15 += ((AbstractC3298c1) it.next()).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
                }
                return InterfaceC3327m0.m14130T0(MeasurePolicy, C42753b.m134727l(j14), i15, null, new C18416a(listM123530q), 4, null);
            }
        };
    }
}
