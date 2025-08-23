package wo2;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.analytics.clickstream.ClickstreamConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.FareFinderIcons;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.utils.ShoppingGraphqlBatchingKeys;
import e20.PackagesSearchFormFragment;
import e20.PackagesSearchFormSelectionFragment;
import e20.PackagesSearchFormSelectionItem;
import e20.SearchFormPartialStayFragment;
import ge.CardinalTemplate;
import ge.EgdsCardinalLocalizedText;
import ge.EgdsLocalizedText;
import j10.EgdsSearchFormDatePickerField;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.EGDSBasicPillFragment;
import ke.UiEmptyState;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import l10.ClientSideImpressionEventAnalyticsFragment;
import l10.EGDSErrorSummaryFragment;
import l10.EGDSInputValidationFragment;
import l10.EGDSMinLengthInputValidationFragment;
import l10.EGDSRequiredInputValidationFragment;
import l10.EGDSSameValueInputValidationFragment;
import l10.EGDSSearchFormButtonFragment;
import l10.EGDSSearchFormLocationsFieldFragment;
import l10.EGDSSecondaryButtonSwapperFragment;
import l10.EGDSSubmitSearchFormActionFragment;
import l10.EgdsSearchFormInputField;
import md0.ak2;
import md0.cl0;
import md0.kl0;
import md0.kr2;
import n10.EgdsSearchFormLocationField;
import n10.OpenTypeaheadActionFragment;
import n10.TypeaheadInfoFragment;
import org.jetbrains.annotations.NotNull;
import q10.EGDSBasicCheckBoxFragment;
import q10.EgdsSearchFormTravelersField;
import q10.SearchFormClientSideAnalyticsFragment;
import re.IconFragment;
import xo2.C83556a;
import xo2.C83557b;
import xo2.C83560e;

/* compiled from: FallbackPackagesSearchFormData.kt */
@Metadata(m122959d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0019\u001a\u00020\u00182\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u000eH\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020\tH\u0002¢\u0006\u0004\b&\u0010'J'\u0010-\u001a\u00020,2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020(2\u0006\u0010+\u001a\u00020(H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b0\u00101J\u001f\u00106\u001a\u0002052\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u00020(H\u0002¢\u0006\u0004\b6\u00107J\u0019\u00109\u001a\u0002082\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b9\u0010:J\u000f\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\b<\u0010=J?\u0010E\u001a\u00020D2\u0006\u0010>\u001a\u00020(2\u0006\u0010?\u001a\u00020(2\u0006\u0010@\u001a\u00020\t2\u0006\u0010A\u001a\u00020(2\u0006\u0010B\u001a\u00020(2\u0006\u0010C\u001a\u00020(H\u0002¢\u0006\u0004\bE\u0010FJ\u000f\u0010H\u001a\u00020GH\u0002¢\u0006\u0004\bH\u0010IJ\u000f\u0010K\u001a\u00020JH\u0002¢\u0006\u0004\bK\u0010L¨\u0006M"}, m122960d2 = {"Lwo2/j;", "", "<init>", "()V", "Lmd0/ak2;", "packageType", "Le20/a;", "m", "(Lmd0/ak2;)Le20/a;", "", "isDestination", "Ln10/a;", PhoneLaunchActivity.TAG, "(Z)Ln10/a;", "", "Le20/a$a;", "h", "(Lmd0/ak2;)Ljava/util/List;", "Lj10/f0;", "d", "()Lj10/f0;", "Ll10/q1;", "e", "()Ll10/q1;", "Lq10/k1;", "g", "(Lmd0/ak2;)Lq10/k1;", "Ll10/j0;", "b", "()Ll10/j0;", "Ln10/a$a;", "k", "(Z)Ln10/a$a;", "Ll10/j0$d;", "r", "()Ljava/util/List;", "isVertical", "Ll10/g1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Z)Ll10/g1;", "", "description", "id", "token", "Lre/kx;", "j", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lre/kx;", "Ll10/j$b;", "i", "()Ll10/j$b;", "Lmd0/kr2;", "category", "template", "Lge/t1$d;", "q", "(Lmd0/kr2;Ljava/lang/String;)Lge/t1$d;", "Le20/j;", "n", "(Lmd0/ak2;)Le20/j;", "Le20/j$d;", "l", "()Le20/j$d;", "name", "primary", "selected", "selectedText", "analyticsSelectedReferrerId", "analyticsDeselectedReferrerId", "Lke/b0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lke/b0;", "Ll10/c0;", "o", "()Ll10/c0;", "Le20/u;", "p", "()Le20/u;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wo2.j */
/* loaded from: classes2.dex */
public final class C80118j {

    /* renamed from: a */
    @NotNull
    public static final C80118j f330975a = new C80118j();

    /* renamed from: a */
    public final EGDSBasicPillFragment m253082a(String name, String primary, boolean selected, String selectedText, String analyticsSelectedReferrerId, String analyticsDeselectedReferrerId) {
        return new EGDSBasicPillFragment("EGDSBasicPill", null, false, null, null, name, primary, new EGDSBasicPillFragment.SelectAnalytics("ClientSideAnalytics", new ClientSideAnalytics("Packages - Pill selected or deselected", analyticsSelectedReferrerId, null)), new EGDSBasicPillFragment.DeselectAnalytics("ClientSideAnalytics", new ClientSideAnalytics("Packages - Pill selected or deselected", analyticsDeselectedReferrerId, null)), selected, selectedText, null);
    }

    /* renamed from: b */
    public final EGDSSearchFormLocationsFieldFragment m253083b() {
        return new EGDSSearchFormLocationsFieldFragment("id", new EGDSSearchFormLocationsFieldFragment.Origin("", m253087f(false)), new EGDSSearchFormLocationsFieldFragment.Destination("", m253087f(true)), new EGDSSearchFormLocationsFieldFragment.HorizontalSwapper("UISecondaryButton", m253084c(false)), new EGDSSearchFormLocationsFieldFragment.VerticalSwapper("UISecondaryButton", m253084c(true)), m253099r());
    }

    /* renamed from: c */
    public final EGDSSecondaryButtonSwapperFragment m253084c(boolean isVertical) {
        return new EGDSSecondaryButtonSwapperFragment("location_swapper", "Swap origin and destination values", false, "", new EGDSSecondaryButtonSwapperFragment.Icon("", m253091j(isVertical ? "swap vertical" : "swap horizontal", isVertical ? "swap_vert" : "swap_horiz", isVertical ? "icon__swap_vert" : "icon__swap_horiz")), new EGDSSecondaryButtonSwapperFragment.Analytics("ClientSideAnalytics", new SearchFormClientSideAnalyticsFragment("Swapper button clicked", "package.locations.swapper.button.click", null)));
    }

    /* renamed from: d */
    public final EgdsSearchFormDatePickerField m253085d() {
        return C80114f.m253037h(new C80114f(), false, false, false, false, false, 27, null);
    }

    /* renamed from: e */
    public final EgdsSearchFormInputField m253086e() {
        return EgdsSearchFormInputField.m134541b(C80115g.f330968a.m253062c(), null, null, null, null, new EgdsSearchFormInputField.LeftIcon("Icon", new Icon("airline_seat_recline_extra", "cabin airline_seat_recline_extra", null, "icon__airline_seat_recline_extra", null, null, null)), null, 47, null);
    }

    @NotNull
    /* renamed from: f */
    public final EgdsSearchFormLocationField m253087f(boolean isDestination) {
        String str;
        EgdsSearchFormLocationField.Action actionM253092k = m253092k(isDestination);
        String str2 = isDestination ? "destination_select" : "origin_select";
        String str3 = "Please select where you're going";
        if (isDestination) {
            str = "Please select where you're going";
        } else {
            str = "Please select where you're going";
            str3 = "Please select where you're leaving from";
        }
        return new EgdsSearchFormLocationField(actionM253092k, str2, str3, null, isDestination ? "Going to" : "Leaving from", null, new EgdsSearchFormLocationField.LeftIcon("", new Icon("place", "place", null, FareFinderIcons.ICON_PLACE, null, null, null)), isDestination ? "Going to" : "Leaving from", Boolean.FALSE, null, C41063f.m123521h(new EgdsSearchFormLocationField.Validation("", new EGDSInputValidationFragment("", new EGDSMinLengthInputValidationFragment("Enter at least 3 characters of the airport name", 3), null, null, new EGDSRequiredInputValidationFragment(isDestination ? str : "Please select where you're leaving from"), new EGDSSameValueInputValidationFragment("Please make sure your departure and arrival cities are different"), null))), new EgdsSearchFormLocationField.ChangeAnalytics("", new SearchFormClientSideAnalyticsFragment(isDestination ? "Destination change" : "Origin change", isDestination ? "App.package.destination.location.change" : "App.package.origin.location.change", null)), new EgdsSearchFormLocationField.CloseAnalytics("", new SearchFormClientSideAnalyticsFragment(isDestination ? "Destination selection" : "Origin selection", isDestination ? "App.package.destination.location.close" : "App.package.origin.location.close", null)), null, null, null, 200, null, null, null);
    }

    /* renamed from: g */
    public final EgdsSearchFormTravelersField m253088g(ak2 packageType) {
        C83560e c83560e = new C83560e();
        return packageType == ak2.f187878g ? C83556a.m263287g(new C83556a(c83560e), true, false, false, 6, null) : C83557b.m263314j(new C83557b(c83560e), null, packageType == ak2.f187880i || packageType == ak2.f187879h || packageType == ak2.f187878g, 1, null);
    }

    /* renamed from: h */
    public final List<PackagesSearchFormFragment.Element> m253089h(ak2 packageType) {
        boolean z14 = packageType == ak2.f187880i || packageType == ak2.f187879h || packageType == ak2.f187878g;
        return C41062e.m123518e(new PackagesSearchFormFragment.Element("Element", m253087f(true), z14 ? m253083b() : null, m253085d(), m253088g(packageType), z14 ? m253086e() : null));
    }

    /* renamed from: i */
    public final EGDSErrorSummaryFragment.HeadingTemplate m253090i() {
        return new EGDSErrorSummaryFragment.HeadingTemplate("EGDSCardinalLocalizedText", new EgdsLocalizedText("", null, new EgdsCardinalLocalizedText(null, C41063f.m123527n(), C41063f.m123530q(m253098q(kr2.f194522l, "Please correct the ${errorCount} errors to continue"), m253098q(kr2.f194519i, "Please correct the error to continue"), m253098q(kr2.f194521k, "Please correct the ${errorCount} errors to continue"), m253098q(kr2.f194517g, "Please correct the ${errorCount} errors to continue"), m253098q(kr2.f194518h, "Please correct the ${errorCount} errors to continue"), m253098q(kr2.f194520j, "Please correct the ${errorCount} errors to continue")), null, null, ""), null));
    }

    /* renamed from: j */
    public final IconFragment m253091j(String description, String id4, String token) {
        return new IconFragment(description, id4, token, null, null, null, null, Boolean.FALSE);
    }

    /* renamed from: k */
    public final EgdsSearchFormLocationField.Action m253092k(boolean isDestination) {
        return new EgdsSearchFormLocationField.Action("", new OpenTypeaheadActionFragment(new OpenTypeaheadActionFragment.Analytics("", new SearchFormClientSideAnalyticsFragment(isDestination ? "Destination Selection" : "Origin Selection", isDestination ? "App.package.destination.location.open" : "App.package.origin.location.open", null)), new OpenTypeaheadActionFragment.Info("", new TypeaheadInfoFragment("SearchForm", isDestination, Constants.PACKAGES_LOB_SURVEY, 9, "fh", true, Integer.valueOf(isDestination ? 991 : 4959), null, "ta_hierarchy|nearby_airport|consistent_display", "Search by city or airport"))));
    }

    /* renamed from: l */
    public final PackagesSearchFormSelectionFragment.NoSelectionMessage m253093l() {
        return new PackagesSearchFormSelectionFragment.NoSelectionMessage("NoSelectionMessage", new UiEmptyState(null, "Please select two or more items", "To start building your trip, choose two or more items", new UiEmptyState.Icon("Icon", new Icon(ClickstreamConstants.SEARCH_CATEGORY, ClickstreamConstants.SEARCH_CATEGORY, null, "icon__search", null, null, null)), null, null));
    }

    @NotNull
    /* renamed from: m */
    public final PackagesSearchFormFragment m253094m(ak2 packageType) {
        return new PackagesSearchFormFragment(new PackagesSearchFormFragment.PackageSelection("PackagesSearchForm", m253095n(packageType)), m253089h(packageType), new PackagesSearchFormFragment.Search("EGDSSearchFormButton", m253096o()), null, new PackagesSearchFormFragment.ErrorSummary("EGDSErrorSummary", new EGDSErrorSummaryFragment("search_form_error_summary", null, null, "", m253090i(), null, new EGDSErrorSummaryFragment.ImpressionAnalytics("ClientSideImpressionEventAnalytics", new ClientSideImpressionEventAnalyticsFragment("error", "App.Packages.Search.Error.Summary.Displayed", "Error summary displayed")))), null, new PackagesSearchFormFragment.PartialStay("", m253097p()));
    }

    /* renamed from: n */
    public final PackagesSearchFormSelectionFragment m253095n(ak2 packageType) {
        ak2 ak2Var = ak2.f187880i;
        return new PackagesSearchFormSelectionFragment(new PackagesSearchFormSelectionFragment.Car("Car", m253082a("package-type-selector-car", "Car", packageType == ak2Var || packageType == ak2.f187882k || packageType == ak2.f187878g, "Car added", "App.package.selection.car.selected", "App.package.selection.car.deselected")), new PackagesSearchFormSelectionFragment.Flight("Flight", m253082a("package-type-selector-flight", "Flight", packageType == ak2Var || packageType == ak2.f187879h || packageType == ak2.f187878g, "Flight added", "App.package.selection.flight.selected", "App.package.selection.flight.deselected")), new PackagesSearchFormSelectionFragment.Stay("Stay", m253082a("package-type-selector-stay", "Stay", packageType == ak2Var || packageType == ak2.f187882k || packageType == ak2.f187879h, "Stay added", "App.package.selection.stay.selected", "App.package.selection.stay.deselected")), m253093l(), new PackagesSearchFormSelectionFragment.Options(C41063f.m123530q(new PackagesSearchFormSelectionFragment.Item("", new PackagesSearchFormSelectionItem("package-type-selector-stay-flight", "Stay and flight package", "Stay + Flight", packageType == ak2.f187879h, "Stay abd flight package selected", new PackagesSearchFormSelectionItem.SelectedAnalytics("ClientSideAnalytics", new SearchFormClientSideAnalyticsFragment("Packages.StayFlight.Selected", "App.package.selection.fh.selected", null)), "fh")), new PackagesSearchFormSelectionFragment.Item("", new PackagesSearchFormSelectionItem("package-type-selector-flight-car", "Flight plus car package", "Flight + Car", packageType == ak2.f187878g, "Flight and car package selected", new PackagesSearchFormSelectionItem.SelectedAnalytics("ClientSideAnalytics", new SearchFormClientSideAnalyticsFragment("Packages.FlightCar.Selected", "App.package.selection.fc.selected", null)), "fc")), new PackagesSearchFormSelectionFragment.Item("", new PackagesSearchFormSelectionItem("package-type-selector-stay-car", "Stay plus car package", "Stay + Car", packageType == ak2.f187882k, "Stay and car package selected", new PackagesSearchFormSelectionItem.SelectedAnalytics("ClientSideAnalytics", new SearchFormClientSideAnalyticsFragment("Packages.StayCar.Selected", "App.package.selection.hc.selected", null)), "hc")), new PackagesSearchFormSelectionFragment.Item("", new PackagesSearchFormSelectionItem("package-type-selector-flight-stay-car", "Flight, stay and car package", "Flight + Stay + Car", packageType == ak2Var, "Flight, stay and car package selected", new PackagesSearchFormSelectionItem.SelectedAnalytics("ClientSideAnalytics", new SearchFormClientSideAnalyticsFragment("Packages.FlightStayCar.Selected", "App.package.selection.fhc.selected", null)), "fhc")))));
    }

    /* renamed from: o */
    public final EGDSSearchFormButtonFragment m253096o() {
        return new EGDSSearchFormButtonFragment(null, null, false, null, new EGDSSearchFormButtonFragment.OnClick("", new EGDSSubmitSearchFormActionFragment(new EGDSSubmitSearchFormActionFragment.Analytics("", new SearchFormClientSideAnalyticsFragment("Search button clicked", "App.Packages.Search.Button.Clicked", null)))), ShoppingGraphqlBatchingKeys.BATCHING_KEY_SEARCH, cl0.f189242g);
    }

    /* renamed from: p */
    public final SearchFormPartialStayFragment m253097p() {
        return new SearchFormPartialStayFragment(new SearchFormPartialStayFragment.AddPartialStay("", new EGDSBasicCheckBoxFragment("", true, null, "partialStays", kl0.f194394i, false, new EGDSBasicCheckBoxFragment.Label("I only need accommodation for part of my trip"), new EGDSBasicCheckBoxFragment.CheckedAnalytics("ClientSideAnalytics", new ClientSideAnalytics("AddPartialStay Checked", "App.Packages.Search.AddPartialStay.Checked", null)), new EGDSBasicCheckBoxFragment.UncheckedAnalytics("ClientSideAnalytics", new ClientSideAnalytics("AddPartialStay Unchecked", "App.Packages.Search.AddPartialStay.Unchecked", null)))), new SearchFormPartialStayFragment.Dates("", m253085d()), "Stay dates must fall between trip dates");
    }

    /* renamed from: q */
    public final EgdsCardinalLocalizedText.Template m253098q(kr2 category, String template) {
        return new EgdsCardinalLocalizedText.Template("", new CardinalTemplate(category, template));
    }

    /* renamed from: r */
    public final List<EGDSSearchFormLocationsFieldFragment.Validation> m253099r() {
        return C41062e.m123518e(new EGDSSearchFormLocationsFieldFragment.Validation("", new EGDSInputValidationFragment("", null, null, null, null, new EGDSSameValueInputValidationFragment("Please make sure your departure and arrival cities are different"), null)));
    }
}
