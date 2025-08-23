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
import p714wr.FlightsStandardOffer;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsStandardOfferImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lwr/tf;", "Lma/a;", "Lwr/cf$o;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwr/cf$o;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwr/cf$o;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.tf */
/* loaded from: classes14.dex */
public final class C80670tf implements InterfaceC46460a<FlightsStandardOffer.Journey> {

    /* renamed from: a */
    @NotNull
    public static final C80670tf f333439a = new C80670tf();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("detailsAndFares", "departureAndArrivalTime", "differentDayArrival", "departureAndArrivalLocations", "durationAndStops", "flightOperatedBy", "layoverInformation", "airlines", "urgencyMessage", "hygieneAmenitiesMessage", "hygieneAmenitiesPresentation", "trigger", "dialogSheet");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsStandardOffer.Journey fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        FlightsStandardOffer.DetailsAndFares detailsAndFares;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        FlightsStandardOffer.DetailsAndFares detailsAndFares2 = null;
        FlightsStandardOffer.DepartureAndArrivalTime departureAndArrivalTime = null;
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        String strFromJson5 = null;
        List listFromJson = null;
        String strFromJson6 = null;
        String strFromJson7 = null;
        FlightsStandardOffer.HygieneAmenitiesPresentation hygieneAmenitiesPresentation = null;
        FlightsStandardOffer.Trigger trigger = null;
        FlightsStandardOffer.DialogSheet dialogSheet = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    detailsAndFares2 = (FlightsStandardOffer.DetailsAndFares) C46463b.m146338b(C46463b.m146339c(C80481kf.f332761a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 1:
                    detailsAndFares = detailsAndFares2;
                    departureAndArrivalTime = (FlightsStandardOffer.DepartureAndArrivalTime) C46463b.m146340d(C80460jf.f332673a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    continue;
                case 3:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    continue;
                case 4:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    continue;
                case 5:
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    continue;
                case 6:
                    strFromJson5 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    continue;
                case 7:
                    detailsAndFares = detailsAndFares2;
                    listFromJson = C46463b.m146337a(C46463b.m146340d(C80356ef.f332330a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    strFromJson6 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    continue;
                case 9:
                    strFromJson7 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    continue;
                case 10:
                    detailsAndFares = detailsAndFares2;
                    hygieneAmenitiesPresentation = (FlightsStandardOffer.HygieneAmenitiesPresentation) C46463b.m146338b(C46463b.m146340d(C80607qf.f333197a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 11:
                    trigger = (FlightsStandardOffer.Trigger) C46463b.m146338b(C46463b.m146339c(C80503lg.f332880a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 12:
                    dialogSheet = (FlightsStandardOffer.DialogSheet) C46463b.m146338b(C46463b.m146339c(C80502lf.f332878a, true)).fromJson(reader, customScalarAdapters);
                    continue;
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
                        return new FlightsStandardOffer.Journey(detailsAndFares2, departureAndArrivalTime, strFromJson, strFromJson2, strFromJson3, strFromJson4, strFromJson5, listFromJson, strFromJson6, strFromJson7, hygieneAmenitiesPresentation, trigger, dialogSheet);
                    }
                    C46471f.m146418a(reader, "airlines");
                    throw new KotlinNothingValueException();
            }
            detailsAndFares2 = detailsAndFares;
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsStandardOffer.Journey value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("detailsAndFares");
        C46463b.m146338b(C46463b.m146339c(C80481kf.f332761a, true)).toJson(writer, customScalarAdapters, value.getDetailsAndFares());
        writer.mo193593r0("departureAndArrivalTime");
        C46463b.m146340d(C80460jf.f332673a, false, 1, null).toJson(writer, customScalarAdapters, value.getDepartureAndArrivalTime());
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
        writer.mo193593r0("airlines");
        C46463b.m146337a(C46463b.m146340d(C80356ef.f332330a, false, 1, null)).toJson(writer, customScalarAdapters, value.m253906a());
        writer.mo193593r0("urgencyMessage");
        c46496r0.toJson(writer, customScalarAdapters, value.getUrgencyMessage());
        writer.mo193593r0("hygieneAmenitiesMessage");
        c46496r0.toJson(writer, customScalarAdapters, value.getHygieneAmenitiesMessage());
        writer.mo193593r0("hygieneAmenitiesPresentation");
        C46463b.m146338b(C46463b.m146340d(C80607qf.f333197a, false, 1, null)).toJson(writer, customScalarAdapters, value.getHygieneAmenitiesPresentation());
        writer.mo193593r0("trigger");
        C46463b.m146338b(C46463b.m146339c(C80503lg.f332880a, true)).toJson(writer, customScalarAdapters, value.getTrigger());
        writer.mo193593r0("dialogSheet");
        C46463b.m146338b(C46463b.m146339c(C80502lf.f332878a, true)).toJson(writer, customScalarAdapters, value.getDialogSheet());
    }
}
