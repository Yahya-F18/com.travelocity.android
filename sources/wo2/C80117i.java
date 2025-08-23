package wo2;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.analytics.clickstream.ClickstreamConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import l10.EGDSSearchFormButtonFragment;
import md0.uh1;
import org.jetbrains.annotations.NotNull;
import q10.SearchFormClientSideAnalyticsFragment;

/* compiled from: FallbackLodgingFocusedSearchData.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lwo2/i;", "", "<init>", "()V", "", "isVrbo", "Ll10/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Z)Ll10/c0;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wo2.i */
/* loaded from: classes2.dex */
public final class C80117i {

    /* renamed from: a */
    @NotNull
    public static final C80117i f330974a = new C80117i();

    /* renamed from: b */
    public static /* synthetic */ EGDSSearchFormButtonFragment m253080b(C80117i c80117i, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        return c80117i.m253081a(z14);
    }

    @NotNull
    /* renamed from: a */
    public final EGDSSearchFormButtonFragment m253081a(boolean isVrbo) {
        return new EGDSSearchFormButtonFragment("Destination, property or address", new EGDSSearchFormButtonFragment.Analytics("ClientSideAnalytics", new SearchFormClientSideAnalyticsFragment("Lodging focused search entry clicked", "App.SearchForm.FocusedSearchEntry.Lodging.Click", null)), false, new EGDSSearchFormButtonFragment.Icon("", new Icon(ClickstreamConstants.SEARCH_CATEGORY, "", uh1.MEDIUM, ClickstreamConstants.SEARCH_CATEGORY, null, null, null)), null, isVrbo ? C80112d.f330961a.m253032b() : C80112d.f330961a.m253031a(), null);
    }
}
