package wo2;

import c10.FlightSearchFormFragment;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.utils.ShoppingGraphqlBatchingKeys;
import ge.CardinalTemplate;
import ge.EgdsBasicLocalizedText;
import ge.EgdsButton;
import ge.EgdsCardinalLocalizedText;
import ge.EgdsLocalizedText;
import ge.TemplateModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kd3.EGDSTab;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41081x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l10.ClientSideImpressionEventAnalyticsFragment;
import l10.EGDSErrorSummaryFragment;
import l10.EGDSSearchFormButtonFragment;
import l10.EGDSSearchFormLocationsFieldFragment;
import l10.EGDSSearchFormSelectActionFragment;
import l10.EGDSSecondaryButtonSwapperFragment;
import l10.EGDSSubmitSearchFormActionFragment;
import l10.EgdsSearchFormInputField;
import l10.SearchToolsCompositeLocalizedTextModel;
import l10.SearchToolsEgdsCompositeLocalizedText;
import l10.SearchToolsEgdsLocalizedText;
import md0.cl0;
import md0.kr2;
import md0.ud1;
import md0.vr0;
import n10.EgdsSearchFormLocationField;
import org.jetbrains.annotations.NotNull;
import q10.EGDSBasicOptionFragment;
import q10.EgdsSearchFormTravelersField;
import q10.FlightSearchFormTravelersCompositionFragment;
import q10.SearchFormClientSideAnalyticsFragment;
import xo2.C83556a;
import z10.SoftPackagesFragment;

/* compiled from: FallbackFlightSearchFormData.kt */
@Metadata(m122959d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015JC\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\n2\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\f2\b\b\u0002\u0010\u0017\u001a\u00020\u00042\b\b\u0002\u0010\u0018\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010!J\u0015\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b(\u0010)J\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020*0#2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020*2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00102\u001a\u000201H\u0002¢\u0006\u0004\b2\u00103J\u000f\u00105\u001a\u000204H\u0002¢\u0006\u0004\b5\u00106J\u000f\u00108\u001a\u000207H\u0002¢\u0006\u0004\b8\u00109R\u0017\u0010>\u001a\u00020:8\u0006¢\u0006\f\n\u0004\b5\u0010;\u001a\u0004\b<\u0010=R\u0017\u0010@\u001a\u00020:8\u0006¢\u0006\f\n\u0004\b\u0011\u0010;\u001a\u0004\b?\u0010=R\u001d\u0010D\u001a\b\u0012\u0004\u0012\u00020A0#8\u0006¢\u0006\f\n\u0004\b\"\u0010B\u001a\u0004\bC\u0010&¨\u0006E"}, m122960d2 = {"Lwo2/g;", "", "<init>", "()V", "", "readOnly", "disableTravelersStepInputs", "Lq10/k1;", "p", "(ZZ)Lq10/k1;", "Lmd0/ud1;", "flightsTripType", "", "expectedSet", "Ll10/q1;", "h", "(Lmd0/ud1;Ljava/util/Set;)Ll10/q1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ll10/q1;", "Ll10/c0;", "m", "()Ll10/c0;", "expectedFlightsTripTypeSet", "isCabinClass", "travelersReadOnly", "Lc10/a;", PhoneLaunchActivity.TAG, "(Lmd0/ud1;Ljava/util/Set;ZZZ)Lc10/a;", "Lc10/a$o;", "r", "()Lc10/a$o;", "Ll10/c2$a;", "o", "()Ll10/c2$a;", "d", "", "Lge/t1$d;", "n", "()Ljava/util/List;", "Ll10/j$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ll10/j$b;", "Lc10/a$g;", "k", "(Lmd0/ud1;)Ljava/util/List;", "", "id", "i", "(Ljava/lang/String;)Lc10/a$g;", "Lc10/a$h;", "j", "()Lc10/a$h;", "Lc10/a$a;", "b", "()Lc10/a$a;", "Lc10/a$k;", "l", "()Lc10/a$k;", "Ln10/a;", "Ln10/a;", "getFallbackLocationOriginField", "()Ln10/a;", "fallbackLocationOriginField", "getFallbackLocationDestinationField", "fallbackLocationDestinationField", "Lkd3/a;", "Ljava/util/List;", "e", "fallbackTabs", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wo2.g */
/* loaded from: classes2.dex */
public final class C80115g {

    /* renamed from: a */
    @NotNull
    public static final C80115g f330968a = new C80115g();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final EgdsSearchFormLocationField fallbackLocationOriginField = new C80116h().m253077a();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final EgdsSearchFormLocationField fallbackLocationDestinationField = C80116h.m253076c(new C80116h(), 0, true, null, null, null, 29, null);

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<EGDSTab> fallbackTabs = C41063f.m123530q(new EGDSTab("Roundtrip", true), new EGDSTab("One-way", true), new EGDSTab("Multi-city", true));

    /* renamed from: e */
    public static final int f330972e = 8;

    /* compiled from: FallbackFlightSearchFormData.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wo2.g$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f330973a;

        static {
            int[] iArr = new int[ud1.values().length];
            try {
                iArr[ud1.f202151i.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ud1.f202150h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ud1.f202149g.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f330973a = iArr;
        }
    }

    /* renamed from: g */
    public static /* synthetic */ FlightSearchFormFragment m253058g(C80115g c80115g, ud1 ud1Var, Set set, boolean z14, boolean z15, boolean z16, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            set = C41081x.m123634j(ud1.f202151i, ud1.f202150h, ud1.f202149g);
        }
        Set set2 = set;
        if ((i14 & 4) != 0) {
            z14 = true;
        }
        return c80115g.m253065f(ud1Var, set2, z14, (i14 & 8) != 0 ? false : z15, (i14 & 16) != 0 ? false : z16);
    }

    /* renamed from: q */
    public static /* synthetic */ EgdsSearchFormTravelersField m253059q(C80115g c80115g, boolean z14, boolean z15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        if ((i14 & 2) != 0) {
            z15 = false;
        }
        return c80115g.m253074p(z14, z15);
    }

    /* renamed from: a */
    public final EGDSErrorSummaryFragment.HeadingTemplate m253060a() {
        return new EGDSErrorSummaryFragment.HeadingTemplate("EGDSCardinalLocalizedText", new EgdsLocalizedText("", null, new EgdsCardinalLocalizedText(null, C41063f.m123527n(), C41063f.m123530q(new EgdsCardinalLocalizedText.Template("", new CardinalTemplate(kr2.f194519i, "Please correct the error to continue")), new EgdsCardinalLocalizedText.Template("", new CardinalTemplate(kr2.f194518h, "Please correct the ${errorCount} errors to continue"))), null, null, ""), null));
    }

    /* renamed from: b */
    public final FlightSearchFormFragment.AddLeg m253061b() {
        return new FlightSearchFormFragment.AddLeg("", new EgdsButton("", null, false, new EgdsButton.Icon("", new Icon("add", "ADD", null, "icon__add", null, null, null)), "Add another flight", new EgdsButton.Analytics("", new ClientSideAnalytics("Add Leg button clicked", "App.Flight.Search.AddLeg.Button.Clicked", null))));
    }

    @NotNull
    /* renamed from: c */
    public final EgdsSearchFormInputField m253062c() {
        vr0 vr0Var = vr0.f205002i;
        EGDSSearchFormSelectActionFragment.Option option = new EGDSSearchFormSelectActionFragment.Option("", new EGDSBasicOptionFragment("Economy", Boolean.TRUE, Constants.DEFAULT_CABIN_CLASS, new EGDSBasicOptionFragment.ChangeAnalytics("", new ClientSideAnalytics("Economy class selected", "App.Flight.cabin.class.economy.selected", vr0Var))));
        EGDSBasicOptionFragment.ChangeAnalytics changeAnalytics = new EGDSBasicOptionFragment.ChangeAnalytics("", new ClientSideAnalytics("Premium economy selected", "App.Flight.cabin.class.premium.economy.selected", vr0Var));
        Boolean bool = Boolean.FALSE;
        return new EgdsSearchFormInputField("id", "value", "Cabin class", "Placeholder", null, new EgdsSearchFormInputField.Action("", new EGDSSearchFormSelectActionFragment(new EGDSSearchFormSelectActionFragment.Analytics("", new SearchFormClientSideAnalyticsFragment("Open Cabin Class Selector", "App.package.cabin.class.selector.open", vr0.f205000g)), C41063f.m123530q(option, new EGDSSearchFormSelectActionFragment.Option("", new EGDSBasicOptionFragment("Premium economy", bool, "PREMIUM_ECONOMY", changeAnalytics)), new EGDSSearchFormSelectActionFragment.Option("", new EGDSBasicOptionFragment("Business", bool, "BUSINESS", new EGDSBasicOptionFragment.ChangeAnalytics("", new ClientSideAnalytics("Business class selected", "App.Flight.cabin.class.business.class.selected", vr0Var)))), new EGDSSearchFormSelectActionFragment.Option("", new EGDSBasicOptionFragment("First class", bool, "FIRST", new EGDSBasicOptionFragment.ChangeAnalytics("", new ClientSideAnalytics("First class selected", "App.Flight.cabin.class.first.class.selected", vr0Var))))), null, "Select cabin class")));
    }

    /* renamed from: d */
    public final SearchToolsEgdsCompositeLocalizedText.Model m253063d() {
        return new SearchToolsEgdsCompositeLocalizedText.Model("CompositeLocalizedTextModel", new SearchToolsCompositeLocalizedTextModel("cabinClass", new SearchToolsCompositeLocalizedTextModel.LocalizedFragment("", null, null), new SearchToolsCompositeLocalizedTextModel.Models("EGDSBasicLocalizedText", new EgdsBasicLocalizedText(null, C41062e.m123518e(new EgdsBasicLocalizedText.Model("TemplateModel", new TemplateModel("cabinClass", "cabinClass"))), "${cabinClass}", "Economy"), null)));
    }

    @NotNull
    /* renamed from: e */
    public final List<EGDSTab> m253064e() {
        return fallbackTabs;
    }

    @NotNull
    /* renamed from: f */
    public final FlightSearchFormFragment m253065f(@NotNull ud1 flightsTripType, @NotNull Set<? extends ud1> expectedFlightsTripTypeSet, boolean isCabinClass, boolean travelersReadOnly, boolean disableTravelersStepInputs) {
        Intrinsics.checkNotNullParameter(flightsTripType, "flightsTripType");
        Intrinsics.checkNotNullParameter(expectedFlightsTripTypeSet, "expectedFlightsTripTypeSet");
        List listM123532s = C41063f.m123532s(new FlightSearchFormFragment.Element("", m253074p(travelersReadOnly, disableTravelersStepInputs), null), isCabinClass ? new FlightSearchFormFragment.Element("", null, m253062c()) : null);
        return new FlightSearchFormFragment(null, "", "M/d/yyyy", 5, new FlightSearchFormFragment.FlightTypeSelector("", m253066h(flightsTripType, expectedFlightsTripTypeSet)), new FlightSearchFormFragment.ErrorSummary("", new EGDSErrorSummaryFragment("search_form_error_summary", null, null, "", m253060a(), null, new EGDSErrorSummaryFragment.ImpressionAnalytics("ClientSideImpressionEventAnalytics", new ClientSideImpressionEventAnalyticsFragment("error", "App.Flight.Search.Error.Summary.Displayed", "Error summary displayed")))), listM123532s, new FlightSearchFormFragment.Search("", m253071m()), m253061b(), m253070l(), m253068j(), m253069k(flightsTripType), null, null, new FlightSearchFormFragment.TravelersComposition("FlightSearchFormTravelersComposition", new FlightSearchFormTravelersCompositionFragment("Travelers, Cabin class", new FlightSearchFormTravelersCompositionFragment.LabelTemplate("", new SearchToolsEgdsLocalizedText("EGDSCompositeLocalizedText", null, null, new SearchToolsEgdsCompositeLocalizedText(null, C41063f.m123530q(m253073o(), m253063d()), "${travelers}, ${cabinClass}", "2 travelers, Economy"))), "Travelers and Cabin class")), null, m253075r());
    }

    @NotNull
    /* renamed from: h */
    public final EgdsSearchFormInputField m253066h(@NotNull ud1 flightsTripType, @NotNull Set<? extends ud1> expectedSet) {
        Intrinsics.checkNotNullParameter(flightsTripType, "flightsTripType");
        Intrinsics.checkNotNullParameter(expectedSet, "expectedSet");
        EGDSSearchFormSelectActionFragment.Option option = new EGDSSearchFormSelectActionFragment.Option("", new EGDSBasicOptionFragment("Roundtrip", Boolean.valueOf(flightsTripType == ud1.f202151i), "ROUND_TRIP", new EGDSBasicOptionFragment.ChangeAnalytics("ClientSideAnalytics", new ClientSideAnalytics("Flight roundtrip change", "App.Flight.Search.Tab.Roundtrip", null))));
        EGDSSearchFormSelectActionFragment.Option option2 = new EGDSSearchFormSelectActionFragment.Option("", new EGDSBasicOptionFragment("One-way", Boolean.valueOf(flightsTripType == ud1.f202150h), "ONE_WAY", new EGDSBasicOptionFragment.ChangeAnalytics("ClientSideAnalytics", new ClientSideAnalytics("Flight one way change", "App.Flight.Search.Tab.Oneway", null))));
        EGDSSearchFormSelectActionFragment.Option option3 = new EGDSSearchFormSelectActionFragment.Option("", new EGDSBasicOptionFragment("Multi-city", Boolean.valueOf(flightsTripType == ud1.f202149g), "MULTI_CITY", new EGDSBasicOptionFragment.ChangeAnalytics("ClientSideAnalytics", new ClientSideAnalytics("Flight multicity change", "App.Flight.Search.Tab.Multicity", null))));
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = expectedSet.iterator();
        while (it.hasNext()) {
            int i14 = a.f330973a[((ud1) it.next()).ordinal()];
            if (i14 == 1) {
                arrayList.add(option);
            } else if (i14 == 2) {
                arrayList.add(option2);
            } else if (i14 == 3) {
                arrayList.add(option3);
            }
        }
        return new EgdsSearchFormInputField("flight_search_form", flightsTripType.getRawValue(), "Flight type", "", null, new EgdsSearchFormInputField.Action("", new EGDSSearchFormSelectActionFragment(new EGDSSearchFormSelectActionFragment.Analytics("", new SearchFormClientSideAnalyticsFragment("App.Flight - Open Flight Type Selector", "App.Flight.flight.type.selector.open", null)), arrayList, null, null)));
    }

    /* renamed from: i */
    public final FlightSearchFormFragment.Leg m253067i(String id4) {
        return new FlightSearchFormFragment.Leg(id4, new FlightSearchFormFragment.Locations("", new EGDSSearchFormLocationsFieldFragment("id", new EGDSSearchFormLocationsFieldFragment.Origin("", fallbackLocationOriginField), new EGDSSearchFormLocationsFieldFragment.Destination("", fallbackLocationDestinationField), new EGDSSearchFormLocationsFieldFragment.HorizontalSwapper("UISecondaryButton", new EGDSSecondaryButtonSwapperFragment("location_swapper", null, false, "", null, new EGDSSecondaryButtonSwapperFragment.Analytics("", new SearchFormClientSideAnalyticsFragment("Swapper button clicked", "Flight.locations.swapper.button.click", null)))), null, C41063f.m123527n())), new FlightSearchFormFragment.Date("", C80114f.m253037h(new C80114f(), false, false, false, false, false, 30, null)));
    }

    /* renamed from: j */
    public final FlightSearchFormFragment.LegHeading m253068j() {
        return new FlightSearchFormFragment.LegHeading("", new EgdsBasicLocalizedText(null, C41063f.m123527n(), "Flight ${legNumber}", ""));
    }

    /* renamed from: k */
    public final List<FlightSearchFormFragment.Leg> m253069k(ud1 flightsTripType) {
        ArrayList arrayList = new ArrayList();
        int i14 = a.f330973a[flightsTripType.ordinal()];
        if (i14 == 1) {
            arrayList.add(m253067i("roundTripLeg"));
            return arrayList;
        }
        if (i14 == 2) {
            arrayList.add(m253067i("onewayLeg"));
            return arrayList;
        }
        arrayList.add(m253067i("multiDestinationLeg_0"));
        arrayList.add(m253067i("multiDestinationLeg_1"));
        return arrayList;
    }

    /* renamed from: l */
    public final FlightSearchFormFragment.RemoveLeg m253070l() {
        return new FlightSearchFormFragment.RemoveLeg("", new EgdsButton("", null, false, null, "Remove", new EgdsButton.Analytics("", new ClientSideAnalytics("Remove Leg button clicked", "App.Flight.Search.RemoveLeg.Button.Clicked", null))));
    }

    @NotNull
    /* renamed from: m */
    public final EGDSSearchFormButtonFragment m253071m() {
        return new EGDSSearchFormButtonFragment(null, null, false, null, new EGDSSearchFormButtonFragment.OnClick("", new EGDSSubmitSearchFormActionFragment(new EGDSSubmitSearchFormActionFragment.Analytics("", new SearchFormClientSideAnalyticsFragment("Search button clicked", "App.Flight.Search.Button.Clicked", null)))), ShoppingGraphqlBatchingKeys.BATCHING_KEY_SEARCH, cl0.f189242g);
    }

    /* renamed from: n */
    public final List<EgdsCardinalLocalizedText.Template> m253072n() {
        return C41063f.m123530q(new EgdsCardinalLocalizedText.Template("CardinalTemplate", new CardinalTemplate(kr2.f194522l, "${travelerCount} travelers")), new EgdsCardinalLocalizedText.Template("CardinalTemplate", new CardinalTemplate(kr2.f194519i, "${travelerCount} traveler")), new EgdsCardinalLocalizedText.Template("CardinalTemplate", new CardinalTemplate(kr2.f194521k, "${travelerCount} travelers")), new EgdsCardinalLocalizedText.Template("CardinalTemplate", new CardinalTemplate(kr2.f194517g, "${travelerCount} travelers")), new EgdsCardinalLocalizedText.Template("CardinalTemplate", new CardinalTemplate(kr2.f194518h, "${travelerCount} travelers")), new EgdsCardinalLocalizedText.Template("CardinalTemplate", new CardinalTemplate(kr2.f194520j, "${travelerCount} travelers")));
    }

    /* renamed from: o */
    public final SearchToolsEgdsCompositeLocalizedText.Model m253073o() {
        return new SearchToolsEgdsCompositeLocalizedText.Model("CompositeLocalizedTextModel", new SearchToolsCompositeLocalizedTextModel("travelers", new SearchToolsCompositeLocalizedTextModel.LocalizedFragment("", null, null), new SearchToolsCompositeLocalizedTextModel.Models("EGDSCardinalLocalizedText", null, new EgdsCardinalLocalizedText(null, C41062e.m123518e(new EgdsCardinalLocalizedText.Model("TemplateModel", new TemplateModel(AppsFlyerConstants.TRAVELER_COUNT, AppsFlyerConstants.TRAVELER_COUNT))), m253072n(), null, null, ""))));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: p */
    public final EgdsSearchFormTravelersField m253074p(boolean readOnly, boolean disableTravelersStepInputs) {
        return new C83556a(null, 1, 0 == true ? 1 : 0).m263294f(true, readOnly, disableTravelersStepInputs);
    }

    @NotNull
    /* renamed from: r */
    public final FlightSearchFormFragment.SoftPackages m253075r() {
        return new FlightSearchFormFragment.SoftPackages("FlightSearchFormSoftPackages", new SoftPackagesFragment("", null, null, null, null, null, null, null, null, null, null, "SoftPackagesFragment"));
    }
}
