package p296hp;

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
import p296hp.FlightsDetailConnectionInformationFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsDetailConnectionInformationFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lhp/y;", "Lma/a;", "Lhp/r$g;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lhp/r$g;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lhp/r$g;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hp.y */
/* loaded from: classes14.dex */
public final class C32683y implements InterfaceC46460a<FlightsDetailConnectionInformationFragment.FlightsConnection> {

    /* renamed from: a */
    @NotNull
    public static final C32683y f122860a = new C32683y();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("airlineDetails", "connectionDeparture", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "durationAccessibilityMessage", "airlineInfo", "flightInfoLinks", "connectionArrival", "detailList", "badge", "journeyAmenities");

    /* renamed from: c */
    public static final int f122862c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsDetailConnectionInformationFragment.FlightsConnection fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        FlightsDetailConnectionInformationFragment.AirlineDetails airlineDetails = null;
        FlightsDetailConnectionInformationFragment.ConnectionDeparture connectionDeparture = null;
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        List listFromJson = null;
        FlightsDetailConnectionInformationFragment.ConnectionArrival connectionArrival = null;
        List listFromJson2 = null;
        List listFromJson3 = null;
        FlightsDetailConnectionInformationFragment.JourneyAmenities journeyAmenities = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    airlineDetails = (FlightsDetailConnectionInformationFragment.AirlineDetails) C46463b.m146338b(C46463b.m146339c(C32656s.f122768a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    connectionDeparture = (FlightsDetailConnectionInformationFragment.ConnectionDeparture) C46463b.m146339c(C32671v.f122820a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C32679x.f122848a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    connectionArrival = (FlightsDetailConnectionInformationFragment.ConnectionArrival) C46463b.m146339c(C32666u.f122799a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    listFromJson2 = C46463b.m146337a(C46463b.m146339c(C32675w.f122836a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    listFromJson3 = C46463b.m146337a(C46463b.m146339c(C32661t.f122784a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    journeyAmenities = (FlightsDetailConnectionInformationFragment.JourneyAmenities) C46463b.m146338b(C46463b.m146339c(C32567a0.f122391a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (connectionDeparture == null) {
                        C46471f.m146418a(reader, "connectionDeparture");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY);
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "durationAccessibilityMessage");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson3 == null) {
                        C46471f.m146418a(reader, "airlineInfo");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "flightInfoLinks");
                        throw new KotlinNothingValueException();
                    }
                    if (connectionArrival == null) {
                        C46471f.m146418a(reader, "connectionArrival");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson2 == null) {
                        C46471f.m146418a(reader, "detailList");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson3 != null) {
                        return new FlightsDetailConnectionInformationFragment.FlightsConnection(airlineDetails, connectionDeparture, strFromJson, strFromJson2, strFromJson3, listFromJson, connectionArrival, listFromJson2, listFromJson3, journeyAmenities);
                    }
                    C46471f.m146418a(reader, "badge");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsDetailConnectionInformationFragment.FlightsConnection value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("airlineDetails");
        C46463b.m146338b(C46463b.m146339c(C32656s.f122768a, true)).toJson(writer, customScalarAdapters, value.getAirlineDetails());
        writer.mo193593r0("connectionDeparture");
        C46463b.m146339c(C32671v.f122820a, true).toJson(writer, customScalarAdapters, value.getConnectionDeparture());
        writer.mo193593r0(HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY);
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getDuration());
        writer.mo193593r0("durationAccessibilityMessage");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getDurationAccessibilityMessage());
        writer.mo193593r0("airlineInfo");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getAirlineInfo());
        writer.mo193593r0("flightInfoLinks");
        C46463b.m146337a(C46463b.m146339c(C32679x.f122848a, true)).toJson(writer, customScalarAdapters, value.m96718i());
        writer.mo193593r0("connectionArrival");
        C46463b.m146339c(C32666u.f122799a, true).toJson(writer, customScalarAdapters, value.getConnectionArrival());
        writer.mo193593r0("detailList");
        C46463b.m146337a(C46463b.m146339c(C32675w.f122836a, true)).toJson(writer, customScalarAdapters, value.m96715f());
        writer.mo193593r0("badge");
        C46463b.m146337a(C46463b.m146339c(C32661t.f122784a, true)).toJson(writer, customScalarAdapters, value.m96712c());
        writer.mo193593r0("journeyAmenities");
        C46463b.m146338b(C46463b.m146339c(C32567a0.f122391a, true)).toJson(writer, customScalarAdapters, value.getJourneyAmenities());
    }
}
