package wo2;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.analytics.Analytics;
import com.expedia.cars.utils.FareFinderIcons;
import com.expedia.cars.utils.TimeFormattersKt;
import com.expedia.deeplink.cars.CarResultsDeepLinkParserKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.utils.ShoppingGraphqlBatchingKeys;
import ge.CardinalTemplate;
import ge.EgdsBasicLocalizedText;
import ge.EgdsBasicOption;
import ge.EgdsBasicSelect;
import ge.EgdsButton;
import ge.EgdsCardinalLocalizedText;
import ge.EgdsLocalizedText;
import ge.TemplateModel;
import gq2.C30573a;
import j10.EGDSDateRangePickerFragment;
import j10.EGDSOpenDatePickerActionFragment;
import j10.EgdsSearchFormDatePickerField;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import ke.ClientSideAnalytics;
import ke.Date;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import l10.ClientSideImpressionEventAnalyticsFragment;
import l10.EGDSErrorSummaryFragment;
import l10.EGDSInputValidationFragment;
import l10.EGDSRequiredInputValidationFragment;
import l10.EGDSSearchFormButtonFragment;
import l10.EGDSSearchPlaybackFragment;
import l10.EGDSSubmitSearchFormActionFragment;
import md0.am0;
import md0.cl0;
import md0.kl0;
import md0.kr2;
import md0.vr0;
import n10.EgdsSearchFormLocationField;
import n10.OpenTypeaheadActionFragment;
import n10.TypeaheadInfoFragment;
import org.jetbrains.annotations.NotNull;
import q10.EGDSBasicCheckBoxFragment;
import q10.SearchFormClientSideAnalyticsFragment;
import re.EgdsOptionFragment;
import x00.CarSearchFormDriverAgeCheckFragment;
import x00.CarsSearchFormFragment;
import x00.EGDSCheckBoxFragment;
import x00.EGDSNumberInputFieldFragment;

/* compiled from: FallbackCarsSearchFormData.kt */
@Metadata(m122959d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\u00020#2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b$\u0010%J\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00101\u001a\u000200H\u0002¢\u0006\u0004\b1\u00102R\u001a\u00105\u001a\b\u0012\u0004\u0012\u0002030&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00104¨\u00066"}, m122960d2 = {"Lwo2/b;", "", "<init>", "()V", "", "isUKPOS", "Lx00/e;", "b", "(Z)Lx00/e;", "supportDateless", "Lj10/f0;", "i", "(Z)Lj10/f0;", "Lre/pt;", "m", "(Z)Lre/pt;", "Ll10/v0;", "h", "()Ll10/v0;", "Lx00/a;", PhoneLaunchActivity.TAG, "()Lx00/a;", "isPickUp", "Ln10/a;", "k", "(Z)Ln10/a;", "Ln10/a$a;", "n", "(Z)Ln10/a$a;", "Lj10/f0$a;", "d", "(Z)Lj10/f0$a;", "Lj10/q$b;", "e", "(Z)Lj10/q$b;", "Lge/v0;", "g", "(ZZ)Lge/v0;", "", "Lge/v0$c;", "p", "(Z)Ljava/util/List;", "Ll10/c0;", "o", "()Ll10/c0;", "Lx00/e$h;", "l", "()Lx00/e$h;", "Ll10/j$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ll10/j$b;", "", "Ljava/util/List;", "timeList", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wo2.b */
/* loaded from: classes2.dex */
public final class C80110b {

    /* renamed from: a */
    @NotNull
    public static final C80110b f330949a = new C80110b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> timeList = C41063f.m123530q("12:00am", "12:15am", "12:30am", "12:45am", "01:00am", "01:15am", "01:30am", "01:45am", "02:00am", "02:15am", "02:30am", "02:45am", "03:00am", "03:15am", "03:30am", "03:45am", "04:00am", "04:15am", "04:30am", "04:45am", "05:00am", "05:15am", "05:30am", "05:45am", "06:00am", "06:15am", "06:30am", "06:45am", "07:00am", "07:15am", "07:30am", "07:45am", "08:00am", "08:15am", "08:30am", "08:45am", "09:00am", "09:15am", "09:30am", "09:45am", "10:00am", "10:15am", "10:30am", "10:45am", "11:00am", "11:15am", "11:30am", "11:45am", "12:00pm", "12:15pm", "12:30pm", "12:45pm", "01:00pm", "01:15pm", "01:30pm", "01:45pm", "02:00pm", "02:15pm", "02:30pm", "02:45pm", "03:00pm", "03:15pm", "03:30pm", "03:45pm", "04:00pm", "04:15pm", "04:30pm", "04:45pm", "05:00pm", "05:15pm", "05:30pm", "05:45pm", "06:00pm", "06:15pm", "06:30pm", "06:45pm", "07:00pm", "07:15pm", "07:30pm", "07:45pm", "08:00pm", "08:15pm", "08:30pm", "08:45pm", "09:00pm", "09:15pm", "09:30pm", "09:45pm", "10:00pm", "10:15pm", "10:30pm", "10:45pm", "11:00pm", "11:15pm", "11:30pm", "11:45pm");

    /* renamed from: c */
    public static final int f330951c = 8;

    /* renamed from: c */
    public static /* synthetic */ CarsSearchFormFragment m253008c(C80110b c80110b, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        return c80110b.m253011b(z14);
    }

    /* renamed from: j */
    public static /* synthetic */ EgdsSearchFormDatePickerField m253009j(C80110b c80110b, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        return c80110b.m253017i(z14);
    }

    /* renamed from: a */
    public final EGDSErrorSummaryFragment.HeadingTemplate m253010a() {
        return new EGDSErrorSummaryFragment.HeadingTemplate("EGDSCardinalLocalizedText", new EgdsLocalizedText("", null, new EgdsCardinalLocalizedText(null, C41063f.m123527n(), C41063f.m123530q(new EgdsCardinalLocalizedText.Template("", new CardinalTemplate(kr2.f194519i, "Please correct the error to continue")), new EgdsCardinalLocalizedText.Template("", new CardinalTemplate(kr2.f194518h, "Please correct the ${errorCount} errors to continue"))), null, null, ""), null));
    }

    @NotNull
    /* renamed from: b */
    public final CarsSearchFormFragment m253011b(boolean isUKPOS) {
        return new CarsSearchFormFragment("", m253019l(), null, "", new CarsSearchFormFragment.ErrorSummary("", new EGDSErrorSummaryFragment("search_form_error_summary", null, null, "To continue, please correct the error.", m253010a(), null, new EGDSErrorSummaryFragment.ImpressionAnalytics("ClientSideImpressionEventAnalytics", new ClientSideImpressionEventAnalyticsFragment("error", "App.Cars.Search.Error.Summary.Displayed", "Error summary displayed")))), new CarsSearchFormFragment.PickUpLocation("", m253018k(true)), new CarsSearchFormFragment.DropOffLocation("", m253018k(false)), new CarsSearchFormFragment.Dates("", m253009j(this, false, 1, null)), new CarsSearchFormFragment.PickUpTime("", m253015g(true, isUKPOS)), new CarsSearchFormFragment.DropOffTime("", m253015g(false, isUKPOS)), isUKPOS ? new CarsSearchFormFragment.DriverAgeCheck("", m253014f()) : null, new CarsSearchFormFragment.Search("", m253022o()), "M/d/yyyy", null);
    }

    /* renamed from: d */
    public final EgdsSearchFormDatePickerField.Action m253012d(boolean supportDateless) {
        return new EgdsSearchFormDatePickerField.Action("", new EGDSOpenDatePickerActionFragment(null, new EGDSOpenDatePickerActionFragment.Analytics("", new SearchFormClientSideAnalyticsFragment("car date open", "App.Car.Calendar.Open", null)), m253013e(supportDateless)));
    }

    /* renamed from: e */
    public final EGDSOpenDatePickerActionFragment.DatePicker m253013e(boolean supportDateless) {
        LocalDate localDatePlusDays = supportDateless ? LocalDate.now().plusDays(1L) : LocalDate.now();
        LocalDate localDatePlusMonths = LocalDate.now().plusMonths(15L);
        LocalDate localDatePlusDays2 = LocalDate.now().plusDays(10L);
        LocalDate localDatePlusDays3 = LocalDate.now().plusDays(11L);
        return new EGDSOpenDatePickerActionFragment.DatePicker("", new EGDSDateRangePickerFragment("Done", "Clear", "MMM d", null, null, "End Date", am0.f187917j, null, null, true, new EGDSDateRangePickerFragment.SelectedEndDate("", new Date(localDatePlusDays3.getDayOfMonth(), localDatePlusDays3.getMonthValue(), localDatePlusDays3.getYear())), new EGDSDateRangePickerFragment.SelectedStartDate("", new Date(localDatePlusDays2.getDayOfMonth(), localDatePlusDays2.getMonthValue(), localDatePlusDays2.getYear())), Boolean.valueOf(supportDateless), "Start Date", new EGDSDateRangePickerFragment.ValidDaysLowerBoundInclusive("", new Date(localDatePlusDays.getDayOfMonth(), localDatePlusDays.getMonthValue(), localDatePlusDays.getYear())), new EGDSDateRangePickerFragment.ValidDaysUpperBoundInclusive("", new Date(localDatePlusMonths.getDayOfMonth(), localDatePlusMonths.getMonthValue(), localDatePlusMonths.getYear())), new EGDSDateRangePickerFragment.SubmitButtonAnalytics("ClientSideAnalytics", new SearchFormClientSideAnalyticsFragment("car date submit", "App.Car.Calendar.Submit", null)), new EGDSDateRangePickerFragment.StartDateButtonAnalytics("ClientSideAnalytics", new SearchFormClientSideAnalyticsFragment("car date start", "App.Car.Calendar.Start.Date.Click", null)), new EGDSDateRangePickerFragment.EndDateButtonAnalytics("ClientSideAnalytics", new SearchFormClientSideAnalyticsFragment("car date end", "App.Car.Calendar.End.Date.Click", null)), new EGDSDateRangePickerFragment.ClearDatesButtonAnalytics("ClientSideAnalytics", new SearchFormClientSideAnalyticsFragment("car dates clear", "App.Car.Calendar.ClearDates.Submit", null)), new EGDSDateRangePickerFragment.NextButtonAnalytics("ClientSideAnalytics", new SearchFormClientSideAnalyticsFragment("car date next", "App.Car.Calendar.Next.Month.Click", null)), new EGDSDateRangePickerFragment.PreviousButtonAnalytics("ClientSideAnalytics", new SearchFormClientSideAnalyticsFragment("car date previous", "App.Car.Calendar.Previous.Month.Click", null)), null), null);
    }

    /* renamed from: f */
    public final CarSearchFormDriverAgeCheckFragment m253014f() {
        return new CarSearchFormDriverAgeCheckFragment("", "Driver age", new CarSearchFormDriverAgeCheckFragment.DriverAge("", new EGDSNumberInputFieldFragment("driver_age", null, null, "Age", null, null, null, null, false, Boolean.TRUE, C41062e.m123518e(new EGDSNumberInputFieldFragment.Validation("", new EGDSInputValidationFragment("", null, null, null, new EGDSRequiredInputValidationFragment("Please enter the age of the driver"), null, null))), null, "")), new CarSearchFormDriverAgeCheckFragment.DriverAgeRequired("", new EGDSCheckBoxFragment("", new EGDSBasicCheckBoxFragment("Young or senior drivers may be required to pay an additional fee.", true, null, null, kl0.f194394i, false, new EGDSBasicCheckBoxFragment.Label("Driver under 30 or over 70 years old"), null, null))));
    }

    /* renamed from: g */
    public final EgdsBasicSelect m253015g(boolean isPickUp, boolean isUKPOS) {
        return new EgdsBasicSelect("", false, isPickUp ? "Your pick-up time must be in the future" : "Your drop-off time must be at least 2 hours after pick-up", null, isPickUp ? "Pick-up time" : "Drop-off time", m253023p(isUKPOS), false, new EgdsBasicSelect.ClickAnalytics("ClientSideAnalytics", new ClientSideAnalytics("car time open", "App.Car.Pick_up.Time.Open", null)));
    }

    @NotNull
    /* renamed from: h */
    public final EGDSSearchPlaybackFragment m253016h() {
        return new EGDSSearchPlaybackFragment(new EGDSSearchPlaybackFragment.Primary("", "", null), new EGDSSearchPlaybackFragment.PrimaryTemplate("", new EgdsLocalizedText("", new EgdsBasicLocalizedText(null, C41063f.m123530q(new EgdsBasicLocalizedText.Model("", new TemplateModel("origin", "origin")), new EgdsBasicLocalizedText.Model("", new TemplateModel("destination", "destination"))), "${origin} to ${destination}", "${origin} to ${destination}"), null, null)), C41063f.m123521h(C30573a.f114240a.m91256b("")), new EGDSSearchPlaybackFragment.ShowAction("", new EGDSSearchPlaybackFragment.OnEGDSShowSearchFormAction("Expand search form", new EGDSSearchPlaybackFragment.Analytics("Show expanded search form", "App.Car.Playback.Show.Form.Button.Click"), new EGDSSearchPlaybackFragment.Icon("icon__mode_edit", "mode_edit"))), new EGDSSearchPlaybackFragment.HideButton("", new EgdsButton("", "Click to collapse search form", false, null, "Close", new EgdsButton.Analytics("ClientSideAnalytics", new ClientSideAnalytics("Search form collapsed", "App.Cruises.Playback.Hide.Button.Clicked", vr0.f205000g)))));
    }

    @NotNull
    /* renamed from: i */
    public final EgdsSearchFormDatePickerField m253017i(boolean supportDateless) {
        return new EgdsSearchFormDatePickerField(m253012d(supportDateless), "car_search_form", null, null, "Dates", null, new EgdsSearchFormDatePickerField.LeftIcon("", new Icon("today", "today", null, FareFinderIcons.ICON_DATE, null, null, null)), "Dates", Boolean.FALSE, null, null, null);
    }

    /* renamed from: k */
    public final EgdsSearchFormLocationField m253018k(boolean isPickUp) {
        return new EgdsSearchFormLocationField(m253021n(isPickUp), isPickUp ? "pick_up_location" : "drop_off_location", isPickUp ? "Please select where you're picking up the vehicle" : "Please select where you're dropping off the vehicle", null, isPickUp ? "Pick-up" : "Same as pick-up", null, new EgdsSearchFormLocationField.LeftIcon("", new Icon("place", "place", null, FareFinderIcons.ICON_PLACE, null, null, null)), isPickUp ? "Pick-up" : "Drop-off", Boolean.FALSE, null, C41063f.m123521h(new EgdsSearchFormLocationField.Validation("", new EGDSInputValidationFragment("", null, null, null, new EGDSRequiredInputValidationFragment("Please select a location"), null, null))), new EgdsSearchFormLocationField.ChangeAnalytics("", new SearchFormClientSideAnalyticsFragment("Location change", isPickUp ? "App.Car.Location.Origin.Change" : "App.Car.Location.Change", null)), new EgdsSearchFormLocationField.CloseAnalytics("", new SearchFormClientSideAnalyticsFragment("Location close", isPickUp ? "App.Car.Location.Origin.Close" : "App.Car.Location.Close", null)), null, null, null, 0, null, null, null);
    }

    /* renamed from: l */
    public final CarsSearchFormFragment.Playback m253019l() {
        return new CarsSearchFormFragment.Playback("", m253016h());
    }

    @NotNull
    /* renamed from: m */
    public final EgdsOptionFragment m253020m(boolean isUKPOS) {
        return new EgdsOptionFragment("EGDSBasicOption", isUKPOS ? "10:30" : "10:30am", TimeFormattersKt.DEFAULT_TIME, Boolean.TRUE);
    }

    /* renamed from: n */
    public final EgdsSearchFormLocationField.Action m253021n(boolean isPickUp) {
        return new EgdsSearchFormLocationField.Action("", new OpenTypeaheadActionFragment(new OpenTypeaheadActionFragment.Analytics("", new SearchFormClientSideAnalyticsFragment("Location selection", "App.Car.Location.Origin.Open", null)), new OpenTypeaheadActionFragment.Info("", new TypeaheadInfoFragment("SearchForm", true, Analytics.CARS_LOB, 10, null, true, 1583, null, "postal_code|consistent_display|cars_rental|carsclickpopularity|google", "Search by city, airport, or address"))));
    }

    /* renamed from: o */
    public final EGDSSearchFormButtonFragment m253022o() {
        return new EGDSSearchFormButtonFragment(null, null, false, null, new EGDSSearchFormButtonFragment.OnClick("", new EGDSSubmitSearchFormActionFragment(new EGDSSubmitSearchFormActionFragment.Analytics("", new SearchFormClientSideAnalyticsFragment("Search button clicked", "App.Cars.Search.Button.Clicked", null)))), ShoppingGraphqlBatchingKeys.BATCHING_KEY_SEARCH, cl0.f189242g);
    }

    /* renamed from: p */
    public final List<EgdsBasicSelect.Option> m253023p(boolean isUKPOS) {
        String str;
        DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern("hh:mma", Locale.US);
        DateTimeFormatter dateTimeFormatterOfPattern2 = DateTimeFormatter.ofPattern(CarResultsDeepLinkParserKt.CAR_DEFAULT_TIME_FORMAT_PATTERN_24_HOUR_COLON);
        List<String> list = timeList;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (String str2 : list) {
            if (isUKPOS) {
                String upperCase = str2.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                str = LocalTime.parse(upperCase, dateTimeFormatterOfPattern).format(dateTimeFormatterOfPattern2);
            } else {
                str = str2;
            }
            Intrinsics.m123812g(str);
            String upperCase2 = C41405k.m130407J(str2, ":", "", false, 4, null).toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
            boolean zM123810e = Intrinsics.m123810e(str2, "10:30am");
            arrayList.add(new EgdsBasicSelect.Option("EGDSBasicSelect", new EgdsBasicOption(str, Boolean.valueOf(zM123810e), upperCase2, new EgdsBasicOption.ChangeAnalytics("ClientSideAnalytics", new ClientSideAnalytics("car time open", "App.Car.Pick_up.Time.Open", null)))));
        }
        return arrayList;
    }
}
