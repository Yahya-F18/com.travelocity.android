package p677vp;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import p649up.FlightsInfoSiteMessagingCardQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsInfoSiteMessagingCardQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lvp/u;", "Lma/a;", "Lup/b$m;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lup/b$m;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lup/b$m;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vp.u */
/* loaded from: classes14.dex */
public final class C78179u implements InterfaceC46460a<FlightsInfoSiteMessagingCardQuery.OnFlightsInformationResponse> {

    /* renamed from: a */
    @NotNull
    public static final C78179u f320224a = new C78179u();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("flightsClientMetadata", "brandPolicies", "banners", "messagingCards", "freeCancellation", "separateTicketBanner", "serverErrorMessaging", "hygieneAmenitiesPresentation");

    /* renamed from: c */
    public static final int f320226c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsInfoSiteMessagingCardQuery.OnFlightsInformationResponse fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        FlightsInfoSiteMessagingCardQuery.FlightsClientMetadata flightsClientMetadata = null;
        FlightsInfoSiteMessagingCardQuery.BrandPolicies brandPolicies = null;
        List list = null;
        List list2 = null;
        FlightsInfoSiteMessagingCardQuery.FreeCancellation freeCancellation = null;
        FlightsInfoSiteMessagingCardQuery.SeparateTicketBanner separateTicketBanner = null;
        FlightsInfoSiteMessagingCardQuery.ServerErrorMessaging serverErrorMessaging = null;
        FlightsInfoSiteMessagingCardQuery.HygieneAmenitiesPresentation hygieneAmenitiesPresentation = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    flightsClientMetadata = (FlightsInfoSiteMessagingCardQuery.FlightsClientMetadata) C46463b.m146340d(C78173o.f320206a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    brandPolicies = (FlightsInfoSiteMessagingCardQuery.BrandPolicies) C46463b.m146338b(C46463b.m146339c(C78171m.f320200a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C78170l.f320197a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C78178t.f320221a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    freeCancellation = (FlightsInfoSiteMessagingCardQuery.FreeCancellation) C46463b.m146338b(C46463b.m146339c(C78176r.f320215a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    separateTicketBanner = (FlightsInfoSiteMessagingCardQuery.SeparateTicketBanner) C46463b.m146338b(C46463b.m146339c(C78180v.f320227a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    serverErrorMessaging = (FlightsInfoSiteMessagingCardQuery.ServerErrorMessaging) C46463b.m146338b(C46463b.m146339c(C78181w.f320230a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    hygieneAmenitiesPresentation = (FlightsInfoSiteMessagingCardQuery.HygieneAmenitiesPresentation) C46463b.m146338b(C46463b.m146340d(C78177s.f320218a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (flightsClientMetadata != null) {
                        return new FlightsInfoSiteMessagingCardQuery.OnFlightsInformationResponse(flightsClientMetadata, brandPolicies, list, list2, freeCancellation, separateTicketBanner, serverErrorMessaging, hygieneAmenitiesPresentation);
                    }
                    C46471f.m146418a(reader, "flightsClientMetadata");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsInfoSiteMessagingCardQuery.OnFlightsInformationResponse value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("flightsClientMetadata");
        C46463b.m146340d(C78173o.f320206a, false, 1, null).toJson(writer, customScalarAdapters, value.getFlightsClientMetadata());
        writer.mo193593r0("brandPolicies");
        C46463b.m146338b(C46463b.m146339c(C78171m.f320200a, true)).toJson(writer, customScalarAdapters, value.getBrandPolicies());
        writer.mo193593r0("banners");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C78170l.f320197a, true))).toJson(writer, customScalarAdapters, value.m238372a());
        writer.mo193593r0("messagingCards");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C78178t.f320221a, true))).toJson(writer, customScalarAdapters, value.m238377f());
        writer.mo193593r0("freeCancellation");
        C46463b.m146338b(C46463b.m146339c(C78176r.f320215a, true)).toJson(writer, customScalarAdapters, value.getFreeCancellation());
        writer.mo193593r0("separateTicketBanner");
        C46463b.m146338b(C46463b.m146339c(C78180v.f320227a, true)).toJson(writer, customScalarAdapters, value.getSeparateTicketBanner());
        writer.mo193593r0("serverErrorMessaging");
        C46463b.m146338b(C46463b.m146339c(C78181w.f320230a, true)).toJson(writer, customScalarAdapters, value.getServerErrorMessaging());
        writer.mo193593r0("hygieneAmenitiesPresentation");
        C46463b.m146338b(C46463b.m146340d(C78177s.f320218a, false, 1, null)).toJson(writer, customScalarAdapters, value.getHygieneAmenitiesPresentation());
    }
}
