package as;

import as.FlightsSeatCellDetailsLoadedFragment;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsSeatCellDetailsLoadedFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Las/b3;", "Lma/a;", "Las/s2$h;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Las/s2$h;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Las/s2$h;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: as.b3 */
/* loaded from: classes14.dex */
public final class C5173b3 implements InterfaceC46460a<FlightsSeatCellDetailsLoadedFragment.OnFlightsSeatAncillaryMediaContentSuccess> {

    /* renamed from: a */
    @NotNull
    public static final C5173b3 f28193a = new C5173b3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("airplaneAmenities", "seatFeatures", "seatImages", "displayAnalytics", "mediaContentNotAvailable");

    /* renamed from: c */
    public static final int f28195c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsSeatCellDetailsLoadedFragment.OnFlightsSeatAncillaryMediaContentSuccess fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        FlightsSeatCellDetailsLoadedFragment.AirplaneAmenities airplaneAmenities = null;
        FlightsSeatCellDetailsLoadedFragment.SeatFeatures seatFeatures = null;
        FlightsSeatCellDetailsLoadedFragment.SeatImages seatImages = null;
        List list = null;
        FlightsSeatCellDetailsLoadedFragment.MediaContentNotAvailable mediaContentNotAvailable = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                airplaneAmenities = (FlightsSeatCellDetailsLoadedFragment.AirplaneAmenities) C46463b.m146338b(C46463b.m146339c(C5309t2.f28813a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                seatFeatures = (FlightsSeatCellDetailsLoadedFragment.SeatFeatures) C46463b.m146338b(C46463b.m146339c(C5197e3.f28288a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                seatImages = (FlightsSeatCellDetailsLoadedFragment.SeatImages) C46463b.m146338b(C46463b.m146339c(C5205f3.f28325a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C5330w2.f28886a, true))).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    return new FlightsSeatCellDetailsLoadedFragment.OnFlightsSeatAncillaryMediaContentSuccess(airplaneAmenities, seatFeatures, seatImages, list, mediaContentNotAvailable);
                }
                mediaContentNotAvailable = (FlightsSeatCellDetailsLoadedFragment.MediaContentNotAvailable) C46463b.m146338b(C46463b.m146339c(C5351z2.f28988a, true)).fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsSeatCellDetailsLoadedFragment.OnFlightsSeatAncillaryMediaContentSuccess value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("airplaneAmenities");
        C46463b.m146338b(C46463b.m146339c(C5309t2.f28813a, true)).toJson(writer, customScalarAdapters, value.getAirplaneAmenities());
        writer.mo193593r0("seatFeatures");
        C46463b.m146338b(C46463b.m146339c(C5197e3.f28288a, true)).toJson(writer, customScalarAdapters, value.getSeatFeatures());
        writer.mo193593r0("seatImages");
        C46463b.m146338b(C46463b.m146339c(C5205f3.f28325a, true)).toJson(writer, customScalarAdapters, value.getSeatImages());
        writer.mo193593r0("displayAnalytics");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C5330w2.f28886a, true))).toJson(writer, customScalarAdapters, value.m24802b());
        writer.mo193593r0("mediaContentNotAvailable");
        C46463b.m146338b(C46463b.m146339c(C5351z2.f28988a, true)).toJson(writer, customScalarAdapters, value.getMediaContentNotAvailable());
    }
}
