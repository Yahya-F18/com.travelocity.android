package ia3;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.C3274k;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3303e0;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.FigureElement;
import ea3.C24397a;
import ec3.InterfaceC24583d;
import fc3.InterfaceC26980a;
import fc3.Week;
import java.time.LocalDate;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import zb3.EGDSCalendarAttributes;
import zb3.InterfaceC87072h;

/* compiled from: WeekContent.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a=\u0010\f\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\f\u0010\r\u001a%\u0010\u000e\u001a\u00020\u000b*\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001b\u0010\u0012\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0018²\u0006\f\u0010\u0017\u001a\u00020\u00148\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/foundation/layout/q;", "Lfc3/c;", "week", "Ljava/time/LocalDate;", "firstDayOfDaysGrid", "Lec3/d;", "selectionState", "Landroidx/compose/ui/Modifier;", "modifier", "Lzb3/e;", "calendarAttributes", "", "b", "(Landroidx/compose/foundation/layout/q;Lfc3/c;Ljava/time/LocalDate;Lec3/d;Landroidx/compose/ui/Modifier;Lzb3/e;Landroidx/compose/runtime/a;II)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/layout/q;Landroidx/compose/ui/Modifier;Lzb3/e;Landroidx/compose/runtime/a;II)V", "Lzb3/h$a;", FigureElement.JSON_PROPERTY_RATIO, PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/Modifier;Lzb3/h$a;)Landroidx/compose/ui/Modifier;", "", "e", "(Lfc3/c;Lec3/d;)F", "weekZIndex", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ia3.b */
/* loaded from: classes7.dex */
public final class C33974b {

    /* compiled from: WeekContent.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ia3.b$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2039q f128859d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f128860e;

        /* renamed from: f */
        public final /* synthetic */ EGDSCalendarAttributes f128861f;

        /* renamed from: g */
        public final /* synthetic */ int f128862g;

        /* renamed from: h */
        public final /* synthetic */ int f128863h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC2039q interfaceC2039q, Modifier modifier, EGDSCalendarAttributes eGDSCalendarAttributes, int i14, int i15) {
            super(2);
            this.f128859d = interfaceC2039q;
            this.f128860e = modifier;
            this.f128861f = eGDSCalendarAttributes;
            this.f128862g = i14;
            this.f128863h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C33974b.m101083a(this.f128859d, this.f128860e, this.f128861f, interfaceC3048a, C53512x1.m167679a(this.f128862g | 1), this.f128863h);
        }
    }

    /* compiled from: WeekContent.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ia3.b$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2039q f128864d;

        /* renamed from: e */
        public final /* synthetic */ Week f128865e;

        /* renamed from: f */
        public final /* synthetic */ LocalDate f128866f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC24583d f128867g;

        /* renamed from: h */
        public final /* synthetic */ Modifier f128868h;

        /* renamed from: i */
        public final /* synthetic */ EGDSCalendarAttributes f128869i;

        /* renamed from: j */
        public final /* synthetic */ int f128870j;

        /* renamed from: k */
        public final /* synthetic */ int f128871k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC2039q interfaceC2039q, Week week, LocalDate localDate, InterfaceC24583d interfaceC24583d, Modifier modifier, EGDSCalendarAttributes eGDSCalendarAttributes, int i14, int i15) {
            super(2);
            this.f128864d = interfaceC2039q;
            this.f128865e = week;
            this.f128866f = localDate;
            this.f128867g = interfaceC24583d;
            this.f128868h = modifier;
            this.f128869i = eGDSCalendarAttributes;
            this.f128870j = i14;
            this.f128871k = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C33974b.m101084b(this.f128864d, this.f128865e, this.f128866f, this.f128867g, this.f128868h, this.f128869i, interfaceC3048a, C53512x1.m167679a(this.f128870j | 1), this.f128871k);
        }
    }

    /* compiled from: WeekContent.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Float;"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ia3.b$c */
    public static final class c extends Lambda implements Function0<Float> {

        /* renamed from: d */
        public final /* synthetic */ Week f128872d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC24583d f128873e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Week week, InterfaceC24583d interfaceC24583d) {
            super(0);
            this.f128872d = week;
            this.f128873e = interfaceC24583d;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Float invoke() {
            return Float.valueOf(C33974b.m101087e(this.f128872d, this.f128873e));
        }
    }

    /* compiled from: WeekContent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/j0;", "measurable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ia3.b$d */
    public static final class d extends Lambda implements Function3<InterfaceC3327m0, InterfaceC3318j0, C42753b, InterfaceC3324l0> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC87072h.a f128874d;

        /* compiled from: WeekContent.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: ia3.b$d$a */
        public static final class a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

            /* renamed from: d */
            public final /* synthetic */ AbstractC3298c1 f128875d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AbstractC3298c1 abstractC3298c1) {
                super(1);
                this.f128875d = abstractC3298c1;
            }

            /* renamed from: a */
            public final void m101090a(@NotNull AbstractC3298c1.a layout) {
                Intrinsics.checkNotNullParameter(layout, "$this$layout");
                AbstractC3298c1.a.m14006m(layout, this.f128875d, 0, 0, 0.0f, 4, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
                m101090a(aVar);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC87072h.a aVar) {
            super(3);
            this.f128874d = aVar;
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC3324l0 m101089a(@NotNull InterfaceC3327m0 layout, @NotNull InterfaceC3318j0 measurable, long j14) {
            Intrinsics.checkNotNullParameter(layout, "$this$layout");
            Intrinsics.checkNotNullParameter(measurable, "measurable");
            int iMax = (int) Math.max(C42753b.m134727l(j14) / 7.0f, layout.mo6765w1(this.f128874d.getMinHeight()));
            AbstractC3298c1 abstractC3298c1Mo14089Y0 = measurable.mo14089Y0(C42753b.m134719d(j14, 0, 0, iMax, iMax, 3, null));
            return InterfaceC3327m0.m14130T0(layout, abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new a(abstractC3298c1Mo14089Y0), 4, null);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ InterfaceC3324l0 invoke(InterfaceC3327m0 interfaceC3327m0, InterfaceC3318j0 interfaceC3318j0, C42753b c42753b) {
            return m101089a(interfaceC3327m0, interfaceC3318j0, c42753b.getValue());
        }
    }

    /* renamed from: a */
    public static final void m101083a(@NotNull InterfaceC2039q interfaceC2039q, Modifier modifier, @NotNull EGDSCalendarAttributes calendarAttributes, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        InterfaceC2039q interfaceC2039q2;
        Modifier modifierM101088f;
        Intrinsics.checkNotNullParameter(interfaceC2039q, "<this>");
        Intrinsics.checkNotNullParameter(calendarAttributes, "calendarAttributes");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2024465901);
        if ((Integer.MIN_VALUE & i15) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(interfaceC2039q) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 2) != 0) {
            i16 |= 384;
        } else if ((i14 & 896) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(calendarAttributes) ? 256 : 128;
        }
        if ((i16 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC2039q2 = interfaceC2039q;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2024465901, i16, -1, "com.expediagroup.egds.components.core.composables.calendar.week.PadWeek (WeekContent.kt:68)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(C3519q2.m15206a(modifier, "PadWeek"), 0.0f, 1, null);
            InterfaceC87072h aspectRatio = calendarAttributes.getDayCell().getAspectRatio();
            if (aspectRatio instanceof InterfaceC87072h.b) {
                interfaceC2039q2 = interfaceC2039q;
                modifierM101088f = C2043r1.m7573h(InterfaceC2039q.m7546b(interfaceC2039q2, modifierM7573h, 1.0f, false, 2, null), 0.0f, 1, null);
            } else {
                interfaceC2039q2 = interfaceC2039q;
                if (!(aspectRatio instanceof InterfaceC87072h.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                modifierM101088f = m101088f(C2043r1.m7573h(modifierM7573h, 0.0f, 1, null), (InterfaceC87072h.a) aspectRatio);
            }
            BoxKt.m7200a(modifierM101088f, interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new a(interfaceC2039q2, modifier2, calendarAttributes, i14, i15));
        }
    }

    /* renamed from: b */
    public static final void m101084b(@NotNull InterfaceC2039q interfaceC2039q, @NotNull Week week, @NotNull LocalDate localDate, @NotNull InterfaceC24583d interfaceC24583d, Modifier modifier, @NotNull EGDSCalendarAttributes eGDSCalendarAttributes, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Modifier modifierM101088f;
        InterfaceC24583d selectionState = interfaceC24583d;
        Intrinsics.checkNotNullParameter(interfaceC2039q, "<this>");
        Intrinsics.checkNotNullParameter(week, "week");
        LocalDate firstDayOfDaysGrid = localDate;
        Intrinsics.checkNotNullParameter(firstDayOfDaysGrid, "firstDayOfDaysGrid");
        Intrinsics.checkNotNullParameter(selectionState, "selectionState");
        EGDSCalendarAttributes calendarAttributes = eGDSCalendarAttributes;
        Intrinsics.checkNotNullParameter(calendarAttributes, "calendarAttributes");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-152246287);
        Modifier modifier2 = (i15 & 8) != 0 ? Modifier.INSTANCE : modifier;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-152246287, i14, -1, "com.expediagroup.egds.components.core.composables.calendar.week.WeekContent (WeekContent.kt:31)");
        }
        interfaceC3048aMo12172C.mo12271u(-1386662435);
        boolean z14 = ((((i14 & 112) ^ 48) > 32 && interfaceC3048aMo12172C.mo12268t(week)) || (i14 & 48) == 32) | ((((i14 & 7168) ^ 3072) > 2048 && interfaceC3048aMo12172C.mo12268t(selectionState)) || (i14 & 3072) == 2048);
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = C53493s2.m167617d(new c(week, selectionState));
            interfaceC3048aMo12172C.mo12187I(objMo12199O);
        }
        interfaceC3048aMo12172C.mo12262r();
        Modifier modifierM13892a = C3274k.m13892a(C3519q2.m15206a(modifier2, "Week"), m101085c((InterfaceC53426d3) objMo12199O));
        InterfaceC87072h aspectRatio = calendarAttributes.getDayCell().getAspectRatio();
        if (aspectRatio instanceof InterfaceC87072h.b) {
            modifierM101088f = C2043r1.m7573h(InterfaceC2039q.m7546b(interfaceC2039q, modifierM13892a, 1.0f, false, 2, null), 0.0f, 1, null);
        } else {
            if (!(aspectRatio instanceof InterfaceC87072h.a)) {
                throw new NoWhenBranchMatchedException();
            }
            modifierM101088f = m101088f(C2043r1.m7573h(modifierM13892a, 0.0f, 1, null), (InterfaceC87072h.a) aspectRatio);
        }
        InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(week.getIsFirstWeekOfTheMonth() ? C2008g.f10113a.m7422c() : C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM101088f);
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
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
        C2038p1 c2038p1 = C2038p1.f10238a;
        interfaceC3048aMo12172C.mo12271u(1901535223);
        int i16 = 0;
        for (Object obj : week.m80095a()) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                C41063f.m123537x();
            }
            InterfaceC24583d interfaceC24583d2 = selectionState;
            C24397a.m72112a((InterfaceC26980a) obj, i16, interfaceC24583d2, calendarAttributes, firstDayOfDaysGrid, interfaceC3048aMo12172C, ((i14 >> 3) & 896) | 32768 | ((i14 >> 6) & 7168));
            firstDayOfDaysGrid = localDate;
            selectionState = interfaceC24583d;
            calendarAttributes = eGDSCalendarAttributes;
            i16 = i17;
        }
        interfaceC3048aMo12172C.mo12262r();
        interfaceC3048aMo12172C.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(interfaceC2039q, week, localDate, interfaceC24583d, modifier2, eGDSCalendarAttributes, i14, i15));
        }
    }

    /* renamed from: c */
    public static final float m101085c(InterfaceC53426d3<Float> interfaceC53426d3) {
        return interfaceC53426d3.getValue().floatValue();
    }

    /* renamed from: e */
    public static final float m101087e(Week week, InterfaceC24583d interfaceC24583d) {
        List<InterfaceC26980a> listM80095a = week.m80095a();
        if ((listM80095a instanceof Collection) && listM80095a.isEmpty()) {
            return 0.0f;
        }
        Iterator<T> it = listM80095a.iterator();
        while (it.hasNext()) {
            if (interfaceC24583d.mo72599a(((InterfaceC26980a) it.next()).getDate())) {
                return interfaceC24583d.getSelection().getStartEndRangeSameDate() ? 1.0f : 0.0f;
            }
        }
        return 0.0f;
    }

    /* renamed from: f */
    public static final Modifier m101088f(Modifier modifier, InterfaceC87072h.a aVar) {
        return C3303e0.m14041a(modifier, new d(aVar));
    }
}
