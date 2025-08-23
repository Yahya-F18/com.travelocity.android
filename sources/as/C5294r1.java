package as;

import as.FlightsJourneySeatContentFragment;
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
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsJourneySeatContentFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Las/r1;", "Lma/a;", "Las/j1$g;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Las/j1$g;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Las/j1$g;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: as.r1 */
/* loaded from: classes14.dex */
public final class C5294r1 implements InterfaceC46460a<FlightsJourneySeatContentFragment.SeatSelectionMessages> {

    /* renamed from: a */
    @NotNull
    public static final C5294r1 f28722a = new C5294r1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("seatSelected", "seatUnselected", "seatsSelectedForFlight", "seatsSelectedForTrip", "__typename");

    /* renamed from: c */
    public static final int f28724c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsJourneySeatContentFragment.SeatSelectionMessages fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        FlightsJourneySeatContentFragment.SeatSelected seatSelected = null;
        FlightsJourneySeatContentFragment.SeatUnselected seatUnselected = null;
        FlightsJourneySeatContentFragment.SeatsSelectedForFlight seatsSelectedForFlight = null;
        FlightsJourneySeatContentFragment.SeatsSelectedForTrip seatsSelectedForTrip = null;
        String strFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                seatSelected = (FlightsJourneySeatContentFragment.SeatSelected) C46463b.m146339c(C5287q1.f28701a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                seatUnselected = (FlightsJourneySeatContentFragment.SeatUnselected) C46463b.m146338b(C46463b.m146339c(C5301s1.f28756a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                seatsSelectedForFlight = (FlightsJourneySeatContentFragment.SeatsSelectedForFlight) C46463b.m146339c(C5315u1.f28842a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                seatsSelectedForTrip = (FlightsJourneySeatContentFragment.SeatsSelectedForTrip) C46463b.m146339c(C5322v1.f28862a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
        }
        if (seatSelected == null) {
            C46471f.m146418a(reader, "seatSelected");
            throw new KotlinNothingValueException();
        }
        if (seatsSelectedForFlight == null) {
            C46471f.m146418a(reader, "seatsSelectedForFlight");
            throw new KotlinNothingValueException();
        }
        if (seatsSelectedForTrip == null) {
            C46471f.m146418a(reader, "seatsSelectedForTrip");
            throw new KotlinNothingValueException();
        }
        if (strFromJson != null) {
            return new FlightsJourneySeatContentFragment.SeatSelectionMessages(seatSelected, seatUnselected, seatsSelectedForFlight, seatsSelectedForTrip, strFromJson);
        }
        C46471f.m146418a(reader, "__typename");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsJourneySeatContentFragment.SeatSelectionMessages value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("seatSelected");
        C46463b.m146339c(C5287q1.f28701a, true).toJson(writer, customScalarAdapters, value.getSeatSelected());
        writer.mo193593r0("seatUnselected");
        C46463b.m146338b(C46463b.m146339c(C5301s1.f28756a, true)).toJson(writer, customScalarAdapters, value.getSeatUnselected());
        writer.mo193593r0("seatsSelectedForFlight");
        C46463b.m146339c(C5315u1.f28842a, true).toJson(writer, customScalarAdapters, value.getSeatsSelectedForFlight());
        writer.mo193593r0("seatsSelectedForTrip");
        C46463b.m146339c(C5322v1.f28862a, true).toJson(writer, customScalarAdapters, value.getSeatsSelectedForTrip());
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
    }
}
