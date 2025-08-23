package gg;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import gg.PackagesFlightsInformationResponse;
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

/* compiled from: PackagesFlightsInformationResponseImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lgg/i0;", "Lma/a;", "Lgg/y;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lgg/y;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lgg/y;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gg.i0 */
/* loaded from: classes13.dex */
public final class C29888i0 implements InterfaceC46460a<PackagesFlightsInformationResponse> {

    /* renamed from: a */
    @NotNull
    public static final C29888i0 f111516a = new C29888i0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("pageTitle", "brandPolicies", "banners", "messagingCards", "priceSummary", "flightsSelectedJourneyDetails", "freeCancellation", "separateTicketBanner", "serverErrorMessaging", "hygieneAmenitiesPresentation", "flightsInformationPriceMatchPromise");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PackagesFlightsInformationResponse fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        PackagesFlightsInformationResponse.FlightsInformationPriceMatchPromise flightsInformationPriceMatchPromise;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        PackagesFlightsInformationResponse.PageTitle pageTitle = null;
        PackagesFlightsInformationResponse.BrandPolicies brandPolicies = null;
        List list = null;
        List list2 = null;
        PackagesFlightsInformationResponse.PriceSummary priceSummary = null;
        List list3 = null;
        PackagesFlightsInformationResponse.FreeCancellation freeCancellation = null;
        PackagesFlightsInformationResponse.SeparateTicketBanner separateTicketBanner = null;
        PackagesFlightsInformationResponse.ServerErrorMessaging serverErrorMessaging = null;
        PackagesFlightsInformationResponse.HygieneAmenitiesPresentation hygieneAmenitiesPresentation = null;
        PackagesFlightsInformationResponse.FlightsInformationPriceMatchPromise flightsInformationPriceMatchPromise2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    flightsInformationPriceMatchPromise = flightsInformationPriceMatchPromise2;
                    pageTitle = (PackagesFlightsInformationResponse.PageTitle) C46463b.m146338b(C46463b.m146340d(C29890j0.f111520a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    brandPolicies = (PackagesFlightsInformationResponse.BrandPolicies) C46463b.m146338b(C46463b.m146339c(C29875c0.f111490a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 2:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C29872b0.f111484a, true))).fromJson(reader, customScalarAdapters);
                    continue;
                case 3:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C29886h0.f111512a, true))).fromJson(reader, customScalarAdapters);
                    continue;
                case 4:
                    priceSummary = (PackagesFlightsInformationResponse.PriceSummary) C46463b.m146338b(C46463b.m146339c(C29894l0.f111528a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 5:
                    list3 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C29880e0.f111500a, true))).fromJson(reader, customScalarAdapters);
                    continue;
                case 6:
                    freeCancellation = (PackagesFlightsInformationResponse.FreeCancellation) C46463b.m146338b(C46463b.m146339c(C29882f0.f111504a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 7:
                    separateTicketBanner = (PackagesFlightsInformationResponse.SeparateTicketBanner) C46463b.m146338b(C46463b.m146339c(C29896m0.f111532a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 8:
                    serverErrorMessaging = (PackagesFlightsInformationResponse.ServerErrorMessaging) C46463b.m146338b(C46463b.m146339c(C29898n0.f111536a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 9:
                    flightsInformationPriceMatchPromise = flightsInformationPriceMatchPromise2;
                    hygieneAmenitiesPresentation = (PackagesFlightsInformationResponse.HygieneAmenitiesPresentation) C46463b.m146338b(C46463b.m146340d(C29884g0.f111508a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    flightsInformationPriceMatchPromise2 = (PackagesFlightsInformationResponse.FlightsInformationPriceMatchPromise) C46463b.m146338b(C46463b.m146340d(C29878d0.f111496a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    continue;
                default:
                    return new PackagesFlightsInformationResponse(pageTitle, brandPolicies, list, list2, priceSummary, list3, freeCancellation, separateTicketBanner, serverErrorMessaging, hygieneAmenitiesPresentation, flightsInformationPriceMatchPromise2);
            }
            flightsInformationPriceMatchPromise2 = flightsInformationPriceMatchPromise;
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PackagesFlightsInformationResponse value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("pageTitle");
        C46463b.m146338b(C46463b.m146340d(C29890j0.f111520a, false, 1, null)).toJson(writer, customScalarAdapters, value.getPageTitle());
        writer.mo193593r0("brandPolicies");
        C46463b.m146338b(C46463b.m146339c(C29875c0.f111490a, true)).toJson(writer, customScalarAdapters, value.getBrandPolicies());
        writer.mo193593r0("banners");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C29872b0.f111484a, true))).toJson(writer, customScalarAdapters, value.m89236a());
        writer.mo193593r0("messagingCards");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C29886h0.f111512a, true))).toJson(writer, customScalarAdapters, value.m89242g());
        writer.mo193593r0("priceSummary");
        C46463b.m146338b(C46463b.m146339c(C29894l0.f111528a, true)).toJson(writer, customScalarAdapters, value.getPriceSummary());
        writer.mo193593r0("flightsSelectedJourneyDetails");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C29880e0.f111500a, true))).toJson(writer, customScalarAdapters, value.m89239d());
        writer.mo193593r0("freeCancellation");
        C46463b.m146338b(C46463b.m146339c(C29882f0.f111504a, true)).toJson(writer, customScalarAdapters, value.getFreeCancellation());
        writer.mo193593r0("separateTicketBanner");
        C46463b.m146338b(C46463b.m146339c(C29896m0.f111532a, true)).toJson(writer, customScalarAdapters, value.getSeparateTicketBanner());
        writer.mo193593r0("serverErrorMessaging");
        C46463b.m146338b(C46463b.m146339c(C29898n0.f111536a, true)).toJson(writer, customScalarAdapters, value.getServerErrorMessaging());
        writer.mo193593r0("hygieneAmenitiesPresentation");
        C46463b.m146338b(C46463b.m146340d(C29884g0.f111508a, false, 1, null)).toJson(writer, customScalarAdapters, value.getHygieneAmenitiesPresentation());
        writer.mo193593r0("flightsInformationPriceMatchPromise");
        C46463b.m146338b(C46463b.m146340d(C29878d0.f111496a, false, 1, null)).toJson(writer, customScalarAdapters, value.getFlightsInformationPriceMatchPromise());
    }
}
