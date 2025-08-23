package p714wr;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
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
import p714wr.FareJourneySummaryFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FareJourneySummaryFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lwr/z1;", "Lma/a;", "Lwr/s1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwr/s1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwr/s1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.z1 */
/* loaded from: classes14.dex */
public final class C80782z1 implements InterfaceC46460a<FareJourneySummaryFragment> {

    /* renamed from: a */
    @NotNull
    public static final C80782z1 f333829a = new C80782z1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("title", GrowthMobileProviderImpl.MESSAGE, "detailsAndFares", "upsellNudgingFeatureEnabled", "flightsFareNudgeMessage", "additionalDetails", "details", "flightsSelectedJourneyAvailableFaresInformation");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FareJourneySummaryFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        String strFromJson = null;
        String strFromJson2 = null;
        FareJourneySummaryFragment.DetailsAndFares detailsAndFares = null;
        FareJourneySummaryFragment.FlightsFareNudgeMessage flightsFareNudgeMessage = null;
        FareJourneySummaryFragment.AdditionalDetails additionalDetails = null;
        FareJourneySummaryFragment.Details details = null;
        FareJourneySummaryFragment.FlightsSelectedJourneyAvailableFaresInformation flightsSelectedJourneyAvailableFaresInformation = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    bool = boolFromJson;
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    bool = boolFromJson;
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    bool = boolFromJson;
                    detailsAndFares = (FareJourneySummaryFragment.DetailsAndFares) C46463b.m146338b(C46463b.m146339c(C80719w1.f333607a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    continue;
                case 4:
                    bool = boolFromJson;
                    flightsFareNudgeMessage = (FareJourneySummaryFragment.FlightsFareNudgeMessage) C46463b.m146338b(C46463b.m146339c(C80259a2.f331841a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    bool = boolFromJson;
                    additionalDetails = (FareJourneySummaryFragment.AdditionalDetails) C46463b.m146338b(C46463b.m146339c(C80656t1.f333363a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    bool = boolFromJson;
                    details = (FareJourneySummaryFragment.Details) C46463b.m146340d(C80698v1.f333547a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    bool = boolFromJson;
                    flightsSelectedJourneyAvailableFaresInformation = (FareJourneySummaryFragment.FlightsSelectedJourneyAvailableFaresInformation) C46463b.m146338b(C46463b.m146340d(C80301c2.f332022a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    Boolean bool2 = boolFromJson;
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "title");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, GrowthMobileProviderImpl.MESSAGE);
                        throw new KotlinNothingValueException();
                    }
                    if (bool2 == null) {
                        C46471f.m146418a(reader, "upsellNudgingFeatureEnabled");
                        throw new KotlinNothingValueException();
                    }
                    boolean zBooleanValue = bool2.booleanValue();
                    if (details != null) {
                        return new FareJourneySummaryFragment(strFromJson, strFromJson2, detailsAndFares, zBooleanValue, flightsFareNudgeMessage, additionalDetails, details, flightsSelectedJourneyAvailableFaresInformation);
                    }
                    C46471f.m146418a(reader, "details");
                    throw new KotlinNothingValueException();
            }
            boolFromJson = bool;
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FareJourneySummaryFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("title");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0(GrowthMobileProviderImpl.MESSAGE);
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getMessage());
        writer.mo193593r0("detailsAndFares");
        C46463b.m146338b(C46463b.m146339c(C80719w1.f333607a, true)).toJson(writer, customScalarAdapters, value.getDetailsAndFares());
        writer.mo193593r0("upsellNudgingFeatureEnabled");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getUpsellNudgingFeatureEnabled()));
        writer.mo193593r0("flightsFareNudgeMessage");
        C46463b.m146338b(C46463b.m146339c(C80259a2.f331841a, true)).toJson(writer, customScalarAdapters, value.getFlightsFareNudgeMessage());
        writer.mo193593r0("additionalDetails");
        C46463b.m146338b(C46463b.m146339c(C80656t1.f333363a, true)).toJson(writer, customScalarAdapters, value.getAdditionalDetails());
        writer.mo193593r0("details");
        C46463b.m146340d(C80698v1.f333547a, false, 1, null).toJson(writer, customScalarAdapters, value.getDetails());
        writer.mo193593r0("flightsSelectedJourneyAvailableFaresInformation");
        C46463b.m146338b(C46463b.m146340d(C80301c2.f332022a, false, 1, null)).toJson(writer, customScalarAdapters, value.getFlightsSelectedJourneyAvailableFaresInformation());
    }
}
