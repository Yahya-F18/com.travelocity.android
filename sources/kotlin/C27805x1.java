package kotlin;

import ca1.RecommendationsModulePresented;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.EssId;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.RegionNames;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4;
import da1.Event;
import da1.Experience;
import da1.RecommendationModule;
import da1.RecommendationsItem;
import da1.RecommendationsModuleSelected;
import java.util.ArrayList;
import java.util.List;
import jb1.SearchLocationClosed;
import jb1.Typeahead;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import lb1.SearchLocationOpened;
import md0.vr0;
import nb1.Destination;
import nb1.SearchLocationRecentSearchRemoved;
import ob1.SearchLocationSelected;
import ob1.SearchRequest;
import org.jetbrains.annotations.NotNull;
import s72.C68042r;
import tz2.InterfaceC74590v;

/* compiled from: SearchLocationTracker.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000f\u0010\u000eJI\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J9\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u001cJ7\u0010 \u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u00062\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00110\u001e¢\u0006\u0004\b \u0010!J;\u0010#\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u00062\u0006\u0010\"\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u0011H\u0002¢\u0006\u0004\b%\u0010&R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010'¨\u0006("}, m122960d2 = {"Lfp2/x1;", "", "Ltz2/v;", "tracking", "<init>", "(Ltz2/v;)V", "", "pageName", CarConstants.KEY_LINE_OF_BUSINESS, "", "isDestination", ClickstreamPayload.JSON_PROPERTY_SERVER_PAYLOAD, "", PhoneLaunchActivity.TAG, "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "e", "searchQuery", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "suggestionV4", "", "position", "h", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;Ljava/lang/Integer;)V", "suggestionsListSize", "g", "(Ljava/lang/String;Ljava/lang/String;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;Ljava/lang/Integer;Ljava/lang/Integer;)V", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "b", "(Ljava/lang/String;)V", "rid", "", "suggestions", "d", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "suggestion", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;Ljava/lang/Integer;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;)Ljava/lang/String;", "Ltz2/v;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fp2.x1 */
/* loaded from: classes2.dex */
public final class C27805x1 {

    /* renamed from: a, reason: from kotlin metadata */
    public final InterfaceC74590v tracking;

    public C27805x1(InterfaceC74590v interfaceC74590v) {
        this.tracking = interfaceC74590v;
    }

    /* renamed from: a */
    public final String m82902a(SuggestionV4 suggestion) {
        EssId essId = suggestion.getEssId();
        String sourceId = essId != null ? essId.getSourceId() : null;
        if (sourceId == null) {
            sourceId = "";
        }
        String imageUrl = suggestion.getImageUrl();
        return sourceId + (StringsKt.m130339n0(sourceId) ? "" : (imageUrl == null || StringsKt.m130339n0(imageUrl)) ? "" : ".Image");
    }

    /* renamed from: b */
    public final void m82903b(@NotNull String referrerId) {
        Intrinsics.checkNotNullParameter(referrerId, "referrerId");
        InterfaceC74590v interfaceC74590v = this.tracking;
        if (interfaceC74590v != null) {
            C68042r.m213549l(interfaceC74590v, new ClientSideAnalytics("Popular filter presented", referrerId, vr0.f205001h));
        }
    }

    /* renamed from: c */
    public final void m82904c(@NotNull String pageName, String serverPayload, String rid, @NotNull SuggestionV4 suggestion, Integer position) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(suggestion, "suggestion");
        Event event = new Event(null, null, null, null, null, 31, null);
        Experience experience = new Experience(pageName);
        if (rid == null) {
            rid = "";
        }
        String strM82902a = m82902a(suggestion);
        String strValueOf = String.valueOf(position != null ? position.intValue() + 1 : 0);
        RegionNames regionNames = suggestion.getRegionNames();
        RecommendationsModuleSelected recommendationsModuleSelected = new RecommendationsModuleSelected(event, experience, new RecommendationModule(rid, new RecommendationsItem[]{new RecommendationsItem(strM82902a, strValueOf, regionNames != null ? regionNames.getPrimaryDisplayName() : null)}));
        InterfaceC74590v interfaceC74590v = this.tracking;
        if (interfaceC74590v != null) {
            interfaceC74590v.track(recommendationsModuleSelected, serverPayload);
        }
    }

    /* renamed from: d */
    public final void m82905d(@NotNull String pageName, String serverPayload, String rid, @NotNull List<SuggestionV4> suggestions) {
        InterfaceC74590v interfaceC74590v;
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(suggestions, "suggestions");
        ca1.Event event = new ca1.Event(null, null, null, null, null, 31, null);
        ca1.Experience experience = new ca1.Experience(pageName);
        if (rid == null) {
            rid = "";
        }
        List<SuggestionV4> list = suggestions;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        int i14 = 0;
        for (Object obj : list) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            SuggestionV4 suggestionV4 = (SuggestionV4) obj;
            String strM82902a = m82902a(suggestionV4);
            String strValueOf = String.valueOf(i15);
            RegionNames regionNames = suggestionV4.getRegionNames();
            arrayList.add(new ca1.RecommendationsItem(strM82902a, strValueOf, regionNames != null ? regionNames.getPrimaryDisplayName() : null));
            i14 = i15;
        }
        RecommendationsModulePresented recommendationsModulePresented = new RecommendationsModulePresented(event, experience, new ca1.RecommendationModule(rid, (ca1.RecommendationsItem[]) arrayList.toArray(new ca1.RecommendationsItem[0])));
        if ((recommendationsModulePresented.getRecommendationModule().getRecommendations().length == 0) || (interfaceC74590v = this.tracking) == null) {
            return;
        }
        interfaceC74590v.track(recommendationsModulePresented, serverPayload);
    }

    /* renamed from: e */
    public final void m82906e(@NotNull String pageName, @NotNull String lineOfBusiness, boolean isDestination, String serverPayload) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        SearchLocationClosed searchLocationClosed = new SearchLocationClosed(new jb1.Event(null, null, null, null, null, 31, null), new jb1.Experience(pageName), new Typeahead(isDestination ? EnumC27752i.f102608f.getType() : EnumC27752i.f102607e.getType(), lineOfBusiness));
        InterfaceC74590v interfaceC74590v = this.tracking;
        if (interfaceC74590v != null) {
            interfaceC74590v.track(searchLocationClosed, serverPayload);
        }
    }

    /* renamed from: f */
    public final void m82907f(@NotNull String pageName, @NotNull String lineOfBusiness, boolean isDestination, String serverPayload) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        SearchLocationOpened searchLocationOpened = new SearchLocationOpened(new lb1.Event(null, null, null, null, null, 31, null), new lb1.Experience(pageName), new lb1.Typeahead(isDestination ? EnumC27752i.f102608f.getType() : EnumC27752i.f102607e.getType(), lineOfBusiness));
        InterfaceC74590v interfaceC74590v = this.tracking;
        if (interfaceC74590v != null) {
            interfaceC74590v.track(searchLocationOpened, serverPayload);
        }
    }

    /* renamed from: g */
    public final void m82908g(@NotNull String pageName, @NotNull String lineOfBusiness, @NotNull SuggestionV4 suggestionV4, Integer suggestionsListSize, Integer position) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(suggestionV4, "suggestionV4");
        nb1.Event event = new nb1.Event(null, null, null, null, null, 31, null);
        nb1.Experience experience = new nb1.Experience(pageName);
        String gaiaId = suggestionV4.getGaiaId();
        RegionNames regionNames = suggestionV4.getRegionNames();
        SearchLocationRecentSearchRemoved searchLocationRecentSearchRemoved = new SearchLocationRecentSearchRemoved(event, experience, new Destination(gaiaId, "GAIA", regionNames != null ? regionNames.getPrimaryDisplayName() : null), new nb1.Typeahead(suggestionV4.getCategory(), lineOfBusiness, suggestionsListSize, position != null ? Integer.valueOf(position.intValue() + 1) : null));
        InterfaceC74590v interfaceC74590v = this.tracking;
        if (interfaceC74590v != null) {
            RegionNames regionNames2 = suggestionV4.getRegionNames();
            interfaceC74590v.track(searchLocationRecentSearchRemoved, regionNames2 != null ? regionNames2.getFullName() : null);
        }
    }

    /* renamed from: h */
    public final void m82909h(@NotNull String pageName, @NotNull String lineOfBusiness, boolean isDestination, String serverPayload, @NotNull String searchQuery, @NotNull SuggestionV4 suggestionV4, Integer position) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(searchQuery, "searchQuery");
        Intrinsics.checkNotNullParameter(suggestionV4, "suggestionV4");
        ob1.Event event = new ob1.Event(null, null, null, null, null, 31, null);
        ob1.Experience experience = new ob1.Experience(pageName);
        SearchRequest searchRequest = new SearchRequest(searchQuery);
        RegionNames regionNames = suggestionV4.getRegionNames();
        SearchLocationSelected searchLocationSelected = new SearchLocationSelected(event, experience, searchRequest, new ob1.Destination(regionNames != null ? regionNames.getPrimaryDisplayName() : null, suggestionV4.getType()), new ob1.Typeahead(isDestination ? EnumC27752i.f102608f.getType() : EnumC27752i.f102607e.getType(), position != null ? Integer.valueOf(position.intValue() + 1) : null, suggestionV4.getCategory(), lineOfBusiness));
        InterfaceC74590v interfaceC74590v = this.tracking;
        if (interfaceC74590v != null) {
            interfaceC74590v.track(searchLocationSelected, serverPayload);
        }
    }
}
