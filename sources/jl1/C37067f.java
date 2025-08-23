package jl1;

import android.content.res.Resources;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import ec3.InterfaceC24583d;
import ec3.Selection;
import fc3.DayState;
import j10.EGDSOpenDatePickerActionFragment;
import j10.EGDSSingleDatePickerFragment;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.Date;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lc3.AbstractC43620d;
import lc3.EGDSDateSelectorAttributes;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import q10.SearchFormClientSideAnalyticsFragment;
import s72.C68042r;
import tz2.InterfaceC74590v;
import zb3.EGDSCalendarAttributes;
import zb3.EGDSCalendarDates;
import zb3.EGDSCalendarWeekdaysAttributes;
import zb3.EGDSDayCellAttributes;
import zb3.EGDSMonthHeaderAttributes;
import zb3.EnumC87076l;

/* compiled from: BookingLodgingCalendarDatesVM.kt */
@Metadata(m122959d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 n2\u00020\u0001:\u0001oB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\fJ\r\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\fJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\fJ\u0017\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\n¢\u0006\u0004\b\u001c\u0010\fJ\u0015\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u0013\u0010\"\u001a\u00020!*\u00020\u0017H\u0002¢\u0006\u0004\b\"\u0010#J\u0011\u0010$\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b$\u0010%J\u0011\u0010&\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b&\u0010%J\u0017\u0010)\u001a\u00020\n2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\nH\u0002¢\u0006\u0004\b+\u0010\fJ\u000f\u0010,\u001a\u00020\nH\u0002¢\u0006\u0004\b,\u0010\fJ\u000f\u0010-\u001a\u00020\nH\u0002¢\u0006\u0004\b-\u0010\fJ#\u0010/\u001a\u00020\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010.\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b/\u00100R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00108\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00104R/\u0010A\u001a\u0004\u0018\u0001092\b\u0010:\u001a\u0004\u0018\u0001098B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001b\u0010G\u001a\u00020B8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u001d\u0010M\u001a\b\u0012\u0004\u0012\u00020I0H8\u0006¢\u0006\f\n\u0004\bJ\u0010<\u001a\u0004\bK\u0010LR\u001d\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00040H8\u0006¢\u0006\f\n\u0004\bN\u0010<\u001a\u0004\bO\u0010LR/\u0010V\u001a\u0004\u0018\u00010\u00172\b\u0010:\u001a\u0004\u0018\u00010\u00178F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bQ\u0010<\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR/\u0010Z\u001a\u0004\u0018\u00010\u00172\b\u0010:\u001a\u0004\u0018\u00010\u00178F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bW\u0010<\u001a\u0004\bX\u0010S\"\u0004\bY\u0010UR+\u0010`\u001a\u00020\u00042\u0006\u0010:\u001a\u00020\u00048F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b[\u0010<\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R$\u0010g\u001a\u00020a2\u0006\u0010b\u001a\u00020a8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\be\u0010fR\u0017\u0010m\u001a\u00020h8\u0006¢\u0006\f\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l¨\u0006p"}, m122960d2 = {"Ljl1/f;", "Landroidx/lifecycle/d1;", "Lj10/u;", "datePicker", "", "isSingle", "Ltz2/v;", "tracking", "<init>", "(Lj10/u;ZLtz2/v;)V", "", "G3", "()V", "I3", "H3", "Lzb3/e;", "t3", "()Lzb3/e;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "K3", "(I)V", "M3", "Ljava/time/LocalDate;", "startDate", "Lj10/q$b;", "E3", "(Ljava/time/LocalDate;)Lj10/q$b;", "J3", "Lec3/c;", "newSelection", "L3", "(Lec3/c;)V", "Lke/z;", "R3", "(Ljava/time/LocalDate;)Lke/z;", "A3", "()Lke/z;", "F3", "Lq10/u1;", "analytics", "S3", "(Lq10/u1;)V", "T3", "U3", "V3", "endDate", "W3", "(Ljava/time/LocalDate;Ljava/time/LocalDate;)V", "d", "Lj10/u;", "e", "Z", PhoneLaunchActivity.TAG, "Ltz2/v;", "g", "datePickerDataModified", "Ljava/time/YearMonth;", "<set-?>", "h", "Ln0/i1;", "getCurrentVisibleDateIndex", "()Ljava/time/YearMonth;", "N3", "(Ljava/time/YearMonth;)V", "currentVisibleDateIndex", "Lzb3/g;", "i", "Lkotlin/Lazy;", "z3", "()Lzb3/g;", "dates", "Ln0/i1;", "Ljl1/i;", "j", "x3", "()Ln0/i1;", "datePickerState", "k", "v3", "changeDatesState", "l", "C3", "()Ljava/time/LocalDate;", "P3", "(Ljava/time/LocalDate;)V", "selectedStartDate", "m", "B3", "O3", "selectedEndDate", "n", "D3", "()Z", "Q3", "(Z)V", "startEndRangeSameDate", "", "value", "o", "Ljava/lang/String;", "w3", "()Ljava/lang/String;", "dateFormat", "Llc3/a;", "p", "Llc3/a;", "y3", "()Llc3/a;", "dateSelectorAttributes", "q", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jl1.f */
/* loaded from: classes18.dex */
public final class C37067f extends AbstractC4086d1 {

    /* renamed from: r */
    public static final int f142369r = 8;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final EGDSSingleDatePickerFragment datePicker;

    /* renamed from: e, reason: from kotlin metadata */
    public final boolean isSingle;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean datePickerDataModified;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 currentVisibleDateIndex;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy dates;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<EnumC37070i> datePickerState;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Boolean> changeDatesState;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 selectedStartDate;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 selectedEndDate;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 startEndRangeSameDate;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public String dateFormat;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final EGDSDateSelectorAttributes dateSelectorAttributes;

    /* compiled from: BookingLodgingCalendarDatesVM.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jl1.f$b */
    public static final class b implements Function4<InterfaceC2021k, DayState, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Date f142386d;

        /* renamed from: e */
        public final /* synthetic */ Date f142387e;

        public b(Date date, Date date2) {
            this.f142386d = date;
            this.f142387e = date2;
        }

        /* renamed from: a */
        public final void m110896a(InterfaceC2021k EGDSDayCellAttributes, DayState dayState, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(EGDSDayCellAttributes, "$this$EGDSDayCellAttributes");
            Intrinsics.checkNotNullParameter(dayState, "dayState");
            if ((i14 & 48) == 0) {
                i14 |= interfaceC3048a.mo12268t(dayState) ? 32 : 16;
            }
            if ((i14 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1809415143, i14, -1, "com.eg.shareduicomponents.bookingservicing.bookingchange.vm.BookingLodgingCalendarDatesVM.getCalendarAttributes.<anonymous> (BookingLodgingCalendarDatesVM.kt:89)");
            }
            C37069h.m110898b(C37069h.m110901e(dayState.getDate(), this.f142386d, this.f142387e), dayState, interfaceC3048a, i14 & 112);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, DayState dayState, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m110896a(interfaceC2021k, dayState, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    public C37067f(@NotNull EGDSSingleDatePickerFragment datePicker, boolean z14, @NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(datePicker, "datePicker");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        this.datePicker = datePicker;
        this.isSingle = z14;
        this.tracking = tracking;
        this.currentVisibleDateIndex = C53513x2.m167685f(null, null, 2, null);
        this.dates = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: jl1.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C37067f.m110865s3(this.f142366d);
            }
        });
        this.datePickerState = C53513x2.m167685f(EnumC37070i.f142392e, null, 2, null);
        Boolean bool = Boolean.FALSE;
        InterfaceC53449i1<Boolean> interfaceC53449i1M167685f = C53513x2.m167685f(bool, null, 2, null);
        this.changeDatesState = interfaceC53449i1M167685f;
        this.selectedStartDate = C53513x2.m167685f(null, null, 2, null);
        this.selectedEndDate = C53513x2.m167685f(null, null, 2, null);
        this.startEndRangeSameDate = C53513x2.m167685f(bool, null, 2, null);
        this.dateFormat = "MMM d";
        m110873G3();
        interfaceC53449i1M167685f.setValue(Boolean.TRUE);
        String startDatePlaceholderText = datePicker.getStartDatePlaceholderText();
        String buttonText = datePicker.getButtonText();
        this.dateSelectorAttributes = new EGDSDateSelectorAttributes(true, false, false, startDatePlaceholderText, "End Date", datePicker.getClearButtonText(), (String) null, new Function1() { // from class: jl1.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C37067f.m110864r3(this.f142367d, (InterfaceC24583d) obj);
            }
        }, buttonText, (AbstractC43620d) new AbstractC43620d.c(false, 1, null), (Function2) null, 1092, (DefaultConstructorMarker) null);
    }

    /* renamed from: r3 */
    public static final Unit m110864r3(C37067f c37067f, InterfaceC24583d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c37067f.m110886T3();
        return Unit.f159932a;
    }

    /* renamed from: s3 */
    public static final EGDSCalendarDates m110865s3(C37067f c37067f) {
        YearMonth yearMonthNow;
        YearMonth yearMonthPlusMonths;
        Date dateM110867A3 = c37067f.m110867A3();
        if (dateM110867A3 == null || (yearMonthNow = YearMonth.of(dateM110867A3.getYear(), dateM110867A3.getMonth())) == null) {
            yearMonthNow = YearMonth.now();
        }
        YearMonth yearMonth = yearMonthNow;
        Date dateM110872F3 = c37067f.m110872F3();
        if (dateM110872F3 == null || (yearMonthPlusMonths = YearMonth.of(dateM110872F3.getYear(), dateM110872F3.getMonth())) == null) {
            yearMonthPlusMonths = YearMonth.now().plusMonths(15L);
        }
        YearMonth yearMonth2 = yearMonthPlusMonths;
        Intrinsics.m123812g(yearMonth);
        Intrinsics.m123812g(yearMonth2);
        return new EGDSCalendarDates(yearMonth, yearMonth2, null, 4, null);
    }

    /* renamed from: u3 */
    public static final boolean m110866u3(Date date, Date date2, DayState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return C37069h.m110901e(it.getDate(), date, date2);
    }

    /* renamed from: A3 */
    public final Date m110867A3() {
        EGDSSingleDatePickerFragment.ValidDaysLowerBoundInclusive validDaysLowerBoundInclusive = this.datePicker.getValidDaysLowerBoundInclusive();
        if (validDaysLowerBoundInclusive != null) {
            return validDaysLowerBoundInclusive.getDate();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: B3 */
    public final LocalDate m110868B3() {
        return (LocalDate) this.selectedEndDate.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: C3 */
    public final LocalDate m110869C3() {
        return (LocalDate) this.selectedStartDate.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: D3 */
    public final boolean m110870D3() {
        return ((Boolean) this.startEndRangeSameDate.getValue()).booleanValue();
    }

    @NotNull
    /* renamed from: E3 */
    public final EGDSOpenDatePickerActionFragment.DatePicker m110871E3(LocalDate startDate) {
        EGDSSingleDatePickerFragment.SelectedStartDate selectedStartDate;
        String str = this.datePicker.get__typename();
        EGDSSingleDatePickerFragment eGDSSingleDatePickerFragment = this.datePicker;
        if (startDate != null) {
            EGDSSingleDatePickerFragment.SelectedStartDate selectedStartDate2 = eGDSSingleDatePickerFragment.getSelectedStartDate();
            String str2 = selectedStartDate2 != null ? selectedStartDate2.get__typename() : null;
            if (str2 == null) {
                str2 = "";
            }
            selectedStartDate = new EGDSSingleDatePickerFragment.SelectedStartDate(str2, m110884R3(startDate));
        } else {
            selectedStartDate = null;
        }
        return new EGDSOpenDatePickerActionFragment.DatePicker(str, null, eGDSSingleDatePickerFragment.m107560a((32639 & 1) != 0 ? eGDSSingleDatePickerFragment.buttonText : null, (32639 & 2) != 0 ? eGDSSingleDatePickerFragment.clearButtonText : null, (32639 & 4) != 0 ? eGDSSingleDatePickerFragment.clearDatesButtonAnalytics : null, (32639 & 8) != 0 ? eGDSSingleDatePickerFragment.dateFormat : null, (32639 & 16) != 0 ? eGDSSingleDatePickerFragment.datePickerContent : null, (32639 & 32) != 0 ? eGDSSingleDatePickerFragment.firstDayOfWeek : null, (32639 & 64) != 0 ? eGDSSingleDatePickerFragment.footerText : null, (32639 & 128) != 0 ? eGDSSingleDatePickerFragment.selectedStartDate : selectedStartDate, (32639 & 256) != 0 ? eGDSSingleDatePickerFragment.showClearDatesButton : null, (32639 & 512) != 0 ? eGDSSingleDatePickerFragment.startDateButtonAnalytics : null, (32639 & 1024) != 0 ? eGDSSingleDatePickerFragment.startDatePlaceholderText : null, (32639 & 2048) != 0 ? eGDSSingleDatePickerFragment.submitButtonAnalytics : null, (32639 & 4096) != 0 ? eGDSSingleDatePickerFragment.validDaysLowerBoundInclusive : null, (32639 & Segment.SIZE) != 0 ? eGDSSingleDatePickerFragment.validDaysUpperBoundInclusive : null, (32639 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? eGDSSingleDatePickerFragment.__typename : null));
    }

    /* renamed from: F3 */
    public final Date m110872F3() {
        EGDSSingleDatePickerFragment.ValidDaysUpperBoundInclusive validDaysUpperBoundInclusive = this.datePicker.getValidDaysUpperBoundInclusive();
        if (validDaysUpperBoundInclusive != null) {
            return validDaysUpperBoundInclusive.getDate();
        }
        return null;
    }

    /* renamed from: G3 */
    public final void m110873G3() {
        Date date;
        EGDSSingleDatePickerFragment.SelectedStartDate selectedStartDate = this.datePicker.getSelectedStartDate();
        this.dateFormat = this.datePicker.getDateFormat();
        if (selectedStartDate != null && (date = selectedStartDate.getDate()) != null) {
            m110882P3(LocalDate.of(date.getYear(), date.getMonth(), date.getDay()));
        }
        m110883Q3(this.isSingle ? false : Intrinsics.m123810e(m110869C3(), m110868B3()));
    }

    /* renamed from: H3 */
    public final void m110874H3() {
        this.datePickerState.setValue(EnumC37070i.f142391d);
    }

    /* renamed from: I3 */
    public final void m110875I3() {
        this.datePickerState.setValue(EnumC37070i.f142392e);
    }

    /* renamed from: J3 */
    public final void m110876J3() {
        m110888V3();
    }

    /* renamed from: K3 */
    public final void m110877K3(int index) {
        YearMonth yearMonth = (YearMonth) CollectionsKt.m123365x0(m110895z3().m273300a(), index);
        if (yearMonth != null) {
            m110880N3(yearMonth);
        }
    }

    /* renamed from: L3 */
    public final void m110878L3(@NotNull Selection newSelection) {
        Intrinsics.checkNotNullParameter(newSelection, "newSelection");
        this.datePickerDataModified = true;
        List<LocalDate> listM72622b = newSelection.m72622b();
        boolean z14 = false;
        boolean z15 = (listM72622b.isEmpty() || Intrinsics.m123810e(m110869C3(), CollectionsKt.firstOrNull(listM72622b))) ? false : true;
        if (listM72622b.size() > 1 && !Intrinsics.m123810e(m110868B3(), CollectionsKt.m123306I0(listM72622b))) {
            z14 = true;
        }
        m110883Q3(newSelection.getStartEndRangeSameDate());
        int size = listM72622b.size();
        if (size == 0) {
            m110889W3(null, null);
            return;
        }
        if (size == 1) {
            m110889W3(z15 ? (LocalDate) CollectionsKt.m123361v0(listM72622b) : m110869C3(), newSelection.getStartEndRangeSameDate() ? (LocalDate) CollectionsKt.m123361v0(listM72622b) : null);
        } else if (z15 || z14) {
            m110889W3((LocalDate) CollectionsKt.m123361v0(listM72622b), (LocalDate) CollectionsKt.m123304G0(listM72622b));
        }
    }

    /* renamed from: M3 */
    public final void m110879M3() {
        if (this.datePickerDataModified) {
            m110873G3();
            this.datePickerDataModified = false;
            m110880N3(null);
        }
    }

    /* renamed from: N3 */
    public final void m110880N3(YearMonth yearMonth) {
        this.currentVisibleDateIndex.setValue(yearMonth);
    }

    /* renamed from: O3 */
    public final void m110881O3(LocalDate localDate) {
        this.selectedEndDate.setValue(localDate);
    }

    /* renamed from: P3 */
    public final void m110882P3(LocalDate localDate) {
        this.selectedStartDate.setValue(localDate);
    }

    /* renamed from: Q3 */
    public final void m110883Q3(boolean z14) {
        this.startEndRangeSameDate.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: R3 */
    public final Date m110884R3(LocalDate localDate) {
        return new Date(localDate.getDayOfMonth(), localDate.getMonthValue(), localDate.getYear());
    }

    /* renamed from: S3 */
    public final void m110885S3(SearchFormClientSideAnalyticsFragment analytics) {
        C68042r.m213549l(this.tracking, new ClientSideAnalytics(analytics.getLinkName(), analytics.getReferrerId(), null));
    }

    /* renamed from: T3 */
    public final void m110886T3() {
        SearchFormClientSideAnalyticsFragment searchFormClientSideAnalyticsFragment;
        EGDSSingleDatePickerFragment.ClearDatesButtonAnalytics clearDatesButtonAnalytics = this.datePicker.getClearDatesButtonAnalytics();
        if (clearDatesButtonAnalytics == null || (searchFormClientSideAnalyticsFragment = clearDatesButtonAnalytics.getSearchFormClientSideAnalyticsFragment()) == null) {
            return;
        }
        m110885S3(searchFormClientSideAnalyticsFragment);
    }

    /* renamed from: U3 */
    public final void m110887U3() {
        SearchFormClientSideAnalyticsFragment searchFormClientSideAnalyticsFragment;
        EGDSSingleDatePickerFragment.StartDateButtonAnalytics startDateButtonAnalytics = this.datePicker.getStartDateButtonAnalytics();
        if (startDateButtonAnalytics == null || (searchFormClientSideAnalyticsFragment = startDateButtonAnalytics.getSearchFormClientSideAnalyticsFragment()) == null) {
            return;
        }
        m110885S3(searchFormClientSideAnalyticsFragment);
    }

    /* renamed from: V3 */
    public final void m110888V3() {
        SearchFormClientSideAnalyticsFragment searchFormClientSideAnalyticsFragment;
        EGDSSingleDatePickerFragment.SubmitButtonAnalytics submitButtonAnalytics = this.datePicker.getSubmitButtonAnalytics();
        if (submitButtonAnalytics == null || (searchFormClientSideAnalyticsFragment = submitButtonAnalytics.getSearchFormClientSideAnalyticsFragment()) == null) {
            return;
        }
        m110885S3(searchFormClientSideAnalyticsFragment);
    }

    /* renamed from: W3 */
    public final void m110889W3(LocalDate startDate, LocalDate endDate) {
        if (!Intrinsics.m123810e(startDate, m110869C3()) && startDate != null) {
            m110887U3();
        }
        m110882P3(startDate);
        m110881O3(endDate);
    }

    @NotNull
    /* renamed from: t3 */
    public final EGDSCalendarAttributes m110890t3() {
        EGDSSingleDatePickerFragment.ValidDaysLowerBoundInclusive validDaysLowerBoundInclusive = this.datePicker.getValidDaysLowerBoundInclusive();
        final Date date = validDaysLowerBoundInclusive != null ? validDaysLowerBoundInclusive.getDate() : null;
        EGDSSingleDatePickerFragment.ValidDaysUpperBoundInclusive validDaysUpperBoundInclusive = this.datePicker.getValidDaysUpperBoundInclusive();
        final Date date2 = validDaysUpperBoundInclusive != null ? validDaysUpperBoundInclusive.getDate() : null;
        return new EGDSCalendarAttributes(null, new EGDSDayCellAttributes(null, null, new Function1() { // from class: jl1.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C37067f.m110866u3(date, date2, (DayState) obj));
            }
        }, null, null, C76975c.m241306c(-1809415143, true, new b(date, date2)), 27, null), null, new EGDSMonthHeaderAttributes(null, new EGDSCalendarWeekdaysAttributes(EnumC87076l.f360015d, null, 2, null), 1, null), false, false, false, 0, 245, null);
    }

    @NotNull
    /* renamed from: v3 */
    public final InterfaceC53449i1<Boolean> m110891v3() {
        return this.changeDatesState;
    }

    @NotNull
    /* renamed from: w3, reason: from getter */
    public final String getDateFormat() {
        return this.dateFormat;
    }

    @NotNull
    /* renamed from: x3 */
    public final InterfaceC53449i1<EnumC37070i> m110893x3() {
        return this.datePickerState;
    }

    @NotNull
    /* renamed from: y3, reason: from getter */
    public final EGDSDateSelectorAttributes getDateSelectorAttributes() {
        return this.dateSelectorAttributes;
    }

    @NotNull
    /* renamed from: z3 */
    public final EGDSCalendarDates m110895z3() {
        return (EGDSCalendarDates) this.dates.getValue();
    }
}
