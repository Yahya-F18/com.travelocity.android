package tl;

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
import md0.EnumC48914kw;
import nd0.C54168f4;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import tl.CarMapMarker;

/* compiled from: CarMapMarkerImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ltl/l2;", "Lma/a;", "Ltl/g2$d;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ltl/g2$d;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ltl/g2$d;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tl.l2 */
/* loaded from: classes14.dex */
public final class C73040l2 implements InterfaceC46460a<CarMapMarker.OnCarItemCardMapMarker> {

    /* renamed from: a */
    @NotNull
    public static final C73040l2 f294813a = new C73040l2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "action", "coordinates", "type", "itemCard");

    /* renamed from: c */
    public static final int f294815c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CarMapMarker.OnCarItemCardMapMarker fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        CarMapMarker.Action action = null;
        CarMapMarker.Coordinates coordinates = null;
        EnumC48914kw enumC48914kwFromJson = null;
        CarMapMarker.ItemCard itemCard = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                action = (CarMapMarker.Action) C46463b.m146339c(C72992h2.f294646a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                coordinates = (CarMapMarker.Coordinates) C46463b.m146339c(C73016j2.f294734a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                enumC48914kwFromJson = C54168f4.f216560a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                itemCard = (CarMapMarker.ItemCard) C46463b.m146339c(C73028k2.f294775a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }
        if (action == null) {
            C46471f.m146418a(reader, "action");
            throw new KotlinNothingValueException();
        }
        if (coordinates == null) {
            C46471f.m146418a(reader, "coordinates");
            throw new KotlinNothingValueException();
        }
        if (enumC48914kwFromJson == null) {
            C46471f.m146418a(reader, "type");
            throw new KotlinNothingValueException();
        }
        if (itemCard != null) {
            return new CarMapMarker.OnCarItemCardMapMarker(strFromJson, action, coordinates, enumC48914kwFromJson, itemCard);
        }
        C46471f.m146418a(reader, "itemCard");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CarMapMarker.OnCarItemCardMapMarker value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("action");
        C46463b.m146339c(C72992h2.f294646a, true).toJson(writer, customScalarAdapters, value.getAction());
        writer.mo193593r0("coordinates");
        C46463b.m146339c(C73016j2.f294734a, true).toJson(writer, customScalarAdapters, value.getCoordinates());
        writer.mo193593r0("type");
        C54168f4.f216560a.toJson(writer, customScalarAdapters, value.getType());
        writer.mo193593r0("itemCard");
        C46463b.m146339c(C73028k2.f294775a, true).toJson(writer, customScalarAdapters, value.getItemCard());
    }
}
