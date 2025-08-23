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
import mp.FlightsBaggagePerTravelerFragment;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsBaggagePerTravelerFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lmp/n3;", "Lma/a;", "Lmp/j3;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lmp/j3;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lmp/j3;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mp.n3 */
/* loaded from: classes14.dex */
public final class C52791n3 implements InterfaceC46460a<FlightsBaggagePerTravelerFragment> {

    /* renamed from: a */
    @NotNull
    public static final C52791n3 f211450a = new C52791n3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("additionalInfo", "ancillaryOptions", "travelerIndex", "travellerIdentifier", "sizeAndWeightLimitSheetTrigger", "bagAvailabilityMessageCard", "isSelectionAvailable");

    /* renamed from: c */
    public static final int f211452c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsBaggagePerTravelerFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Boolean bool;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Integer numFromJson = null;
        Boolean boolFromJson = null;
        FlightsBaggagePerTravelerFragment.AdditionalInfo additionalInfo = null;
        List list = null;
        FlightsBaggagePerTravelerFragment.TravellerIdentifier travellerIdentifier = null;
        FlightsBaggagePerTravelerFragment.SizeAndWeightLimitSheetTrigger sizeAndWeightLimitSheetTrigger = null;
        FlightsBaggagePerTravelerFragment.BagAvailabilityMessageCard bagAvailabilityMessageCard = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    bool = boolFromJson;
                    additionalInfo = (FlightsBaggagePerTravelerFragment.AdditionalInfo) C46463b.m146338b(C46463b.m146339c(C52767k3.f211351a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    bool = boolFromJson;
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C52775l3.f211375a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    numFromJson = C46463b.f186408b.fromJson(reader, customScalarAdapters);
                    continue;
                case 3:
                    bool = boolFromJson;
                    travellerIdentifier = (FlightsBaggagePerTravelerFragment.TravellerIdentifier) C46463b.m146338b(C46463b.m146339c(C52807p3.f211506a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    bool = boolFromJson;
                    sizeAndWeightLimitSheetTrigger = (FlightsBaggagePerTravelerFragment.SizeAndWeightLimitSheetTrigger) C46463b.m146338b(C46463b.m146339c(C52799o3.f211482a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    bool = boolFromJson;
                    bagAvailabilityMessageCard = (FlightsBaggagePerTravelerFragment.BagAvailabilityMessageCard) C46463b.m146338b(C46463b.m146339c(C52783m3.f211411a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    continue;
                default:
                    Boolean bool2 = boolFromJson;
                    if (numFromJson == null) {
                        C46471f.m146418a(reader, "travelerIndex");
                        throw new KotlinNothingValueException();
                    }
                    int iIntValue = numFromJson.intValue();
                    if (bool2 != null) {
                        return new FlightsBaggagePerTravelerFragment(additionalInfo, list, iIntValue, travellerIdentifier, sizeAndWeightLimitSheetTrigger, bagAvailabilityMessageCard, bool2.booleanValue());
                    }
                    C46471f.m146418a(reader, "isSelectionAvailable");
                    throw new KotlinNothingValueException();
            }
            boolFromJson = bool;
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsBaggagePerTravelerFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("additionalInfo");
        C46463b.m146338b(C46463b.m146339c(C52767k3.f211351a, true)).toJson(writer, customScalarAdapters, value.getAdditionalInfo());
        writer.mo193593r0("ancillaryOptions");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C52775l3.f211375a, true))).toJson(writer, customScalarAdapters, value.m165858b());
        writer.mo193593r0("travelerIndex");
        C46463b.f186408b.toJson(writer, customScalarAdapters, Integer.valueOf(value.getTravelerIndex()));
        writer.mo193593r0("travellerIdentifier");
        C46463b.m146338b(C46463b.m146339c(C52807p3.f211506a, true)).toJson(writer, customScalarAdapters, value.getTravellerIdentifier());
        writer.mo193593r0("sizeAndWeightLimitSheetTrigger");
        C46463b.m146338b(C46463b.m146339c(C52799o3.f211482a, true)).toJson(writer, customScalarAdapters, value.getSizeAndWeightLimitSheetTrigger());
        writer.mo193593r0("bagAvailabilityMessageCard");
        C46463b.m146338b(C46463b.m146339c(C52783m3.f211411a, true)).toJson(writer, customScalarAdapters, value.getBagAvailabilityMessageCard());
        writer.mo193593r0("isSelectionAvailable");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getIsSelectionAvailable()));
    }
}
