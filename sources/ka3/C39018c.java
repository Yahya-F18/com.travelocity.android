package ka3;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.calendar.month.EGDSStretchyMonthKt;
import com.expediagroup.egds.tokens.C18518c;
import ec3.InterfaceC24583d;
import gc3.EGDSCalendarNavigationAttributes;
import ik3.PagerState;
import java.time.YearMonth;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import la3.C43339d;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import zb3.EGDSCalendarAttributes;
import zb3.EGDSCalendarDates;

/* compiled from: EGDSMonthSequenceStretchy.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aY\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0017²\u0006\u000e\u0010\u0016\u001a\u00020\u00158\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Ljava/time/YearMonth;", "currentMonth", "Lzb3/e;", "calendarAttributes", "Lgc3/a;", "calendarNavigationAttributes", "Lec3/d;", "selectionState", "Landroidx/compose/foundation/ScrollState;", "scrollState", "Lzb3/g;", "dates", "", "showMonthTitleBottomSpacer", "Lik3/f;", "pagerState", "", "currentPage", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/time/YearMonth;Lzb3/e;Lgc3/a;Lec3/d;Landroidx/compose/foundation/ScrollState;Lzb3/g;ZLik3/f;ILandroidx/compose/runtime/a;II)V", "Ll2/h;", "calendarPagingWindowWidth", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ka3.c */
/* loaded from: classes7.dex */
public final class C39018c {

    /* compiled from: EGDSMonthSequenceStretchy.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/layout/w;", "layoutCoordinates", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/w;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ka3.c$a */
    public static final class a extends Lambda implements Function1<InterfaceC3348w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC42755d f151277d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<C42759h> f151278e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC42755d interfaceC42755d, InterfaceC53449i1<C42759h> interfaceC53449i1) {
            super(1);
            this.f151277d = interfaceC42755d;
            this.f151278e = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m116556a(@NotNull InterfaceC3348w layoutCoordinates) {
            Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
            C39018c.m116554c(this.f151278e, this.f151277d.mo6764w(C42769r.m134846g(layoutCoordinates.mo14052b())));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3348w interfaceC3348w) {
            m116556a(interfaceC3348w);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSMonthSequenceStretchy.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ka3.c$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ YearMonth f151279d;

        /* renamed from: e */
        public final /* synthetic */ EGDSCalendarAttributes f151280e;

        /* renamed from: f */
        public final /* synthetic */ EGDSCalendarNavigationAttributes f151281f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC24583d f151282g;

        /* renamed from: h */
        public final /* synthetic */ ScrollState f151283h;

        /* renamed from: i */
        public final /* synthetic */ EGDSCalendarDates f151284i;

        /* renamed from: j */
        public final /* synthetic */ boolean f151285j;

        /* renamed from: k */
        public final /* synthetic */ PagerState f151286k;

        /* renamed from: l */
        public final /* synthetic */ int f151287l;

        /* renamed from: m */
        public final /* synthetic */ int f151288m;

        /* renamed from: n */
        public final /* synthetic */ int f151289n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(YearMonth yearMonth, EGDSCalendarAttributes eGDSCalendarAttributes, EGDSCalendarNavigationAttributes eGDSCalendarNavigationAttributes, InterfaceC24583d interfaceC24583d, ScrollState scrollState, EGDSCalendarDates eGDSCalendarDates, boolean z14, PagerState pagerState, int i14, int i15, int i16) {
            super(2);
            this.f151279d = yearMonth;
            this.f151280e = eGDSCalendarAttributes;
            this.f151281f = eGDSCalendarNavigationAttributes;
            this.f151282g = interfaceC24583d;
            this.f151283h = scrollState;
            this.f151284i = eGDSCalendarDates;
            this.f151285j = z14;
            this.f151286k = pagerState;
            this.f151287l = i14;
            this.f151288m = i15;
            this.f151289n = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C39018c.m116552a(this.f151279d, this.f151280e, this.f151281f, this.f151282g, this.f151283h, this.f151284i, this.f151285j, this.f151286k, this.f151287l, interfaceC3048a, C53512x1.m167679a(this.f151288m | 1), this.f151289n);
        }
    }

    /* renamed from: a */
    public static final void m116552a(@NotNull YearMonth currentMonth, @NotNull EGDSCalendarAttributes eGDSCalendarAttributes, @NotNull EGDSCalendarNavigationAttributes calendarNavigationAttributes, @NotNull InterfaceC24583d interfaceC24583d, @NotNull ScrollState scrollState, @NotNull EGDSCalendarDates dates, boolean z14, @NotNull PagerState pagerState, int i14, InterfaceC3048a interfaceC3048a, int i15, int i16) {
        int i17;
        boolean z15;
        EGDSCalendarAttributes calendarAttributes = eGDSCalendarAttributes;
        Intrinsics.checkNotNullParameter(currentMonth, "currentMonth");
        Intrinsics.checkNotNullParameter(calendarAttributes, "calendarAttributes");
        Intrinsics.checkNotNullParameter(calendarNavigationAttributes, "calendarNavigationAttributes");
        InterfaceC24583d selectionState = interfaceC24583d;
        Intrinsics.checkNotNullParameter(selectionState, "selectionState");
        ScrollState scrollState2 = scrollState;
        Intrinsics.checkNotNullParameter(scrollState2, "scrollState");
        Intrinsics.checkNotNullParameter(dates, "dates");
        Intrinsics.checkNotNullParameter(pagerState, "pagerState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1167747212);
        boolean z16 = (i16 & 64) != 0 ? true : z14;
        if (C3049b.m12463J()) {
            C3049b.m12472S(1167747212, i15, -1, "com.expediagroup.egds.components.core.composables.calendarNavigation.flexCalendar.EGDSMonthSequenceStretchy (EGDSMonthSequenceStretchy.kt:43)");
        }
        interfaceC3048aMo12172C.mo12271u(-43417148);
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = C53513x2.m167685f(C42759h.m134760k(C42759h.m134762p(0)), null, 2, null);
            interfaceC3048aMo12172C.mo12187I(objMo12199O);
        }
        InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        interfaceC3048aMo12172C.mo12262r();
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g());
        int i18 = i15 >> 3;
        int iM136747b = C43339d.m136747b(calendarAttributes, m116553b(interfaceC53449i1), interfaceC3048aMo12172C, i18 & 14);
        int i19 = i15 >> 21;
        C39016a.m116543a(pagerState, i14, calendarNavigationAttributes, iM136747b, dates, interfaceC3048aMo12172C, (i19 & 14) | 32768 | (i19 & 112) | (i15 & 896));
        int i24 = iM136747b;
        InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
        InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
        Modifier.Companion companion2 = Modifier.INSTANCE;
        interfaceC3048a2.mo12271u(-43399123);
        boolean zMo12268t = interfaceC3048a2.mo12268t(interfaceC42755d);
        Object objMo12199O2 = interfaceC3048a2.mo12199O();
        if (zMo12268t || objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = new a(interfaceC42755d, interfaceC53449i1);
            interfaceC3048a2.mo12187I(objMo12199O2);
        }
        interfaceC3048a2.mo12262r();
        Modifier modifierM7571f = C2043r1.m7571f(C3343t0.m14150a(companion2, (Function1) objMo12199O2), 0.0f, 1, null);
        InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048a2, 48);
        int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM7571f);
        InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
        if (interfaceC3048a2.mo12178E() == null) {
            C53447i.m167447c();
        }
        interfaceC3048a2.mo12250n();
        if (interfaceC3048a2.getInserting()) {
            interfaceC3048a2.mo12213V(function0M14357a);
        } else {
            interfaceC3048a2.mo12241j();
        }
        InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
        C2038p1 c2038p1 = C2038p1.f10238a;
        interfaceC3048a2.mo12271u(-1417786385);
        int i25 = 0;
        while (i25 < i24) {
            interfaceC3048a2.mo12271u(-1417785342);
            if (i25 > 0) {
                C2049t1.m7612a(C2043r1.m7557A(Modifier.INSTANCE, C18518c.f60317a.m48464t0(interfaceC3048a2, C18518c.f60318b)), interfaceC3048a2, 0);
            }
            interfaceC3048a2.mo12262r();
            if (i25 < calendarNavigationAttributes.getMonthCount()) {
                interfaceC3048a2.mo12271u(-1001464909);
                InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
                ScrollState scrollState3 = scrollState2;
                i17 = i24;
                Modifier modifierM15206a = C3519q2.m15206a(ScrollKt.m6667f(InterfaceC2035o1.m7538e(c2038p1, C2043r1.m7569d(Modifier.INSTANCE, 0.0f, 1, null), 0.5f, false, 2, null), scrollState3, false, null, false, 14, null), "CalendarNavigation_MonthTag-" + currentMonth + FlightsConstants.MINUS_OPERATOR + i25);
                YearMonth yearMonthPlusMonths = ((YearMonth) CollectionsKt.m123361v0(dates.m273300a())).plusMonths((long) i25);
                Intrinsics.m123812g(yearMonthPlusMonths);
                z15 = z16;
                EGDSStretchyMonthKt.m45818a(yearMonthPlusMonths, selectionState, calendarAttributes, dates, modifierM15206a, z15, interfaceC3048a3, ((i15 >> 6) & 112) | 4104 | ((i15 << 3) & 896) | (i18 & 458752), 0);
                interfaceC3048a2 = interfaceC3048a3;
                interfaceC3048a2.mo12262r();
            } else {
                i17 = i24;
                z15 = z16;
                interfaceC3048a2.mo12271u(-1000856720);
                C2049t1.m7612a(C2043r1.m7569d(InterfaceC2035o1.m7538e(c2038p1, Modifier.INSTANCE, 0.5f, false, 2, null), 0.0f, 1, null), interfaceC3048a2, 0);
                interfaceC3048a2.mo12262r();
            }
            i25++;
            calendarAttributes = eGDSCalendarAttributes;
            selectionState = interfaceC24583d;
            z16 = z15;
            i24 = i17;
            scrollState2 = scrollState;
        }
        boolean z17 = z16;
        interfaceC3048a2.mo12262r();
        interfaceC3048a2.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(currentMonth, eGDSCalendarAttributes, calendarNavigationAttributes, interfaceC24583d, scrollState, dates, z17, pagerState, i14, i15, i16));
        }
    }

    /* renamed from: b */
    public static final float m116553b(InterfaceC53449i1<C42759h> interfaceC53449i1) {
        return interfaceC53449i1.getValue().m134769v();
    }

    /* renamed from: c */
    public static final void m116554c(InterfaceC53449i1<C42759h> interfaceC53449i1, float f14) {
        interfaceC53449i1.setValue(C42759h.m134760k(f14));
    }
}
