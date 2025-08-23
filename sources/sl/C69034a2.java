package sl;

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
import p579rl.CarDetailQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: CarDetailQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lsl/a2;", "Lma/a;", "Lrl/a$b2;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lrl/a$b2;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lrl/a$b2;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sl.a2 */
/* loaded from: classes14.dex */
public final class C69034a2 implements InterfaceC46460a<CarDetailQuery.RentalLocations> {

    /* renamed from: a */
    @NotNull
    public static final C69034a2 f276904a = new C69034a2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("title", "isLocationDataMerged", "pickUpLocation", "dropOffLocation", "pickUpLocationInstructions", "pickupRequirementDetailsForSupplier", "pickupRequirement");

    /* renamed from: c */
    public static final int f276906c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CarDetailQuery.RentalLocations fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        String strFromJson = null;
        CarDetailQuery.PickUpLocation pickUpLocation = null;
        CarDetailQuery.DropOffLocation dropOffLocation = null;
        CarDetailQuery.PickUpLocationInstructions pickUpLocationInstructions = null;
        CarDetailQuery.PickupRequirementDetailsForSupplier pickupRequirementDetailsForSupplier = null;
        CarDetailQuery.PickupRequirement pickupRequirement = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    pickUpLocation = (CarDetailQuery.PickUpLocation) C46463b.m146339c(C69117n1.f277151a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    dropOffLocation = (CarDetailQuery.DropOffLocation) C46463b.m146339c(C69053d0.f276961a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    pickUpLocationInstructions = (CarDetailQuery.PickUpLocationInstructions) C46463b.m146338b(C46463b.m146339c(C69123o1.f277169a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    pickupRequirementDetailsForSupplier = (CarDetailQuery.PickupRequirementDetailsForSupplier) C46463b.m146338b(C46463b.m146339c(C69135q1.f277205a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    pickupRequirement = (CarDetailQuery.PickupRequirement) C46463b.m146338b(C46463b.m146339c(C69129p1.f277187a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "title");
                        throw new KotlinNothingValueException();
                    }
                    if (boolFromJson == null) {
                        C46471f.m146418a(reader, "isLocationDataMerged");
                        throw new KotlinNothingValueException();
                    }
                    boolean zBooleanValue = boolFromJson.booleanValue();
                    if (pickUpLocation == null) {
                        C46471f.m146418a(reader, "pickUpLocation");
                        throw new KotlinNothingValueException();
                    }
                    if (dropOffLocation != null) {
                        return new CarDetailQuery.RentalLocations(strFromJson, zBooleanValue, pickUpLocation, dropOffLocation, pickUpLocationInstructions, pickupRequirementDetailsForSupplier, pickupRequirement);
                    }
                    C46471f.m146418a(reader, "dropOffLocation");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CarDetailQuery.RentalLocations value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("title");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("isLocationDataMerged");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getIsLocationDataMerged()));
        writer.mo193593r0("pickUpLocation");
        C46463b.m146339c(C69117n1.f277151a, true).toJson(writer, customScalarAdapters, value.getPickUpLocation());
        writer.mo193593r0("dropOffLocation");
        C46463b.m146339c(C69053d0.f276961a, true).toJson(writer, customScalarAdapters, value.getDropOffLocation());
        writer.mo193593r0("pickUpLocationInstructions");
        C46463b.m146338b(C46463b.m146339c(C69123o1.f277169a, true)).toJson(writer, customScalarAdapters, value.getPickUpLocationInstructions());
        writer.mo193593r0("pickupRequirementDetailsForSupplier");
        C46463b.m146338b(C46463b.m146339c(C69135q1.f277205a, true)).toJson(writer, customScalarAdapters, value.getPickupRequirementDetailsForSupplier());
        writer.mo193593r0("pickupRequirement");
        C46463b.m146338b(C46463b.m146339c(C69129p1.f277187a, true)).toJson(writer, customScalarAdapters, value.getPickupRequirement());
    }
}
