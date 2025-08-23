package wo2;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.FareFinderIcons;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.utils.ShoppingGraphqlBatchingKeys;
import ge.CardinalTemplate;
import ge.EgdsCardinalLocalizedText;
import ge.EgdsLocalizedText;
import j10.EgdsSearchFormDatePickerField;
import java.util.List;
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
import l10.EGDSSubmitSearchFormActionFragment;
import md0.cl0;
import md0.kr2;
import n10.EgdsSearchFormLocationField;
import n10.OpenTypeaheadActionFragment;
import n10.TypeaheadInfoFragment;
import org.jetbrains.annotations.NotNull;
import q10.SearchFormClientSideAnalyticsFragment;
import s00.ActivitySearchFormFragment;

/* compiled from: FallbackActivitySearchFormData.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lwo2/a;", "", "<init>", "()V", "Ls00/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ls00/a;", "Ln10/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ln10/a;", "Ll10/c0;", "g", "()Ll10/c0;", "Ll10/j$b;", "e", "()Ll10/j$b;", "Lmd0/kr2;", "category", "", "template", "Lge/t1$d;", "h", "(Lmd0/kr2;Ljava/lang/String;)Lge/t1$d;", "", "Ls00/a$a;", "d", "()Ljava/util/List;", "Ln10/a$a;", PhoneLaunchActivity.TAG, "()Ln10/a$a;", "Lj10/f0;", "b", "()Lj10/f0;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wo2.a */
/* loaded from: classes2.dex */
public final class C80109a {

    /* renamed from: a */
    @NotNull
    public static final C80109a f330948a = new C80109a();

    @NotNull
    /* renamed from: a */
    public final ActivitySearchFormFragment m253000a() {
        return new ActivitySearchFormFragment(new ActivitySearchFormFragment.ErrorSummary("EGDSErrorSummary", new EGDSErrorSummaryFragment("search_form_error_summary", null, null, "", m253004e(), null, new EGDSErrorSummaryFragment.ImpressionAnalytics("ClientSideImpressionEventAnalytics", new ClientSideImpressionEventAnalyticsFragment("error", "App.Activity.Search.Error.Summary.Displayed", "Error summary displayed")))), m253003d(), new ActivitySearchFormFragment.Search("EGDSSearchFormButton", m253006g()), null, null);
    }

    /* renamed from: b */
    public final EgdsSearchFormDatePickerField m253001b() {
        return EgdsSearchFormDatePickerField.m107483b(C80114f.m253037h(new C80114f(), false, false, false, true, false, 19, null), null, null, null, null, "Date(s)", null, null, null, null, null, null, null, 4079, null);
    }

    @NotNull
    /* renamed from: c */
    public final EgdsSearchFormLocationField m253002c() {
        return new EgdsSearchFormLocationField(m253005f(), "destination_select", "Please select where you're going", null, "Going to", null, new EgdsSearchFormLocationField.LeftIcon("", new Icon("place", "place", null, FareFinderIcons.ICON_PLACE, null, null, null)), "Going to", Boolean.FALSE, null, C41063f.m123521h(new EgdsSearchFormLocationField.Validation("", new EGDSInputValidationFragment("", new EGDSMinLengthInputValidationFragment("Enter at least 3 characters of the airport name", 3), null, null, new EGDSRequiredInputValidationFragment("Please select where you're going"), new EGDSSameValueInputValidationFragment("Please make sure your departure and arrival cities are different"), null))), new EgdsSearchFormLocationField.ChangeAnalytics("", new SearchFormClientSideAnalyticsFragment("Destination change", "App.activity.destination.location.change", null)), new EgdsSearchFormLocationField.CloseAnalytics("", new SearchFormClientSideAnalyticsFragment("Destination selection", "App.activity.destination.location.close", null)), null, null, null, 200, null, null, null);
    }

    /* renamed from: d */
    public final List<ActivitySearchFormFragment.Element> m253003d() {
        return C41062e.m123518e(new ActivitySearchFormFragment.Element("Element", m253002c(), m253001b()));
    }

    /* renamed from: e */
    public final EGDSErrorSummaryFragment.HeadingTemplate m253004e() {
        return new EGDSErrorSummaryFragment.HeadingTemplate("EGDSCardinalLocalizedText", new EgdsLocalizedText("", null, new EgdsCardinalLocalizedText(null, C41063f.m123527n(), C41063f.m123530q(m253007h(kr2.f194522l, "Please correct the ${errorCount} errors to continue"), m253007h(kr2.f194519i, "Please correct the error to continue"), m253007h(kr2.f194521k, "Please correct the ${errorCount} errors to continue"), m253007h(kr2.f194517g, "Please correct the ${errorCount} errors to continue"), m253007h(kr2.f194518h, "Please correct the ${errorCount} errors to continue"), m253007h(kr2.f194520j, "Please correct the ${errorCount} errors to continue")), null, null, ""), null));
    }

    /* renamed from: f */
    public final EgdsSearchFormLocationField.Action m253005f() {
        return new EgdsSearchFormLocationField.Action("", new OpenTypeaheadActionFragment(new OpenTypeaheadActionFragment.Analytics("", new SearchFormClientSideAnalyticsFragment("Destination Selection", "App.activity.destination.location.open", null)), new OpenTypeaheadActionFragment.Info("", new TypeaheadInfoFragment("SearchForm", true, "LX", 9, null, true, 991, null, "ta_hierarchy|nearby_airport|consistent_display", "Search by city or airport"))));
    }

    /* renamed from: g */
    public final EGDSSearchFormButtonFragment m253006g() {
        return new EGDSSearchFormButtonFragment(null, null, false, null, new EGDSSearchFormButtonFragment.OnClick("", new EGDSSubmitSearchFormActionFragment(new EGDSSubmitSearchFormActionFragment.Analytics("", new SearchFormClientSideAnalyticsFragment("Search button clicked", "App.Activity.Search.Button.Clicked", null)))), ShoppingGraphqlBatchingKeys.BATCHING_KEY_SEARCH, cl0.f189242g);
    }

    /* renamed from: h */
    public final EgdsCardinalLocalizedText.Template m253007h(kr2 category, String template) {
        return new EgdsCardinalLocalizedText.Template("", new CardinalTemplate(category, template));
    }
}
