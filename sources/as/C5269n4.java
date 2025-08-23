package as;

import as.FlightsSeatInfoFragment;
import com.expedia.bookings.utils.Constants;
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

/* compiled from: FlightsSeatInfoFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Las/n4;", "Lma/a;", "Las/k4;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Las/k4;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Las/k4;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: as.n4 */
/* loaded from: classes14.dex */
public final class C5269n4 implements InterfaceC46460a<FlightsSeatInfoFragment> {

    /* renamed from: a */
    @NotNull
    public static final C5269n4 f28627a = new C5269n4();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(Constants.HOTEL_FILTER_AMENITIES_KEY, "closeSeat", "selectSeat", "unselectSeat", "priceInfoSummary", "ancillaryToken", "__typename");

    /* renamed from: c */
    public static final int f28629c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsSeatInfoFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        FlightsSeatInfoFragment.Amenities amenities = null;
        FlightsSeatInfoFragment.CloseSeat closeSeat = null;
        FlightsSeatInfoFragment.SelectSeat selectSeat = null;
        FlightsSeatInfoFragment.UnselectSeat unselectSeat = null;
        FlightsSeatInfoFragment.PriceInfoSummary priceInfoSummary = null;
        String strFromJson = null;
        String strFromJson2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    amenities = (FlightsSeatInfoFragment.Amenities) C46463b.m146338b(C46463b.m146339c(C5254l4.f28573a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    closeSeat = (FlightsSeatInfoFragment.CloseSeat) C46463b.m146339c(C5262m4.f28602a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    selectSeat = (FlightsSeatInfoFragment.SelectSeat) C46463b.m146339c(C5283p4.f28686a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    unselectSeat = (FlightsSeatInfoFragment.UnselectSeat) C46463b.m146339c(C5290q4.f28710a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    priceInfoSummary = (FlightsSeatInfoFragment.PriceInfoSummary) C46463b.m146338b(C46463b.m146339c(C5276o4.f28655a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (closeSeat == null) {
                        C46471f.m146418a(reader, "closeSeat");
                        throw new KotlinNothingValueException();
                    }
                    if (selectSeat == null) {
                        C46471f.m146418a(reader, "selectSeat");
                        throw new KotlinNothingValueException();
                    }
                    if (unselectSeat == null) {
                        C46471f.m146418a(reader, "unselectSeat");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 != null) {
                        return new FlightsSeatInfoFragment(amenities, closeSeat, selectSeat, unselectSeat, priceInfoSummary, strFromJson, strFromJson2);
                    }
                    C46471f.m146418a(reader, "__typename");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsSeatInfoFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(Constants.HOTEL_FILTER_AMENITIES_KEY);
        C46463b.m146338b(C46463b.m146339c(C5254l4.f28573a, true)).toJson(writer, customScalarAdapters, value.getAmenities());
        writer.mo193593r0("closeSeat");
        C46463b.m146339c(C5262m4.f28602a, true).toJson(writer, customScalarAdapters, value.getCloseSeat());
        writer.mo193593r0("selectSeat");
        C46463b.m146339c(C5283p4.f28686a, true).toJson(writer, customScalarAdapters, value.getSelectSeat());
        writer.mo193593r0("unselectSeat");
        C46463b.m146339c(C5290q4.f28710a, true).toJson(writer, customScalarAdapters, value.getUnselectSeat());
        writer.mo193593r0("priceInfoSummary");
        C46463b.m146338b(C46463b.m146339c(C5276o4.f28655a, true)).toJson(writer, customScalarAdapters, value.getPriceInfoSummary());
        writer.mo193593r0("ancillaryToken");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getAncillaryToken());
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
    }
}
