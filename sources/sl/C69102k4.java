package sl;

import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p579rl.CarsSearchResultsQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: CarsSearchResultsQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lsl/k4;", "Lma/a;", "Lrl/g$l;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lrl/g$l;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lrl/g$l;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sl.k4 */
/* loaded from: classes14.dex */
public final class C69102k4 implements InterfaceC46460a<CarsSearchResultsQuery.CarSearchResults> {

    /* renamed from: a */
    @NotNull
    public static final C69102k4 f277106a = new C69102k4();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "isCaliforniaUser", "saleBannerInfo", "map", "carsShoppingContext", "carAppliedSortAndFilters", "makeModelDisclaimer", "recommendedSortDisclaimer", "shareFeedbackAction", "recommendedSortExplanation", OTUXParamsKeys.OT_UX_SUMMARY, "carSearchListings", "loadMoreAction", "loyaltyInfo", "carRentalLocations", "sortAndFilter", FlightsConstants.SHOPPING_CONTEXT, "multiItemPickUpDropOffMessage");

    /* renamed from: c */
    public static final int f277108c = 8;

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x002d. Please report as an issue. */
    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CarsSearchResultsQuery.CarSearchResults fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Boolean bool;
        String str;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        Boolean boolFromJson = null;
        CarsSearchResultsQuery.SaleBannerInfo saleBannerInfo = null;
        CarsSearchResultsQuery.Map map = null;
        CarsSearchResultsQuery.CarsShoppingContext carsShoppingContext = null;
        CarsSearchResultsQuery.CarAppliedSortAndFilters carAppliedSortAndFilters = null;
        CarsSearchResultsQuery.MakeModelDisclaimer makeModelDisclaimer = null;
        CarsSearchResultsQuery.RecommendedSortDisclaimer recommendedSortDisclaimer = null;
        CarsSearchResultsQuery.ShareFeedbackAction shareFeedbackAction = null;
        CarsSearchResultsQuery.RecommendedSortExplanation recommendedSortExplanation = null;
        CarsSearchResultsQuery.Summary summary = null;
        List listFromJson = null;
        CarsSearchResultsQuery.LoadMoreAction loadMoreAction = null;
        List list = null;
        CarsSearchResultsQuery.CarRentalLocations carRentalLocations = null;
        CarsSearchResultsQuery.SortAndFilter sortAndFilter = null;
        CarsSearchResultsQuery.ShoppingContext shoppingContext = null;
        CarsSearchResultsQuery.MultiItemPickUpDropOffMessage multiItemPickUpDropOffMessage = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    bool = boolFromJson;
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    boolFromJson = bool;
                case 1:
                    boolFromJson = C46463b.f186418l.fromJson(reader, customScalarAdapters);
                case 2:
                    str = strFromJson;
                    bool = boolFromJson;
                    saleBannerInfo = (CarsSearchResultsQuery.SaleBannerInfo) C46463b.m146340d(C69192z4.f277372a, false, 1, null).fromJson(reader, customScalarAdapters);
                    strFromJson = str;
                    boolFromJson = bool;
                case 3:
                    bool = boolFromJson;
                    map = (CarsSearchResultsQuery.Map) C46463b.m146338b(C46463b.m146339c(C69162u4.f277286a, true)).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool;
                case 4:
                    str = strFromJson;
                    bool = boolFromJson;
                    carsShoppingContext = (CarsSearchResultsQuery.CarsShoppingContext) C46463b.m146340d(C69114m4.f277142a, false, 1, null).fromJson(reader, customScalarAdapters);
                    strFromJson = str;
                    boolFromJson = bool;
                case 5:
                    str = strFromJson;
                    bool = boolFromJson;
                    carAppliedSortAndFilters = (CarsSearchResultsQuery.CarAppliedSortAndFilters) C46463b.m146340d(C69064e4.f276994a, false, 1, null).fromJson(reader, customScalarAdapters);
                    strFromJson = str;
                    boolFromJson = bool;
                case 6:
                    makeModelDisclaimer = (CarsSearchResultsQuery.MakeModelDisclaimer) C46463b.m146339c(C69156t4.f277268a, true).fromJson(reader, customScalarAdapters);
                case 7:
                    recommendedSortDisclaimer = (CarsSearchResultsQuery.RecommendedSortDisclaimer) C46463b.m146338b(C46463b.m146339c(C69174w4.f277322a, true)).fromJson(reader, customScalarAdapters);
                case 8:
                    shareFeedbackAction = (CarsSearchResultsQuery.ShareFeedbackAction) C46463b.m146338b(C46463b.m146339c(C69044b5.f276934a, true)).fromJson(reader, customScalarAdapters);
                case 9:
                    recommendedSortExplanation = (CarsSearchResultsQuery.RecommendedSortExplanation) C46463b.m146339c(C69180x4.f277340a, true).fromJson(reader, customScalarAdapters);
                case 10:
                    str = strFromJson;
                    bool = boolFromJson;
                    summary = (CarsSearchResultsQuery.Summary) C46463b.m146340d(C69065e5.f276997a, false, 1, null).fromJson(reader, customScalarAdapters);
                    strFromJson = str;
                    boolFromJson = bool;
                case 11:
                    bool = boolFromJson;
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C69090i4.f277070a, true)).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool;
                case 12:
                    str = strFromJson;
                    bool = boolFromJson;
                    loadMoreAction = (CarsSearchResultsQuery.LoadMoreAction) C46463b.m146338b(C46463b.m146340d(C69144r4.f277232a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    strFromJson = str;
                    boolFromJson = bool;
                case 13:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C69150s4.f277250a, true))).fromJson(reader, customScalarAdapters);
                case 14:
                    carRentalLocations = (CarsSearchResultsQuery.CarRentalLocations) C46463b.m146339c(C69084h4.f277052a, true).fromJson(reader, customScalarAdapters);
                case 15:
                    sortAndFilter = (CarsSearchResultsQuery.SortAndFilter) C46463b.m146339c(C69058d5.f276976a, true).fromJson(reader, customScalarAdapters);
                case 16:
                    shoppingContext = (CarsSearchResultsQuery.ShoppingContext) C46463b.m146338b(C46463b.m146339c(C69051c5.f276955a, true)).fromJson(reader, customScalarAdapters);
                case 17:
                    multiItemPickUpDropOffMessage = (CarsSearchResultsQuery.MultiItemPickUpDropOffMessage) C46463b.m146338b(C46463b.m146339c(C69168v4.f277304a, true)).fromJson(reader, customScalarAdapters);
            }
            if (strFromJson == null) {
                C46471f.m146418a(reader, "__typename");
                throw new KotlinNothingValueException();
            }
            if (saleBannerInfo == null) {
                C46471f.m146418a(reader, "saleBannerInfo");
                throw new KotlinNothingValueException();
            }
            if (carsShoppingContext == null) {
                C46471f.m146418a(reader, "carsShoppingContext");
                throw new KotlinNothingValueException();
            }
            if (carAppliedSortAndFilters == null) {
                C46471f.m146418a(reader, "carAppliedSortAndFilters");
                throw new KotlinNothingValueException();
            }
            if (makeModelDisclaimer == null) {
                C46471f.m146418a(reader, "makeModelDisclaimer");
                throw new KotlinNothingValueException();
            }
            if (recommendedSortExplanation == null) {
                C46471f.m146418a(reader, "recommendedSortExplanation");
                throw new KotlinNothingValueException();
            }
            if (summary == null) {
                C46471f.m146418a(reader, OTUXParamsKeys.OT_UX_SUMMARY);
                throw new KotlinNothingValueException();
            }
            if (listFromJson == null) {
                C46471f.m146418a(reader, "carSearchListings");
                throw new KotlinNothingValueException();
            }
            if (carRentalLocations == null) {
                C46471f.m146418a(reader, "carRentalLocations");
                throw new KotlinNothingValueException();
            }
            if (sortAndFilter != null) {
                return new CarsSearchResultsQuery.CarSearchResults(strFromJson, boolFromJson, saleBannerInfo, map, carsShoppingContext, carAppliedSortAndFilters, makeModelDisclaimer, recommendedSortDisclaimer, shareFeedbackAction, recommendedSortExplanation, summary, listFromJson, loadMoreAction, list, carRentalLocations, sortAndFilter, shoppingContext, multiItemPickUpDropOffMessage);
            }
            C46471f.m146418a(reader, "sortAndFilter");
            throw new KotlinNothingValueException();
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CarsSearchResultsQuery.CarSearchResults value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("isCaliforniaUser");
        C46463b.f186418l.toJson(writer, customScalarAdapters, value.getIsCaliforniaUser());
        writer.mo193593r0("saleBannerInfo");
        C46463b.m146340d(C69192z4.f277372a, false, 1, null).toJson(writer, customScalarAdapters, value.getSaleBannerInfo());
        writer.mo193593r0("map");
        C46463b.m146338b(C46463b.m146339c(C69162u4.f277286a, true)).toJson(writer, customScalarAdapters, value.getMap());
        writer.mo193593r0("carsShoppingContext");
        C46463b.m146340d(C69114m4.f277142a, false, 1, null).toJson(writer, customScalarAdapters, value.getCarsShoppingContext());
        writer.mo193593r0("carAppliedSortAndFilters");
        C46463b.m146340d(C69064e4.f276994a, false, 1, null).toJson(writer, customScalarAdapters, value.getCarAppliedSortAndFilters());
        writer.mo193593r0("makeModelDisclaimer");
        C46463b.m146339c(C69156t4.f277268a, true).toJson(writer, customScalarAdapters, value.getMakeModelDisclaimer());
        writer.mo193593r0("recommendedSortDisclaimer");
        C46463b.m146338b(C46463b.m146339c(C69174w4.f277322a, true)).toJson(writer, customScalarAdapters, value.getRecommendedSortDisclaimer());
        writer.mo193593r0("shareFeedbackAction");
        C46463b.m146338b(C46463b.m146339c(C69044b5.f276934a, true)).toJson(writer, customScalarAdapters, value.getShareFeedbackAction());
        writer.mo193593r0("recommendedSortExplanation");
        C46463b.m146339c(C69180x4.f277340a, true).toJson(writer, customScalarAdapters, value.getRecommendedSortExplanation());
        writer.mo193593r0(OTUXParamsKeys.OT_UX_SUMMARY);
        C46463b.m146340d(C69065e5.f276997a, false, 1, null).toJson(writer, customScalarAdapters, value.getSummary());
        writer.mo193593r0("carSearchListings");
        C46463b.m146337a(C46463b.m146339c(C69090i4.f277070a, true)).toJson(writer, customScalarAdapters, value.m205801c());
        writer.mo193593r0("loadMoreAction");
        C46463b.m146338b(C46463b.m146340d(C69144r4.f277232a, false, 1, null)).toJson(writer, customScalarAdapters, value.getLoadMoreAction());
        writer.mo193593r0("loyaltyInfo");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C69150s4.f277250a, true))).toJson(writer, customScalarAdapters, value.m205804f());
        writer.mo193593r0("carRentalLocations");
        C46463b.m146339c(C69084h4.f277052a, true).toJson(writer, customScalarAdapters, value.getCarRentalLocations());
        writer.mo193593r0("sortAndFilter");
        C46463b.m146339c(C69058d5.f276976a, true).toJson(writer, customScalarAdapters, value.getSortAndFilter());
        writer.mo193593r0(FlightsConstants.SHOPPING_CONTEXT);
        C46463b.m146338b(C46463b.m146339c(C69051c5.f276955a, true)).toJson(writer, customScalarAdapters, value.getShoppingContext());
        writer.mo193593r0("multiItemPickUpDropOffMessage");
        C46463b.m146338b(C46463b.m146339c(C69168v4.f277304a, true)).toJson(writer, customScalarAdapters, value.getMultiItemPickUpDropOffMessage());
    }
}
