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
import tl.CarRentalLocationDetail;

/* compiled from: CarRentalLocationDetailImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ltl/y6;", "Lma/a;", "Ltl/w6;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ltl/w6;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ltl/w6;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tl.y6 */
/* loaded from: classes14.dex */
public final class C73194y6 implements InterfaceC46460a<CarRentalLocationDetail> {

    /* renamed from: a */
    @NotNull
    public static final C73194y6 f295668a = new C73194y6();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("title", "dateTime", PlaceTypes.ADDRESS, "hoursOfOperation", "instruction", "mapData");

    /* renamed from: c */
    public static final int f295670c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CarRentalLocationDetail fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        CarRentalLocationDetail.DateTime dateTime = null;
        CarRentalLocationDetail.Address address = null;
        CarRentalLocationDetail.HoursOfOperation hoursOfOperation = null;
        CarRentalLocationDetail.Instruction instruction = null;
        CarRentalLocationDetail.MapData mapData = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                dateTime = (CarRentalLocationDetail.DateTime) C46463b.m146339c(C73205z6.f295731a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                address = (CarRentalLocationDetail.Address) C46463b.m146339c(C73183x6.f295609a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                hoursOfOperation = (CarRentalLocationDetail.HoursOfOperation) C46463b.m146338b(C46463b.m146339c(C72913a7.f294283a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                instruction = (CarRentalLocationDetail.Instruction) C46463b.m146338b(C46463b.m146339c(C72925b7.f294319a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                mapData = (CarRentalLocationDetail.MapData) C46463b.m146338b(C46463b.m146339c(C72937c7.f294407a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "title");
            throw new KotlinNothingValueException();
        }
        if (dateTime == null) {
            C46471f.m146418a(reader, "dateTime");
            throw new KotlinNothingValueException();
        }
        if (address != null) {
            return new CarRentalLocationDetail(strFromJson, dateTime, address, hoursOfOperation, instruction, mapData);
        }
        C46471f.m146418a(reader, PlaceTypes.ADDRESS);
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CarRentalLocationDetail value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("title");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("dateTime");
        C46463b.m146339c(C73205z6.f295731a, true).toJson(writer, customScalarAdapters, value.getDateTime());
        writer.mo193593r0(PlaceTypes.ADDRESS);
        C46463b.m146339c(C73183x6.f295609a, true).toJson(writer, customScalarAdapters, value.getAddress());
        writer.mo193593r0("hoursOfOperation");
        C46463b.m146338b(C46463b.m146339c(C72913a7.f294283a, true)).toJson(writer, customScalarAdapters, value.getHoursOfOperation());
        writer.mo193593r0("instruction");
        C46463b.m146338b(C46463b.m146339c(C72925b7.f294319a, true)).toJson(writer, customScalarAdapters, value.getInstruction());
        writer.mo193593r0("mapData");
        C46463b.m146338b(C46463b.m146339c(C72937c7.f294407a, true)).toJson(writer, customScalarAdapters, value.getMapData());
    }
}
