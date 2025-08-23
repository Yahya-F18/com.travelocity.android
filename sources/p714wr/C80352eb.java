package p714wr;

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
import p714wr.FlightsOfferJourney;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsOfferJourneyImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lwr/eb;", "Lma/a;", "Lwr/bb;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwr/bb;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwr/bb;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.eb */
/* loaded from: classes14.dex */
public final class C80352eb implements InterfaceC46460a<FlightsOfferJourney> {

    /* renamed from: a */
    @NotNull
    public static final C80352eb f332274a = new C80352eb();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("departureAndArrivalTime", "differentDayArrival", "departureAndArrivalLocations", "durationAndStops", "flightOperatedBy", "layoverInformation", "airlineList", "urgencyMessage", "hygieneAmenitiesMessage");

    /* renamed from: c */
    public static final int f332276c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsOfferJourney fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        FlightsOfferJourney.DepartureAndArrivalTime departureAndArrivalTime = null;
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        String strFromJson5 = null;
        List listFromJson = null;
        String strFromJson6 = null;
        String strFromJson7 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    departureAndArrivalTime = (FlightsOfferJourney.DepartureAndArrivalTime) C46463b.m146339c(C80331db.f332208a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson5 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C80310cb.f332047a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    strFromJson6 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    strFromJson7 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (departureAndArrivalTime == null) {
                        C46471f.m146418a(reader, "departureAndArrivalTime");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "departureAndArrivalLocations");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson3 == null) {
                        C46471f.m146418a(reader, "durationAndStops");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson != null) {
                        return new FlightsOfferJourney(departureAndArrivalTime, strFromJson, strFromJson2, strFromJson3, strFromJson4, strFromJson5, listFromJson, strFromJson6, strFromJson7);
                    }
                    C46471f.m146418a(reader, "airlineList");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsOfferJourney value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("departureAndArrivalTime");
        C46463b.m146339c(C80331db.f332208a, true).toJson(writer, customScalarAdapters, value.getDepartureAndArrivalTime());
        writer.mo193593r0("differentDayArrival");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getDifferentDayArrival());
        writer.mo193593r0("departureAndArrivalLocations");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getDepartureAndArrivalLocations());
        writer.mo193593r0("durationAndStops");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getDurationAndStops());
        writer.mo193593r0("flightOperatedBy");
        c46496r0.toJson(writer, customScalarAdapters, value.getFlightOperatedBy());
        writer.mo193593r0("layoverInformation");
        c46496r0.toJson(writer, customScalarAdapters, value.getLayoverInformation());
        writer.mo193593r0("airlineList");
        C46463b.m146337a(C46463b.m146339c(C80310cb.f332047a, true)).toJson(writer, customScalarAdapters, value.m253753a());
        writer.mo193593r0("urgencyMessage");
        c46496r0.toJson(writer, customScalarAdapters, value.getUrgencyMessage());
        writer.mo193593r0("hygieneAmenitiesMessage");
        c46496r0.toJson(writer, customScalarAdapters, value.getHygieneAmenitiesMessage());
    }
}
