package er;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import er.FlightsBaggageAvailableFlightLegSelectionFragment;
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
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsBaggageAvailableFlightLegSelectionFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ler/e0;", "Lma/a;", "Ler/a0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ler/a0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ler/a0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: er.e0 */
/* loaded from: classes14.dex */
public final class C25490e0 implements InterfaceC46460a<FlightsBaggageAvailableFlightLegSelectionFragment> {

    /* renamed from: a */
    @NotNull
    public static final C25490e0 f91933a = new C25490e0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("additionalInfo", "applySameAncillaryCheckBox", "staticAncillaries", "ancillariesPerTravelerList", "weightConceptMessage", "egcsDisplayAnalytics");

    /* renamed from: c */
    public static final int f91935c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsBaggageAvailableFlightLegSelectionFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        FlightsBaggageAvailableFlightLegSelectionFragment.ApplySameAncillaryCheckBox applySameAncillaryCheckBox = null;
        FlightsBaggageAvailableFlightLegSelectionFragment.StaticAncillaries staticAncillaries = null;
        List list = null;
        FlightsBaggageAvailableFlightLegSelectionFragment.WeightConceptMessage weightConceptMessage = null;
        List listFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                applySameAncillaryCheckBox = (FlightsBaggageAvailableFlightLegSelectionFragment.ApplySameAncillaryCheckBox) C46463b.m146338b(C46463b.m146339c(C25486c0.f91915a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                staticAncillaries = (FlightsBaggageAvailableFlightLegSelectionFragment.StaticAncillaries) C46463b.m146338b(C46463b.m146339c(C25492f0.f91943a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C25484b0.f91909a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                weightConceptMessage = (FlightsBaggageAvailableFlightLegSelectionFragment.WeightConceptMessage) C46463b.m146338b(C46463b.m146339c(C25494g0.f91949a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                listFromJson = C46463b.m146337a(C46463b.m146339c(C25488d0.f91927a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (listFromJson != null) {
            return new FlightsBaggageAvailableFlightLegSelectionFragment(strFromJson, applySameAncillaryCheckBox, staticAncillaries, list, weightConceptMessage, listFromJson);
        }
        C46471f.m146418a(reader, "egcsDisplayAnalytics");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsBaggageAvailableFlightLegSelectionFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("additionalInfo");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getAdditionalInfo());
        writer.mo193593r0("applySameAncillaryCheckBox");
        C46463b.m146338b(C46463b.m146339c(C25486c0.f91915a, true)).toJson(writer, customScalarAdapters, value.getApplySameAncillaryCheckBox());
        writer.mo193593r0("staticAncillaries");
        C46463b.m146338b(C46463b.m146339c(C25492f0.f91943a, true)).toJson(writer, customScalarAdapters, value.getStaticAncillaries());
        writer.mo193593r0("ancillariesPerTravelerList");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C25484b0.f91909a, true))).toJson(writer, customScalarAdapters, value.m75584b());
        writer.mo193593r0("weightConceptMessage");
        C46463b.m146338b(C46463b.m146339c(C25494g0.f91949a, true)).toJson(writer, customScalarAdapters, value.getWeightConceptMessage());
        writer.mo193593r0("egcsDisplayAnalytics");
        C46463b.m146337a(C46463b.m146339c(C25488d0.f91927a, true)).toJson(writer, customScalarAdapters, value.m75586d());
    }
}
