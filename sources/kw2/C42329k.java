package kw2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bc3.C6361b;
import cc3.EnumC7844b;
import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18465v0;
import dc3.InterfaceC21615b;
import ea3.C24398b;
import ec3.Selection;
import fc3.DayState;
import io.ably.lib.transport.Defaults;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.time.chrono.ChronoLocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import ke.Date;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import lc3.AbstractC43620d;
import lc3.EGDSDateSelectorAttributes;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p396l2.C42759h;
import p658v0.C76975c;
import t50.TripsUIDatePickerAttributes;
import zb3.EGDSCalendarAttributes;
import zb3.EGDSCalendarDates;
import zb3.EGDSDayCellAttributes;

/* compiled from: TripsUIDatePickerAttributesVM.kt */
@Metadata(m122959d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010!\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\u00020\u000b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0010\u001a\n \u000f*\u0004\u0018\u00010\b0\b*\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0013\u001a\n \u000f*\u0004\u0018\u00010\b0\b*\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\n \u000f*\u0004\u0018\u00010\b0\b*\b\u0012\u0004\u0012\u00020\b0\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\"\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u0019*\u00020\b2\u0006\u0010\u0018\u001a\u00020\bH\u0082\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ+\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\b0\u00192\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u00192\u0006\u0010\u001d\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ+\u0010 \u001a\b\u0012\u0004\u0012\u00020\b0\u00192\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u00192\u0006\u0010\u001d\u001a\u00020\bH\u0002¢\u0006\u0004\b \u0010\u001fJ\u0019\u0010#\u001a\u00020\u000b2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0003¢\u0006\u0004\b#\u0010$R\u0014\u0010(\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010*\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010'R\u0017\u00100\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R+\u00107\u001a\u00020!2\u0006\u00101\u001a\u00020!8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b#\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R(\u0010?\u001a\b\u0012\u0004\u0012\u00020\b088\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R/\u0010\"\u001a\u0004\u0018\u00010!2\b\u00101\u001a\u0004\u0018\u00010!8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b@\u00102\u001a\u0004\bA\u00104\"\u0004\bB\u00106R\u0017\u0010H\u001a\u00020C8\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u001c\u0010L\u001a\n \u000f*\u0004\u0018\u00010I0I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u001c\u0010O\u001a\n \u000f*\u0004\u0018\u00010\b0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u001c\u0010P\u001a\n \u000f*\u0004\u0018\u00010I0I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010KR\u001c\u0010Q\u001a\n \u000f*\u0004\u0018\u00010I0I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010KR\u0017\u0010\u001c\u001a\u00020R8\u0006¢\u0006\f\n\u0004\b3\u0010S\u001a\u0004\bT\u0010UR\u0017\u0010[\u001a\u00020V8\u0006¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\u0017\u0010`\u001a\u00020\\8\u0006¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\bW\u0010_R\u0017\u0010d\u001a\u00020a8\u0006¢\u0006\f\n\u0004\b \u0010b\u001a\u0004\b]\u0010c¨\u0006e"}, m122960d2 = {"Lkw2/k;", "", "Lt50/q1;", "tripsUIDatePickerAttributes", "Ljava/time/LocalDateTime;", "localCurrentTime", "<init>", "(Lt50/q1;Ljava/time/LocalDateTime;)V", "Ljava/time/LocalDate;", "startDate", "endDate", "", "z", "(Ljava/time/LocalDate;Ljava/time/LocalDate;)V", "Lt50/q1$c;", "kotlin.jvm.PlatformType", "y", "(Lt50/q1$c;)Ljava/time/LocalDate;", "Lt50/q1$b;", "x", "(Lt50/q1$b;)Ljava/time/LocalDate;", "", "w", "(Ljava/util/Collection;)Ljava/time/LocalDate;", "date", "", "j", "(Ljava/time/LocalDate;Ljava/time/LocalDate;)Ljava/util/List;", "dates", "selectedDate", "p", "(Ljava/util/List;Ljava/time/LocalDate;)Ljava/util/List;", "o", "", "alertMessage", "d", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "maxRange", "b", "minRange", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "u", "()Z", "isSingle", "<set-?>", "Ln0/i1;", "l", "()Ljava/lang/String;", "setButtonText", "(Ljava/lang/String;)V", MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT, "", "e", "Ljava/util/List;", "s", "()Ljava/util/List;", "setInitialDates", "(Ljava/util/List;)V", "initialDates", PhoneLaunchActivity.TAG, "k", Defaults.ABLY_VERSION_PARAM, "Lbc3/b;", "g", "Lbc3/b;", "t", "()Lbc3/b;", "scroller", "Ljava/time/YearMonth;", "h", "Ljava/time/YearMonth;", "currentMonth", "i", "Ljava/time/LocalDate;", "endOfAvailableDay", "startMonth", "endMonth", "Lzb3/g;", "Lzb3/g;", "r", "()Lzb3/g;", "Llc3/a;", "m", "Llc3/a;", "q", "()Llc3/a;", "dateSelectorAttributes", "Ldc3/b;", "n", "Ldc3/b;", "()Ldc3/b;", "calculationStrategy", "Lzb3/e;", "Lzb3/e;", "()Lzb3/e;", "calendarAttributes", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kw2.k */
/* loaded from: classes2.dex */
public final class C42329k {

    /* renamed from: a, reason: from kotlin metadata */
    public final int maxRange;

    /* renamed from: b, reason: from kotlin metadata */
    public final int minRange;

    /* renamed from: c, reason: from kotlin metadata */
    public final boolean isSingle;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 buttonText;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public List<LocalDate> initialDates;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 alertMessage;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C6361b scroller;

    /* renamed from: h, reason: from kotlin metadata */
    public final YearMonth currentMonth;

    /* renamed from: i, reason: from kotlin metadata */
    public final LocalDate endOfAvailableDay;

    /* renamed from: j, reason: from kotlin metadata */
    public final YearMonth startMonth;

    /* renamed from: k, reason: from kotlin metadata */
    public final YearMonth endMonth;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final EGDSCalendarDates dates;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final EGDSDateSelectorAttributes dateSelectorAttributes;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC21615b calculationStrategy;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final EGDSCalendarAttributes calendarAttributes;

    /* compiled from: TripsUIDatePickerAttributesVM.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kw2.k$a */
    public static final class a implements Function4<InterfaceC2021k, DayState, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LocalDateTime f167934d;

        /* renamed from: e */
        public final /* synthetic */ TripsUIDatePickerAttributes f167935e;

        public a(LocalDateTime localDateTime, TripsUIDatePickerAttributes c71760q1) {
            this.f167934d = localDateTime;
            this.f167935e = c71760q1;
        }

        /* renamed from: a */
        public final void m133356a(InterfaceC2021k EGDSDayCellAttributes, DayState it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(EGDSDayCellAttributes, "$this$EGDSDayCellAttributes");
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 48) == 0) {
                i14 |= interfaceC3048a.mo12268t(it) ? 32 : 16;
            }
            if ((i14 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1851375585, i14, -1, "com.eg.shareduicomponents.trips.tripItems.menu.menuItems.changeDates.TripsUIDatePickerAttributesVM.calendarAttributes.<anonymous> (TripsUIDatePickerAttributesVM.kt:112)");
            }
            LocalDate date = it.getDate();
            LocalDateTime localDateTime = this.f167934d;
            C24398b.m72131a(it, !date.isBefore(localDateTime.minusHours(this.f167935e.getMidnightBookingOffset() != null ? r7.intValue() : 0L).toLocalDate()), null, null, interfaceC3048a, (i14 >> 3) & 14, 12);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, DayState c26981b, InterfaceC3048a interfaceC3048a, Integer num) {
            m133356a(interfaceC2021k, c26981b, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TripsUIDatePickerAttributesVM.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kw2.k$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {
        public b() {
        }

        /* renamed from: a */
        public final void m133357a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1746268219, i14, -1, "com.eg.shareduicomponents.trips.tripItems.menu.menuItems.changeDates.TripsUIDatePickerAttributesVM.dateSelectorAttributes.<anonymous> (TripsUIDatePickerAttributesVM.kt:64)");
            }
            C42329k c42329k = C42329k.this;
            c42329k.m133338d(c42329k.m133340k(), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m133357a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C42329k(@NotNull final TripsUIDatePickerAttributes tripsUIDatePickerAttributes, @NotNull final LocalDateTime localCurrentTime) {
        Intrinsics.checkNotNullParameter(tripsUIDatePickerAttributes, "tripsUIDatePickerAttributes");
        Intrinsics.checkNotNullParameter(localCurrentTime, "localCurrentTime");
        this.maxRange = tripsUIDatePickerAttributes.getMaxDateRange();
        this.minRange = tripsUIDatePickerAttributes.getMinDateRange();
        boolean zM223967k = tripsUIDatePickerAttributes.getSingleDateSelect();
        this.isSingle = zM223967k;
        this.buttonText = C53513x2.m167685f(tripsUIDatePickerAttributes.getButtonText(), null, 2, null);
        this.initialDates = new ArrayList();
        this.alertMessage = C53513x2.m167685f(null, null, 2, null);
        this.scroller = new C6361b();
        YearMonth startMonth = YearMonth.now();
        this.currentMonth = startMonth;
        LocalDate localDatePlusDays = LocalDate.now().plusDays(tripsUIDatePickerAttributes.getDaysBookableInAdvance());
        this.endOfAvailableDay = localDatePlusDays;
        this.startMonth = startMonth;
        YearMonth endMonth = YearMonth.of(localDatePlusDays.getYear(), localDatePlusDays.getMonth());
        this.endMonth = endMonth;
        Intrinsics.checkNotNullExpressionValue(startMonth, "startMonth");
        Intrinsics.checkNotNullExpressionValue(endMonth, "endMonth");
        this.dates = new EGDSCalendarDates(startMonth, endMonth, null, 4, null);
        this.dateSelectorAttributes = new EGDSDateSelectorAttributes(true, false, zM223967k, "Start Date", "End Date", (String) null, (String) null, (Function1) null, m133341l(), (AbstractC43620d) new AbstractC43620d.c(false, 1, null), (Function2) C76975c.m241306c(-1746268219, true, new b()), 224, (DefaultConstructorMarker) null);
        this.calculationStrategy = new C42326h(this);
        Object[] objArr = 0 == true ? 1 : 0;
        Object[] objArr2 = 0 == true ? 1 : 0;
        this.calendarAttributes = new EGDSCalendarAttributes(null, new EGDSDayCellAttributes(null, null, new Function1() { // from class: kw2.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C42329k.m133337i(localCurrentTime, tripsUIDatePickerAttributes, (DayState) obj));
            }
        }, objArr, objArr2, C76975c.m241306c(-1851375585, true, new a(localCurrentTime, tripsUIDatePickerAttributes)), 27, null), 0 == true ? 1 : 0, null, false, false, false, 0, 253, null);
        TripsUIDatePickerAttributes.StartDate cVarM223968l = tripsUIDatePickerAttributes.getStartDate();
        LocalDate localDateM133354y = cVarM223968l != null ? m133354y(cVarM223968l) : null;
        TripsUIDatePickerAttributes.EndDate bVarM223960d = tripsUIDatePickerAttributes.getEndDate();
        m133355z(localDateM133354y, bVarM223960d != null ? m133353x(bVarM223960d) : null);
    }

    /* renamed from: e */
    public static final Unit m133333e(C42329k c42329k, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        c42329k.m133338d(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final List m133336h(C42329k c42329k, LocalDate selectedDate, Selection currentSelection, EnumC7844b enumC7844b, boolean z14, boolean z15) {
        Intrinsics.checkNotNullParameter(selectedDate, "selectedDate");
        Intrinsics.checkNotNullParameter(currentSelection, "currentSelection");
        Intrinsics.checkNotNullParameter(enumC7844b, "<unused var>");
        c42329k.m133351v(null);
        return c42329k.isSingle ? C41062e.m123518e(selectedDate) : ((currentSelection.m72622b().size() == 1 && !currentSelection.getStartEndRangeSameDate() && selectedDate.isAfter(c42329k.m133352w(currentSelection.m72622b()))) || z14) ? (z15 || selectedDate.isBefore((ChronoLocalDate) CollectionsKt.m123361v0(currentSelection.m72622b()))) ? C41062e.m123518e(selectedDate) : c42329k.m133345p(currentSelection.m72622b(), selectedDate) : (currentSelection.m72622b().size() <= 1 || currentSelection.getStartEndRangeSameDate() || !selectedDate.isBefore((ChronoLocalDate) CollectionsKt.m123361v0(currentSelection.m72622b())) || !z15) ? C41062e.m123518e(selectedDate) : c42329k.m133344o(currentSelection.m72622b(), selectedDate);
    }

    /* renamed from: i */
    public static final boolean m133337i(LocalDateTime localDateTime, TripsUIDatePickerAttributes c71760q1, DayState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        LocalDate date = it.getDate();
        return !date.isBefore(localDateTime.minusHours(c71760q1.getMidnightBookingOffset() != null ? r3.intValue() : 0L).toLocalDate());
    }

    /* renamed from: d */
    public final void m133338d(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(53636758);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(53636758, i15, -1, "com.eg.shareduicomponents.trips.tripItems.menu.menuItems.changeDates.TripsUIDatePickerAttributesVM.AlertSection (TripsUIDatePickerAttributesVM.kt:203)");
            }
            if (str != null) {
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7421b(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 6);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
                InterfaceC3377c.Companion aVar = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = aVar.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, aVar.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, aVar.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = aVar.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, aVar.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                C18465v0.m46468a(str, new AbstractC52073a.b(null, null, C33519j.INSTANCE.m99525a(), null, 11, null), C1998d1.m7352o(companion, 0.0f, C42759h.m134762p(12), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.b.f208126f << 3) | 384, 56);
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kw2.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C42329k.m133333e(this.f167916d, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public final List<LocalDate> m133339j(LocalDate localDate, LocalDate localDate2) {
        if (Intrinsics.m123810e(localDate, localDate2)) {
            return C41062e.m123518e(localDate2);
        }
        if (localDate.isAfter(localDate2)) {
            return C41063f.m123527n();
        }
        int days = ((int) Duration.between(localDate.atStartOfDay(), localDate2.atStartOfDay()).toDays()) + 1;
        ArrayList arrayList = new ArrayList(days);
        for (int i14 = 0; i14 < days; i14++) {
            arrayList.add(localDate.plusDays(i14));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: k */
    public final String m133340k() {
        return (String) this.alertMessage.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: l */
    public final String m133341l() {
        return (String) this.buttonText.getValue();
    }

    @NotNull
    /* renamed from: m, reason: from getter */
    public final InterfaceC21615b getCalculationStrategy() {
        return this.calculationStrategy;
    }

    @NotNull
    /* renamed from: n, reason: from getter */
    public final EGDSCalendarAttributes getCalendarAttributes() {
        return this.calendarAttributes;
    }

    /* renamed from: o */
    public final List<LocalDate> m133344o(List<LocalDate> dates, LocalDate selectedDate) {
        int size = m133339j(selectedDate, (LocalDate) CollectionsKt.m123304G0(dates)).size();
        int i14 = this.maxRange;
        if (size <= i14) {
            return m133339j(selectedDate, (LocalDate) CollectionsKt.m123304G0(dates));
        }
        m133351v("Maximum " + i14 + " nights");
        LocalDate localDateMinusDays = ((LocalDate) CollectionsKt.m123304G0(dates)).minusDays((long) Math.max(this.maxRange + (-1), 0));
        Intrinsics.checkNotNullExpressionValue(localDateMinusDays, "minusDays(...)");
        return m133339j(localDateMinusDays, (LocalDate) CollectionsKt.m123304G0(dates));
    }

    /* renamed from: p */
    public final List<LocalDate> m133345p(List<LocalDate> dates, LocalDate selectedDate) {
        int size = m133339j((LocalDate) CollectionsKt.m123361v0(dates), selectedDate).size();
        int i14 = this.minRange;
        if (size < i14) {
            m133351v(" Minimum " + i14 + " nights");
            LocalDate localDate = (LocalDate) CollectionsKt.m123361v0(dates);
            LocalDate localDatePlusDays = ((LocalDate) CollectionsKt.m123361v0(dates)).plusDays((long) Math.max(this.minRange + (-1), 0));
            Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
            return m133339j(localDate, localDatePlusDays);
        }
        int i15 = this.maxRange;
        if (size <= i15) {
            return m133339j((LocalDate) CollectionsKt.m123361v0(dates), selectedDate);
        }
        m133351v(" Maximum " + i15 + " nights");
        LocalDate localDate2 = (LocalDate) CollectionsKt.m123361v0(dates);
        LocalDate localDatePlusDays2 = ((LocalDate) CollectionsKt.m123361v0(dates)).plusDays((long) Math.max(this.maxRange + (-1), 0));
        Intrinsics.checkNotNullExpressionValue(localDatePlusDays2, "plusDays(...)");
        return m133339j(localDate2, localDatePlusDays2);
    }

    @NotNull
    /* renamed from: q, reason: from getter */
    public final EGDSDateSelectorAttributes getDateSelectorAttributes() {
        return this.dateSelectorAttributes;
    }

    @NotNull
    /* renamed from: r, reason: from getter */
    public final EGDSCalendarDates getDates() {
        return this.dates;
    }

    @NotNull
    /* renamed from: s */
    public final List<LocalDate> m133348s() {
        return this.initialDates;
    }

    @NotNull
    /* renamed from: t, reason: from getter */
    public final C6361b getScroller() {
        return this.scroller;
    }

    /* renamed from: u, reason: from getter */
    public final boolean getIsSingle() {
        return this.isSingle;
    }

    /* renamed from: v */
    public final void m133351v(String str) {
        this.alertMessage.setValue(str);
    }

    /* renamed from: w */
    public final LocalDate m133352w(Collection<LocalDate> collection) {
        LocalDate localDate = (LocalDate) CollectionsKt.m123363w0(collection);
        return localDate == null ? LocalDate.MAX : localDate;
    }

    /* renamed from: x */
    public final LocalDate m133353x(TripsUIDatePickerAttributes.EndDate bVar) {
        Date dateM223972a = bVar.getDate();
        return LocalDate.of(dateM223972a.getYear(), dateM223972a.getMonth(), dateM223972a.getDay());
    }

    /* renamed from: y */
    public final LocalDate m133354y(TripsUIDatePickerAttributes.StartDate cVar) {
        Date dateM223974a = cVar.getDate();
        return LocalDate.of(dateM223974a.getYear(), dateM223974a.getMonth(), dateM223974a.getDay());
    }

    /* renamed from: z */
    public final void m133355z(LocalDate startDate, LocalDate endDate) {
        this.initialDates.clear();
        if (startDate != null) {
            this.initialDates.add(startDate);
            if (endDate != null) {
                List<LocalDate> listM133339j = m133339j(startDate, endDate);
                Intrinsics.m123813h(listM133339j, "null cannot be cast to non-null type kotlin.collections.MutableList<java.time.LocalDate>");
                this.initialDates = TypeIntrinsics.m123874c(listM133339j);
            }
        }
    }

    public /* synthetic */ C42329k(TripsUIDatePickerAttributes c71760q1, LocalDateTime localDateTime, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(c71760q1, (i14 & 2) != 0 ? LocalDateTime.now() : localDateTime);
    }
}
