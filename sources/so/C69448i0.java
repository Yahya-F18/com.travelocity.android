package so;

import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import ro.AndroidFlightsResultsFlightsSearchQuery;

/* compiled from: AndroidFlightsResultsFlightsSearchQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lso/i0;", "Lma/a;", "Lro/c$k;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lro/c$k;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lro/c$k;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: so.i0 */
/* loaded from: classes14.dex */
public final class C69448i0 implements InterfaceC46460a<AndroidFlightsResultsFlightsSearchQuery.FlightsSearch> {

    /* renamed from: a */
    @NotNull
    public static final C69448i0 f278333a = new C69448i0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("pageTitle", "cheapestListingInfo", "stepIndicator", "clientMetadata", "listingResult", "universalSortAndFilterResult", "failedRequestMessaging", "noListingMessaging", "banners", FlightsConstants.SHOPPING_CONTEXT, "flightsSearchListingHeader", "flightsSheets");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AndroidFlightsResultsFlightsSearchQuery.FlightsSearch fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        AndroidFlightsResultsFlightsSearchQuery.PageTitle pageTitle;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        AndroidFlightsResultsFlightsSearchQuery.PageTitle pageTitle2 = null;
        AndroidFlightsResultsFlightsSearchQuery.CheapestListingInfo cheapestListingInfo = null;
        AndroidFlightsResultsFlightsSearchQuery.StepIndicator stepIndicator = null;
        AndroidFlightsResultsFlightsSearchQuery.ClientMetadata clientMetadata = null;
        AndroidFlightsResultsFlightsSearchQuery.ListingResult listingResult = null;
        AndroidFlightsResultsFlightsSearchQuery.UniversalSortAndFilterResult universalSortAndFilterResult = null;
        AndroidFlightsResultsFlightsSearchQuery.FailedRequestMessaging failedRequestMessaging = null;
        AndroidFlightsResultsFlightsSearchQuery.NoListingMessaging noListingMessaging = null;
        List list = null;
        AndroidFlightsResultsFlightsSearchQuery.ShoppingContext shoppingContext = null;
        List list2 = null;
        List list3 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    cheapestListingInfo = cheapestListingInfo;
                    pageTitle2 = (AndroidFlightsResultsFlightsSearchQuery.PageTitle) C46463b.m146338b(C46463b.m146340d(C69482w0.f278414a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    continue;
                case 1:
                    pageTitle = pageTitle2;
                    cheapestListingInfo = (AndroidFlightsResultsFlightsSearchQuery.CheapestListingInfo) C46463b.m146338b(C46463b.m146340d(C69427b0.f278287a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    pageTitle = pageTitle2;
                    stepIndicator = (AndroidFlightsResultsFlightsSearchQuery.StepIndicator) C46463b.m146338b(C46463b.m146340d(C69425a1.f278282a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    clientMetadata = (AndroidFlightsResultsFlightsSearchQuery.ClientMetadata) C46463b.m146338b(C46463b.m146339c(C69430c0.f278294a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 4:
                    listingResult = (AndroidFlightsResultsFlightsSearchQuery.ListingResult) C46463b.m146338b(C46463b.m146339c(C69463n0.f278368a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 5:
                    universalSortAndFilterResult = (AndroidFlightsResultsFlightsSearchQuery.UniversalSortAndFilterResult) C46463b.m146338b(C46463b.m146339c(C69434d1.f278301a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 6:
                    failedRequestMessaging = (AndroidFlightsResultsFlightsSearchQuery.FailedRequestMessaging) C46463b.m146338b(C46463b.m146339c(C69442g0.f278319a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 7:
                    noListingMessaging = (AndroidFlightsResultsFlightsSearchQuery.NoListingMessaging) C46463b.m146338b(C46463b.m146339c(C69466o0.f278374a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 8:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C69487z.f278424a, true))).fromJson(reader, customScalarAdapters);
                    continue;
                case 9:
                    shoppingContext = (AndroidFlightsResultsFlightsSearchQuery.ShoppingContext) C46463b.m146338b(C46463b.m146339c(C69486y0.f278422a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 10:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C69451j0.f278340a, true))).fromJson(reader, customScalarAdapters);
                    continue;
                case 11:
                    list3 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C69454k0.f278347a, true))).fromJson(reader, customScalarAdapters);
                    continue;
                default:
                    return new AndroidFlightsResultsFlightsSearchQuery.FlightsSearch(pageTitle2, cheapestListingInfo, stepIndicator, clientMetadata, listingResult, universalSortAndFilterResult, failedRequestMessaging, noListingMessaging, list, shoppingContext, list2, list3);
            }
            pageTitle2 = pageTitle;
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AndroidFlightsResultsFlightsSearchQuery.FlightsSearch value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("pageTitle");
        C46463b.m146338b(C46463b.m146340d(C69482w0.f278414a, false, 1, null)).toJson(writer, customScalarAdapters, value.getPageTitle());
        writer.mo193593r0("cheapestListingInfo");
        C46463b.m146338b(C46463b.m146340d(C69427b0.f278287a, false, 1, null)).toJson(writer, customScalarAdapters, value.getCheapestListingInfo());
        writer.mo193593r0("stepIndicator");
        C46463b.m146338b(C46463b.m146340d(C69425a1.f278282a, false, 1, null)).toJson(writer, customScalarAdapters, value.getStepIndicator());
        writer.mo193593r0("clientMetadata");
        C46463b.m146338b(C46463b.m146339c(C69430c0.f278294a, true)).toJson(writer, customScalarAdapters, value.getClientMetadata());
        writer.mo193593r0("listingResult");
        C46463b.m146338b(C46463b.m146339c(C69463n0.f278368a, true)).toJson(writer, customScalarAdapters, value.getListingResult());
        writer.mo193593r0("universalSortAndFilterResult");
        C46463b.m146338b(C46463b.m146339c(C69434d1.f278301a, true)).toJson(writer, customScalarAdapters, value.getUniversalSortAndFilterResult());
        writer.mo193593r0("failedRequestMessaging");
        C46463b.m146338b(C46463b.m146339c(C69442g0.f278319a, true)).toJson(writer, customScalarAdapters, value.getFailedRequestMessaging());
        writer.mo193593r0("noListingMessaging");
        C46463b.m146338b(C46463b.m146339c(C69466o0.f278374a, true)).toJson(writer, customScalarAdapters, value.getNoListingMessaging());
        writer.mo193593r0("banners");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C69487z.f278424a, true))).toJson(writer, customScalarAdapters, value.m206185a());
        writer.mo193593r0(FlightsConstants.SHOPPING_CONTEXT);
        C46463b.m146338b(C46463b.m146339c(C69486y0.f278422a, true)).toJson(writer, customScalarAdapters, value.getShoppingContext());
        writer.mo193593r0("flightsSearchListingHeader");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C69451j0.f278340a, true))).toJson(writer, customScalarAdapters, value.m206189e());
        writer.mo193593r0("flightsSheets");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C69454k0.f278347a, true))).toJson(writer, customScalarAdapters, value.m206190f());
    }
}
