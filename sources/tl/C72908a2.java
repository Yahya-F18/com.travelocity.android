package tl;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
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
import tl.CarMapItemCard;

/* compiled from: CarMapItemCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ltl/a2;", "Lma/a;", "Ltl/u1$e;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ltl/u1$e;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ltl/u1$e;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tl.a2 */
/* loaded from: classes14.dex */
public final class C72908a2 implements InterfaceC46460a<CarMapItemCard.OnCarMapPickupLocationCard> {

    /* renamed from: a */
    @NotNull
    public static final C72908a2 f294268a = new C72908a2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "action", PlaceTypes.ADDRESS, "distance", "seeCarsButtonText", "superlative", "vendorImage", "vendorLocationId", "priceSummary");

    /* renamed from: c */
    public static final int f294270c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CarMapItemCard.OnCarMapPickupLocationCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        CarMapItemCard.Action action = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        String strFromJson5 = null;
        CarMapItemCard.VendorImage vendorImage = null;
        String strFromJson6 = null;
        CarMapItemCard.PriceSummary priceSummary = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    action = (CarMapItemCard.Action) C46463b.m146339c(C73156v1.f295372a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson4 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson5 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    vendorImage = (CarMapItemCard.VendorImage) C46463b.m146339c(C72968f2.f294545a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    strFromJson6 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    priceSummary = (CarMapItemCard.PriceSummary) C46463b.m146339c(C72932c2.f294340a, true).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "__typename");
                        throw new KotlinNothingValueException();
                    }
                    if (action == null) {
                        C46471f.m146418a(reader, "action");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, PlaceTypes.ADDRESS);
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson3 == null) {
                        C46471f.m146418a(reader, "distance");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson4 == null) {
                        C46471f.m146418a(reader, "seeCarsButtonText");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson5 == null) {
                        C46471f.m146418a(reader, "superlative");
                        throw new KotlinNothingValueException();
                    }
                    if (vendorImage == null) {
                        C46471f.m146418a(reader, "vendorImage");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson6 == null) {
                        C46471f.m146418a(reader, "vendorLocationId");
                        throw new KotlinNothingValueException();
                    }
                    if (priceSummary != null) {
                        return new CarMapItemCard.OnCarMapPickupLocationCard(strFromJson, action, strFromJson2, strFromJson3, strFromJson4, strFromJson5, vendorImage, strFromJson6, priceSummary);
                    }
                    C46471f.m146418a(reader, "priceSummary");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CarMapItemCard.OnCarMapPickupLocationCard value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("action");
        C46463b.m146339c(C73156v1.f295372a, true).toJson(writer, customScalarAdapters, value.getAction());
        writer.mo193593r0(PlaceTypes.ADDRESS);
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getAddress());
        writer.mo193593r0("distance");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getDistance());
        writer.mo193593r0("seeCarsButtonText");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getSeeCarsButtonText());
        writer.mo193593r0("superlative");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getSuperlative());
        writer.mo193593r0("vendorImage");
        C46463b.m146339c(C72968f2.f294545a, true).toJson(writer, customScalarAdapters, value.getVendorImage());
        writer.mo193593r0("vendorLocationId");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getVendorLocationId());
        writer.mo193593r0("priceSummary");
        C46463b.m146339c(C72932c2.f294340a, true).toJson(writer, customScalarAdapters, value.getPriceSummary());
    }
}
