package com.expediagroup.egds.components.core.composables.calendar.month;

import androidx.compose.animation.C1811f;
import androidx.compose.animation.InterfaceC1813g;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import ec3.InterfaceC24583d;
import fc3.InterfaceC26980a;
import fc3.Week;
import ga3.C29210b;
import hb3.C31806c;
import ia3.C33973a;
import ia3.C33974b;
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
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import nb3.C53925a;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pb3.C59849b;
import zb3.C87081q;
import zb3.EGDSCalendarAttributes;
import zb3.EGDSCalendarDates;
import zb3.EGDSCalendarMonthTitleAttributes;
import zb3.EGDSMonthHeaderAttributes;
import zb3.InterfaceC87072h;

/* compiled from: EGDSSquareMonth.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aC\u0010\r\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a7\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001a-\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00112\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0013\u0010\u001b\u001a\u00020\u001a*\u00020\u0002H\u0001¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Ljava/time/YearMonth;", "currentMonth", "Lzb3/e;", "calendarAttributes", "Lec3/d;", "selectionState", "Lzb3/g;", "dates", "Landroidx/compose/ui/Modifier;", "modifier", "", "showMonthTitleBottomSpacer", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/time/YearMonth;Lzb3/e;Lec3/d;Lzb3/g;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/a;II)V", "Lzb3/p;", "monthHeaderAttributes", "", "", "daysOfWeek", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lzb3/p;Ljava/time/YearMonth;Ljava/util/List;ZLandroidx/compose/runtime/a;II)V", "Lfc3/c;", "weeks", "b", "(Lzb3/e;Ljava/util/List;Lec3/d;Landroidx/compose/runtime/a;I)V", "Ll2/h;", "d", "(Lzb3/e;Landroidx/compose/runtime/a;I)F", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.expediagroup.egds.components.core.composables.calendar.month.a */
/* loaded from: classes7.dex */
public final class C18417a {

    /* compiled from: EGDSSquareMonth.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.calendar.month.a$a */
    public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ YearMonth f56536d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(YearMonth yearMonth) {
            super(1);
            this.f56536d = yearMonth;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C53925a.f216176a.m168937g(semantics, this.f56536d);
            C77035t.m241666u0(semantics, "Month");
            C77035t.m241598D0(semantics, true);
        }
    }

    /* compiled from: EGDSSquareMonth.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.calendar.month.a$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ YearMonth f56537d;

        /* renamed from: e */
        public final /* synthetic */ EGDSCalendarAttributes f56538e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC24583d f56539f;

        /* renamed from: g */
        public final /* synthetic */ EGDSCalendarDates f56540g;

        /* renamed from: h */
        public final /* synthetic */ Modifier f56541h;

        /* renamed from: i */
        public final /* synthetic */ boolean f56542i;

        /* renamed from: j */
        public final /* synthetic */ int f56543j;

        /* renamed from: k */
        public final /* synthetic */ int f56544k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(YearMonth yearMonth, EGDSCalendarAttributes eGDSCalendarAttributes, InterfaceC24583d interfaceC24583d, EGDSCalendarDates eGDSCalendarDates, Modifier modifier, boolean z14, int i14, int i15) {
            super(2);
            this.f56537d = yearMonth;
            this.f56538e = eGDSCalendarAttributes;
            this.f56539f = interfaceC24583d;
            this.f56540g = eGDSCalendarDates;
            this.f56541h = modifier;
            this.f56542i = z14;
            this.f56543j = i14;
            this.f56544k = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18417a.m45822a(this.f56537d, this.f56538e, this.f56539f, this.f56540g, this.f56541h, this.f56542i, interfaceC3048a, C53512x1.m167679a(this.f56543j | 1), this.f56544k);
        }
    }

    /* compiled from: EGDSSquareMonth.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.calendar.month.a$c */
    public static final class c extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final c f56545d = new c();

        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241666u0(semantics, "DaysGrid");
        }
    }

    /* compiled from: EGDSSquareMonth.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.calendar.month.a$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSCalendarAttributes f56546d;

        /* renamed from: e */
        public final /* synthetic */ List<Week> f56547e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC24583d f56548f;

        /* renamed from: g */
        public final /* synthetic */ int f56549g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(EGDSCalendarAttributes eGDSCalendarAttributes, List<Week> list, InterfaceC24583d interfaceC24583d, int i14) {
            super(2);
            this.f56546d = eGDSCalendarAttributes;
            this.f56547e = list;
            this.f56548f = interfaceC24583d;
            this.f56549g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18417a.m45823b(this.f56546d, this.f56547e, this.f56548f, interfaceC3048a, C53512x1.m167679a(this.f56549g | 1));
        }
    }

    /* compiled from: EGDSSquareMonth.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/animation/g;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/animation/g;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.calendar.month.a$e */
    public static final class e extends Lambda implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ YearMonth f56550d;

        /* renamed from: e */
        public final /* synthetic */ EGDSCalendarMonthTitleAttributes f56551e;

        /* renamed from: f */
        public final /* synthetic */ boolean f56552f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(YearMonth yearMonth, EGDSCalendarMonthTitleAttributes eGDSCalendarMonthTitleAttributes, boolean z14) {
            super(3);
            this.f56550d = yearMonth;
            this.f56551e = eGDSCalendarMonthTitleAttributes;
            this.f56552f = z14;
        }

        /* renamed from: a */
        public final void m45826a(@NotNull InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-367935241, i14, -1, "com.expediagroup.egds.components.core.composables.calendar.month.MonthHeader.<anonymous>.<anonymous> (EGDSSquareMonth.kt:97)");
            }
            C29210b.m86911a(this.f56550d, this.f56551e, null, false, this.f56552f, interfaceC3048a, 8, 12);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) {
            m45826a(interfaceC1813g, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSSquareMonth.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.calendar.month.a$f */
    public static final class f extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final f f56553d = new f();

        public f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241675z(semantics);
        }
    }

    /* compiled from: EGDSSquareMonth.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.calendar.month.a$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSMonthHeaderAttributes f56554d;

        /* renamed from: e */
        public final /* synthetic */ YearMonth f56555e;

        /* renamed from: f */
        public final /* synthetic */ List<String> f56556f;

        /* renamed from: g */
        public final /* synthetic */ boolean f56557g;

        /* renamed from: h */
        public final /* synthetic */ int f56558h;

        /* renamed from: i */
        public final /* synthetic */ int f56559i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(EGDSMonthHeaderAttributes eGDSMonthHeaderAttributes, YearMonth yearMonth, List<String> list, boolean z14, int i14, int i15) {
            super(2);
            this.f56554d = eGDSMonthHeaderAttributes;
            this.f56555e = yearMonth;
            this.f56556f = list;
            this.f56557g = z14;
            this.f56558h = i14;
            this.f56559i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18417a.m45824c(this.f56554d, this.f56555e, this.f56556f, this.f56557g, interfaceC3048a, C53512x1.m167679a(this.f56558h | 1), this.f56559i);
        }
    }

    /* renamed from: a */
    public static final void m45822a(@NotNull YearMonth currentMonth, @NotNull EGDSCalendarAttributes calendarAttributes, @NotNull InterfaceC24583d selectionState, @NotNull EGDSCalendarDates dates, Modifier modifier, boolean z14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(currentMonth, "currentMonth");
        Intrinsics.checkNotNullParameter(calendarAttributes, "calendarAttributes");
        Intrinsics.checkNotNullParameter(selectionState, "selectionState");
        Intrinsics.checkNotNullParameter(dates, "dates");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1223294153);
        Modifier modifier2 = (i15 & 16) != 0 ? Modifier.INSTANCE : modifier;
        boolean z15 = (i15 & 32) != 0 ? true : z14;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1223294153, i14, -1, "com.expediagroup.egds.components.core.composables.calendar.month.EGDSSquareMonth (EGDSSquareMonth.kt:48)");
        }
        if (calendarAttributes.getDayCell().getAspectRatio() instanceof InterfaceC87072h.b) {
            throw new IllegalArgumentException("EGDSStretchyMonth should be used for Stretchy aspect ratio");
        }
        List<Week> listM187097c = C59849b.m187097c(currentMonth, calendarAttributes.getShowSiblingsMonths(), dates.getToday(), calendarAttributes.getHeader().getWeekdays().getFirstDayOfTheWeek(), interfaceC3048aMo12172C, 520);
        List<String> listM273324a = C87081q.m273324a(calendarAttributes.getHeader().getWeekdays(), interfaceC3048aMo12172C, 0);
        Modifier modifierM241498f = C77028m.m241498f(modifier2, false, new a(currentMonth), 1, null);
        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
        C2044s c2044s = C2044s.f10280a;
        boolean z16 = z15;
        m45824c(calendarAttributes.getHeader(), currentMonth, listM273324a, z16, interfaceC3048aMo12172C, ((i14 >> 6) & 7168) | 576, 0);
        m45823b(calendarAttributes, listM187097c, selectionState, interfaceC3048aMo12172C, ((i14 >> 3) & 14) | 64 | (i14 & 896));
        interfaceC3048aMo12172C.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(currentMonth, calendarAttributes, selectionState, dates, modifier2, z16, i14, i15));
        }
    }

    /* renamed from: b */
    public static final void m45823b(@NotNull EGDSCalendarAttributes calendarAttributes, @NotNull List<Week> weeks, @NotNull InterfaceC24583d selectionState, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(calendarAttributes, "calendarAttributes");
        Intrinsics.checkNotNullParameter(weeks, "weeks");
        Intrinsics.checkNotNullParameter(selectionState, "selectionState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1573789818);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1573789818, i14, -1, "com.expediagroup.egds.components.core.composables.calendar.month.MonthDaysGrid (EGDSSquareMonth.kt:126)");
        }
        Modifier modifierM241497e = C77028m.m241497e(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), true, c.f56545d);
        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(m45825d(calendarAttributes, interfaceC3048aMo12172C, i14 & 14)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241497e);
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
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
        C2044s c2044s = C2044s.f10280a;
        interfaceC3048aMo12172C.mo12271u(1738582322);
        Iterator<T> it = weeks.iterator();
        while (it.hasNext()) {
            EGDSCalendarAttributes eGDSCalendarAttributes = calendarAttributes;
            InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
            InterfaceC24583d interfaceC24583d = selectionState;
            C33974b.m101084b(c2044s, (Week) it.next(), ((InterfaceC26980a) CollectionsKt.m123361v0(((Week) CollectionsKt.m123361v0(weeks)).m80095a())).getDate(), interfaceC24583d, null, eGDSCalendarAttributes, interfaceC3048a2, ((i14 << 3) & 7168) | 518 | ((i14 << 15) & 458752), 8);
            selectionState = interfaceC24583d;
            calendarAttributes = eGDSCalendarAttributes;
            interfaceC3048aMo12172C = interfaceC3048a2;
        }
        EGDSCalendarAttributes eGDSCalendarAttributes2 = calendarAttributes;
        InterfaceC24583d interfaceC24583d2 = selectionState;
        interfaceC3048aMo12172C.mo12262r();
        interfaceC3048aMo12172C.mo12271u(1738591161);
        if (eGDSCalendarAttributes2.getShowPadWeeks()) {
            int size = 6 - weeks.size();
            for (int i15 = 0; i15 < size; i15++) {
                C33974b.m101083a(c2044s, null, eGDSCalendarAttributes2, interfaceC3048aMo12172C, 6 | ((i14 << 6) & 896), 1);
            }
        }
        interfaceC3048aMo12172C.mo12262r();
        interfaceC3048aMo12172C.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new d(eGDSCalendarAttributes2, weeks, interfaceC24583d2, i14));
        }
    }

    /* renamed from: c */
    public static final void m45824c(@NotNull EGDSMonthHeaderAttributes monthHeaderAttributes, @NotNull YearMonth currentMonth, @NotNull List<String> daysOfWeek, boolean z14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(monthHeaderAttributes, "monthHeaderAttributes");
        Intrinsics.checkNotNullParameter(currentMonth, "currentMonth");
        Intrinsics.checkNotNullParameter(daysOfWeek, "daysOfWeek");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2145960837);
        boolean z15 = (i15 & 8) != 0 ? true : z14;
        if (C3049b.m12463J()) {
            C3049b.m12472S(2145960837, i14, -1, "com.expediagroup.egds.components.core.composables.calendar.month.MonthHeader (EGDSSquareMonth.kt:92)");
        }
        Modifier.Companion companion = Modifier.INSTANCE;
        C2008g.m mVarM7427h = C2008g.f10113a.m7427h();
        InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
        InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
        C2044s c2044s = C2044s.f10280a;
        C31806c.m94381a(interfaceC3048aMo12172C, 0);
        EGDSCalendarMonthTitleAttributes monthTitle = monthHeaderAttributes.getMonthTitle();
        C1811f.m6364d(c2044s, monthTitle.getIsVisible(), null, null, null, null, C76975c.m241308e(-367935241, true, new e(currentMonth, monthTitle, z15), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572870, 30);
        Modifier modifierM7561E = C2043r1.m7561E(C2043r1.m7573h(companion, 0.0f, 1, null), null, false, 3, null);
        InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
        int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
        Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7561E);
        Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
        if (interfaceC3048aMo12172C.mo12178E() == null) {
            C53447i.m167447c();
        }
        interfaceC3048aMo12172C.mo12250n();
        if (interfaceC3048aMo12172C.getInserting()) {
            interfaceC3048aMo12172C.mo12213V(function0M14357a2);
        } else {
            interfaceC3048aMo12172C.mo12241j();
        }
        InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
        C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion3.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
        if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
            interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
            interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
        }
        C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
        C2024l c2024l = C2024l.f10204a;
        C33973a.m101082a(daysOfWeek, C77028m.m241497e(companion, true, f.f56553d), interfaceC3048aMo12172C, 8, 0);
        interfaceC3048aMo12172C.mo12244l();
        C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48448r0(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new g(monthHeaderAttributes, currentMonth, daysOfWeek, z15, i14, i15));
        }
    }

    /* renamed from: d */
    public static final float m45825d(@NotNull EGDSCalendarAttributes eGDSCalendarAttributes, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(eGDSCalendarAttributes, "<this>");
        interfaceC3048a.mo12271u(1992063008);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1992063008, i14, -1, "com.expediagroup.egds.components.core.composables.calendar.month.spacingBetweenWeeks (EGDSSquareMonth.kt:152)");
        }
        float fM134762p = eGDSCalendarAttributes.getShowGridlines() ? C42759h.m134762p(0) : C18518c.f60317a.m48469t5(interfaceC3048a, C18518c.f60318b);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM134762p;
    }
}
