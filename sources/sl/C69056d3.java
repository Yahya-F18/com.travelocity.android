package sl;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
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
import p579rl.CarDropOffSearchQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: CarDropOffSearchQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lsl/d3;", "Lma/a;", "Lrl/b$d;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lrl/b$d;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lrl/b$d;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sl.d3 */
/* loaded from: classes14.dex */
public final class C69056d3 implements InterfaceC46460a<CarDropOffSearchQuery.CarDropOffOfferCard> {

    /* renamed from: a */
    @NotNull
    public static final C69056d3 f276970a = new C69056d3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("vehicle", OTUXParamsKeys.OT_UX_VENDOR, "tripLocations", "detailsContext", "carPriceDetail", "selectButton", "viewMap");

    /* renamed from: c */
    public static final int f276972c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CarDropOffSearchQuery.CarDropOffOfferCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        CarDropOffSearchQuery.Vehicle vehicle = null;
        CarDropOffSearchQuery.Vendor vendor = null;
        CarDropOffSearchQuery.TripLocations tripLocations = null;
        CarDropOffSearchQuery.DetailsContext detailsContext = null;
        CarDropOffSearchQuery.CarPriceDetail carPriceDetail = null;
        CarDropOffSearchQuery.SelectButton selectButton = null;
        CarDropOffSearchQuery.ViewMap viewMap = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    vehicle = (CarDropOffSearchQuery.Vehicle) C46463b.m146340d(C69167v3.f277301a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    vendor = (CarDropOffSearchQuery.Vendor) C46463b.m146340d(C69173w3.f277319a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    tripLocations = (CarDropOffSearchQuery.TripLocations) C46463b.m146340d(C69161u3.f277283a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    detailsContext = (CarDropOffSearchQuery.DetailsContext) C46463b.m146340d(C69089i3.f277067a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    carPriceDetail = (CarDropOffSearchQuery.CarPriceDetail) C46463b.m146340d(C69077g3.f277031a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    selectButton = (CarDropOffSearchQuery.SelectButton) C46463b.m146339c(C69149s3.f277247a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    viewMap = (CarDropOffSearchQuery.ViewMap) C46463b.m146339c(C69179x3.f277337a, true).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (vehicle == null) {
                        C46471f.m146418a(reader, "vehicle");
                        throw new KotlinNothingValueException();
                    }
                    if (vendor == null) {
                        C46471f.m146418a(reader, OTUXParamsKeys.OT_UX_VENDOR);
                        throw new KotlinNothingValueException();
                    }
                    if (tripLocations == null) {
                        C46471f.m146418a(reader, "tripLocations");
                        throw new KotlinNothingValueException();
                    }
                    if (detailsContext == null) {
                        C46471f.m146418a(reader, "detailsContext");
                        throw new KotlinNothingValueException();
                    }
                    if (carPriceDetail == null) {
                        C46471f.m146418a(reader, "carPriceDetail");
                        throw new KotlinNothingValueException();
                    }
                    if (selectButton == null) {
                        C46471f.m146418a(reader, "selectButton");
                        throw new KotlinNothingValueException();
                    }
                    if (viewMap != null) {
                        return new CarDropOffSearchQuery.CarDropOffOfferCard(vehicle, vendor, tripLocations, detailsContext, carPriceDetail, selectButton, viewMap);
                    }
                    C46471f.m146418a(reader, "viewMap");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CarDropOffSearchQuery.CarDropOffOfferCard value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("vehicle");
        C46463b.m146340d(C69167v3.f277301a, false, 1, null).toJson(writer, customScalarAdapters, value.getVehicle());
        writer.mo193593r0(OTUXParamsKeys.OT_UX_VENDOR);
        C46463b.m146340d(C69173w3.f277319a, false, 1, null).toJson(writer, customScalarAdapters, value.getVendor());
        writer.mo193593r0("tripLocations");
        C46463b.m146340d(C69161u3.f277283a, false, 1, null).toJson(writer, customScalarAdapters, value.getTripLocations());
        writer.mo193593r0("detailsContext");
        C46463b.m146340d(C69089i3.f277067a, false, 1, null).toJson(writer, customScalarAdapters, value.getDetailsContext());
        writer.mo193593r0("carPriceDetail");
        C46463b.m146340d(C69077g3.f277031a, false, 1, null).toJson(writer, customScalarAdapters, value.getCarPriceDetail());
        writer.mo193593r0("selectButton");
        C46463b.m146339c(C69149s3.f277247a, true).toJson(writer, customScalarAdapters, value.getSelectButton());
        writer.mo193593r0("viewMap");
        C46463b.m146339c(C69179x3.f277337a, true).toJson(writer, customScalarAdapters, value.getViewMap());
    }
}
