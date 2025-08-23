package ap2;

import ac3.AbstractC0653a;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bc3.C6361b;
import bp2.DateSelectorAttributes;
import bp2.DateSelectorInternalData;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cp2.DateSelectorFeatures;
import ec3.InterfaceC24583d;
import fc3.DayState;
import gc3.EGDSCalendarNavigationAttributes;
import j10.EGDSDateRangePickerFragment;
import j10.EGDSOpenDatePickerActionFragment;
import j10.EGDSSingleDatePickerFragment;
import ja3.EnumC36354b;
import java.time.YearMonth;
import ke.Date;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import zb3.EGDSCalendarAttributes;
import zb3.EGDSCalendarDates;
import zb3.EGDSCalendarWeekdaysAttributes;
import zb3.EGDSDayCellAttributes;
import zb3.EGDSMonthHeaderAttributes;
import zb3.EnumC87076l;

/* compiled from: DateSelectorAttributesFactory.kt */
@Metadata(m122959d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0086\u0001\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2A\u0010\u0013\u001a=\u0012\u0004\u0012\u00020\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\n¢\u0006\u0002\b\u00122\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\u0014¢\u0006\u0004\b\u0018\u0010\u0019J=\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\b2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\u00142\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b!\u0010\"J!\u0010#\u001a\u0004\u0018\u00010 2\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b#\u0010$Jn\u0010(\u001a\u00020'2\b\u0010%\u001a\u0004\u0018\u00010 2\b\u0010&\u001a\u0004\u0018\u00010 2\u0006\u0010\t\u001a\u00020\b2A\u0010\u0013\u001a=\u0012\u0004\u0012\u00020\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\n¢\u0006\u0002\b\u0012H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020*2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b+\u0010,Jf\u0010.\u001a\u00020-2\b\u0010%\u001a\u0004\u0018\u00010 2\b\u0010&\u001a\u0004\u0018\u00010 2A\u0010\u0013\u001a=\u0012\u0004\u0012\u00020\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\n¢\u0006\u0002\b\u0012H\u0002¢\u0006\u0004\b.\u0010/J#\u00101\u001a\u0002002\b\u0010%\u001a\u0004\u0018\u00010 2\b\u0010&\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b1\u00102J\u000f\u00104\u001a\u000203H\u0002¢\u0006\u0004\b4\u00105J!\u00107\u001a\u0004\u0018\u0001062\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b7\u00108J!\u00109\u001a\u0004\u0018\u0001062\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b9\u00108R\u0014\u0010=\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006>"}, m122960d2 = {"Lap2/d;", "", "<init>", "()V", "Lbp2/d;", "data", "Lcp2/d;", "features", "", "isSmallScreen", "Lkotlin/Function3;", "Landroidx/compose/foundation/layout/k;", "Lfc3/b;", "Lkotlin/ParameterName;", "name", "dayState", "isValidDate", "", "Lkotlin/ExtensionFunctionType;", "dayContent", "Lkotlin/Function0;", "selectorAlertContent", "clearButtonClicked", "Lbp2/c;", "d", "(Lbp2/d;Lcp2/d;ZLkotlin/jvm/functions/Function5;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)Lbp2/c;", "Lj10/q$b;", "datePicker", "isSingle", "Llc3/a;", "l", "(Lj10/q$b;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;)Llc3/a;", "Lke/z;", "n", "(ZLj10/q$b;)Lke/z;", "p", "(ZLbp2/d;)Lke/z;", "lowerBound", "upperBound", "Lzb3/e;", "g", "(Lke/z;Lke/z;ZLkotlin/jvm/functions/Function5;)Lzb3/e;", "Lac3/a;", "h", "(Z)Lac3/a;", "Lzb3/n;", "e", "(Lke/z;Lke/z;Lkotlin/jvm/functions/Function5;)Lzb3/n;", "Lzb3/g;", "i", "(Lke/z;Lke/z;)Lzb3/g;", "Lgc3/a;", "j", "()Lgc3/a;", "", "k", "(ZLj10/q$b;)Ljava/lang/String;", "o", "Lap2/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lap2/g;", "dateUtils", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ap2.d */
/* loaded from: classes2.dex */
public final class C5049d {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C5052g dateUtils = new C5052g();

    /* compiled from: DateSelectorAttributesFactory.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ap2.d$a */
    public static final class a implements Function4<InterfaceC2021k, DayState, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function5<InterfaceC2021k, DayState, Boolean, InterfaceC3048a, Integer, Unit> f27435d;

        /* renamed from: e */
        public final /* synthetic */ C5049d f27436e;

        /* renamed from: f */
        public final /* synthetic */ Date f27437f;

        /* renamed from: g */
        public final /* synthetic */ Date f27438g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function5<? super InterfaceC2021k, ? super DayState, ? super Boolean, ? super InterfaceC3048a, ? super Integer, Unit> function5, C5049d c5049d, Date date, Date date2) {
            this.f27435d = function5;
            this.f27436e = c5049d;
            this.f27437f = date;
            this.f27438g = date2;
        }

        /* renamed from: a */
        public final void m23899a(InterfaceC2021k EGDSDayCellAttributes, DayState it, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(EGDSDayCellAttributes, "$this$EGDSDayCellAttributes");
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 6) == 0) {
                i15 = (interfaceC3048a.mo12268t(EGDSDayCellAttributes) ? 4 : 2) | i14;
            } else {
                i15 = i14;
            }
            if ((i14 & 48) == 0) {
                i15 |= interfaceC3048a.mo12268t(it) ? 32 : 16;
            }
            if ((i15 & 147) == 146 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1175497544, i15, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.helpers.DateSelectorAttributesFactory.dayCellAttributesAndTemplate.<anonymous> (DateSelectorAttributesFactory.kt:159)");
            }
            this.f27435d.invoke(EGDSDayCellAttributes, it, Boolean.valueOf(this.f27436e.dateUtils.m23927f(it.getDate(), this.f27437f, this.f27438g)), interfaceC3048a, Integer.valueOf(i15 & WebSocketProtocol.PAYLOAD_SHORT));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, DayState dayState, InterfaceC3048a interfaceC3048a, Integer num) {
            m23899a(interfaceC2021k, dayState, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: f */
    public static final boolean m23886f(C5049d c5049d, Date date, Date date2, DayState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return c5049d.dateUtils.m23927f(it.getDate(), date, date2);
    }

    /* renamed from: m */
    public static final Unit m23887m(Function0 function0, InterfaceC24583d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function0.invoke();
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: d */
    public final DateSelectorAttributes m23888d(@NotNull DateSelectorInternalData data, @NotNull DateSelectorFeatures features, boolean isSmallScreen, @NotNull Function5<? super InterfaceC2021k, ? super DayState, ? super Boolean, ? super InterfaceC3048a, ? super Integer, Unit> dayContent, Function2<? super InterfaceC3048a, ? super Integer, Unit> selectorAlertContent, @NotNull Function0<Unit> clearButtonClicked) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(features, "features");
        Intrinsics.checkNotNullParameter(dayContent, "dayContent");
        Intrinsics.checkNotNullParameter(clearButtonClicked, "clearButtonClicked");
        Date dateM23896n = m23896n(features.getIsSingle(), data.getDatePicker());
        Date dateM23898p = m23898p(features.getIsSingle(), data);
        return new DateSelectorAttributes(m23890g(dateM23896n, dateM23898p, isSmallScreen, dayContent), m23892i(dateM23896n, dateM23898p), m23893j(), m23895l(data.getDatePicker(), features.getIsSingle(), clearButtonClicked, selectorAlertContent), new C6361b(), dateM23898p, m23894k(features.getIsSingle(), data.getDatePicker()), m23897o(features.getIsSingle(), data.getDatePicker()));
    }

    /* renamed from: e */
    public final EGDSDayCellAttributes m23889e(final Date lowerBound, final Date upperBound, Function5<? super InterfaceC2021k, ? super DayState, ? super Boolean, ? super InterfaceC3048a, ? super Integer, Unit> dayContent) {
        return new EGDSDayCellAttributes(null, null, new Function1() { // from class: ap2.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C5049d.m23886f(this.f27431d, lowerBound, upperBound, (DayState) obj));
            }
        }, null, null, C76975c.m241306c(1175497544, true, new a(dayContent, this, lowerBound, upperBound)), 27, null);
    }

    /* renamed from: g */
    public final EGDSCalendarAttributes m23890g(Date lowerBound, Date upperBound, boolean isSmallScreen, Function5<? super InterfaceC2021k, ? super DayState, ? super Boolean, ? super InterfaceC3048a, ? super Integer, Unit> dayContent) {
        return new EGDSCalendarAttributes(m23891h(isSmallScreen), m23889e(lowerBound, upperBound, dayContent), null, new EGDSMonthHeaderAttributes(null, new EGDSCalendarWeekdaysAttributes(EnumC87076l.f360015d, null, 2, null), 1, null), false, false, false, 0, 244, null);
    }

    /* renamed from: h */
    public final AbstractC0653a m23891h(boolean isSmallScreen) {
        return new AbstractC0653a.Fixed(isSmallScreen ? 1 : 2);
    }

    /* renamed from: i */
    public final EGDSCalendarDates m23892i(Date lowerBound, Date upperBound) {
        YearMonth yearMonthOf = lowerBound != null ? YearMonth.of(lowerBound.getYear(), lowerBound.getMonth()) : YearMonth.now();
        Intrinsics.m123812g(yearMonthOf);
        YearMonth yearMonthOf2 = upperBound != null ? YearMonth.of(upperBound.getYear(), upperBound.getMonth()) : YearMonth.now().plusMonths(15L);
        Intrinsics.m123812g(yearMonthOf2);
        return new EGDSCalendarDates(yearMonthOf, yearMonthOf2, null, 4, null);
    }

    /* renamed from: j */
    public final EGDSCalendarNavigationAttributes m23893j() {
        return new EGDSCalendarNavigationAttributes(EnumC36354b.f139615f, 0, 15, null, 8, null);
    }

    /* renamed from: k */
    public final String m23894k(boolean isSingle, EGDSOpenDatePickerActionFragment.DatePicker datePicker) {
        if (isSingle) {
            EGDSSingleDatePickerFragment eGDSSingleDatePickerFragment = datePicker.getEGDSSingleDatePickerFragment();
            if (eGDSSingleDatePickerFragment != null ? Intrinsics.m123810e(eGDSSingleDatePickerFragment.getShowClearDatesButton(), Boolean.TRUE) : false) {
                EGDSSingleDatePickerFragment eGDSSingleDatePickerFragment2 = datePicker.getEGDSSingleDatePickerFragment();
                clearButtonText = eGDSSingleDatePickerFragment2 != null ? eGDSSingleDatePickerFragment2.getClearButtonText() : null;
                return clearButtonText == null ? "" : clearButtonText;
            }
        }
        EGDSDateRangePickerFragment eGDSDateRangePickerFragment = datePicker.getEGDSDateRangePickerFragment();
        if (eGDSDateRangePickerFragment != null ? Intrinsics.m123810e(eGDSDateRangePickerFragment.getShowClearDatesButton(), Boolean.TRUE) : false) {
            EGDSDateRangePickerFragment eGDSDateRangePickerFragment2 = datePicker.getEGDSDateRangePickerFragment();
            clearButtonText = eGDSDateRangePickerFragment2 != null ? eGDSDateRangePickerFragment2.getClearButtonText() : null;
            if (clearButtonText == null) {
                return "";
            }
        }
        return clearButtonText;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0017 A[PHI: r2
  0x0017: PHI (r2v4 java.lang.String) = (r2v2 java.lang.String), (r2v9 java.lang.String) binds: [B:15:0x0025, B:8:0x0013] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0015  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final lc3.EGDSDateSelectorAttributes m23895l(j10.EGDSOpenDatePickerActionFragment.DatePicker r15, boolean r16, final kotlin.jvm.functions.Function0<kotlin.Unit> r17, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r18) {
        /*
            r14 = this;
            r3 = r16
            r0 = 0
            java.lang.String r1 = ""
            if (r3 == 0) goto L19
            j10.u r2 = r15.getEGDSSingleDatePickerFragment()
            if (r2 == 0) goto L12
            java.lang.String r2 = r2.getStartDatePlaceholderText()
            goto L13
        L12:
            r2 = r0
        L13:
            if (r2 != 0) goto L17
        L15:
            r4 = r1
            goto L28
        L17:
            r4 = r2
            goto L28
        L19:
            j10.a r2 = r15.getEGDSDateRangePickerFragment()
            if (r2 == 0) goto L24
            java.lang.String r2 = r2.getStartDatePlaceholderText()
            goto L25
        L24:
            r2 = r0
        L25:
            if (r2 != 0) goto L17
            goto L15
        L28:
            if (r3 == 0) goto L2c
        L2a:
            r5 = r1
            goto L3a
        L2c:
            j10.a r2 = r15.getEGDSDateRangePickerFragment()
            if (r2 == 0) goto L36
            java.lang.String r0 = r2.getEndDatePlaceholderText()
        L36:
            if (r0 != 0) goto L39
            goto L2a
        L39:
            r5 = r0
        L3a:
            java.lang.String r6 = r14.m23894k(r3, r15)
            java.lang.String r9 = r14.m23897o(r3, r15)
            lc3.d$b r10 = lc3.AbstractC43620d.b.f174689a
            lc3.a r0 = new lc3.a
            ap2.b r8 = new ap2.b
            r14 = r17
            r8.<init>()
            r12 = 65
            r13 = 0
            r1 = 0
            r2 = 1
            r7 = 0
            r11 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ap2.C5049d.m23895l(j10.q$b, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2):lc3.a");
    }

    /* renamed from: n */
    public final Date m23896n(boolean isSingle, EGDSOpenDatePickerActionFragment.DatePicker datePicker) {
        EGDSDateRangePickerFragment.ValidDaysLowerBoundInclusive validDaysLowerBoundInclusive;
        EGDSSingleDatePickerFragment.ValidDaysLowerBoundInclusive validDaysLowerBoundInclusive2;
        if (isSingle) {
            EGDSSingleDatePickerFragment eGDSSingleDatePickerFragment = datePicker.getEGDSSingleDatePickerFragment();
            if (eGDSSingleDatePickerFragment == null || (validDaysLowerBoundInclusive2 = eGDSSingleDatePickerFragment.getValidDaysLowerBoundInclusive()) == null) {
                return null;
            }
            return validDaysLowerBoundInclusive2.getDate();
        }
        EGDSDateRangePickerFragment eGDSDateRangePickerFragment = datePicker.getEGDSDateRangePickerFragment();
        if (eGDSDateRangePickerFragment == null || (validDaysLowerBoundInclusive = eGDSDateRangePickerFragment.getValidDaysLowerBoundInclusive()) == null) {
            return null;
        }
        return validDaysLowerBoundInclusive.getDate();
    }

    /* renamed from: o */
    public final String m23897o(boolean isSingle, EGDSOpenDatePickerActionFragment.DatePicker datePicker) {
        if (isSingle) {
            EGDSSingleDatePickerFragment eGDSSingleDatePickerFragment = datePicker.getEGDSSingleDatePickerFragment();
            if (eGDSSingleDatePickerFragment != null) {
                return eGDSSingleDatePickerFragment.getButtonText();
            }
            return null;
        }
        EGDSDateRangePickerFragment eGDSDateRangePickerFragment = datePicker.getEGDSDateRangePickerFragment();
        if (eGDSDateRangePickerFragment != null) {
            return eGDSDateRangePickerFragment.getButtonText();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final ke.Date m23898p(boolean r2, bp2.DateSelectorInternalData r3) {
        /*
            r1 = this;
            r1 = 0
            if (r2 == 0) goto L1a
            j10.q$b r2 = r3.getDatePicker()
            j10.u r2 = r2.getEGDSSingleDatePickerFragment()
            if (r2 == 0) goto L18
            j10.u$g r2 = r2.getValidDaysUpperBoundInclusive()
            if (r2 == 0) goto L18
            ke.z r2 = r2.getDate()
            goto L2e
        L18:
            r2 = r1
            goto L2e
        L1a:
            j10.q$b r2 = r3.getDatePicker()
            j10.a r2 = r2.getEGDSDateRangePickerFragment()
            if (r2 == 0) goto L18
            j10.a$n r2 = r2.getValidDaysUpperBoundInclusive()
            if (r2 == 0) goto L18
            ke.z r2 = r2.getDate()
        L2e:
            hq2.v r0 = r3.getSoftPackagesState()
            boolean r0 = yp2.C85881j.m269686h(r0)
            if (r0 == 0) goto L4c
            hq2.v r3 = r3.getSoftPackagesState()
            z10.p0$f r3 = r3.getValidDaysUpperBoundInclusive()
            if (r3 == 0) goto L4c
            j10.a$n r3 = yp2.C85881j.m269685g(r3)
            if (r3 == 0) goto L4c
            ke.z r1 = r3.getDate()
        L4c:
            if (r1 == 0) goto L59
            if (r2 == 0) goto L59
            to2.s r3 = kotlin.C73823s.f298277a
            boolean r3 = r3.m232865e(r2, r1)
            if (r3 != 0) goto L59
            return r1
        L59:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ap2.C5049d.m23898p(boolean, bp2.d):ke.z");
    }
}
