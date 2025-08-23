package p714wr;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import p714wr.FlightsStandardFareSelectedJourneyDetails;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsStandardFareSelectedJourneyDetailsImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lwr/se;", "Lma/a;", "Lwr/ee;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwr/ee;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwr/ee;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.se */
/* loaded from: classes14.dex */
public final class C80648se implements InterfaceC46460a<FlightsStandardFareSelectedJourneyDetails> {

    /* renamed from: a */
    @NotNull
    public static final C80648se f333328a = new C80648se();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("fareDetails", "flightsJourneyInformation", "changeFlight", "changeFare", "changeFlightDialog", "flightsJourneyPolicies", "badges", "journeyHighlights", "onViewedAnalyticsList", "upsellFareUpdatedMessage");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsStandardFareSelectedJourneyDetails fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        FlightsStandardFareSelectedJourneyDetails.FareDetails fareDetails = null;
        FlightsStandardFareSelectedJourneyDetails.FlightsJourneyInformation flightsJourneyInformation = null;
        FlightsStandardFareSelectedJourneyDetails.ChangeFlight changeFlight = null;
        FlightsStandardFareSelectedJourneyDetails.ChangeFare changeFare = null;
        FlightsStandardFareSelectedJourneyDetails.ChangeFlightDialog changeFlightDialog = null;
        FlightsStandardFareSelectedJourneyDetails.FlightsJourneyPolicies flightsJourneyPolicies = null;
        List list = null;
        List listFromJson = null;
        List list2 = null;
        FlightsStandardFareSelectedJourneyDetails.UpsellFareUpdatedMessage upsellFareUpdatedMessage = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    fareDetails = (FlightsStandardFareSelectedJourneyDetails.FareDetails) C46463b.m146339c(C80543ne.f332988a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    flightsJourneyInformation = (FlightsStandardFareSelectedJourneyDetails.FlightsJourneyInformation) C46463b.m146338b(C46463b.m146339c(C80585pe.f333137a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    changeFlight = (FlightsStandardFareSelectedJourneyDetails.ChangeFlight) C46463b.m146339c(C80459je.f332671a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    changeFare = (FlightsStandardFareSelectedJourneyDetails.ChangeFare) C46463b.m146338b(C46463b.m146339c(C80439ie.f332618a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    changeFlightDialog = (FlightsStandardFareSelectedJourneyDetails.ChangeFlightDialog) C46463b.m146338b(C46463b.m146340d(C80480ke.f332759a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    flightsJourneyPolicies = (FlightsStandardFareSelectedJourneyDetails.FlightsJourneyPolicies) C46463b.m146338b(C46463b.m146339c(C80606qe.f333195a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C80418he.f332550a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    listFromJson = C46463b.m146337a(C46463b.m146340d(C80669te.f333437a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C80711ve.f333591a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    upsellFareUpdatedMessage = (FlightsStandardFareSelectedJourneyDetails.UpsellFareUpdatedMessage) C46463b.m146338b(C46463b.m146339c(C80753xe.f333748a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (fareDetails == null) {
                        C46471f.m146418a(reader, "fareDetails");
                        throw new KotlinNothingValueException();
                    }
                    if (changeFlight == null) {
                        C46471f.m146418a(reader, "changeFlight");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson != null) {
                        return new FlightsStandardFareSelectedJourneyDetails(fareDetails, flightsJourneyInformation, changeFlight, changeFare, changeFlightDialog, flightsJourneyPolicies, list, listFromJson, list2, upsellFareUpdatedMessage);
                    }
                    C46471f.m146418a(reader, "journeyHighlights");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsStandardFareSelectedJourneyDetails value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("fareDetails");
        C46463b.m146339c(C80543ne.f332988a, true).toJson(writer, customScalarAdapters, value.getFareDetails());
        writer.mo193593r0("flightsJourneyInformation");
        C46463b.m146338b(C46463b.m146339c(C80585pe.f333137a, true)).toJson(writer, customScalarAdapters, value.getFlightsJourneyInformation());
        writer.mo193593r0("changeFlight");
        C46463b.m146339c(C80459je.f332671a, true).toJson(writer, customScalarAdapters, value.getChangeFlight());
        writer.mo193593r0("changeFare");
        C46463b.m146338b(C46463b.m146339c(C80439ie.f332618a, true)).toJson(writer, customScalarAdapters, value.getChangeFare());
        writer.mo193593r0("changeFlightDialog");
        C46463b.m146338b(C46463b.m146340d(C80480ke.f332759a, false, 1, null)).toJson(writer, customScalarAdapters, value.getChangeFlightDialog());
        writer.mo193593r0("flightsJourneyPolicies");
        C46463b.m146338b(C46463b.m146339c(C80606qe.f333195a, true)).toJson(writer, customScalarAdapters, value.getFlightsJourneyPolicies());
        writer.mo193593r0("badges");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C80418he.f332550a, true))).toJson(writer, customScalarAdapters, value.m254063a());
        writer.mo193593r0("journeyHighlights");
        C46463b.m146337a(C46463b.m146340d(C80669te.f333437a, false, 1, null)).toJson(writer, customScalarAdapters, value.m254070h());
        writer.mo193593r0("onViewedAnalyticsList");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C80711ve.f333591a, true))).toJson(writer, customScalarAdapters, value.m254071i());
        writer.mo193593r0("upsellFareUpdatedMessage");
        C46463b.m146338b(C46463b.m146339c(C80753xe.f333748a, true)).toJson(writer, customScalarAdapters, value.getUpsellFareUpdatedMessage());
    }
}
