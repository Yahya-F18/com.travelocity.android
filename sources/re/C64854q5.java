package re;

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
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import re.BookingServicingFlightLegDetailsFragment;

/* compiled from: BookingServicingFlightLegDetailsFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/q5;", "Lma/a;", "Lre/o5;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/o5;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/o5;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.q5 */
/* loaded from: classes13.dex */
public final class C64854q5 implements InterfaceC46460a<BookingServicingFlightLegDetailsFragment> {

    /* renamed from: a */
    @NotNull
    public static final C64854q5 f259370a = new C64854q5();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("badge", "departureDate", "departureTime", "departureTimeAccessibilityMessage", "flightInfo", "originAndDestination", "originAndDestinationAccessibilityMessage", "stopOverDetails", "flightsDetailedJourneyInformation");

    /* renamed from: c */
    public static final int f259372c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public BookingServicingFlightLegDetailsFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        BookingServicingFlightLegDetailsFragment.Badge badge = null;
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        BookingServicingFlightLegDetailsFragment.FlightInfo flightInfo = null;
        String strFromJson4 = null;
        String strFromJson5 = null;
        String strFromJson6 = null;
        BookingServicingFlightLegDetailsFragment.FlightsDetailedJourneyInformation flightsDetailedJourneyInformation = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    badge = (BookingServicingFlightLegDetailsFragment.Badge) C46463b.m146338b(C46463b.m146339c(C64803p5.f259117a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    flightInfo = (BookingServicingFlightLegDetailsFragment.FlightInfo) C46463b.m146339c(C64893r5.f259581a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson4 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson5 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    strFromJson6 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    flightsDetailedJourneyInformation = (BookingServicingFlightLegDetailsFragment.FlightsDetailedJourneyInformation) C46463b.m146338b(C46463b.m146339c(C64938s5.f259783a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "departureDate");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "departureTime");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson3 == null) {
                        C46471f.m146418a(reader, "departureTimeAccessibilityMessage");
                        throw new KotlinNothingValueException();
                    }
                    if (flightInfo == null) {
                        C46471f.m146418a(reader, "flightInfo");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson4 != null) {
                        return new BookingServicingFlightLegDetailsFragment(badge, strFromJson, strFromJson2, strFromJson3, flightInfo, strFromJson4, strFromJson5, strFromJson6, flightsDetailedJourneyInformation);
                    }
                    C46471f.m146418a(reader, "originAndDestination");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull BookingServicingFlightLegDetailsFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("badge");
        C46463b.m146338b(C46463b.m146339c(C64803p5.f259117a, true)).toJson(writer, customScalarAdapters, value.getBadge());
        writer.mo193593r0("departureDate");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getDepartureDate());
        writer.mo193593r0("departureTime");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getDepartureTime());
        writer.mo193593r0("departureTimeAccessibilityMessage");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getDepartureTimeAccessibilityMessage());
        writer.mo193593r0("flightInfo");
        C46463b.m146339c(C64893r5.f259581a, true).toJson(writer, customScalarAdapters, value.getFlightInfo());
        writer.mo193593r0("originAndDestination");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getOriginAndDestination());
        writer.mo193593r0("originAndDestinationAccessibilityMessage");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getOriginAndDestinationAccessibilityMessage());
        writer.mo193593r0("stopOverDetails");
        c46496r0.toJson(writer, customScalarAdapters, value.getStopOverDetails());
        writer.mo193593r0("flightsDetailedJourneyInformation");
        C46463b.m146338b(C46463b.m146339c(C64938s5.f259783a, true)).toJson(writer, customScalarAdapters, value.getFlightsDetailedJourneyInformation());
    }
}
