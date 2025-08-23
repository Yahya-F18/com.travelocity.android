package kw2;

import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bc3.C6361b;
import cc3.EnumC7844b;
import co0.Event;
import co0.FlexibleDateSelected;
import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import java.util.Iterator;
import java.util.List;
import k50.TripsUIClickstreamAnalytics;
import ke.Date;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kw2.C42332n;
import lc3.EGDSDateSelectorAttributes;
import org.jetbrains.annotations.NotNull;
import t50.TripsUIDateSelectorAttributes;
import t50.TripsUIDateSelectorBottomContainer;
import t50.TripsUIFlexibleDateOffsetOptions;
import t50.TripsUIPillFragment;
import tz2.InterfaceC74590v;
import zb3.EGDSCalendarAttributes;
import zb3.EGDSCalendarDates;

/* compiled from: TripsUIDateSelectorAttributesVM.kt */
@Metadata(m122959d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010!\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000e\u001a\u00020\r2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0012\u001a\n \u0011*\u0004\u0018\u00010\n0\n*\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\n \u0011*\u0004\u0018\u00010\n0\n*\b\u0012\u0004\u0012\u00020\n0\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\"\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u0018*\u00020\n2\u0006\u0010\u0017\u001a\u00020\nH\u0082\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ+\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\n0\u00182\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\u00182\u0006\u0010\u001c\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ+\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\n0\u00182\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\u00182\u0006\u0010\u001c\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010\u001eJ\u0013\u0010\"\u001a\u00020!*\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J-\u0010(\u001a\u00020\r2\b\u0010%\u001a\u0004\u0018\u00010$2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u00182\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00101\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010.R\u0017\u00107\u001a\u0002028\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R+\u0010?\u001a\u00020$2\u0006\u00108\u001a\u00020$8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R(\u0010G\u001a\b\u0012\u0004\u0012\u00020\n0@8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR/\u0010K\u001a\u0004\u0018\u00010$2\b\u00108\u001a\u0004\u0018\u00010$8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bH\u0010:\u001a\u0004\bI\u0010<\"\u0004\bJ\u0010>R\u0019\u0010P\u001a\u0004\u0018\u00010L8\u0006¢\u0006\f\n\u0004\b\u0019\u0010M\u001a\u0004\bN\u0010OR/\u0010S\u001a\u0004\u0018\u00010$2\b\u00108\u001a\u0004\u0018\u00010$8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bI\u0010:\u001a\u0004\bQ\u0010<\"\u0004\bR\u0010>R\u0017\u0010X\u001a\u00020T8\u0006¢\u0006\f\n\u0004\b;\u0010U\u001a\u0004\bV\u0010WR\u001c\u0010\\\u001a\n \u0011*\u0004\u0018\u00010Y0Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u001c\u0010_\u001a\n \u0011*\u0004\u0018\u00010\n0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u001c\u0010`\u001a\n \u0011*\u0004\u0018\u00010Y0Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010[R\u001c\u0010a\u001a\n \u0011*\u0004\u0018\u00010Y0Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010[R\u0017\u0010\u001b\u001a\u00020b8\u0006¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\be\u0010fR\u0017\u0010j\u001a\u00020g8\u0006¢\u0006\f\n\u0004\be\u0010h\u001a\u0004\bc\u0010iR\u0017\u0010n\u001a\u00020k8\u0006¢\u0006\f\n\u0004\bC\u0010l\u001a\u0004\bZ\u0010mR \u0010r\u001a\u000e\u0012\u0004\u0012\u00020p\u0012\u0004\u0012\u0002020o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010qR\u0017\u0010w\u001a\u00020s8\u0006¢\u0006\f\n\u0004\bt\u0010u\u001a\u0004\b]\u0010vR\u001a\u0010P\u001a\u0004\u0018\u00010L*\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bt\u0010x¨\u0006y"}, m122960d2 = {"Lkw2/n;", "", "Ltz2/v;", "tracking", "Lt50/a2;", "tripsUIDateSelectorAttributes", "Ljava/time/LocalDateTime;", "localCurrentTime", "<init>", "(Ltz2/v;Lt50/a2;Ljava/time/LocalDateTime;)V", "Ljava/time/LocalDate;", "startDate", "endDate", "", "C", "(Ljava/time/LocalDate;Ljava/time/LocalDate;)V", "Lke/z;", "kotlin.jvm.PlatformType", "A", "(Lke/z;)Ljava/time/LocalDate;", "", "y", "(Ljava/util/Collection;)Ljava/time/LocalDate;", "date", "", "h", "(Ljava/time/LocalDate;Ljava/time/LocalDate;)Ljava/util/List;", "dates", "selectedDate", "n", "(Ljava/util/List;Ljava/time/LocalDate;)Ljava/util/List;", "m", "Lk50/c;", "Lco0/b;", "z", "(Lk50/c;)Lco0/b;", "", "selectedId", "Lt50/t2$b;", "pills", "B", "(Ljava/lang/String;Ljava/util/List;Ltz2/v;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ltz2/v;", "", "b", "I", "maxRange", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "minRange", "", "d", "Z", Defaults.ABLY_VERSION_PARAM, "()Z", "isSingle", "<set-?>", "e", "Ln0/i1;", "j", "()Ljava/lang/String;", "setButtonText", "(Ljava/lang/String;)V", MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT, "", PhoneLaunchActivity.TAG, "Ljava/util/List;", "q", "()Ljava/util/List;", "setInitialDates", "(Ljava/util/List;)V", "initialDates", "g", "i", "w", "alertMessage", "Lt50/t2;", "Lt50/t2;", "r", "()Lt50/t2;", UrlParamsAndKeys.optionsParam, "u", "x", "selectedPillId", "Lbc3/b;", "Lbc3/b;", "t", "()Lbc3/b;", "scroller", "Ljava/time/YearMonth;", "k", "Ljava/time/YearMonth;", "currentMonth", "l", "Ljava/time/LocalDate;", "endOfAvailableDay", "startMonth", "endMonth", "Lzb3/g;", "o", "Lzb3/g;", "p", "()Lzb3/g;", "Llc3/a;", "Llc3/a;", "()Llc3/a;", "dateSelectorAttributes", "Ldc3/b;", "Ldc3/b;", "()Ldc3/b;", "calculationStrategy", "Lkotlin/Function1;", "Lfc3/b;", "Lkotlin/jvm/functions/Function1;", "canClickOnDay", "Lzb3/e;", "s", "Lzb3/e;", "()Lzb3/e;", "calendarAttributes", "(Lt50/a2;)Lt50/t2;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kw2.n */
/* loaded from: classes2.dex */
public final class C42332n {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    /* renamed from: b, reason: from kotlin metadata */
    public final int maxRange;

    /* renamed from: c, reason: from kotlin metadata */
    public final int minRange;

    /* renamed from: d, reason: from kotlin metadata */
    public final boolean isSingle;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 buttonText;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public List<LocalDate> initialDates;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 alertMessage;

    /* renamed from: h, reason: from kotlin metadata */
    public final TripsUIFlexibleDateOffsetOptions options;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 selectedPillId;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final C6361b scroller;

    /* renamed from: k, reason: from kotlin metadata */
    public final YearMonth currentMonth;

    /* renamed from: l, reason: from kotlin metadata */
    public final LocalDate endOfAvailableDay;

    /* renamed from: m, reason: from kotlin metadata */
    public final YearMonth startMonth;

    /* renamed from: n, reason: from kotlin metadata */
    public final YearMonth endMonth;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final EGDSCalendarDates dates;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final EGDSDateSelectorAttributes dateSelectorAttributes;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC21615b calculationStrategy;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Function1<DayState, Boolean> canClickOnDay;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final EGDSCalendarAttributes calendarAttributes;

    /* compiled from: TripsUIDateSelectorAttributesVM.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kw2.n$a */
    public static final class a implements Function4<InterfaceC2021k, DayState, InterfaceC3048a, Integer, Unit> {
        public a() {
        }

        /* renamed from: a */
        public final void m133387a(InterfaceC2021k EGDSDayCellAttributes, DayState it, InterfaceC3048a interfaceC3048a, int i14) {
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
                C3049b.m12472S(320575869, i14, -1, "com.eg.shareduicomponents.trips.tripItems.menu.menuItems.changeDates.TripsUIDateSelectorAttributesVM.calendarAttributes.<anonymous> (TripsUIDateSelectorAttributesVM.kt:128)");
            }
            C24398b.m72131a(it, ((Boolean) C42332n.this.canClickOnDay.invoke(it)).booleanValue(), null, null, interfaceC3048a, (i14 >> 3) & 14, 12);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, DayState c26981b, InterfaceC3048a interfaceC3048a, Integer num) {
            m133387a(interfaceC2021k, c26981b, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TripsUIDateSelectorAttributesVM.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: kw2.n$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {
        public b() {
        }

        /* renamed from: h */
        public static final Unit m133389h(C42332n c42332n, String str) {
            List<TripsUIFlexibleDateOffsetOptions.PillsList> listM123527n;
            InterfaceC74590v interfaceC74590v = c42332n.tracking;
            TripsUIFlexibleDateOffsetOptions options = c42332n.getOptions();
            if (options == null || (listM123527n = options.m224042b()) == null) {
                listM123527n = C41063f.m123527n();
            }
            c42332n.m133366B(str, listM123527n, interfaceC74590v);
            c42332n.m133384x(str);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m133390g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1375525341, i14, -1, "com.eg.shareduicomponents.trips.tripItems.menu.menuItems.changeDates.TripsUIDateSelectorAttributesVM.dateSelectorAttributes.<anonymous> (TripsUIDateSelectorAttributesVM.kt:67)");
            }
            String strM133369i = C42332n.this.m133369i();
            String strM133381u = C42332n.this.m133381u();
            TripsUIFlexibleDateOffsetOptions options = C42332n.this.getOptions();
            interfaceC3048a.mo12271u(2043970766);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(C42332n.this);
            final C42332n c42332n = C42332n.this;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: kw2.o
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C42332n.b.m133389h(c42332n, (String) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C42325g.m133321l(options, null, strM133369i, strM133381u, (Function1) objMo12199O, interfaceC3048a, 0, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m133390g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C42332n(@org.jetbrains.annotations.NotNull tz2.InterfaceC74590v r22, @org.jetbrains.annotations.NotNull final t50.TripsUIDateSelectorAttributes r23, @org.jetbrains.annotations.NotNull final java.time.LocalDateTime r24) {
        /*
            Method dump skipped, instructions count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kw2.C42332n.<init>(tz2.v, t50.a2, java.time.LocalDateTime):void");
    }

    /* renamed from: f */
    public static final List m133363f(C42332n c42332n, LocalDate selectedDate, Selection currentSelection, EnumC7844b enumC7844b, boolean z14, boolean z15) {
        Intrinsics.checkNotNullParameter(selectedDate, "selectedDate");
        Intrinsics.checkNotNullParameter(currentSelection, "currentSelection");
        Intrinsics.checkNotNullParameter(enumC7844b, "<unused var>");
        c42332n.m133383w(null);
        return c42332n.isSingle ? C41062e.m123518e(selectedDate) : ((currentSelection.m72622b().size() == 1 && !currentSelection.getStartEndRangeSameDate() && selectedDate.isAfter(c42332n.m133385y(currentSelection.m72622b()))) || z14) ? (z15 || selectedDate.isBefore((ChronoLocalDate) CollectionsKt.m123361v0(currentSelection.m72622b()))) ? C41062e.m123518e(selectedDate) : c42332n.m133374n(currentSelection.m72622b(), selectedDate) : (currentSelection.m72622b().size() <= 1 || currentSelection.getStartEndRangeSameDate() || !selectedDate.isBefore((ChronoLocalDate) CollectionsKt.m123361v0(currentSelection.m72622b())) || !z15) ? C41062e.m123518e(selectedDate) : c42332n.m133373m(currentSelection.m72622b(), selectedDate);
    }

    /* renamed from: g */
    public static final boolean m133364g(LocalDateTime localDateTime, TripsUIDateSelectorAttributes c71654a2, DayState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        LocalDate date = it.getDate();
        return !date.isBefore(localDateTime.minusHours(c71654a2.getMidnightBookingOffset() != null ? r3.intValue() : 0).toLocalDate());
    }

    /* renamed from: A */
    public final LocalDate m133365A(Date date) {
        return LocalDate.of(date.getYear(), date.getMonth(), date.getDay());
    }

    /* renamed from: B */
    public final void m133366B(String selectedId, @NotNull List<TripsUIFlexibleDateOffsetOptions.PillsList> pills, @NotNull InterfaceC74590v tracking) {
        TripsUIPillFragment.SelectAnalytics cVarM224120g;
        TripsUIClickstreamAnalytics c38708cM224127a;
        Intrinsics.checkNotNullParameter(pills, "pills");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        List<TripsUIFlexibleDateOffsetOptions.PillsList> list = pills;
        ArrayList<TripsUIPillFragment> arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((TripsUIFlexibleDateOffsetOptions.PillsList) it.next()).getTripsUIPillFragment());
        }
        for (TripsUIPillFragment c71804x3 : arrayList) {
            if (Intrinsics.m123810e(c71804x3.getIdentifier(), selectedId) && (cVarM224120g = c71804x3.getSelectAnalytics()) != null && (c38708cM224127a = cVarM224120g.getTripsUIClickstreamAnalytics()) != null) {
                tracking.track(m133386z(c38708cM224127a), c38708cM224127a.getPayload());
            }
        }
    }

    /* renamed from: C */
    public final void m133367C(LocalDate startDate, LocalDate endDate) {
        if (startDate != null) {
            this.initialDates.add(startDate);
            if (endDate != null) {
                List<LocalDate> listM133368h = m133368h(startDate, endDate);
                Intrinsics.m123813h(listM133368h, "null cannot be cast to non-null type kotlin.collections.MutableList<java.time.LocalDate>");
                this.initialDates = TypeIntrinsics.m123874c(listM133368h);
            }
        }
    }

    /* renamed from: h */
    public final List<LocalDate> m133368h(LocalDate localDate, LocalDate localDate2) {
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
    /* renamed from: i */
    public final String m133369i() {
        return (String) this.alertMessage.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: j */
    public final String m133370j() {
        return (String) this.buttonText.getValue();
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final InterfaceC21615b getCalculationStrategy() {
        return this.calculationStrategy;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final EGDSCalendarAttributes getCalendarAttributes() {
        return this.calendarAttributes;
    }

    /* renamed from: m */
    public final List<LocalDate> m133373m(List<LocalDate> dates, LocalDate selectedDate) {
        int size = m133368h(selectedDate, (LocalDate) CollectionsKt.m123304G0(dates)).size();
        int i14 = this.maxRange;
        if (size <= i14) {
            return m133368h(selectedDate, (LocalDate) CollectionsKt.m123304G0(dates));
        }
        m133383w("Maximum " + i14 + " nights");
        LocalDate localDateMinusDays = ((LocalDate) CollectionsKt.m123304G0(dates)).minusDays((long) Math.max(this.maxRange + (-1), 0));
        Intrinsics.checkNotNullExpressionValue(localDateMinusDays, "minusDays(...)");
        return m133368h(localDateMinusDays, (LocalDate) CollectionsKt.m123304G0(dates));
    }

    /* renamed from: n */
    public final List<LocalDate> m133374n(List<LocalDate> dates, LocalDate selectedDate) {
        int size = m133368h((LocalDate) CollectionsKt.m123361v0(dates), selectedDate).size();
        int i14 = this.minRange;
        if (size < i14) {
            m133383w(" Minimum " + i14 + " nights");
            LocalDate localDate = (LocalDate) CollectionsKt.m123361v0(dates);
            LocalDate localDatePlusDays = ((LocalDate) CollectionsKt.m123361v0(dates)).plusDays((long) Math.max(this.minRange + (-1), 0));
            Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
            return m133368h(localDate, localDatePlusDays);
        }
        int i15 = this.maxRange;
        if (size <= i15) {
            return m133368h((LocalDate) CollectionsKt.m123361v0(dates), selectedDate);
        }
        m133383w(" Maximum " + i15 + " nights");
        LocalDate localDate2 = (LocalDate) CollectionsKt.m123361v0(dates);
        LocalDate localDatePlusDays2 = ((LocalDate) CollectionsKt.m123361v0(dates)).plusDays((long) Math.max(this.maxRange + (-1), 0));
        Intrinsics.checkNotNullExpressionValue(localDatePlusDays2, "plusDays(...)");
        return m133368h(localDate2, localDatePlusDays2);
    }

    @NotNull
    /* renamed from: o, reason: from getter */
    public final EGDSDateSelectorAttributes getDateSelectorAttributes() {
        return this.dateSelectorAttributes;
    }

    @NotNull
    /* renamed from: p, reason: from getter */
    public final EGDSCalendarDates getDates() {
        return this.dates;
    }

    @NotNull
    /* renamed from: q */
    public final List<LocalDate> m133377q() {
        return this.initialDates;
    }

    /* renamed from: r, reason: from getter */
    public final TripsUIFlexibleDateOffsetOptions getOptions() {
        return this.options;
    }

    /* renamed from: s */
    public final TripsUIFlexibleDateOffsetOptions m133379s(TripsUIDateSelectorAttributes c71654a2) {
        TripsUIDateSelectorBottomContainer c71703h2M223623a;
        TripsUIDateSelectorAttributes.BottomContainer bVarM223608b = c71654a2.getBottomContainer();
        if (bVarM223608b == null || (c71703h2M223623a = bVarM223608b.getTripsUIDateSelectorBottomContainer()) == null) {
            return null;
        }
        return c71703h2M223623a.getTripsUIFlexibleDateOffsetOptions();
    }

    @NotNull
    /* renamed from: t, reason: from getter */
    public final C6361b getScroller() {
        return this.scroller;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: u */
    public final String m133381u() {
        return (String) this.selectedPillId.getValue();
    }

    /* renamed from: v, reason: from getter */
    public final boolean getIsSingle() {
        return this.isSingle;
    }

    /* renamed from: w */
    public final void m133383w(String str) {
        this.alertMessage.setValue(str);
    }

    /* renamed from: x */
    public final void m133384x(String str) {
        this.selectedPillId.setValue(str);
    }

    /* renamed from: y */
    public final LocalDate m133385y(Collection<LocalDate> collection) {
        LocalDate localDate = (LocalDate) CollectionsKt.m123363w0(collection);
        return localDate == null ? LocalDate.MAX : localDate;
    }

    /* renamed from: z */
    public final FlexibleDateSelected m133386z(TripsUIClickstreamAnalytics c38708c) {
        return new FlexibleDateSelected(new Event(c38708c.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventType(), c38708c.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventCategory(), c38708c.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventName(), c38708c.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventVersion(), c38708c.getClickstreamEvent().getTripsUIEGClickstreamEvent().getActionLocation(), null, null, null, 224, null));
    }

    public /* synthetic */ C42332n(InterfaceC74590v interfaceC74590v, TripsUIDateSelectorAttributes c71654a2, LocalDateTime localDateTime, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC74590v, c71654a2, (i14 & 4) != 0 ? LocalDateTime.now() : localDateTime);
    }
}
