package mp;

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
import mp.FlightsBaggageAvailableJourneySelectionFragment;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsBaggageAvailableJourneySelectionFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lmp/h2;", "Lma/a;", "Lmp/c2;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lmp/c2;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lmp/c2;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mp.h2 */
/* loaded from: classes14.dex */
public final class C52742h2 implements InterfaceC46460a<FlightsBaggageAvailableJourneySelectionFragment> {

    /* renamed from: a */
    @NotNull
    public static final C52742h2 f211219a = new C52742h2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("applySameAncillarySwitch", "ancillariesPerTravelerList", "egcsDisplayAnalytics", "nextFlightButton", "sizeAndWeightLimitSheet", "bagAvailabilityMessageCard", "shouldApplyBagDisableLogic", "infoLink", "sheetContent");

    /* renamed from: c */
    public static final int f211221c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsBaggageAvailableJourneySelectionFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        FlightsBaggageAvailableJourneySelectionFragment.ApplySameAncillarySwitch applySameAncillarySwitch = null;
        List list = null;
        List listFromJson = null;
        FlightsBaggageAvailableJourneySelectionFragment.NextFlightButton nextFlightButton = null;
        FlightsBaggageAvailableJourneySelectionFragment.SizeAndWeightLimitSheet sizeAndWeightLimitSheet = null;
        FlightsBaggageAvailableJourneySelectionFragment.BagAvailabilityMessageCard bagAvailabilityMessageCard = null;
        FlightsBaggageAvailableJourneySelectionFragment.InfoLink infoLink = null;
        FlightsBaggageAvailableJourneySelectionFragment.SheetContent sheetContent = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    applySameAncillarySwitch = (FlightsBaggageAvailableJourneySelectionFragment.ApplySameAncillarySwitch) C46463b.m146338b(C46463b.m146339c(C52718e2.f211132a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C52710d2.f211104a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C52734g2.f211184a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    nextFlightButton = (FlightsBaggageAvailableJourneySelectionFragment.NextFlightButton) C46463b.m146338b(C46463b.m146339c(C52758j2.f211279a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    sizeAndWeightLimitSheet = (FlightsBaggageAvailableJourneySelectionFragment.SizeAndWeightLimitSheet) C46463b.m146338b(C46463b.m146339c(C52774l2.f211372a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    bagAvailabilityMessageCard = (FlightsBaggageAvailableJourneySelectionFragment.BagAvailabilityMessageCard) C46463b.m146338b(C46463b.m146339c(C52726f2.f211156a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    infoLink = (FlightsBaggageAvailableJourneySelectionFragment.InfoLink) C46463b.m146338b(C46463b.m146339c(C52750i2.f211255a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    sheetContent = (FlightsBaggageAvailableJourneySelectionFragment.SheetContent) C46463b.m146338b(C46463b.m146339c(C52766k2.f211348a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "egcsDisplayAnalytics");
                        throw new KotlinNothingValueException();
                    }
                    if (boolFromJson != null) {
                        return new FlightsBaggageAvailableJourneySelectionFragment(applySameAncillarySwitch, list, listFromJson, nextFlightButton, sizeAndWeightLimitSheet, bagAvailabilityMessageCard, boolFromJson.booleanValue(), infoLink, sheetContent);
                    }
                    C46471f.m146418a(reader, "shouldApplyBagDisableLogic");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsBaggageAvailableJourneySelectionFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("applySameAncillarySwitch");
        C46463b.m146338b(C46463b.m146339c(C52718e2.f211132a, true)).toJson(writer, customScalarAdapters, value.getApplySameAncillarySwitch());
        writer.mo193593r0("ancillariesPerTravelerList");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C52710d2.f211104a, true))).toJson(writer, customScalarAdapters, value.m165668a());
        writer.mo193593r0("egcsDisplayAnalytics");
        C46463b.m146337a(C46463b.m146339c(C52734g2.f211184a, true)).toJson(writer, customScalarAdapters, value.m165671d());
        writer.mo193593r0("nextFlightButton");
        C46463b.m146338b(C46463b.m146339c(C52758j2.f211279a, true)).toJson(writer, customScalarAdapters, value.getNextFlightButton());
        writer.mo193593r0("sizeAndWeightLimitSheet");
        C46463b.m146338b(C46463b.m146339c(C52774l2.f211372a, true)).toJson(writer, customScalarAdapters, value.getSizeAndWeightLimitSheet());
        writer.mo193593r0("bagAvailabilityMessageCard");
        C46463b.m146338b(C46463b.m146339c(C52726f2.f211156a, true)).toJson(writer, customScalarAdapters, value.getBagAvailabilityMessageCard());
        writer.mo193593r0("shouldApplyBagDisableLogic");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getShouldApplyBagDisableLogic()));
        writer.mo193593r0("infoLink");
        C46463b.m146338b(C46463b.m146339c(C52750i2.f211255a, true)).toJson(writer, customScalarAdapters, value.getInfoLink());
        writer.mo193593r0("sheetContent");
        C46463b.m146338b(C46463b.m146339c(C52766k2.f211348a, true)).toJson(writer, customScalarAdapters, value.getSheetContent());
    }
}
