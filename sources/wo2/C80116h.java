package wo2;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.cars.utils.CarConstants;
import com.expedia.cars.utils.FareFinderIcons;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import l10.EGDSInputValidationFragment;
import l10.EGDSRequiredInputValidationFragment;
import l10.EGDSSameValueInputValidationFragment;
import n10.EgdsSearchFormLocationField;
import n10.OpenTypeaheadActionFragment;
import n10.TypeaheadInfoFragment;
import org.jetbrains.annotations.NotNull;
import q10.SearchFormClientSideAnalyticsFragment;

/* compiled from: FallbackLocationFieldData.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JE\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lwo2/h;", "", "<init>", "()V", "", "debounce", "", "isFlightsLocation", "", "regionId", "value", PillElement.JSON_PROPERTY_LABEL, "Ln10/a;", "b", "(IZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ln10/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ln10/a;", CarConstants.KEY_LINE_OF_BUSINESS, "Ln10/a$a;", "d", "(Ljava/lang/String;)Ln10/a$a;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wo2.h */
/* loaded from: classes2.dex */
public final class C80116h {
    /* renamed from: c */
    public static /* synthetic */ EgdsSearchFormLocationField m253076c(C80116h c80116h, int i14, boolean z14, String str, String str2, String str3, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = 0;
        }
        if ((i15 & 2) != 0) {
            z14 = false;
        }
        if ((i15 & 4) != 0) {
            str = null;
        }
        if ((i15 & 8) != 0) {
            str2 = null;
        }
        if ((i15 & 16) != 0) {
            str3 = "Going to";
        }
        return c80116h.m253078b(i14, z14, str, str2, str3);
    }

    @NotNull
    /* renamed from: a */
    public final EgdsSearchFormLocationField m253077a() {
        return new EgdsSearchFormLocationField(m253079d("FLIGHTS"), "origin_select", "Please select where you're leaving from", null, "Leaving from", null, new EgdsSearchFormLocationField.LeftIcon("", new Icon("place", "place", null, FareFinderIcons.ICON_PLACE, null, null, null)), "Leaving from", Boolean.FALSE, null, C41063f.m123521h(new EgdsSearchFormLocationField.Validation("", new EGDSInputValidationFragment("", null, null, null, new EGDSRequiredInputValidationFragment("Please select a destination"), new EGDSSameValueInputValidationFragment("Please make sure your departure and arrival cities are different"), null))), new EgdsSearchFormLocationField.ChangeAnalytics("", new SearchFormClientSideAnalyticsFragment("Location change", "App.Hotels.Location.Change", null)), new EgdsSearchFormLocationField.CloseAnalytics("", new SearchFormClientSideAnalyticsFragment("Location close", "App.Hotels.Location.Close", null)), null, null, null, 0, null, null, null);
    }

    @NotNull
    /* renamed from: b */
    public final EgdsSearchFormLocationField m253078b(int debounce, boolean isFlightsLocation, String regionId, String value, String label) {
        return new EgdsSearchFormLocationField(m253079d(isFlightsLocation ? "FLIGHTS" : "HOTELS"), "destination_form_field", "Please select a destination", null, label, null, new EgdsSearchFormLocationField.LeftIcon("", new Icon("place", "place", null, FareFinderIcons.ICON_PLACE, null, null, null)), "Going to", Boolean.FALSE, null, C41063f.m123521h(new EgdsSearchFormLocationField.Validation("", new EGDSInputValidationFragment("", null, null, null, new EGDSRequiredInputValidationFragment("Please select a destination"), new EGDSSameValueInputValidationFragment("Please make sure your departure and arrival cities are different"), null))), new EgdsSearchFormLocationField.ChangeAnalytics("", new SearchFormClientSideAnalyticsFragment("Location change", "App.Hotels.Location.Change", null)), new EgdsSearchFormLocationField.CloseAnalytics("", new SearchFormClientSideAnalyticsFragment("Location close", "App.Hotels.Location.Close", null)), regionId, value, null, Integer.valueOf(debounce), null, null, null);
    }

    /* renamed from: d */
    public final EgdsSearchFormLocationField.Action m253079d(String lineOfBusiness) {
        return new EgdsSearchFormLocationField.Action("", new OpenTypeaheadActionFragment(new OpenTypeaheadActionFragment.Analytics("", new SearchFormClientSideAnalyticsFragment("Location selection", "App.Hotels.Location.Open", null)), new OpenTypeaheadActionFragment.Info("", new TypeaheadInfoFragment("SearchForm", true, lineOfBusiness, 10, null, true, 2047, null, "ta_hierarchy|postal_code|google|consistent_display", "Search by destination, accommodations, or landmark"))));
    }
}
