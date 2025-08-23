package wo2;

import ap2.C5053h;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.FareFinderIcons;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.CardinalTemplate;
import ge.EgdsBasicCheckBox;
import ge.EgdsBasicTab;
import ge.EgdsBasicTabs;
import ge.EgdsCardinalLocalizedText;
import ge.EgdsToggleButton;
import ge.EgdsToggleButtonGroup;
import ge.TemplateModel;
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
import java.time.format.DateTimeFormatter;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.ClientSideIncludeURLsAnalytics;
import ke.Date;
import kotlin.C73823s;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import l10.EGDSInputValidationFragment;
import l10.EGDSMaxLengthInputValidationFragment;
import l10.EGDSRequiredInputValidationFragment;
import md0.am0;
import md0.kl0;
import md0.kr2;
import md0.uh1;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import q10.SearchFormClientSideAnalyticsFragment;
import re.EgdsBasicPillFragment;

/* compiled from: FallbackDatePickerFieldData.kt */
@Metadata(m122959d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJE\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0011\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0004¢\u0006\u0004\b\u001b\u0010\u001cJ=\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010!\u001a\u00020 2\u0006\u0010\u0011\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020&2\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b'\u0010(J\u0015\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)H\u0002¢\u0006\u0004\b+\u0010,J\u0015\u0010-\u001a\b\u0012\u0004\u0012\u00020*0)H\u0002¢\u0006\u0004\b-\u0010,J\u0015\u0010/\u001a\b\u0012\u0004\u0012\u00020.0)H\u0002¢\u0006\u0004\b/\u0010,J\u000f\u00101\u001a\u000200H\u0002¢\u0006\u0004\b1\u00102J\u0015\u00104\u001a\b\u0012\u0004\u0012\u0002030)H\u0002¢\u0006\u0004\b4\u0010,JG\u0010;\u001a\u00020:2\b\u00105\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u00106\u001a\u00020\u00152\b\b\u0002\u0010\u0019\u001a\u00020\u00042\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u00152\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\b;\u0010<J\u0015\u0010>\u001a\b\u0012\u0004\u0012\u00020=0)H\u0002¢\u0006\u0004\b>\u0010,J\u001f\u0010@\u001a\b\u0012\u0004\u0012\u00020?0)2\b\b\u0002\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b@\u0010AJ1\u0010D\u001a\u00020?2\u0006\u0010C\u001a\u00020B2\u0006\u00106\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0019\u001a\u00020\u0004H\u0002¢\u0006\u0004\bD\u0010EJ\u001d\u0010G\u001a\b\u0012\u0004\u0012\u00020F0)2\u0006\u0010\u0019\u001a\u00020\u0004H\u0002¢\u0006\u0004\bG\u0010AJ/\u0010H\u001a\u00020F2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0004H\u0002¢\u0006\u0004\bH\u0010I¨\u0006J"}, m122960d2 = {"Lwo2/f;", "", "<init>", "()V", "", "supportDateless", "supportMaxFourMonthTemplate", "isDatePresent", "isSameDaySelectionAllowed", "isSupportFallbackFlexDateVrbo", "Lj10/f0;", "g", "(ZZZZZ)Lj10/f0;", "flexibleMonthsSelected", "Lj10/q$b;", "b", "(ZZZZZZ)Lj10/q$b;", "monthsSelected", "Lj10/a$e;", "o", "(ZZZ)Lj10/a$e;", "", "primary", "subText", "name", "selected", "Lge/wa;", "i", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lge/wa;", "Lj10/f0$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZZZZZ)Lj10/f0$a;", "Lh10/e$d;", "q", "(ZZ)Lh10/e$d;", "Lh10/e$b;", "j", "()Lh10/e$b;", "Lh10/e$c;", "l", "(Z)Lh10/e$c;", "", "Lge/t1$d;", "n", "()Ljava/util/List;", "k", "Lge/t1$b;", "m", "Lh10/r$a;", "r", "()Lh10/r$a;", "Lh10/a$a;", "p", Constants.HOTEL_FILTER_ACCESSIBILITY, "value", "id", "Lre/hs$e;", "selectAnalytics", "Lre/hs;", "e", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lre/hs$e;)Lre/hs;", "Lj10/f0$e;", "d", "Lh10/r$b;", Defaults.ABLY_VERSION_PARAM, "(Z)Ljava/util/List;", "", "number", "t", "(ILjava/lang/String;Ljava/lang/String;Z)Lh10/r$b;", "Lge/xa$a;", "s", "w", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lge/xa$a;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wo2.f */
/* loaded from: classes2.dex */
public final class C80114f {
    /* renamed from: c */
    public static /* synthetic */ EGDSOpenDatePickerActionFragment.DatePicker m253035c(C80114f c80114f, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            z16 = false;
        }
        if ((i14 & 8) != 0) {
            z17 = true;
        }
        if ((i14 & 16) != 0) {
            z18 = false;
        }
        if ((i14 & 32) != 0) {
            z19 = false;
        }
        return c80114f.m253040b(z14, z15, z16, z17, z18, z19);
    }

    /* renamed from: f */
    public static /* synthetic */ EgdsBasicPillFragment m253036f(C80114f c80114f, String str, String str2, String str3, boolean z14, String str4, EgdsBasicPillFragment.SelectAnalytics selectAnalytics, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            z14 = false;
        }
        boolean z15 = z14;
        if ((i14 & 16) != 0) {
            str4 = null;
        }
        return c80114f.m253042e(str, str2, str3, z15, str4, selectAnalytics);
    }

    /* renamed from: h */
    public static /* synthetic */ EgdsSearchFormDatePickerField m253037h(C80114f c80114f, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        if ((i14 & 2) != 0) {
            z15 = true;
        }
        if ((i14 & 4) != 0) {
            z16 = true;
        }
        if ((i14 & 8) != 0) {
            z17 = false;
        }
        if ((i14 & 16) != 0) {
            z18 = false;
        }
        return c80114f.m253043g(z14, z15, z16, z17, z18);
    }

    /* renamed from: u */
    public static /* synthetic */ EGDSDatePickerFlexibleNightsFragment.Option m253038u(C80114f c80114f, int i14, String str, String str2, boolean z14, int i15, Object obj) {
        if ((i15 & 8) != 0) {
            z14 = false;
        }
        return c80114f.m253055t(i14, str, str2, z14);
    }

    /* renamed from: a */
    public final EgdsSearchFormDatePickerField.Action m253039a(boolean supportDateless, boolean supportMaxFourMonthTemplate, boolean isDatePresent, boolean isSameDaySelectionAllowed, boolean isSupportFallbackFlexDateVrbo) {
        return new EgdsSearchFormDatePickerField.Action("", new EGDSOpenDatePickerActionFragment(null, new EGDSOpenDatePickerActionFragment.Analytics("", new SearchFormClientSideAnalyticsFragment("Calendar selection", "App.Hotels.Calendar.Open", vr0.f205000g)), m253035c(this, supportDateless, supportMaxFourMonthTemplate, false, isDatePresent, isSameDaySelectionAllowed, isSupportFallbackFlexDateVrbo, 4, null)));
    }

    @NotNull
    /* renamed from: b */
    public final EGDSOpenDatePickerActionFragment.DatePicker m253040b(boolean supportDateless, boolean supportMaxFourMonthTemplate, boolean flexibleMonthsSelected, boolean isDatePresent, boolean isSameDaySelectionAllowed, boolean isSupportFallbackFlexDateVrbo) {
        LocalDate localDatePlusDays = supportDateless ? LocalDate.now().plusDays(1L) : LocalDate.now();
        LocalDate localDatePlusMonths = LocalDate.now().plusMonths(15L);
        C80113e c80113e = C80113e.f330964a;
        LocalDate localDateM253034b = c80113e.m253034b();
        LocalDate localDateM253033a = c80113e.m253033a();
        EGDSDateRangePickerFragment.DateRangeFormat dateRangeFormat = new EGDSDateRangePickerFragment.DateRangeFormat("${startDate}-${endDate}", C41063f.m123530q(new EGDSDateRangePickerFragment.Model("startDate"), new EGDSDateRangePickerFragment.Model("endDate")));
        am0 am0Var = am0.f187917j;
        EGDSDateRangePickerFragment.SelectedEndDate selectedEndDate = isDatePresent ? new EGDSDateRangePickerFragment.SelectedEndDate("", new Date(localDateM253033a.getDayOfMonth(), localDateM253033a.getMonthValue(), localDateM253033a.getYear())) : null;
        EGDSDateRangePickerFragment.SelectedStartDate selectedStartDate = isDatePresent ? new EGDSDateRangePickerFragment.SelectedStartDate("", new Date(localDateM253034b.getDayOfMonth(), localDateM253034b.getMonthValue(), localDateM253034b.getYear())) : null;
        Boolean boolValueOf = Boolean.valueOf(supportDateless);
        EGDSDateRangePickerFragment.ValidDaysLowerBoundInclusive validDaysLowerBoundInclusive = new EGDSDateRangePickerFragment.ValidDaysLowerBoundInclusive("", new Date(localDatePlusDays.getDayOfMonth(), localDatePlusDays.getMonthValue(), localDatePlusDays.getYear()));
        EGDSDateRangePickerFragment.ValidDaysUpperBoundInclusive validDaysUpperBoundInclusive = new EGDSDateRangePickerFragment.ValidDaysUpperBoundInclusive("", new Date(localDatePlusMonths.getDayOfMonth(), localDatePlusMonths.getMonthValue(), localDatePlusMonths.getYear()));
        vr0 vr0Var = vr0.f205000g;
        LocalDate localDate = localDatePlusDays;
        return new EGDSOpenDatePickerActionFragment.DatePicker("", new EGDSDateRangePickerFragment("Done", "Clear", "MMM d", dateRangeFormat, null, "End Date", am0Var, null, 29, isSameDaySelectionAllowed, selectedEndDate, selectedStartDate, boolValueOf, "Start Date", validDaysLowerBoundInclusive, validDaysUpperBoundInclusive, new EGDSDateRangePickerFragment.SubmitButtonAnalytics("ClientSideAnalytics", new SearchFormClientSideAnalyticsFragment("Calendar submit", "App.Hotels.Calendar.Submit", vr0Var)), new EGDSDateRangePickerFragment.StartDateButtonAnalytics("ClientSideAnalytics", new SearchFormClientSideAnalyticsFragment("Calendar start", "App.Hotels.Calendar.Start.Date.Click", vr0Var)), new EGDSDateRangePickerFragment.EndDateButtonAnalytics("ClientSideAnalytics", new SearchFormClientSideAnalyticsFragment("Calendar end", "App.Hotels.Calendar.End.Date.Click", vr0Var)), new EGDSDateRangePickerFragment.ClearDatesButtonAnalytics("ClientSideAnalytics", new SearchFormClientSideAnalyticsFragment("Calendar clear dates", "App.Hotels.Calendar.ClearDates.Submit", vr0Var)), new EGDSDateRangePickerFragment.NextButtonAnalytics("ClientSideAnalytics", new SearchFormClientSideAnalyticsFragment("Calendar next", "App.Hotels.Calendar.Next.Month.Click", vr0Var)), new EGDSDateRangePickerFragment.PreviousButtonAnalytics("ClientSideAnalytics", new SearchFormClientSideAnalyticsFragment("Calendar previous", "App.Hotels.Calendar.Previous.Month.Click", vr0Var)), m253050o(flexibleMonthsSelected, supportMaxFourMonthTemplate, isSupportFallbackFlexDateVrbo)), new EGDSSingleDatePickerFragment("Done", "Clear", null, "MMM d", null, am0Var, null, isDatePresent ? new EGDSSingleDatePickerFragment.SelectedStartDate("", new Date(localDateM253034b.getDayOfMonth(), localDateM253034b.getMonthValue(), localDateM253034b.getYear())) : null, null, new EGDSSingleDatePickerFragment.StartDateButtonAnalytics("ClientSideAnalytics", new SearchFormClientSideAnalyticsFragment("flight calendar start date click", "App.Flight.Calendar.Start.Date.Click", vr0Var)), "", new EGDSSingleDatePickerFragment.SubmitButtonAnalytics("ClientSideAnalytics", new SearchFormClientSideAnalyticsFragment("flight calendar submit", "App.Flight.Calendar.Submit", vr0Var)), new EGDSSingleDatePickerFragment.ValidDaysLowerBoundInclusive("", new Date(localDate.getDayOfMonth(), localDate.getMonthValue(), localDate.getYear())), new EGDSSingleDatePickerFragment.ValidDaysUpperBoundInclusive("", new Date(localDatePlusMonths.getDayOfMonth(), localDatePlusMonths.getMonthValue(), localDatePlusMonths.getYear())), ""));
    }

    /* renamed from: d */
    public final List<EgdsSearchFormDatePickerField.Validation> m253041d() {
        return C41063f.m123521h(new EgdsSearchFormDatePickerField.Validation("", new EGDSInputValidationFragment("", null, new EGDSMaxLengthInputValidationFragment("Check out date must be within 29 days of check in date", 29), null, null, null, null)), new EgdsSearchFormDatePickerField.Validation("", new EGDSInputValidationFragment("", null, null, null, new EGDSRequiredInputValidationFragment("Please select valid dates"), null, null)));
    }

    /* renamed from: e */
    public final EgdsBasicPillFragment m253042e(String accessibility, String primary, String value, boolean selected, String id4, EgdsBasicPillFragment.SelectAnalytics selectAnalytics) {
        return new EgdsBasicPillFragment("EGDSBasicPill", accessibility, false, null, id4, primary, primary, selectAnalytics, null, selected, null, value);
    }

    @NotNull
    /* renamed from: g */
    public final EgdsSearchFormDatePickerField m253043g(boolean supportDateless, boolean supportMaxFourMonthTemplate, boolean isDatePresent, boolean isSameDaySelectionAllowed, boolean isSupportFallbackFlexDateVrbo) {
        String strM232863b;
        EgdsSearchFormDatePickerField.Action actionM253039a = m253039a(supportDateless, supportMaxFourMonthTemplate, isDatePresent, isSameDaySelectionAllowed, isSupportFallbackFlexDateVrbo);
        EgdsSearchFormDatePickerField.LeftIcon leftIcon = new EgdsSearchFormDatePickerField.LeftIcon("", new Icon("today", "today", null, FareFinderIcons.ICON_DATE, null, null, null));
        Boolean bool = Boolean.FALSE;
        List<EgdsSearchFormDatePickerField.Validation> listM253041d = m253041d();
        if (isDatePresent) {
            C73823s c73823s = C73823s.f298277a;
            C80113e c80113e = C80113e.f330964a;
            strM232863b = c73823s.m232863b(C5053h.m23930c(c80113e.m253034b()), C5053h.m23930c(c80113e.m253033a()), "EEE MMM d", "${startDate}-${endDate}");
        } else {
            strM232863b = null;
        }
        return new EgdsSearchFormDatePickerField(actionM253039a, "date_form_field", "Check-out date must be after check-in date", null, "Dates", null, leftIcon, "Dates", bool, null, listM253041d, strM232863b);
    }

    @NotNull
    /* renamed from: i */
    public final EgdsToggleButton m253044i(@NotNull String primary, @NotNull String subText, @NotNull String name, boolean selected) {
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(subText, "subText");
        Intrinsics.checkNotNullParameter(name, "name");
        EgdsToggleButton.Icon icon = new EgdsToggleButton.Icon("", new Icon("today", "", uh1.MEDIUM, FareFinderIcons.ICON_DATE, null, null, null));
        String str = "date_form_flexible_toggle_button_" + name;
        vr0 vr0Var = vr0.f205000g;
        return new EgdsToggleButton(primary, subText, str, icon, selected, new EgdsToggleButton.SelectedAnalytics("", new ClientSideAnalytics("Flexible month selection", "Android.Hotels.FlexDateForm.Months.Select." + primary, vr0Var)), new EgdsToggleButton.UnselectedAnalytics("", new ClientSideAnalytics("Flexible month deselection", "Android.Hotels.FlexDateForm.Months.Deselect." + primary, vr0Var)));
    }

    /* renamed from: j */
    public final EGDSDatePickerFlexibilityContentFragment.ContentSelector m253045j() {
        vr0 vr0Var = vr0.f205000g;
        return new EGDSDatePickerFlexibilityContentFragment.ContentSelector("", new EgdsBasicTabs("date_form_nested_flexible_tab_calendar", C41063f.m123530q(new EgdsBasicTabs.Tab("", new EgdsBasicTab("date_form_nested_flexible_tab_calendar", "Calendar", null, new EgdsBasicTab.ClickAnalytics("", new ClientSideAnalytics("Calendar tab select", "Android.Hotels.Calendar.Select", vr0Var)))), new EgdsBasicTabs.Tab("", new EgdsBasicTab("date_form_nested_flexible_tab_dates", "Flexible dates", null, new EgdsBasicTab.ClickAnalytics("", new ClientSideAnalytics("Flexible dates tab select", "Android.Hotels.FlexDateTab.Select", vr0Var)))))));
    }

    /* renamed from: k */
    public final List<EgdsCardinalLocalizedText.Template> m253046k() {
        return C41063f.m123530q(new EgdsCardinalLocalizedText.Template("CardinalTemplate", new CardinalTemplate(kr2.f194522l, "${nightsSelected} in ${monthSelected}")), new EgdsCardinalLocalizedText.Template("CardinalTemplate", new CardinalTemplate(kr2.f194519i, "${nightsSelected} in ${monthSelected}, ${secondMonthSelected}")), new EgdsCardinalLocalizedText.Template("CardinalTemplate", new CardinalTemplate(kr2.f194521k, "${nightsSelected} in ${monthSelected}, ${secondMonthSelected}, ${thirdMonthSelected}")), new EgdsCardinalLocalizedText.Template("CardinalTemplate", new CardinalTemplate(kr2.f194517g, "${nightsSelected} in ${monthSelected}, ${secondMonthSelected}, ${thirdMonthSelected}, ${fourthMonthSelected}")), new EgdsCardinalLocalizedText.Template("CardinalTemplate", new CardinalTemplate(kr2.f194518h, "${nightsSelected} in ${monthSelected}, ${secondMonthSelected}, ${thirdMonthSelected}, ${fourthMonthSelected}...")), new EgdsCardinalLocalizedText.Template("CardinalTemplate", new CardinalTemplate(kr2.f194520j, "${nightsSelected} in ${monthSelected}, ${secondMonthSelected}, ${thirdMonthSelected}, ${fourthMonthSelected}...")));
    }

    /* renamed from: l */
    public final EGDSDatePickerFlexibilityContentFragment.FlexibilityLabel m253047l(boolean supportMaxFourMonthTemplate) {
        return new EGDSDatePickerFlexibilityContentFragment.FlexibilityLabel("", new EgdsCardinalLocalizedText(null, m253048m(), supportMaxFourMonthTemplate ? m253046k() : m253049n(), null, null, ""));
    }

    /* renamed from: m */
    public final List<EgdsCardinalLocalizedText.Model> m253048m() {
        return C41063f.m123530q(new EgdsCardinalLocalizedText.Model("TemplateModel", new TemplateModel("nightsSelected", "nightsSelected")), new EgdsCardinalLocalizedText.Model("TemplateModel", new TemplateModel("monthSelected", "monthSelected")), new EgdsCardinalLocalizedText.Model("TemplateModel", new TemplateModel("secondMonthSelected", "secondMonthSelected")), new EgdsCardinalLocalizedText.Model("TemplateModel", new TemplateModel("thirdMonthSelected", "thirdMonthSelected")), new EgdsCardinalLocalizedText.Model("TemplateModel", new TemplateModel("fourthMonthSelected", "fourthMonthSelected")), new EgdsCardinalLocalizedText.Model("TemplateModel", new TemplateModel("fifthMonthSelected", "fifthMonthSelected")), new EgdsCardinalLocalizedText.Model("TemplateModel", new TemplateModel("sixthMonthSelected", "sixthMonthSelected")));
    }

    /* renamed from: n */
    public final List<EgdsCardinalLocalizedText.Template> m253049n() {
        return C41063f.m123530q(new EgdsCardinalLocalizedText.Template("CardinalTemplate", new CardinalTemplate(kr2.f194522l, "${nightsSelected} in ${monthSelected}")), new EgdsCardinalLocalizedText.Template("CardinalTemplate", new CardinalTemplate(kr2.f194519i, "${nightsSelected} in ${monthSelected}, ${secondMonthSelected}")), new EgdsCardinalLocalizedText.Template("CardinalTemplate", new CardinalTemplate(kr2.f194521k, "${nightsSelected} in ${monthSelected}, ${secondMonthSelected}, ${thirdMonthSelected}")), new EgdsCardinalLocalizedText.Template("CardinalTemplate", new CardinalTemplate(kr2.f194517g, "${nightsSelected} in ${monthSelected}, ${secondMonthSelected}, ${thirdMonthSelected}, ${fourthMonthSelected}")), new EgdsCardinalLocalizedText.Template("CardinalTemplate", new CardinalTemplate(kr2.f194518h, "${nightsSelected} in ${monthSelected}, ${secondMonthSelected}, ${thirdMonthSelected}, ${fourthMonthSelected}, ${fifthMonthSelected}")), new EgdsCardinalLocalizedText.Template("CardinalTemplate", new CardinalTemplate(kr2.f194520j, "${nightsSelected} in ${monthSelected}, ${secondMonthSelected}, ${thirdMonthSelected}, ${fourthMonthSelected}, ${fifthMonthSelected}, ${sixthMonthSelected}")));
    }

    @NotNull
    /* renamed from: o */
    public final EGDSDateRangePickerFragment.FlexibleDateContent m253050o(boolean monthsSelected, boolean supportMaxFourMonthTemplate, boolean isSupportFallbackFlexDateVrbo) {
        return new EGDSDateRangePickerFragment.FlexibleDateContent("", new EGDSDatePickerFlexibilityContentFragment(new EGDSDatePickerFlexibilityContentFragment.CalendarContent("", new EGDSDatePickerFlexibilityCalendarContentFragment(null, "date_form_nested_flexible_field", m253051p())), m253045j(), m253052q(monthsSelected, isSupportFallbackFlexDateVrbo), m253047l(supportMaxFourMonthTemplate)));
    }

    /* renamed from: p */
    public final List<EGDSDatePickerFlexibilityCalendarContentFragment.FlexibleDateOption> m253051p() {
        vr0 vr0Var = vr0.f205000g;
        return C41063f.m123530q(new EGDSDatePickerFlexibilityCalendarContentFragment.FlexibleDateOption("", m253036f(this, "Exact dates", "Exact dates", "0_DAY", true, null, new EgdsBasicPillFragment.SelectAnalytics("ClientSideAnalytics", new EgdsBasicPillFragment.OnClientSideAnalytics("Flexible date selected", "App.Hotels.Calendar.Flexible.Date.Select.0_DAY", vr0Var)), 16, null)), new EGDSDatePickerFlexibilityCalendarContentFragment.FlexibleDateOption("", m253036f(this, "Plus or minus 1 day", "± 1 days", "1_DAY", false, null, new EgdsBasicPillFragment.SelectAnalytics("ClientSideAnalytics", new EgdsBasicPillFragment.OnClientSideAnalytics("Flexible date selected", "App.Hotels.Calendar.Flexible.Date.Select.1_DAY", vr0Var)), 24, null)), new EGDSDatePickerFlexibilityCalendarContentFragment.FlexibleDateOption("", m253036f(this, "Plus or minus 2 days", "± 2 days", "2_DAY", false, null, new EgdsBasicPillFragment.SelectAnalytics("ClientSideAnalytics", new EgdsBasicPillFragment.OnClientSideAnalytics("Flexible date selected", "App.Hotels.Calendar.Flexible.Date.Select.2_DAY", vr0Var)), 24, null)), new EGDSDatePickerFlexibilityCalendarContentFragment.FlexibleDateOption("", m253036f(this, "Plus or minus 3 days", "± 3 days", "3_DAY", false, null, new EgdsBasicPillFragment.SelectAnalytics("ClientSideAnalytics", new EgdsBasicPillFragment.OnClientSideAnalytics("Flexible date selected", "App.Hotels.Calendar.Flexible.Date.Select.3_DAY", vr0Var)), 24, null)), new EGDSDatePickerFlexibilityCalendarContentFragment.FlexibleDateOption("", m253036f(this, "Plus or minus 7 days", "± 7 days", "7_DAY", false, null, new EgdsBasicPillFragment.SelectAnalytics("ClientSideAnalytics", new EgdsBasicPillFragment.OnClientSideAnalytics("Flexible date selected", "App.Hotels.Calendar.Flexible.Date.Select.7_DAY", vr0Var)), 24, null)));
    }

    /* renamed from: q */
    public final EGDSDatePickerFlexibilityContentFragment.FlexibleDatesContent m253052q(boolean monthsSelected, boolean isSupportFallbackFlexDateVrbo) {
        return new EGDSDatePickerFlexibilityContentFragment.FlexibleDatesContent("", new EGDSDatePickerFlexibilityDatesContentFragment(new EGDSDatePickerFlexibilityDatesContentFragment.NightsSelection("", new EGDSDatePickerFlexibleNightsFragment("How long do you want to stay?", m253053r(), m253056v(isSupportFallbackFlexDateVrbo))), new EGDSDatePickerFlexibilityDatesContentFragment.MonthsSelection("", new EGDSDatePickerFlexibleMonthsFragment("When do you want to travel?", "You can select more than one month.", new EGDSDatePickerFlexibleMonthsFragment.ToggleOptions("", new EgdsToggleButtonGroup(m253054s(monthsSelected)))))));
    }

    /* renamed from: r */
    public final EGDSDatePickerFlexibleNightsFragment.IncludeWeekend m253053r() {
        EgdsBasicCheckBox.CheckboxLabel checkboxLabel = new EgdsBasicCheckBox.CheckboxLabel("Must include weekend");
        vr0 vr0Var = vr0.f205000g;
        return new EGDSDatePickerFlexibleNightsFragment.IncludeWeekend("", new EgdsBasicCheckBox(null, checkboxLabel, "date_form_flexible_checkbox", null, kl0.f194394i, true, null, null, false, new EgdsBasicCheckBox.CheckedAnalytics("", new ClientSideIncludeURLsAnalytics("", null, new ClientSideAnalytics("Flexible dates include weekend select", "Android.Hotels.FlexDateForm.Weekend.Select", vr0Var))), new EgdsBasicCheckBox.UncheckedAnalytics("", new ClientSideIncludeURLsAnalytics("", null, new ClientSideAnalytics("Flexible dates does not include weekend select", "Android.Hotels.FlexDateForm.Weekend.Deselect", vr0Var)))));
    }

    /* renamed from: s */
    public final List<EgdsToggleButtonGroup.Option> m253054s(boolean selected) {
        C80111c c80111c = C80111c.f330952a;
        String str = c80111c.m253025b().format(DateTimeFormatter.ofPattern(c80111c.m253027d()));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        String strValueOf = String.valueOf(c80111c.m253025b().getYear());
        String string = c80111c.m253025b().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        EgdsToggleButtonGroup.Option optionM253057w = m253057w(str, strValueOf, string, selected);
        String str2 = c80111c.m253028e().format(DateTimeFormatter.ofPattern(c80111c.m253027d()));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        String strValueOf2 = String.valueOf(c80111c.m253028e().getYear());
        String string2 = c80111c.m253028e().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        EgdsToggleButtonGroup.Option optionM253057w2 = m253057w(str2, strValueOf2, string2, selected);
        String str3 = c80111c.m253030g().format(DateTimeFormatter.ofPattern(c80111c.m253027d()));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        String strValueOf3 = String.valueOf(c80111c.m253030g().getYear());
        String string3 = c80111c.m253030g().toString();
        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
        EgdsToggleButtonGroup.Option optionM253057w3 = m253057w(str3, strValueOf3, string3, selected);
        String str4 = c80111c.m253026c().format(DateTimeFormatter.ofPattern(c80111c.m253027d()));
        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
        String strValueOf4 = String.valueOf(c80111c.m253026c().getYear());
        String string4 = c80111c.m253026c().toString();
        Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
        EgdsToggleButtonGroup.Option optionM253057w4 = m253057w(str4, strValueOf4, string4, selected);
        String str5 = c80111c.m253024a().format(DateTimeFormatter.ofPattern(c80111c.m253027d()));
        Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
        String strValueOf5 = String.valueOf(c80111c.m253024a().getYear());
        String string5 = c80111c.m253024a().toString();
        Intrinsics.checkNotNullExpressionValue(string5, "toString(...)");
        EgdsToggleButtonGroup.Option optionM253057w5 = m253057w(str5, strValueOf5, string5, selected);
        String str6 = c80111c.m253029f().format(DateTimeFormatter.ofPattern(c80111c.m253027d()));
        Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
        String strValueOf6 = String.valueOf(c80111c.m253029f().getYear());
        String string6 = c80111c.m253029f().toString();
        Intrinsics.checkNotNullExpressionValue(string6, "toString(...)");
        return C41063f.m123530q(optionM253057w, optionM253057w2, optionM253057w3, optionM253057w4, optionM253057w5, m253057w(str6, strValueOf6, string6, selected));
    }

    /* renamed from: t */
    public final EGDSDatePickerFlexibleNightsFragment.Option m253055t(int number, String value, String primary, boolean selected) {
        return new EGDSDatePickerFlexibleNightsFragment.Option("", new EgdsBasicPillFragment("", null, false, null, null, "date_form_flexible_nights_pill_" + number, primary, new EgdsBasicPillFragment.SelectAnalytics("", new EgdsBasicPillFragment.OnClientSideAnalytics("Flexible dates duration select", "Android.Hotels.FlexDateForm.Duration.Select." + number, vr0.f205000g)), null, selected, null, value));
    }

    /* renamed from: v */
    public final List<EGDSDatePickerFlexibleNightsFragment.Option> m253056v(boolean isSupportFallbackFlexDateVrbo) {
        List listM123533t = C41063f.m123533t(m253055t(1, "1_DAY", "1 night", true), m253038u(this, 2, "2_DAY_LOWER,3_DAY_UPPER", "2-3 nights", false, 8, null), m253038u(this, 3, "4_DAY_LOWER,5_DAY_UPPER", "4-5 nights", false, 8, null));
        return isSupportFallbackFlexDateVrbo ? CollectionsKt.m123319V0(listM123533t, C41063f.m123530q(m253038u(this, 5, "1_WEEK", "1 week", false, 8, null), m253038u(this, 6, "2_WEEK", "2 weeks", false, 8, null), m253038u(this, 7, "1_MONTH", "1 month", false, 8, null))) : CollectionsKt.m123320W0(listM123533t, m253038u(this, 4, "6_DAY_LOWER,7_DAY_UPPER", "6-7 nights", false, 8, null));
    }

    /* renamed from: w */
    public final EgdsToggleButtonGroup.Option m253057w(String primary, String subText, String name, boolean selected) {
        return new EgdsToggleButtonGroup.Option("", m253044i(primary, subText, name, selected));
    }
}
