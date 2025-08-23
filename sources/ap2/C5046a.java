package ap2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.FlexibleDates;
import cp2.EnumC20426g;
import ge.CardinalTemplate;
import ge.EgdsBasicCheckBox;
import ge.EgdsBasicTabs;
import ge.EgdsCardinalLocalizedText;
import ge.EgdsToggleButtonGroup;
import h10.EGDSDatePickerFlexibilityCalendarContentFragment;
import h10.EGDSDatePickerFlexibilityContentFragment;
import h10.EGDSDatePickerFlexibilityDatesContentFragment;
import h10.EGDSDatePickerFlexibleMonthsFragment;
import h10.EGDSDatePickerFlexibleNightsFragment;
import io.ably.lib.transport.Defaults;
import j10.EGDSDateRangePickerFragment;
import j10.EGDSOpenDatePickerActionFragment;
import j10.EGDSSingleDatePickerFragment;
import j10.EgdsSearchFormDatePickerField;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.Date;
import kotlin.C73823s;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import kotlin.text.C41407m;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import l10.EGDSInputValidationFragment;
import l10.EGDSMaxLengthInputValidationFragment;
import l10.EGDSRequiredInputValidationFragment;
import md0.kl0;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import re.EgdsBasicPillFragment;

/* compiled from: DatePickerUtils.kt */
@Metadata(m122959d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0006\u001a\u00020\u0002*\u00020\u0005H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a=\u0010\u000f\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\u00002\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001f\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a#\u0010\u0017\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a#\u0010\u0019\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0019\u0010\u0018\u001a!\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0015H\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001b\u0010!\u001a\u00020\r*\u00020\r2\u0006\u0010 \u001a\u00020\u0002H\u0000¢\u0006\u0004\b!\u0010\"\u001a)\u0010%\u001a\b\u0012\u0004\u0012\u00020\r0\f*\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0006\u0010$\u001a\u00020#H\u0000¢\u0006\u0004\b%\u0010&\u001a\u0019\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b*\u0010+\u001a\u001f\u0010,\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b,\u0010\u0018\u001a\u001b\u0010-\u001a\u0004\u0018\u00010)2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b-\u0010.\u001a\u001b\u0010/\u001a\u0004\u0018\u00010)2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b/\u0010.\u001a#\u00101\u001a\u0004\u0018\u0001002\u0006\u0010\u000b\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b1\u00102\u001a#\u00104\u001a\u0004\u0018\u0001032\u0006\u0010\u000b\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b4\u00105\u001a!\u00107\u001a\u000206*\u0002062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b7\u00108\u001a\u001f\u00109\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u0000H\u0002¢\u0006\u0004\b9\u0010:\"\u001c\u0010\u0001\u001a\u0004\u0018\u00010\u0000*\u0004\u0018\u00010\u00158@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<\"\u001c\u0010@\u001a\u0004\u0018\u00010=*\u0004\u0018\u00010\u00158@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?\"\u001c\u0010D\u001a\u0004\u0018\u00010A*\u0004\u0018\u00010\u00158@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bB\u0010C\"\u001c\u0010H\u001a\u0004\u0018\u00010E*\u0004\u0018\u00010\u00158@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bF\u0010G\"\u001c\u0010K\u001a\u0004\u0018\u00010\u0005*\u0004\u0018\u00010\u00158@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bI\u0010J\"\"\u0010N\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f*\u0004\u0018\u00010\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bL\u0010M\"\u001c\u0010P\u001a\u0004\u0018\u00010)*\u0004\u0018\u00010\u00158@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bO\u0010.\"\u001a\u0010K\u001a\u0004\u0018\u00010\u0005*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010R\"\u001a\u0010V\u001a\u0004\u0018\u00010S*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bT\u0010U\"\u001a\u0010Y\u001a\u0004\u0018\u00010\u0011*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bW\u0010X\"\"\u0010\\\u001a\n\u0012\u0004\u0012\u00020Z\u0018\u00010\f*\u0004\u0018\u00010\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b[\u0010M\"\u001c\u0010`\u001a\u0004\u0018\u00010]*\u0004\u0018\u00010\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b^\u0010_\"\u001c\u0010Y\u001a\u0004\u0018\u00010\u0011*\u0004\u0018\u00010\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\ba\u0010b\"\"\u0010e\u001a\n\u0012\u0004\u0012\u00020c\u0018\u00010\f*\u0004\u0018\u00010\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bd\u0010M\"\"\u0010e\u001a\n\u0012\u0004\u0012\u00020c\u0018\u00010\f*\u0004\u0018\u00010\u00118@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bf\u0010g\"\u001c\u0010k\u001a\u0004\u0018\u00010h*\u0004\u0018\u00010\u00118@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bi\u0010j\"\u001c\u0010m\u001a\u0004\u0018\u00010)*\u0004\u0018\u00010\u00158@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bl\u0010.\"\"\u0010o\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010\f*\u0004\u0018\u00010\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bn\u0010M\"\"\u0010o\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010\f*\u0004\u0018\u00010\u00118@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bp\u0010g\"\u001e\u0010$\u001a\u00020#*\b\u0012\u0004\u0012\u00020\r0\f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bq\u0010r¨\u0006s"}, m122960d2 = {"Lj10/q$b;", "datePicker", "", "H", "(Lj10/q$b;)Z", "Lh10/e;", "I", "(Lh10/e;)Z", "Ljava/time/LocalDate;", "startDate", "endDate", "baseDatePicker", "", "Lh10/a$a;", "flexibleDatePills", "B", "(Ljava/time/LocalDate;Ljava/time/LocalDate;Lj10/q$b;Ljava/util/List;)Lj10/q$b;", "Lh10/k;", "newFlexibilityDatesContent", "A", "(Lh10/k;Lj10/q$b;)Lj10/q$b;", "Lj10/f0;", "oldDatePickerField", "E", "(Lj10/f0;Lj10/q$b;)Lj10/f0;", "D", "Lcp2/g;", "mode", "field", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/FlexibleDates;", "o", "(Lcp2/g;Lj10/f0;)Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/FlexibleDates;", "selected", "K", "(Lh10/a$a;Z)Lh10/a$a;", "", FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_SELECTED_INDEX, "L", "(Ljava/util/List;I)Ljava/util/List;", "Lge/xa$a;", "option", "", "b", "(Lge/xa$a;)Ljava/lang/String;", "J", "g", "(Lj10/f0;)Ljava/lang/String;", PhoneLaunchActivity.TAG, "Lj10/a$j;", "y", "(Lj10/q$b;Ljava/time/LocalDate;)Lj10/a$j;", "Lj10/a$i;", "w", "(Lj10/q$b;Ljava/time/LocalDate;)Lj10/a$i;", "Lj10/a$e;", "G", "(Lj10/a$e;Ljava/util/List;)Lj10/a$e;", "F", "(Lh10/k;Lj10/q$b;)Lh10/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lj10/f0;)Lj10/q$b;", "Lj10/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lj10/f0;)Lj10/a;", "dateRangePicker", "Ll10/q;", "u", "(Lj10/f0;)Ll10/q;", "maxLengthInputValidation", "Ll10/y;", Defaults.ABLY_VERSION_PARAM, "(Lj10/f0;)Ll10/y;", "requiredInputValidation", "j", "(Lj10/f0;)Lh10/e;", "flexibilityContent", "n", "(Lh10/e;)Ljava/util/List;", "flexibleCalendarDateOptions", "d", "firstSelectedFlexibleCalendarDateOption", "i", "(Lj10/q$b;)Lh10/e;", "Lh10/a;", "h", "(Lj10/q$b;)Lh10/a;", "flexibilityCalendar", "l", "(Lj10/q$b;)Lh10/k;", "flexibilityDatesContent", "Lge/d1$a;", "z", "tabs", "Lge/t1;", "m", "(Lh10/e;)Lge/t1;", "flexibilityLabelText", "k", "(Lh10/e;)Lh10/k;", "Lh10/r$b;", "r", "flexibleNightsOptions", "s", "(Lh10/k;)Ljava/util/List;", "Lge/u;", "t", "(Lh10/k;)Lge/u;", "includeWeekend", "e", "firstSelectedFlexibleNightsOption", "p", "flexibleMonthsOptions", "q", "x", "(Ljava/util/List;)I", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ap2.a */
/* loaded from: classes2.dex */
public final class C5046a {

    /* compiled from: DatePickerUtils.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ap2.a$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f27429a;

        static {
            int[] iArr = new int[EnumC20426g.values().length];
            try {
                iArr[EnumC20426g.f70186d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC20426g.f70187e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f27429a = iArr;
        }
    }

    @NotNull
    /* renamed from: A */
    public static final EGDSOpenDatePickerActionFragment.DatePicker m23845A(@NotNull EGDSDatePickerFlexibilityDatesContentFragment newFlexibilityDatesContent, @NotNull EGDSOpenDatePickerActionFragment.DatePicker baseDatePicker) {
        EGDSDateRangePickerFragment.FlexibleDateContent flexibleDateContent;
        Intrinsics.checkNotNullParameter(newFlexibilityDatesContent, "newFlexibilityDatesContent");
        Intrinsics.checkNotNullParameter(baseDatePicker, "baseDatePicker");
        EGDSDatePickerFlexibilityContentFragment eGDSDatePickerFlexibilityContentFragmentM23850F = m23850F(newFlexibilityDatesContent, baseDatePicker);
        EGDSDateRangePickerFragment eGDSDateRangePickerFragment = baseDatePicker.getEGDSDateRangePickerFragment();
        EGDSDateRangePickerFragment eGDSDateRangePickerFragmentM107403b = null;
        flexibleDateContentM107436b = null;
        EGDSDateRangePickerFragment.FlexibleDateContent flexibleDateContentM107436b = null;
        if (eGDSDateRangePickerFragment != null) {
            EGDSDateRangePickerFragment eGDSDateRangePickerFragment2 = baseDatePicker.getEGDSDateRangePickerFragment();
            if (eGDSDateRangePickerFragment2 != null && (flexibleDateContent = eGDSDateRangePickerFragment2.getFlexibleDateContent()) != null) {
                flexibleDateContentM107436b = EGDSDateRangePickerFragment.FlexibleDateContent.m107436b(flexibleDateContent, null, eGDSDatePickerFlexibilityContentFragmentM23850F, 1, null);
            }
            eGDSDateRangePickerFragmentM107403b = EGDSDateRangePickerFragment.m107403b(eGDSDateRangePickerFragment, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, flexibleDateContentM107436b, 4194303, null);
        }
        return EGDSOpenDatePickerActionFragment.DatePicker.m107548b(baseDatePicker, null, eGDSDateRangePickerFragmentM107403b, null, 5, null);
    }

    @NotNull
    /* renamed from: B */
    public static final EGDSOpenDatePickerActionFragment.DatePicker m23846B(LocalDate localDate, LocalDate localDate2, @NotNull EGDSOpenDatePickerActionFragment.DatePicker baseDatePicker, List<EGDSDatePickerFlexibilityCalendarContentFragment.FlexibleDateOption> list) {
        EGDSDateRangePickerFragment.FlexibleDateContent flexibleDateContent;
        EGDSDateRangePickerFragment.FlexibleDateContent flexibleDateContentM23851G;
        EGDSDateRangePickerFragment.FlexibleDateContent flexibleDateContent2;
        String str;
        EGDSDateRangePickerFragment eGDSDateRangePickerFragmentM107403b;
        EGDSSingleDatePickerFragment eGDSSingleDatePickerFragmentM107560a;
        EGDSSingleDatePickerFragment.SelectedStartDate selectedStartDate;
        String str2;
        EGDSDateRangePickerFragment.SelectedStartDate selectedStartDate2;
        Intrinsics.checkNotNullParameter(baseDatePicker, "baseDatePicker");
        if (list == null) {
            EGDSDateRangePickerFragment eGDSDateRangePickerFragment = baseDatePicker.getEGDSDateRangePickerFragment();
            if (eGDSDateRangePickerFragment != null) {
                flexibleDateContentM23851G = eGDSDateRangePickerFragment.getFlexibleDateContent();
                flexibleDateContent2 = flexibleDateContentM23851G;
            }
            flexibleDateContent2 = null;
        } else {
            EGDSDateRangePickerFragment eGDSDateRangePickerFragment2 = baseDatePicker.getEGDSDateRangePickerFragment();
            if (eGDSDateRangePickerFragment2 != null && (flexibleDateContent = eGDSDateRangePickerFragment2.getFlexibleDateContent()) != null) {
                flexibleDateContentM23851G = m23851G(flexibleDateContent, list);
                flexibleDateContent2 = flexibleDateContentM23851G;
            }
            flexibleDateContent2 = null;
        }
        String str3 = baseDatePicker.get__typename();
        EGDSDateRangePickerFragment eGDSDateRangePickerFragment3 = baseDatePicker.getEGDSDateRangePickerFragment();
        if (eGDSDateRangePickerFragment3 != null) {
            str = str3;
            eGDSDateRangePickerFragmentM107403b = EGDSDateRangePickerFragment.m107403b(eGDSDateRangePickerFragment3, null, null, null, null, null, null, null, null, null, false, m23879w(baseDatePicker, localDate2), m23881y(baseDatePicker, localDate), null, null, null, null, null, null, null, null, null, null, flexibleDateContent2, 4191231, null);
        } else {
            str = str3;
            eGDSDateRangePickerFragmentM107403b = null;
        }
        EGDSSingleDatePickerFragment eGDSSingleDatePickerFragment = baseDatePicker.getEGDSSingleDatePickerFragment();
        if (eGDSSingleDatePickerFragment != null) {
            if (localDate != null) {
                EGDSDateRangePickerFragment eGDSDateRangePickerFragment4 = baseDatePicker.getEGDSDateRangePickerFragment();
                if (eGDSDateRangePickerFragment4 == null || (selectedStartDate2 = eGDSDateRangePickerFragment4.getSelectedStartDate()) == null || (str2 = selectedStartDate2.get__typename()) == null) {
                    str2 = "";
                }
                selectedStartDate = new EGDSSingleDatePickerFragment.SelectedStartDate(str2, C5053h.m23930c(localDate));
            } else {
                selectedStartDate = null;
            }
            eGDSSingleDatePickerFragmentM107560a = eGDSSingleDatePickerFragment.m107560a((32639 & 1) != 0 ? eGDSSingleDatePickerFragment.buttonText : null, (32639 & 2) != 0 ? eGDSSingleDatePickerFragment.clearButtonText : null, (32639 & 4) != 0 ? eGDSSingleDatePickerFragment.clearDatesButtonAnalytics : null, (32639 & 8) != 0 ? eGDSSingleDatePickerFragment.dateFormat : null, (32639 & 16) != 0 ? eGDSSingleDatePickerFragment.datePickerContent : null, (32639 & 32) != 0 ? eGDSSingleDatePickerFragment.firstDayOfWeek : null, (32639 & 64) != 0 ? eGDSSingleDatePickerFragment.footerText : null, (32639 & 128) != 0 ? eGDSSingleDatePickerFragment.selectedStartDate : selectedStartDate, (32639 & 256) != 0 ? eGDSSingleDatePickerFragment.showClearDatesButton : null, (32639 & 512) != 0 ? eGDSSingleDatePickerFragment.startDateButtonAnalytics : null, (32639 & 1024) != 0 ? eGDSSingleDatePickerFragment.startDatePlaceholderText : null, (32639 & 2048) != 0 ? eGDSSingleDatePickerFragment.submitButtonAnalytics : null, (32639 & 4096) != 0 ? eGDSSingleDatePickerFragment.validDaysLowerBoundInclusive : null, (32639 & Segment.SIZE) != 0 ? eGDSSingleDatePickerFragment.validDaysUpperBoundInclusive : null, (32639 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? eGDSSingleDatePickerFragment.__typename : null);
        } else {
            eGDSSingleDatePickerFragmentM107560a = null;
        }
        return new EGDSOpenDatePickerActionFragment.DatePicker(str, eGDSDateRangePickerFragmentM107403b, eGDSSingleDatePickerFragmentM107560a);
    }

    /* renamed from: C */
    public static /* synthetic */ EGDSOpenDatePickerActionFragment.DatePicker m23847C(LocalDate localDate, LocalDate localDate2, EGDSOpenDatePickerActionFragment.DatePicker datePicker, List list, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            list = null;
        }
        return m23846B(localDate, localDate2, datePicker, list);
    }

    /* renamed from: D */
    public static final EgdsSearchFormDatePickerField m23848D(EgdsSearchFormDatePickerField egdsSearchFormDatePickerField, @NotNull EGDSOpenDatePickerActionFragment.DatePicker datePicker) {
        Intrinsics.checkNotNullParameter(datePicker, "datePicker");
        if (egdsSearchFormDatePickerField == null) {
            return null;
        }
        EgdsSearchFormDatePickerField egdsSearchFormDatePickerFieldM23854J = m23854J(egdsSearchFormDatePickerField, datePicker);
        return EgdsSearchFormDatePickerField.m107483b(egdsSearchFormDatePickerFieldM23854J, null, null, null, null, null, null, null, null, null, null, null, m23863g(egdsSearchFormDatePickerFieldM23854J), 2047, null);
    }

    /* renamed from: E */
    public static final EgdsSearchFormDatePickerField m23849E(EgdsSearchFormDatePickerField egdsSearchFormDatePickerField, @NotNull EGDSOpenDatePickerActionFragment.DatePicker datePicker) {
        EGDSDateRangePickerFragment.DateRangeFormat dateRangeFormat;
        EGDSDateRangePickerFragment.SelectedEndDate selectedEndDate;
        EGDSDateRangePickerFragment.SelectedStartDate selectedStartDate;
        Intrinsics.checkNotNullParameter(datePicker, "datePicker");
        String str = null;
        if (egdsSearchFormDatePickerField == null) {
            return null;
        }
        EgdsSearchFormDatePickerField egdsSearchFormDatePickerFieldM23854J = m23854J(egdsSearchFormDatePickerField, datePicker);
        EGDSDateRangePickerFragment eGDSDateRangePickerFragment = datePicker.getEGDSDateRangePickerFragment();
        Date date = (eGDSDateRangePickerFragment == null || (selectedStartDate = eGDSDateRangePickerFragment.getSelectedStartDate()) == null) ? null : selectedStartDate.getDate();
        EGDSDateRangePickerFragment eGDSDateRangePickerFragment2 = datePicker.getEGDSDateRangePickerFragment();
        Date date2 = (eGDSDateRangePickerFragment2 == null || (selectedEndDate = eGDSDateRangePickerFragment2.getSelectedEndDate()) == null) ? null : selectedEndDate.getDate();
        C73823s c73823s = C73823s.f298277a;
        EGDSDateRangePickerFragment eGDSDateRangePickerFragment3 = datePicker.getEGDSDateRangePickerFragment();
        String dateFormat = eGDSDateRangePickerFragment3 != null ? eGDSDateRangePickerFragment3.getDateFormat() : null;
        EGDSDateRangePickerFragment eGDSDateRangePickerFragment4 = datePicker.getEGDSDateRangePickerFragment();
        String strM232863b = c73823s.m232863b(date, date2, dateFormat, (eGDSDateRangePickerFragment4 == null || (dateRangeFormat = eGDSDateRangePickerFragment4.getDateRangeFormat()) == null) ? null : dateRangeFormat.getTemplate());
        String strM23862f = m23862f(egdsSearchFormDatePickerFieldM23854J);
        if ((strM232863b != null && strM232863b.length() != 0) || (strM23862f != null && strM23862f.length() != 0)) {
            if (strM232863b == null) {
                strM232863b = "";
            }
            if (strM23862f == null) {
                strM23862f = "";
            }
            str = strM232863b + strM23862f;
        }
        return EgdsSearchFormDatePickerField.m107483b(egdsSearchFormDatePickerFieldM23854J, null, null, null, null, null, null, null, null, null, null, null, str, 2047, null);
    }

    /* renamed from: F */
    public static final EGDSDatePickerFlexibilityContentFragment m23850F(EGDSDatePickerFlexibilityDatesContentFragment eGDSDatePickerFlexibilityDatesContentFragment, EGDSOpenDatePickerActionFragment.DatePicker datePicker) {
        EGDSDatePickerFlexibilityContentFragment.FlexibleDatesContent flexibleDatesContent;
        EGDSDateRangePickerFragment.FlexibleDateContent flexibleDateContent;
        EGDSDateRangePickerFragment eGDSDateRangePickerFragment = datePicker.getEGDSDateRangePickerFragment();
        String str = null;
        EGDSDatePickerFlexibilityContentFragment eGDSDatePickerFlexibilityContentFragment = (eGDSDateRangePickerFragment == null || (flexibleDateContent = eGDSDateRangePickerFragment.getFlexibleDateContent()) == null) ? null : flexibleDateContent.getEGDSDatePickerFlexibilityContentFragment();
        EGDSDatePickerFlexibilityContentFragment.CalendarContent calendarContent = eGDSDatePickerFlexibilityContentFragment != null ? eGDSDatePickerFlexibilityContentFragment.getCalendarContent() : null;
        EGDSDatePickerFlexibilityContentFragment.ContentSelector contentSelector = eGDSDatePickerFlexibilityContentFragment != null ? eGDSDatePickerFlexibilityContentFragment.getContentSelector() : null;
        EGDSDatePickerFlexibilityContentFragment.FlexibilityLabel flexibilityLabel = eGDSDatePickerFlexibilityContentFragment != null ? eGDSDatePickerFlexibilityContentFragment.getFlexibilityLabel() : null;
        if (eGDSDatePickerFlexibilityContentFragment != null && (flexibleDatesContent = eGDSDatePickerFlexibilityContentFragment.getFlexibleDatesContent()) != null) {
            str = flexibleDatesContent.get__typename();
        }
        if (str == null) {
            str = "";
        }
        return new EGDSDatePickerFlexibilityContentFragment(calendarContent, contentSelector, new EGDSDatePickerFlexibilityContentFragment.FlexibleDatesContent(str, eGDSDatePickerFlexibilityDatesContentFragment), flexibilityLabel);
    }

    /* renamed from: G */
    public static final EGDSDateRangePickerFragment.FlexibleDateContent m23851G(EGDSDateRangePickerFragment.FlexibleDateContent flexibleDateContent, List<EGDSDatePickerFlexibilityCalendarContentFragment.FlexibleDateOption> list) {
        EGDSDatePickerFlexibilityCalendarContentFragment eGDSDatePickerFlexibilityCalendarContentFragment;
        EGDSDatePickerFlexibilityCalendarContentFragment eGDSDatePickerFlexibilityCalendarContentFragment2;
        EGDSDatePickerFlexibilityContentFragment eGDSDatePickerFlexibilityContentFragment = flexibleDateContent.getEGDSDatePickerFlexibilityContentFragment();
        String str = flexibleDateContent.get__typename();
        EGDSDatePickerFlexibilityContentFragment.CalendarContent calendarContent = flexibleDateContent.getEGDSDatePickerFlexibilityContentFragment().getCalendarContent();
        EGDSDatePickerFlexibilityCalendarContentFragment.Title title = null;
        String str2 = calendarContent != null ? calendarContent.get__typename() : null;
        if (str2 == null) {
            str2 = "";
        }
        EGDSDatePickerFlexibilityContentFragment.CalendarContent calendarContent2 = eGDSDatePickerFlexibilityContentFragment.getCalendarContent();
        String formElementId = (calendarContent2 == null || (eGDSDatePickerFlexibilityCalendarContentFragment2 = calendarContent2.getEGDSDatePickerFlexibilityCalendarContentFragment()) == null) ? null : eGDSDatePickerFlexibilityCalendarContentFragment2.getFormElementId();
        String str3 = formElementId != null ? formElementId : "";
        EGDSDatePickerFlexibilityContentFragment.CalendarContent calendarContent3 = eGDSDatePickerFlexibilityContentFragment.getCalendarContent();
        if (calendarContent3 != null && (eGDSDatePickerFlexibilityCalendarContentFragment = calendarContent3.getEGDSDatePickerFlexibilityCalendarContentFragment()) != null) {
            title = eGDSDatePickerFlexibilityCalendarContentFragment.getTitle();
        }
        return new EGDSDateRangePickerFragment.FlexibleDateContent(str, new EGDSDatePickerFlexibilityContentFragment(new EGDSDatePickerFlexibilityContentFragment.CalendarContent(str2, new EGDSDatePickerFlexibilityCalendarContentFragment(title, str3, list)), eGDSDatePickerFlexibilityContentFragment.getContentSelector(), eGDSDatePickerFlexibilityContentFragment.getFlexibleDatesContent(), eGDSDatePickerFlexibilityContentFragment.getFlexibilityLabel()));
    }

    /* renamed from: H */
    public static final boolean m23852H(@NotNull EGDSOpenDatePickerActionFragment.DatePicker datePicker) {
        Intrinsics.checkNotNullParameter(datePicker, "datePicker");
        List<EgdsToggleButtonGroup.Option> listM23872p = m23872p(m23865i(datePicker));
        Object obj = null;
        if (listM23872p != null) {
            Iterator<T> it = listM23872p.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((EgdsToggleButtonGroup.Option) next).getEgdsToggleButton().getSelected()) {
                    obj = next;
                    break;
                }
            }
            obj = (EgdsToggleButtonGroup.Option) obj;
        }
        return obj != null;
    }

    /* renamed from: I */
    public static final boolean m23853I(@NotNull EGDSDatePickerFlexibilityContentFragment eGDSDatePickerFlexibilityContentFragment) {
        EGDSDatePickerFlexibilityDatesContentFragment eGDSDatePickerFlexibilityDatesContentFragment;
        EGDSDatePickerFlexibilityDatesContentFragment.NightsSelection nightsSelection;
        EGDSDatePickerFlexibleNightsFragment eGDSDatePickerFlexibleNightsFragment;
        EGDSDatePickerFlexibleNightsFragment.IncludeWeekend includeWeekend;
        EgdsBasicCheckBox egdsBasicCheckBox;
        Intrinsics.checkNotNullParameter(eGDSDatePickerFlexibilityContentFragment, "<this>");
        EGDSDatePickerFlexibilityContentFragment.FlexibleDatesContent flexibleDatesContent = eGDSDatePickerFlexibilityContentFragment.getFlexibleDatesContent();
        return ((flexibleDatesContent == null || (eGDSDatePickerFlexibilityDatesContentFragment = flexibleDatesContent.getEGDSDatePickerFlexibilityDatesContentFragment()) == null || (nightsSelection = eGDSDatePickerFlexibilityDatesContentFragment.getNightsSelection()) == null || (eGDSDatePickerFlexibleNightsFragment = nightsSelection.getEGDSDatePickerFlexibleNightsFragment()) == null || (includeWeekend = eGDSDatePickerFlexibleNightsFragment.getIncludeWeekend()) == null || (egdsBasicCheckBox = includeWeekend.getEgdsBasicCheckBox()) == null) ? null : egdsBasicCheckBox.getState()) == kl0.f194392g;
    }

    /* renamed from: J */
    public static final EgdsSearchFormDatePickerField m23854J(EgdsSearchFormDatePickerField egdsSearchFormDatePickerField, EGDSOpenDatePickerActionFragment.DatePicker datePicker) {
        EGDSOpenDatePickerActionFragment eGDSOpenDatePickerActionFragment;
        EgdsSearchFormDatePickerField.Action action = egdsSearchFormDatePickerField.getAction();
        return (action == null || (eGDSOpenDatePickerActionFragment = action.getEGDSOpenDatePickerActionFragment()) == null) ? egdsSearchFormDatePickerField : EgdsSearchFormDatePickerField.m107483b(egdsSearchFormDatePickerField, EgdsSearchFormDatePickerField.Action.m107497b(action, null, EGDSOpenDatePickerActionFragment.m107541b(eGDSOpenDatePickerActionFragment, null, null, datePicker, 3, null), 1, null), null, null, null, null, null, null, null, null, null, null, null, 4094, null);
    }

    @NotNull
    /* renamed from: K */
    public static final EGDSDatePickerFlexibilityCalendarContentFragment.FlexibleDateOption m23855K(@NotNull EGDSDatePickerFlexibilityCalendarContentFragment.FlexibleDateOption flexibleDateOption, boolean z14) {
        Intrinsics.checkNotNullParameter(flexibleDateOption, "<this>");
        return EGDSDatePickerFlexibilityCalendarContentFragment.FlexibleDateOption.m92915b(flexibleDateOption, null, EgdsBasicPillFragment.m200767b(flexibleDateOption.getEgdsBasicPillFragment(), null, null, false, null, null, null, null, null, null, z14, null, null, 3583, null), 1, null);
    }

    @NotNull
    /* renamed from: L */
    public static final List<EGDSDatePickerFlexibilityCalendarContentFragment.FlexibleDateOption> m23856L(List<EGDSDatePickerFlexibilityCalendarContentFragment.FlexibleDateOption> list, int i14) {
        if (list == null) {
            return C41063f.m123527n();
        }
        List<EGDSDatePickerFlexibilityCalendarContentFragment.FlexibleDateOption> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        int i15 = 0;
        for (Object obj : list2) {
            int i16 = i15 + 1;
            if (i15 < 0) {
                C41063f.m123537x();
            }
            arrayList.add(m23855K((EGDSDatePickerFlexibilityCalendarContentFragment.FlexibleDateOption) obj, i15 == i14));
            i15 = i16;
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final EGDSOpenDatePickerActionFragment.DatePicker m23857a(EgdsSearchFormDatePickerField egdsSearchFormDatePickerField) {
        EgdsSearchFormDatePickerField.Action action;
        EGDSOpenDatePickerActionFragment eGDSOpenDatePickerActionFragment;
        if (egdsSearchFormDatePickerField == null || (action = egdsSearchFormDatePickerField.getAction()) == null || (eGDSOpenDatePickerActionFragment = action.getEGDSOpenDatePickerActionFragment()) == null) {
            return null;
        }
        return eGDSOpenDatePickerActionFragment.getDatePicker();
    }

    /* renamed from: b */
    public static final String m23858b(EgdsToggleButtonGroup.Option option) {
        MatchResult matchResultM130247d;
        String name = option.getEgdsToggleButton().getName();
        if (name == null || (matchResultM130247d = Regex.m130247d(new Regex("[\\d-]+_[\\d-]+"), name, 0, 2, null)) == null) {
            return null;
        }
        return matchResultM130247d.getValue();
    }

    /* renamed from: c */
    public static final EGDSDateRangePickerFragment m23859c(EgdsSearchFormDatePickerField egdsSearchFormDatePickerField) {
        EGDSOpenDatePickerActionFragment.DatePicker datePickerM23857a = m23857a(egdsSearchFormDatePickerField);
        if (datePickerM23857a != null) {
            return datePickerM23857a.getEGDSDateRangePickerFragment();
        }
        return null;
    }

    /* renamed from: d */
    public static final String m23860d(EgdsSearchFormDatePickerField egdsSearchFormDatePickerField) {
        Object next;
        EgdsBasicPillFragment egdsBasicPillFragment;
        List<EGDSDatePickerFlexibilityCalendarContentFragment.FlexibleDateOption> listM23870n = m23870n(m23866j(egdsSearchFormDatePickerField));
        if (listM23870n != null) {
            Iterator<T> it = listM23870n.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((EGDSDatePickerFlexibilityCalendarContentFragment.FlexibleDateOption) next).getEgdsBasicPillFragment().getSelected()) {
                    break;
                }
            }
            EGDSDatePickerFlexibilityCalendarContentFragment.FlexibleDateOption flexibleDateOption = (EGDSDatePickerFlexibilityCalendarContentFragment.FlexibleDateOption) next;
            if (flexibleDateOption != null && (egdsBasicPillFragment = flexibleDateOption.getEgdsBasicPillFragment()) != null) {
                return egdsBasicPillFragment.getValue();
            }
        }
        return null;
    }

    /* renamed from: e */
    public static final String m23861e(EgdsSearchFormDatePickerField egdsSearchFormDatePickerField) {
        Object next;
        EgdsBasicPillFragment egdsBasicPillFragment;
        List<EGDSDatePickerFlexibleNightsFragment.Option> listM23874r = m23874r(m23866j(egdsSearchFormDatePickerField));
        if (listM23874r != null) {
            Iterator<T> it = listM23874r.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((EGDSDatePickerFlexibleNightsFragment.Option) next).getEgdsBasicPillFragment().getSelected()) {
                    break;
                }
            }
            EGDSDatePickerFlexibleNightsFragment.Option option = (EGDSDatePickerFlexibleNightsFragment.Option) next;
            if (option != null && (egdsBasicPillFragment = option.getEgdsBasicPillFragment()) != null) {
                return egdsBasicPillFragment.getValue();
            }
        }
        return null;
    }

    /* renamed from: f */
    public static final String m23862f(EgdsSearchFormDatePickerField egdsSearchFormDatePickerField) {
        Object next;
        EgdsBasicPillFragment egdsBasicPillFragment;
        String primary;
        List<EGDSDatePickerFlexibilityCalendarContentFragment.FlexibleDateOption> listM23870n = m23870n(m23866j(egdsSearchFormDatePickerField));
        if (listM23870n != null) {
            Iterator<T> it = listM23870n.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                EgdsBasicPillFragment egdsBasicPillFragment2 = ((EGDSDatePickerFlexibilityCalendarContentFragment.FlexibleDateOption) next).getEgdsBasicPillFragment();
                String value = egdsBasicPillFragment2.getValue();
                if (egdsBasicPillFragment2.getSelected() && value != null && value.length() != 0 && Character.isDigit(C41407m.m130424C1(value)) && C41407m.m130424C1(value) != '0') {
                    break;
                }
            }
            EGDSDatePickerFlexibilityCalendarContentFragment.FlexibleDateOption flexibleDateOption = (EGDSDatePickerFlexibilityCalendarContentFragment.FlexibleDateOption) next;
            if (flexibleDateOption != null && (egdsBasicPillFragment = flexibleDateOption.getEgdsBasicPillFragment()) != null && (primary = egdsBasicPillFragment.getPrimary()) != null) {
                return " (" + primary + ")";
            }
        }
        return null;
    }

    /* renamed from: g */
    public static final String m23863g(EgdsSearchFormDatePickerField egdsSearchFormDatePickerField) {
        EgdsCardinalLocalizedText egdsCardinalLocalizedTextM23869m;
        List<EgdsCardinalLocalizedText.Model> listM88234c;
        List<EGDSDatePickerFlexibleNightsFragment.Option> listM23874r;
        Object next;
        EgdsBasicPillFragment egdsBasicPillFragment;
        String primary;
        List<EgdsToggleButtonGroup.Option> listM23872p;
        List<EgdsCardinalLocalizedText.Template> listM88236e;
        CardinalTemplate cardinalTemplate;
        String template;
        EGDSDatePickerFlexibilityContentFragment eGDSDatePickerFlexibilityContentFragmentM23866j = m23866j(egdsSearchFormDatePickerField);
        if (eGDSDatePickerFlexibilityContentFragmentM23866j != null && (egdsCardinalLocalizedTextM23869m = m23869m(eGDSDatePickerFlexibilityContentFragmentM23866j)) != null && (listM88234c = egdsCardinalLocalizedTextM23869m.m88234c()) != null && (listM23874r = m23874r(eGDSDatePickerFlexibilityContentFragmentM23866j)) != null) {
            Iterator<T> it = listM23874r.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((EGDSDatePickerFlexibleNightsFragment.Option) next).getEgdsBasicPillFragment().getSelected()) {
                    break;
                }
            }
            EGDSDatePickerFlexibleNightsFragment.Option option = (EGDSDatePickerFlexibleNightsFragment.Option) next;
            if (option != null && (egdsBasicPillFragment = option.getEgdsBasicPillFragment()) != null && (primary = egdsBasicPillFragment.getPrimary()) != null && (listM23872p = m23872p(eGDSDatePickerFlexibilityContentFragmentM23866j)) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : listM23872p) {
                    if (((EgdsToggleButtonGroup.Option) obj).getEgdsToggleButton().getSelected()) {
                        arrayList.add(obj);
                    }
                }
                List arrayList2 = new ArrayList();
                Iterator it4 = arrayList.iterator();
                while (it4.hasNext()) {
                    String primary2 = ((EgdsToggleButtonGroup.Option) it4.next()).getEgdsToggleButton().getPrimary();
                    String strM130429H1 = primary2 != null ? C41407m.m130429H1(primary2, 3) : null;
                    if (strM130429H1 != null) {
                        arrayList2.add(strM130429H1);
                    }
                }
                EgdsCardinalLocalizedText egdsCardinalLocalizedTextM23869m2 = m23869m(eGDSDatePickerFlexibilityContentFragmentM23866j);
                if (egdsCardinalLocalizedTextM23869m2 != null && (listM88236e = egdsCardinalLocalizedTextM23869m2.m88236e()) != null) {
                    EgdsCardinalLocalizedText.Template template2 = (EgdsCardinalLocalizedText.Template) CollectionsKt.m123365x0(listM88236e, (arrayList2.size() <= listM88236e.size() ? arrayList2.size() : listM88236e.size()) - 1);
                    if (template2 != null && (cardinalTemplate = template2.getCardinalTemplate()) != null && (template = cardinalTemplate.getTemplate()) != null) {
                        if (listM88234c.size() > 1) {
                            arrayList2 = CollectionsKt.m123336i1(arrayList2, listM88234c.size() - 1);
                        }
                        List listM123516c = C41062e.m123516c();
                        listM123516c.add(primary);
                        listM123516c.addAll(arrayList2);
                        List listM123514a = C41062e.m123514a(listM123516c);
                        if (listM88234c.size() < listM123514a.size()) {
                            return null;
                        }
                        int i14 = 0;
                        String strM130407J = template;
                        for (Object obj2 : listM123514a) {
                            int i15 = i14 + 1;
                            if (i14 < 0) {
                                C41063f.m123537x();
                            }
                            strM130407J = C41405k.m130407J(strM130407J, "${" + listM88234c.get(i14).getTemplateModel().getKey() + "}", (String) obj2, false, 4, null);
                            i14 = i15;
                        }
                        return strM130407J;
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: h */
    public static final EGDSDatePickerFlexibilityCalendarContentFragment m23864h(@NotNull EGDSOpenDatePickerActionFragment.DatePicker datePicker) {
        EGDSDatePickerFlexibilityContentFragment.CalendarContent calendarContent;
        Intrinsics.checkNotNullParameter(datePicker, "<this>");
        EGDSDatePickerFlexibilityContentFragment eGDSDatePickerFlexibilityContentFragmentM23865i = m23865i(datePicker);
        if (eGDSDatePickerFlexibilityContentFragmentM23865i == null || (calendarContent = eGDSDatePickerFlexibilityContentFragmentM23865i.getCalendarContent()) == null) {
            return null;
        }
        return calendarContent.getEGDSDatePickerFlexibilityCalendarContentFragment();
    }

    /* renamed from: i */
    public static final EGDSDatePickerFlexibilityContentFragment m23865i(@NotNull EGDSOpenDatePickerActionFragment.DatePicker datePicker) {
        EGDSDateRangePickerFragment.FlexibleDateContent flexibleDateContent;
        Intrinsics.checkNotNullParameter(datePicker, "<this>");
        EGDSDateRangePickerFragment eGDSDateRangePickerFragment = datePicker.getEGDSDateRangePickerFragment();
        if (eGDSDateRangePickerFragment == null || (flexibleDateContent = eGDSDateRangePickerFragment.getFlexibleDateContent()) == null) {
            return null;
        }
        return flexibleDateContent.getEGDSDatePickerFlexibilityContentFragment();
    }

    /* renamed from: j */
    public static final EGDSDatePickerFlexibilityContentFragment m23866j(EgdsSearchFormDatePickerField egdsSearchFormDatePickerField) {
        EGDSDateRangePickerFragment.FlexibleDateContent flexibleDateContent;
        EGDSDateRangePickerFragment eGDSDateRangePickerFragmentM23859c = m23859c(egdsSearchFormDatePickerField);
        if (eGDSDateRangePickerFragmentM23859c == null || (flexibleDateContent = eGDSDateRangePickerFragmentM23859c.getFlexibleDateContent()) == null) {
            return null;
        }
        return flexibleDateContent.getEGDSDatePickerFlexibilityContentFragment();
    }

    /* renamed from: k */
    public static final EGDSDatePickerFlexibilityDatesContentFragment m23867k(EGDSDatePickerFlexibilityContentFragment eGDSDatePickerFlexibilityContentFragment) {
        EGDSDatePickerFlexibilityContentFragment.FlexibleDatesContent flexibleDatesContent;
        if (eGDSDatePickerFlexibilityContentFragment == null || (flexibleDatesContent = eGDSDatePickerFlexibilityContentFragment.getFlexibleDatesContent()) == null) {
            return null;
        }
        return flexibleDatesContent.getEGDSDatePickerFlexibilityDatesContentFragment();
    }

    /* renamed from: l */
    public static final EGDSDatePickerFlexibilityDatesContentFragment m23868l(@NotNull EGDSOpenDatePickerActionFragment.DatePicker datePicker) {
        Intrinsics.checkNotNullParameter(datePicker, "<this>");
        return m23867k(m23865i(datePicker));
    }

    /* renamed from: m */
    public static final EgdsCardinalLocalizedText m23869m(EGDSDatePickerFlexibilityContentFragment eGDSDatePickerFlexibilityContentFragment) {
        EGDSDatePickerFlexibilityContentFragment.FlexibilityLabel flexibilityLabel;
        if (eGDSDatePickerFlexibilityContentFragment == null || (flexibilityLabel = eGDSDatePickerFlexibilityContentFragment.getFlexibilityLabel()) == null) {
            return null;
        }
        return flexibilityLabel.getEgdsCardinalLocalizedText();
    }

    /* renamed from: n */
    public static final List<EGDSDatePickerFlexibilityCalendarContentFragment.FlexibleDateOption> m23870n(EGDSDatePickerFlexibilityContentFragment eGDSDatePickerFlexibilityContentFragment) {
        EGDSDatePickerFlexibilityContentFragment.CalendarContent calendarContent;
        EGDSDatePickerFlexibilityCalendarContentFragment eGDSDatePickerFlexibilityCalendarContentFragment;
        if (eGDSDatePickerFlexibilityContentFragment == null || (calendarContent = eGDSDatePickerFlexibilityContentFragment.getCalendarContent()) == null || (eGDSDatePickerFlexibilityCalendarContentFragment = calendarContent.getEGDSDatePickerFlexibilityCalendarContentFragment()) == null) {
            return null;
        }
        return eGDSDatePickerFlexibilityCalendarContentFragment.m92912a();
    }

    @NotNull
    /* renamed from: o */
    public static final FlexibleDates m23871o(@NotNull EnumC20426g mode, EgdsSearchFormDatePickerField egdsSearchFormDatePickerField) {
        List listM123527n;
        Intrinsics.checkNotNullParameter(mode, "mode");
        int i14 = a.f27429a[mode.ordinal()];
        if (i14 == 1) {
            return new FlexibleDates(m23860d(egdsSearchFormDatePickerField), null, null, 6, null);
        }
        if (i14 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        List<EgdsToggleButtonGroup.Option> listM23872p = m23872p(m23866j(egdsSearchFormDatePickerField));
        if (listM23872p != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM23872p) {
                if (((EgdsToggleButtonGroup.Option) obj).getEgdsToggleButton().getSelected()) {
                    arrayList.add(obj);
                }
            }
            listM123527n = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String strM23858b = m23858b((EgdsToggleButtonGroup.Option) it.next());
                if (strM23858b != null) {
                    listM123527n.add(strM23858b);
                }
            }
        } else {
            listM123527n = C41063f.m123527n();
        }
        String strM23861e = m23861e(egdsSearchFormDatePickerField);
        EGDSDatePickerFlexibilityContentFragment eGDSDatePickerFlexibilityContentFragmentM23866j = m23866j(egdsSearchFormDatePickerField);
        return new FlexibleDates(strM23861e, eGDSDatePickerFlexibilityContentFragmentM23866j != null ? Boolean.valueOf(m23853I(eGDSDatePickerFlexibilityContentFragmentM23866j)) : null, listM123527n);
    }

    /* renamed from: p */
    public static final List<EgdsToggleButtonGroup.Option> m23872p(EGDSDatePickerFlexibilityContentFragment eGDSDatePickerFlexibilityContentFragment) {
        EGDSDatePickerFlexibilityDatesContentFragment eGDSDatePickerFlexibilityDatesContentFragmentM23867k;
        if (eGDSDatePickerFlexibilityContentFragment == null || (eGDSDatePickerFlexibilityDatesContentFragmentM23867k = m23867k(eGDSDatePickerFlexibilityContentFragment)) == null) {
            return null;
        }
        return m23873q(eGDSDatePickerFlexibilityDatesContentFragmentM23867k);
    }

    /* renamed from: q */
    public static final List<EgdsToggleButtonGroup.Option> m23873q(EGDSDatePickerFlexibilityDatesContentFragment eGDSDatePickerFlexibilityDatesContentFragment) {
        EGDSDatePickerFlexibilityDatesContentFragment.MonthsSelection monthsSelection;
        EGDSDatePickerFlexibleMonthsFragment eGDSDatePickerFlexibleMonthsFragment;
        EGDSDatePickerFlexibleMonthsFragment.ToggleOptions toggleOptions;
        EgdsToggleButtonGroup egdsToggleButtonGroup;
        if (eGDSDatePickerFlexibilityDatesContentFragment == null || (monthsSelection = eGDSDatePickerFlexibilityDatesContentFragment.getMonthsSelection()) == null || (eGDSDatePickerFlexibleMonthsFragment = monthsSelection.getEGDSDatePickerFlexibleMonthsFragment()) == null || (toggleOptions = eGDSDatePickerFlexibleMonthsFragment.getToggleOptions()) == null || (egdsToggleButtonGroup = toggleOptions.getEgdsToggleButtonGroup()) == null) {
            return null;
        }
        return egdsToggleButtonGroup.m88467a();
    }

    /* renamed from: r */
    public static final List<EGDSDatePickerFlexibleNightsFragment.Option> m23874r(EGDSDatePickerFlexibilityContentFragment eGDSDatePickerFlexibilityContentFragment) {
        return m23875s(eGDSDatePickerFlexibilityContentFragment != null ? m23867k(eGDSDatePickerFlexibilityContentFragment) : null);
    }

    /* renamed from: s */
    public static final List<EGDSDatePickerFlexibleNightsFragment.Option> m23875s(EGDSDatePickerFlexibilityDatesContentFragment eGDSDatePickerFlexibilityDatesContentFragment) {
        EGDSDatePickerFlexibilityDatesContentFragment.NightsSelection nightsSelection;
        EGDSDatePickerFlexibleNightsFragment eGDSDatePickerFlexibleNightsFragment;
        if (eGDSDatePickerFlexibilityDatesContentFragment == null || (nightsSelection = eGDSDatePickerFlexibilityDatesContentFragment.getNightsSelection()) == null || (eGDSDatePickerFlexibleNightsFragment = nightsSelection.getEGDSDatePickerFlexibleNightsFragment()) == null) {
            return null;
        }
        return eGDSDatePickerFlexibleNightsFragment.m92973c();
    }

    /* renamed from: t */
    public static final EgdsBasicCheckBox m23876t(EGDSDatePickerFlexibilityDatesContentFragment eGDSDatePickerFlexibilityDatesContentFragment) {
        EGDSDatePickerFlexibilityDatesContentFragment.NightsSelection nightsSelection;
        EGDSDatePickerFlexibleNightsFragment eGDSDatePickerFlexibleNightsFragment;
        EGDSDatePickerFlexibleNightsFragment.IncludeWeekend includeWeekend;
        if (eGDSDatePickerFlexibilityDatesContentFragment == null || (nightsSelection = eGDSDatePickerFlexibilityDatesContentFragment.getNightsSelection()) == null || (eGDSDatePickerFlexibleNightsFragment = nightsSelection.getEGDSDatePickerFlexibleNightsFragment()) == null || (includeWeekend = eGDSDatePickerFlexibleNightsFragment.getIncludeWeekend()) == null) {
            return null;
        }
        return includeWeekend.getEgdsBasicCheckBox();
    }

    /* renamed from: u */
    public static final EGDSMaxLengthInputValidationFragment m23877u(EgdsSearchFormDatePickerField egdsSearchFormDatePickerField) {
        List<EgdsSearchFormDatePickerField.Validation> listM107495m;
        Object next;
        EGDSInputValidationFragment eGDSInputValidationFragment;
        if (egdsSearchFormDatePickerField != null && (listM107495m = egdsSearchFormDatePickerField.m107495m()) != null) {
            Iterator<T> it = listM107495m.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((EgdsSearchFormDatePickerField.Validation) next).getEGDSInputValidationFragment().getEGDSMaxLengthInputValidationFragment() != null) {
                    break;
                }
            }
            EgdsSearchFormDatePickerField.Validation validation = (EgdsSearchFormDatePickerField.Validation) next;
            if (validation != null && (eGDSInputValidationFragment = validation.getEGDSInputValidationFragment()) != null) {
                return eGDSInputValidationFragment.getEGDSMaxLengthInputValidationFragment();
            }
        }
        return null;
    }

    /* renamed from: v */
    public static final EGDSRequiredInputValidationFragment m23878v(EgdsSearchFormDatePickerField egdsSearchFormDatePickerField) {
        List<EgdsSearchFormDatePickerField.Validation> listM107495m;
        Object next;
        EGDSInputValidationFragment eGDSInputValidationFragment;
        if (egdsSearchFormDatePickerField != null && (listM107495m = egdsSearchFormDatePickerField.m107495m()) != null) {
            Iterator<T> it = listM107495m.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((EgdsSearchFormDatePickerField.Validation) next).getEGDSInputValidationFragment().getEGDSRequiredInputValidationFragment() != null) {
                    break;
                }
            }
            EgdsSearchFormDatePickerField.Validation validation = (EgdsSearchFormDatePickerField.Validation) next;
            if (validation != null && (eGDSInputValidationFragment = validation.getEGDSInputValidationFragment()) != null) {
                return eGDSInputValidationFragment.getEGDSRequiredInputValidationFragment();
            }
        }
        return null;
    }

    /* renamed from: w */
    public static final EGDSDateRangePickerFragment.SelectedEndDate m23879w(EGDSOpenDatePickerActionFragment.DatePicker datePicker, LocalDate localDate) {
        EGDSDateRangePickerFragment.SelectedEndDate selectedEndDate;
        String str = null;
        if (localDate == null) {
            return null;
        }
        EGDSDateRangePickerFragment eGDSDateRangePickerFragment = datePicker.getEGDSDateRangePickerFragment();
        if (eGDSDateRangePickerFragment != null && (selectedEndDate = eGDSDateRangePickerFragment.getSelectedEndDate()) != null) {
            str = selectedEndDate.get__typename();
        }
        if (str == null) {
            str = "";
        }
        return new EGDSDateRangePickerFragment.SelectedEndDate(str, C5053h.m23930c(localDate));
    }

    /* renamed from: x */
    public static final int m23880x(@NotNull List<EGDSDatePickerFlexibilityCalendarContentFragment.FlexibleDateOption> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        int i14 = 0;
        for (Object obj : list) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            if (((EGDSDatePickerFlexibilityCalendarContentFragment.FlexibleDateOption) obj).getEgdsBasicPillFragment().getSelected()) {
                return i14;
            }
            i14 = i15;
        }
        return 0;
    }

    /* renamed from: y */
    public static final EGDSDateRangePickerFragment.SelectedStartDate m23881y(EGDSOpenDatePickerActionFragment.DatePicker datePicker, LocalDate localDate) {
        String str;
        EGDSDateRangePickerFragment.SelectedStartDate selectedStartDate;
        if (localDate == null) {
            return null;
        }
        EGDSDateRangePickerFragment eGDSDateRangePickerFragment = datePicker.getEGDSDateRangePickerFragment();
        if (eGDSDateRangePickerFragment == null || (selectedStartDate = eGDSDateRangePickerFragment.getSelectedStartDate()) == null || (str = selectedStartDate.get__typename()) == null) {
            str = "";
        }
        return new EGDSDateRangePickerFragment.SelectedStartDate(str, C5053h.m23930c(localDate));
    }

    /* renamed from: z */
    public static final List<EgdsBasicTabs.Tab> m23882z(EGDSDatePickerFlexibilityContentFragment eGDSDatePickerFlexibilityContentFragment) {
        EGDSDatePickerFlexibilityContentFragment.ContentSelector contentSelector;
        EgdsBasicTabs egdsBasicTabs;
        if (eGDSDatePickerFlexibilityContentFragment == null || (contentSelector = eGDSDatePickerFlexibilityContentFragment.getContentSelector()) == null || (egdsBasicTabs = contentSelector.getEgdsBasicTabs()) == null) {
            return null;
        }
        return egdsBasicTabs.m87468b();
    }
}
