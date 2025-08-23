package p415lq;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.utils.HotelDetailConstants;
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
import p415lq.FlightsJourneyDetails;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsJourneyDetailsImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Llq/w8;", "Lma/a;", "Llq/r8$e;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Llq/r8$e;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Llq/r8$e;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq.w8 */
/* loaded from: classes14.dex */
public final class C44988w8 implements InterfaceC46460a<FlightsJourneyDetails.FlightsConnection> {

    /* renamed from: a */
    @NotNull
    public static final C44988w8 f180759a = new C44988w8();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("airlineInfo", "aircraftModel", "cabinClassAndBookingCode", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "flightInfoLinks", "journeyAmenities", "connectionDeparture", "connectionArrival");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsJourneyDetails.FlightsConnection fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        List listFromJson = null;
        FlightsJourneyDetails.JourneyAmenities journeyAmenities = null;
        FlightsJourneyDetails.ConnectionDeparture connectionDeparture = null;
        FlightsJourneyDetails.ConnectionArrival connectionArrival = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson4 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C44969v8.f180718a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    journeyAmenities = (FlightsJourneyDetails.JourneyAmenities) C46463b.m146338b(C46463b.m146339c(C44579b9.f179088a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    connectionDeparture = (FlightsJourneyDetails.ConnectionDeparture) C46463b.m146340d(C44950u8.f180642a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    connectionArrival = (FlightsJourneyDetails.ConnectionArrival) C46463b.m146340d(C44931t8.f180567a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "airlineInfo");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson3 == null) {
                        C46471f.m146418a(reader, "cabinClassAndBookingCode");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson4 == null) {
                        C46471f.m146418a(reader, HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY);
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "flightInfoLinks");
                        throw new KotlinNothingValueException();
                    }
                    if (connectionDeparture == null) {
                        C46471f.m146418a(reader, "connectionDeparture");
                        throw new KotlinNothingValueException();
                    }
                    if (connectionArrival != null) {
                        return new FlightsJourneyDetails.FlightsConnection(strFromJson, strFromJson2, strFromJson3, strFromJson4, listFromJson, journeyAmenities, connectionDeparture, connectionArrival);
                    }
                    C46471f.m146418a(reader, "connectionArrival");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsJourneyDetails.FlightsConnection value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("airlineInfo");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getAirlineInfo());
        writer.mo193593r0("aircraftModel");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getAircraftModel());
        writer.mo193593r0("cabinClassAndBookingCode");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getCabinClassAndBookingCode());
        writer.mo193593r0(HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY);
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getDuration());
        writer.mo193593r0("flightInfoLinks");
        C46463b.m146337a(C46463b.m146339c(C44969v8.f180718a, true)).toJson(writer, customScalarAdapters, value.m141601g());
        writer.mo193593r0("journeyAmenities");
        C46463b.m146338b(C46463b.m146339c(C44579b9.f179088a, true)).toJson(writer, customScalarAdapters, value.getJourneyAmenities());
        writer.mo193593r0("connectionDeparture");
        C46463b.m146340d(C44950u8.f180642a, false, 1, null).toJson(writer, customScalarAdapters, value.getConnectionDeparture());
        writer.mo193593r0("connectionArrival");
        C46463b.m146340d(C44931t8.f180567a, false, 1, null).toJson(writer, customScalarAdapters, value.getConnectionArrival());
    }
}
